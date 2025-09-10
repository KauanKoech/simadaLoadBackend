package com.simada.entity;

import jakarta.persistence.*;
import java.sql.Timestamp;

@Entity
@Table(name = "session_loads")
public class SessionLoad {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name = "session_id", nullable = false)
    private Long sessionId;

    @Column(name = "athlete_id", nullable = false)
    private Long athleteId;

    @Column(name = "load_srpe")
    private Double loadSrpe;

    @Column(name = "load_pl_sim")
    private Double loadPlSim;

    @Column(name = "load_effective")
    private Double loadEffective;

    @Enumerated(EnumType.STRING)
    @Column(name = "load_source", nullable = false)
    private LoadSource loadSource;

    @Column(name = "formula_version", nullable = false, length = 20)
    private String formulaVersion;

    @Column(name = "params_json", columnDefinition = "json")
    private String paramsJson;

    @Column(name = "computed_at", insertable = false, updatable = false)
    private Timestamp computedAt;

    public SessionLoad() {}

    // getters/setters
    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }

    public Long getSessionId() { return sessionId; }
    public void setSessionId(Long sessionId) { this.sessionId = sessionId; }

    public Long getAthleteId() { return athleteId; }
    public void setAthleteId(Long athleteId) { this.athleteId = athleteId; }

    public Double getLoadSrpe() { return loadSrpe; }
    public void setLoadSrpe(Double loadSrpe) { this.loadSrpe = loadSrpe; }

    public Double getLoadPlSim() { return loadPlSim; }
    public void setLoadPlSim(Double loadPlSim) { this.loadPlSim = loadPlSim; }

    public Double getLoadEffective() { return loadEffective; }
    public void setLoadEffective(Double loadEffective) { this.loadEffective = loadEffective; }

    public LoadSource getLoadSource() { return loadSource; }
    public void setLoadSource(LoadSource loadSource) { this.loadSource = loadSource; }

    public String getFormulaVersion() { return formulaVersion; }
    public void setFormulaVersion(String formulaVersion) { this.formulaVersion = formulaVersion; }

    public String getParamsJson() { return paramsJson; }
    public void setParamsJson(String paramsJson) { this.paramsJson = paramsJson; }

    public Timestamp getComputedAt() { return computedAt; }
    public void setComputedAt(Timestamp computedAt) { this.computedAt = computedAt; }
}
