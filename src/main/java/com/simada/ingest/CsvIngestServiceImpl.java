package com.simada.ingest;

import com.simada.ingest.calc.LoadCalculator;
import com.simada.ingest.dto.CsvRowDTO;
import com.simada.ingest.dto.IngestCsvResponseDTO;
import com.simada.ingest.mapper.CsvRowMapper;
import com.simada.ingest.support.CsvHeaders;
import com.simada.ingest.support.CsvParsingException;
import com.simada.ingest.support.ParseUtils;
import com.simada.entity.*; // ajuste para seus pacotes de entidades
import com.simada.repo.*;  // ajuste para seus pacotes de repos
import org.apache.commons.csv.CSVFormat;
import org.apache.commons.csv.CSVParser;
import org.apache.commons.csv.CSVRecord;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.io.*;
import java.nio.charset.StandardCharsets;
import java.sql.Timestamp;
import java.time.Instant;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

@Service
public class CsvIngestServiceImpl implements CsvIngestService {

    private final AthleteRepo athleteRepo;
    private final SessionRepo sessionRepo;
    private final SessionMetricsRepo sessionMetricsRepo;
    private final SessionLoadRepo sessionLoadRepo;
    private final ImportFileRepo importFileRepo;

    public CsvIngestServiceImpl(
            AthleteRepo athleteRepo,
            SessionRepo sessionRepo,
            SessionMetricsRepo sessionMetricsRepo,
            SessionLoadRepo sessionLoadRepo,
            ImportFileRepo importFileRepo
    ) {
        this.athleteRepo = athleteRepo;
        this.sessionRepo = sessionRepo;
        this.sessionMetricsRepo = sessionMetricsRepo;
        this.sessionLoadRepo = sessionLoadRepo;
        this.importFileRepo = importFileRepo;
    }

    @Override
    @Transactional
    public IngestCsvResponseDTO ingestCsv(Long trainerId, String filename, String sha256, InputStream csvStream) {
        // Idempotência por trainerId+sha256
        if (importFileRepo.existsByTrainerIdAndSha256(trainerId, sha256)) {
            return new IngestCsvResponseDTO(null, filename, 0, 0, 0, List.of("Arquivo já processado (sha256)."));
        }

        ImportFile imp = new ImportFile();
        imp.setTrainerId(trainerId);
        imp.setFilename(filename);
        imp.setSha256(sha256);
        imp.setStatus(ImportStatus.PROCESSING); // seguir seu enum
        imp.setRowsOk(0);
        imp.setRowsError(0);
        imp = importFileRepo.save(imp);

        int total = 0, ok = 0, err = 0;
        List<String> sampleErrors = new ArrayList<>();

        CsvRowMapper mapper = new CsvRowMapper();

        try (Reader reader = new InputStreamReader(csvStream, StandardCharsets.UTF_8);
             CSVParser parser = CSVFormat.DEFAULT
                     .withDelimiter(';')
                     .withFirstRecordAsHeader()
                     .withIgnoreSurroundingSpaces()
                     .parse(reader)) {

            // valida headers mínimos
            ensureHeader(parser, "date");
            ensureHeader(parser, "player");
            ensureHeader(parser, "time");

            for (CSVRecord rec : parser) {
                total++;
                try {
                    CsvRowDTO row = mapper.map(rec);

                    // 1) Athlete (find or create por trainerId + name ignore-case)
                    Athlete athlete = athleteRepo
                            .findByTrainerIdAndNameIgnoreCase(trainerId, row.player)
                            .orElseGet(() -> {
                                Athlete a = new Athlete();
                                a.setTrainerId(trainerId);
                                a.setName(row.player);
                                a.setDorsal(row.dorsal);
                                return athleteRepo.save(a);
                            });
                    // Atualiza dorsal se mudou (opcional)
                    if (row.dorsal != null && (athlete.getDorsal() == null || !row.dorsal.equals(athlete.getDorsal()))) {
                        athlete.setDorsal(row.dorsal);
                        athleteRepo.save(athlete);
                    }

                    // 2) Session (unique por athleteId + date)
                    Session session = sessionRepo
                            .findByAthleteIdAndSessionDate(athlete.getId(), row.date)
                            .orElseGet(() -> {
                                Session s = new Session();
                                s.setAthleteId(athlete.getId());
                                s.setSessionDate(row.date);
                                return s;
                            });
                    session.setSessionLabel(row.sessionLabel);
                    session.setDurationMin(row.durationMin);
                    session.setRpe(row.rpe);
                    session.setHasMetrics(true);
                    session = sessionRepo.save(session);

                    // 3) SessionMetrics (1:1)
                    SessionMetrics metrics = sessionMetricsRepo.findBySessionId(session.getId())
                            .orElseGet(SessionMetrics::new);
                    metrics.setSessionId(session.getId());

                    metrics.setTotalDistanceM(row.totalDistanceM);
                    metrics.setMinuteDistanceMpm(row.minuteDistanceMpm);
                    metrics.setDistanceVrange1M(row.vrange1M);
                    metrics.setDistanceVrange2M(row.vrange2M);
                    metrics.setDistanceVrange3M(row.vrange3M);
                    metrics.setDistanceVrange4M(row.vrange4M);
                    metrics.setDistanceVrange5M(row.vrange5M);
                    metrics.setDistanceVrange6M(row.vrange6M);

                    metrics.setMaxSpeedKmh(row.maxSpeedKmh);
                    metrics.setAvgSpeedKmh(row.avgSpeedKmh);

                    metrics.setNumAccExpl(row.numAccExpl);
                    metrics.setMaxAccMs2(row.maxAccMs2);
                    metrics.setNumDecExpl(row.numDecExpl);
                    metrics.setMaxDecMs2(row.maxDecMs2);

                    metrics.setHmldM(row.hmldM);
                    metrics.setHmldCount(row.hmldCount);
                    metrics.setHmldRelative(row.hmldRelative);
                    metrics.setHmldTimeMin(row.hmldTimeMin);

                    metrics.setHidIntervals(row.hidIntervals);
                    metrics.setNumHids(row.numHids);

                    metrics.setHsrM(row.hsrM);
                    metrics.setSprints(row.sprints);
                    metrics.setNumHsr(row.numHsr);

                    metrics.setTimeVrange4Min(row.timeVrange4Min);

                    sessionMetricsRepo.save(metrics);

                    // 4) Loads
                    LoadCalculator.Result calc = LoadCalculator.compute(row);

                    SessionLoad load = sessionLoadRepo.findBySessionId(session.getId())
                            .orElseGet(SessionLoad::new);
                    load.setSessionId(session.getId());
                    load.setAthleteId(athlete.getId());
                    load.setLoadSrpe(calc.loadSrpe);
                    load.setLoadPlSim(calc.loadPlSim);
                    load.setLoadEffective(calc.loadEffective);
                    load.setLoadSource(Enum.valueOf(LoadSource.class, calc.loadSource));
                    load.setFormulaVersion(calc.formulaVersion);
                    load.setParamsJson(calc.paramsJson);
                    sessionLoadRepo.save(load);

                    ok++;
                } catch (Exception lineEx) {
                    err++;
                    if (sampleErrors.size() < 20) {
                        sampleErrors.add("Linha " + rec.getRecordNumber() + ": " + lineEx.getMessage());
                    }
                }
            }

            imp.setStatus(ImportStatus.DONE);
            imp.setRowsOk(ok);
            imp.setRowsError(err);
            imp.setProcessedAt(Timestamp.from(Instant.now()));
            importFileRepo.save(imp);

            return new IngestCsvResponseDTO(imp.getId(), imp.getFilename(), total, ok, err, sampleErrors);

        } catch (Exception ex) {
            imp.setStatus(ImportStatus.ERROR);
            imp.setErrorMessage(ex.getMessage());
            imp.setProcessedAt(Timestamp.from(Instant.now()));
            importFileRepo.save(imp);
            // devolve o que coletamos até aqui
            return new IngestCsvResponseDTO(imp.getId(), imp.getFilename(), total, ok, err, mergeHead(ex.getMessage(), sampleErrors));
        }
    }

    private static void ensureHeader(CSVParser parser, String expected) {
        if (!parser.getHeaderMap().containsKey(expected)) {
            throw new IllegalArgumentException("Cabeçalho ausente: " + expected);
        }
    }

    private static List<String> mergeHead(String head, List<String> rest) {
        List<String> out = new ArrayList<>();
        out.add(head);
        out.addAll(rest);
        return out;
    }
}
