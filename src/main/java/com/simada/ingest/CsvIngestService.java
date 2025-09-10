package com.simada.ingest;

import com.simada.ingest.dto.IngestCsvResponseDTO;

import java.io.InputStream;

public interface CsvIngestService {
    IngestCsvResponseDTO ingestCsv(Long trainerId, String filename, String sha256, InputStream csvStream);
}
