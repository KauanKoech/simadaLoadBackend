package com.simada.entity;

import jakarta.persistence.*;
import java.sql.Timestamp;

@Entity
@Table(name = "import_files")
public class ImportFile {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name = "trainer_id", nullable = false)
    private Long trainerId;

    @Column(nullable = false, length = 255)
    private String filename;

    @Column(nullable = false, length = 64)
    private String sha256;

    @Column(name = "received_at", insertable = false, updatable = false)
    private Timestamp receivedAt;

    @Column(name = "processed_at")
    private Timestamp processedAt;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false, length = 20)
    private ImportStatus status;

    @Column(name = "rows_ok")
    private Integer rowsOk;

    @Column(name = "rows_error")
    private Integer rowsError;

    @Column(name = "error_message", length = 500)
    private String errorMessage;

    public ImportFile() {}

    // getters/setters
    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }

    public Long getTrainerId() { return trainerId; }
    public void setTrainerId(Long trainerId) { this.trainerId = trainerId; }

    public String getFilename() { return filename; }
    public void setFilename(String filename) { this.filename = filename; }

    public String getSha256() { return sha256; }
    public void setSha256(String sha256) { this.sha256 = sha256; }

    public Timestamp getReceivedAt() { return receivedAt; }
    public void setReceivedAt(Timestamp receivedAt) { this.receivedAt = receivedAt; }

    public Timestamp getProcessedAt() { return processedAt; }
    public void setProcessedAt(Timestamp processedAt) { this.processedAt = processedAt; }

    public ImportStatus getStatus() { return status; }
    public void setStatus(ImportStatus status) { this.status = status; }

    public Integer getRowsOk() { return rowsOk; }
    public void setRowsOk(Integer rowsOk) { this.rowsOk = rowsOk; }

    public Integer getRowsError() { return rowsError; }
    public void setRowsError(Integer rowsError) { this.rowsError = rowsError; }

    public String getErrorMessage() { return errorMessage; }
    public void setErrorMessage(String errorMessage) { this.errorMessage = errorMessage; }
}
