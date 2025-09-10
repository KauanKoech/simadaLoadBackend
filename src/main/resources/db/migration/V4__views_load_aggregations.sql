-- 1) Diário (igual ao anterior)
CREATE OR REPLACE VIEW vw_athlete_daily_load AS
SELECT
    s.athlete_id,
    s.session_date AS day,
  SUM(sl.load_effective) AS load_day,
  COUNT(*) AS sessions_count
FROM session s
    JOIN session_loads sl ON sl.session_id = s.id
GROUP BY s.athlete_id, s.session_date;

-- 2) Quad-weeks por mês (QW1..QW4)
-- QW_START é a "chave" do bloco (YYYY-MM-01, +7, +14, +21)
CREATE OR REPLACE VIEW vw_athlete_qw_load AS
WITH d AS (
  SELECT
    athlete_id,
    day,
    load_day,
    CASE
      WHEN DAY(day) BETWEEN 1 AND 7  THEN DATE_FORMAT(day, '%Y-%m-01')
      WHEN DAY(day) BETWEEN 8 AND 14 THEN DATE_ADD(DATE_FORMAT(day, '%Y-%m-01'), INTERVAL 7 DAY)
      WHEN DAY(day) BETWEEN 15 AND 21 THEN DATE_ADD(DATE_FORMAT(day, '%Y-%m-01'), INTERVAL 14 DAY)
      ELSE DATE_ADD(DATE_FORMAT(day, '%Y-%m-01'), INTERVAL 21 DAY)
    END AS qw_start
  FROM vw_athlete_daily_load
)
SELECT
    athlete_id,
    DATE(qw_start)              AS qw_start,
    SUM(load_day)               AS ca_qw,
    COUNT(*)                    AS days_with_load,
    AVG(load_day)               AS mean_daily,
    STDDEV_SAMP(load_day)       AS sd_daily
FROM d
GROUP BY athlete_id, qw_start;
