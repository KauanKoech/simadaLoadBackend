-- V3__session_loads.sql
SET NAMES utf8mb4;
SET time_zone = '+00:00';

CREATE TABLE IF NOT EXISTS session_loads (
                                             id               BIGINT PRIMARY KEY AUTO_INCREMENT,
                                             session_id       BIGINT NOT NULL,
                                             athlete_id       BIGINT NOT NULL,              -- denormalizado
    -- cargas calculadas
                                             load_srpe        DECIMAL(12,3) NULL,           -- RPE x duração_min (A.U.)
    load_pl_sim      DECIMAL(12,3) NULL,           -- α·dist + β·(acc+dec) + γ·sprints
-- decisão efetiva
    load_effective   DECIMAL(12,3) NOT NULL,       -- garantir não-nulo
    load_source      ENUM('SRPE','PL_SIM') NOT NULL,
    -- rastreabilidade
    formula_version  VARCHAR(20) NOT NULL,
    params_json      JSON NULL,                    -- {"alpha":..., "beta":..., "gamma":...}
    computed_at      TIMESTAMP NOT NULL DEFAULT CURRENT_TIMESTAMP,

    CONSTRAINT uq_sl_session UNIQUE (session_id),
    INDEX ix_sl_athlete_computed (athlete_id, computed_at),
    INDEX ix_sl_athlete_session (athlete_id, session_id),

    CONSTRAINT fk_sl_session
    FOREIGN KEY (session_id) REFERENCES session(id)
    ON UPDATE RESTRICT ON DELETE CASCADE,
    CONSTRAINT fk_sl_athlete
    FOREIGN KEY (athlete_id) REFERENCES athlete(id)
    ON UPDATE RESTRICT ON DELETE RESTRICT
    ) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4;
