-- V1__import.sql
-- Tabelas de recebimento do arquivo (apenas auditoria do arquivo)
-- MySQL 8+ (InnoDB, utf8mb4)

SET NAMES utf8mb4;
SET time_zone = '+00:00';

CREATE TABLE IF NOT EXISTS trainer (
                                       id         BIGINT PRIMARY KEY AUTO_INCREMENT,
                                       name       VARCHAR(120) NOT NULL,
    email      VARCHAR(180) UNIQUE,
    created_at TIMESTAMP NOT NULL DEFAULT CURRENT_TIMESTAMP
    ) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4;

CREATE TABLE IF NOT EXISTS import_files (
                                            id             BIGINT PRIMARY KEY AUTO_INCREMENT,
                                            trainer_id     BIGINT NOT NULL,
                                            filename       VARCHAR(255) NOT NULL,
    sha256         CHAR(64) NOT NULL, -- evita reprocessar o mesmo arquivo
    received_at    TIMESTAMP NOT NULL DEFAULT CURRENT_TIMESTAMP,
    processed_at   TIMESTAMP NULL,
    status         ENUM('RECEIVED','PROCESSING','DONE','ERROR') NOT NULL DEFAULT 'RECEIVED',
    rows_ok        INT NOT NULL DEFAULT 0,
    rows_error     INT NOT NULL DEFAULT 0,
    error_message  VARCHAR(500) NULL,
    UNIQUE (sha256),
    INDEX ix_import_trainer (trainer_id),
    CONSTRAINT fk_import_trainer
    FOREIGN KEY (trainer_id) REFERENCES trainer(id)
    ON UPDATE RESTRICT ON DELETE RESTRICT
    ) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4;
