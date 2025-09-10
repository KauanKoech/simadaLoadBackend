-- V2__domain.sql
-- Tabelas de domínio: athlete, session, session_metrics
-- MySQL 8+ (InnoDB, utf8mb4)

SET NAMES utf8mb4;
SET time_zone = '+00:00';

-- ATLETA: pertencente a um trainer
CREATE TABLE IF NOT EXISTS athlete (
                                       id          BIGINT PRIMARY KEY AUTO_INCREMENT,
                                       trainer_id  BIGINT NOT NULL,
                                       code        VARCHAR(64) NULL,
    name        VARCHAR(160) NOT NULL,
    birth_date  DATE,
    position    VARCHAR(64),
    dorsal      VARCHAR(16),
    created_at  TIMESTAMP NOT NULL DEFAULT CURRENT_TIMESTAMP,
    CONSTRAINT uq_athlete_trainer_code UNIQUE (trainer_id, code),
    INDEX ix_athlete_trainer_name (trainer_id, name),
    CONSTRAINT fk_athlete_trainer
    FOREIGN KEY (trainer_id) REFERENCES trainer(id)
    ON UPDATE RESTRICT ON DELETE RESTRICT
    ) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4;

-- SESSÃO: 1:1 com atleta no dia (no seu modelo)
CREATE TABLE IF NOT EXISTS session (
                                       id            BIGINT PRIMARY KEY AUTO_INCREMENT,
                                       athlete_id    BIGINT NOT NULL,
                                       session_date  DATE NOT NULL,
                                       session_label VARCHAR(160),
    session_type  VARCHAR(32),
    rpe           TINYINT UNSIGNED,          -- 1..10
    duration_min  DECIMAL(10,2),             -- minutos; validar >0 na aplicação
    has_metrics   BOOLEAN NOT NULL DEFAULT FALSE,
    notes         TEXT,
    created_at    TIMESTAMP NOT NULL DEFAULT CURRENT_TIMESTAMP,
    CONSTRAINT uq_session_unique_day UNIQUE (athlete_id, session_date),
    INDEX idx_session_athlete_date (athlete_id, session_date),
    CONSTRAINT fk_session_athlete
    FOREIGN KEY (athlete_id) REFERENCES athlete(id)
    ON UPDATE RESTRICT ON DELETE RESTRICT
    ) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4;

-- MÉTRICAS: 1 registro por sessão (do atleta)
CREATE TABLE IF NOT EXISTS session_metrics (
                                               id                     BIGINT PRIMARY KEY AUTO_INCREMENT,
                                               session_id             BIGINT NOT NULL,

    -- Distâncias e intensidades
                                               total_distance_m       DECIMAL(10,3),
    minute_distance_mpm    DECIMAL(10,3),
    distance_vrange1_m     DECIMAL(10,3),
    distance_vrange2_m     DECIMAL(10,3),
    distance_vrange3_m     DECIMAL(10,3),
    distance_vrange4_m     DECIMAL(10,3),
    distance_vrange5_m     DECIMAL(10,3),
    distance_vrange6_m     DECIMAL(10,3),

    -- Velocidades
    max_speed_kmh          DECIMAL(10,3),
    avg_speed_kmh          DECIMAL(10,3),

    -- Acel/Desac
    num_acc_expl           INT,
    max_acc_ms2            DECIMAL(10,3),
    num_dec_expl           INT,
    max_dec_ms2            DECIMAL(10,3),

    -- Player Load do dispositivo (se vier no CSV)
    player_load_device     DECIMAL(10,3),

    -- HMLD / HID / HSR / Sprints
    hmld_m                 DECIMAL(10,3),
    hmld_count             INT,
    hmld_relative          DECIMAL(10,3),
    hmld_time_min          DECIMAL(10,2),
    hid_intervals          DECIMAL(10,3),     -- se preferir INT, troque o tipo
    num_hids               INT,
    hsr_m                  DECIMAL(10,3),
    sprints                INT,
    num_hsr                INT,

    -- Tempo em faixa específica (ex.: vrange4)
    time_vrange4_min       DECIMAL(10,2),

    created_at             TIMESTAMP NOT NULL DEFAULT CURRENT_TIMESTAMP,

    UNIQUE (session_id),
    INDEX ix_metrics_session (session_id),
    CONSTRAINT fk_metrics_session
    FOREIGN KEY (session_id) REFERENCES session(id)
    ON UPDATE RESTRICT ON DELETE CASCADE
    ) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4;
