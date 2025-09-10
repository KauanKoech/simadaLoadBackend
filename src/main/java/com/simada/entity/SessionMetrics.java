package com.simada.entity;

import jakarta.persistence.*;

@Entity
@Table(name = "session_metrics")
public class SessionMetrics {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name = "session_id", nullable = false, unique = true)
    private Long sessionId;

    // Distâncias e intensidades
    @Column(name = "total_distance_m")
    private Double totalDistanceM;

    @Column(name = "minute_distance_mpm")
    private Double minuteDistanceMpm;

    @Column(name = "distance_vrange1_m")
    private Double distanceVrange1M;

    @Column(name = "distance_vrange2_m")
    private Double distanceVrange2M;

    @Column(name = "distance_vrange3_m")
    private Double distanceVrange3M;

    @Column(name = "distance_vrange4_m")
    private Double distanceVrange4M;

    @Column(name = "distance_vrange5_m")
    private Double distanceVrange5M;

    @Column(name = "distance_vrange6_m")
    private Double distanceVrange6M;

    // Velocidades
    @Column(name = "max_speed_kmh")
    private Double maxSpeedKmh;

    @Column(name = "avg_speed_kmh")
    private Double avgSpeedKmh;

    // Acel/Desac
    @Column(name = "num_acc_expl")
    private Integer numAccExpl;

    @Column(name = "max_acc_ms2")
    private Double maxAccMs2;

    @Column(name = "num_dec_expl")
    private Integer numDecExpl;

    @Column(name = "max_dec_ms2")
    private Double maxDecMs2;

    // HMLD / HID / HSR / Sprints
    @Column(name = "hmld_m")
    private Double hmldM;

    @Column(name = "hmld_count")
    private Integer hmldCount;

    @Column(name = "hmld_relative")
    private Double hmldRelative;

    @Column(name = "hmld_time_min")
    private Double hmldTimeMin;

    @Column(name = "hid_intervals")
    private Double hidIntervals;

    @Column(name = "num_hids")
    private Integer numHids;

    @Column(name = "hsr_m")
    private Double hsrM;

    @Column(name = "sprints")
    private Integer sprints;

    @Column(name = "num_hsr")
    private Integer numHsr;

    // Tempo em faixa específica
    @Column(name = "time_vrange4_min")
    private Double timeVrange4Min;

    public SessionMetrics() {}

    // Getters e Setters
    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }

    public Long getSessionId() { return sessionId; }
    public void setSessionId(Long sessionId) { this.sessionId = sessionId; }

    public Double getTotalDistanceM() { return totalDistanceM; }
    public void setTotalDistanceM(Double totalDistanceM) { this.totalDistanceM = totalDistanceM; }

    public Double getMinuteDistanceMpm() { return minuteDistanceMpm; }
    public void setMinuteDistanceMpm(Double minuteDistanceMpm) { this.minuteDistanceMpm = minuteDistanceMpm; }

    public Double getDistanceVrange1M() { return distanceVrange1M; }
    public void setDistanceVrange1M(Double distanceVrange1M) { this.distanceVrange1M = distanceVrange1M; }

    public Double getDistanceVrange2M() { return distanceVrange2M; }
    public void setDistanceVrange2M(Double distanceVrange2M) { this.distanceVrange2M = distanceVrange2M; }

    public Double getDistanceVrange3M() { return distanceVrange3M; }
    public void setDistanceVrange3M(Double distanceVrange3M) { this.distanceVrange3M = distanceVrange3M; }

    public Double getDistanceVrange4M() { return distanceVrange4M; }
    public void setDistanceVrange4M(Double distanceVrange4M) { this.distanceVrange4M = distanceVrange4M; }

    public Double getDistanceVrange5M() { return distanceVrange5M; }
    public void setDistanceVrange5M(Double distanceVrange5M) { this.distanceVrange5M = distanceVrange5M; }

    public Double getDistanceVrange6M() { return distanceVrange6M; }
    public void setDistanceVrange6M(Double distanceVrange6M) { this.distanceVrange6M = distanceVrange6M; }

    public Double getMaxSpeedKmh() { return maxSpeedKmh; }
    public void setMaxSpeedKmh(Double maxSpeedKmh) { this.maxSpeedKmh = maxSpeedKmh; }

    public Double getAvgSpeedKmh() { return avgSpeedKmh; }
    public void setAvgSpeedKmh(Double avgSpeedKmh) { this.avgSpeedKmh = avgSpeedKmh; }

    public Integer getNumAccExpl() { return numAccExpl; }
    public void setNumAccExpl(Integer numAccExpl) { this.numAccExpl = numAccExpl; }

    public Double getMaxAccMs2() { return maxAccMs2; }
    public void setMaxAccMs2(Double maxAccMs2) { this.maxAccMs2 = maxAccMs2; }

    public Integer getNumDecExpl() { return numDecExpl; }
    public void setNumDecExpl(Integer numDecExpl) { this.numDecExpl = numDecExpl; }

    public Double getMaxDecMs2() { return maxDecMs2; }
    public void setMaxDecMs2(Double maxDecMs2) { this.maxDecMs2 = maxDecMs2; }

    public Double getHmldM() { return hmldM; }
    public void setHmldM(Double hmldM) { this.hmldM = hmldM; }

    public Integer getHmldCount() { return hmldCount; }
    public void setHmldCount(Integer hmldCount) { this.hmldCount = hmldCount; }

    public Double getHmldRelative() { return hmldRelative; }
    public void setHmldRelative(Double hmldRelative) { this.hmldRelative = hmldRelative; }

    public Double getHmldTimeMin() { return hmldTimeMin; }
    public void setHmldTimeMin(Double hmldTimeMin) { this.hmldTimeMin = hmldTimeMin; }

    public Double getHidIntervals() { return hidIntervals; }
    public void setHidIntervals(Double hidIntervals) { this.hidIntervals = hidIntervals; }

    public Integer getNumHids() { return numHids; }
    public void setNumHids(Integer numHids) { this.numHids = numHids; }

    public Double getHsrM() { return hsrM; }
    public void setHsrM(Double hsrM) { this.hsrM = hsrM; }

    public Integer getSprints() { return sprints; }
    public void setSprints(Integer sprints) { this.sprints = sprints; }

    public Integer getNumHsr() { return numHsr; }
    public void setNumHsr(Integer numHsr) { this.numHsr = numHsr; }

    public Double getTimeVrange4Min() { return timeVrange4Min; }
    public void setTimeVrange4Min(Double timeVrange4Min) { this.timeVrange4Min = timeVrange4Min; }
}
