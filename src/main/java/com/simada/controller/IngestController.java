package com.simada.controller;

import com.simada.ingest.dto.IngestCsvResponseDTO;
import com.simada.ingest.CsvIngestService;
import org.apache.commons.codec.digest.DigestUtils;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

import java.io.ByteArrayInputStream;
import java.io.IOException;
import java.nio.charset.StandardCharsets;

@RestController
@RequestMapping("/ingest")
public class IngestController {

    private final CsvIngestService ingestService;

    public IngestController(CsvIngestService ingestService) {
        this.ingestService = ingestService;
    }

    @PostMapping(value = "/csv", consumes = MediaType.MULTIPART_FORM_DATA_VALUE)
    public ResponseEntity<IngestCsvResponseDTO> uploadCsv(
            @RequestParam("trainerId") Long trainerId,
            @RequestPart("file") MultipartFile file
    ) throws IOException {

        // lê bytes uma única vez
        byte[] bytes = file.getBytes();
        String sha256 = DigestUtils.sha256Hex(bytes);
        String originalName = file.getOriginalFilename();
        if (originalName == null) {
            originalName = "upload.csv";
        } else {
            // normaliza para evitar caracteres estranhos
            originalName = new String(originalName.getBytes(StandardCharsets.UTF_8), StandardCharsets.UTF_8);
        }

        IngestCsvResponseDTO dto = ingestService.ingestCsv(
                trainerId,
                originalName,
                sha256,
                new ByteArrayInputStream(bytes)
        );

        return ResponseEntity.ok(dto);
    }
}
