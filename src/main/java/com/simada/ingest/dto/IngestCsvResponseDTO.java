package com.simada.ingest.dto;

import java.util.List;

public record IngestCsvResponseDTO(
        Long importFileId,
        String filename,
        int totalRows,
        int successRows,
        int errorRows,
        List<String> sampleErrors
) {}
