package com.simada.ingest.mapper;

import com.simada.ingest.dto.CsvRowDTO;
import com.simada.ingest.support.CsvParsingException;
import com.simada.ingest.support.ParseUtils;
import com.simada.ingest.support.CsvHeaders;
import org.apache.commons.csv.CSVRecord;

public class CsvRowMapper {

    // Ignora player_load conforme combinado
    public CsvRowDTO map(CSVRecord r) throws CsvParsingException {
        CsvRowDTO dto = new CsvRowDTO();

        dto.sessionLabel = get(r, CsvHeaders.SESSION);
        dto.player       = require(r, CsvHeaders.PLAYER, "player é obrigatório");
        dto.dorsal       = get(r, CsvHeaders.DORSAL);

        dto.date         = ParseUtils.parseDateUSOrder(require(r, CsvHeaders.DATE, "date é obrigatório"));
        dto.durationMin  = ParseUtils.parseDouble(require(r, CsvHeaders.TIME, "time (min) é obrigatório"));
        if (dto.durationMin == null || dto.durationMin <= 0) {
            throw new CsvParsingException("time inválido (deve ser > 0)");
        }

        dto.totalDistanceM     = ParseUtils.parseDouble(get(r, CsvHeaders.TOTAL_DISTANCE));
        dto.minuteDistanceMpm  = ParseUtils.parseDouble(get(r, CsvHeaders.MINUTE_DISTANCE));

        dto.vrange1M = ParseUtils.parseDouble(get(r, CsvHeaders.VRANGE1));
        dto.vrange2M = ParseUtils.parseDouble(get(r, CsvHeaders.VRANGE2));
        dto.vrange3M = ParseUtils.parseDouble(get(r, CsvHeaders.VRANGE3));
        dto.vrange4M = ParseUtils.parseDouble(get(r, CsvHeaders.VRANGE4));
        dto.vrange5M = ParseUtils.parseDouble(get(r, CsvHeaders.VRANGE5));
        dto.vrange6M = ParseUtils.parseDouble(get(r, CsvHeaders.VRANGE6));

        dto.maxSpeedKmh = ParseUtils.parseDouble(get(r, CsvHeaders.MAX_SPEED));
        dto.avgSpeedKmh = ParseUtils.parseDouble(get(r, CsvHeaders.AVG_SPEED));

        dto.numDecExpl  = ParseUtils.parseInteger(get(r, CsvHeaders.NUM_DEC_EXPL));
        dto.maxDecMs2   = ParseUtils.parseDouble(get(r, CsvHeaders.MAX_DEC));
        dto.numAccExpl  = ParseUtils.parseInteger(get(r, CsvHeaders.NUM_ACC_EXPL));
        dto.maxAccMs2   = ParseUtils.parseDouble(get(r, CsvHeaders.MAX_ACC));

        dto.hmldM        = ParseUtils.parseDouble(get(r, CsvHeaders.HMLD));
        dto.hmldCount    = ParseUtils.parseInteger(get(r, CsvHeaders.HMLD_COUNT));
        dto.hmldRelative = ParseUtils.parseDouble(get(r, CsvHeaders.HMLD_REL));
        dto.hmldTimeMin  = ParseUtils.parseDouble(get(r, CsvHeaders.HMLD_TIME));

        dto.hidIntervals = ParseUtils.parseDouble(get(r, CsvHeaders.HID_INTERVALS));
        dto.numHids      = ParseUtils.parseInteger(get(r, CsvHeaders.NUM_HIDS));

        dto.hsrM         = ParseUtils.parseDouble(get(r, CsvHeaders.HSR));
        dto.sprints      = ParseUtils.parseInteger(get(r, CsvHeaders.SPRINTS));
        dto.numHsr       = ParseUtils.parseInteger(get(r, CsvHeaders.NUM_HSR));

        dto.timeVrange4Min = ParseUtils.parseDouble(get(r, CsvHeaders.TIME_VRANGE4));

        Integer rpe = ParseUtils.parseInteger(get(r, CsvHeaders.RPE));
        if (rpe != null && (rpe < 0 || rpe > 10)) {
            throw new CsvParsingException("rpe fora do intervalo 0..10");
        }
        dto.rpe = rpe;

        return dto;
    }

    private static String get(CSVRecord r, CsvHeaders h) {
        for (String key : h.aliases) {
            if (r.isMapped(key)) {
                String v = r.get(key);
                if (v != null && !v.isBlank()) return v.trim();
            }
        }
        return null;
    }

    private static String require(CSVRecord r, CsvHeaders h, String msg) throws CsvParsingException {
        String v = get(r, h);
        if (v == null) throw new CsvParsingException(msg);
        return v;
    }
}
