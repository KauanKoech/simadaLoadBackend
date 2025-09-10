package com.simada.ingest.dto;

import java.time.LocalDate;

public class CsvRowDTO {
    public String sessionLabel;
    public LocalDate date;
    public String dorsal;
    public String player;
    public Double durationMin;

    public Double totalDistanceM;
    public Double minuteDistanceMpm;
    public Double vrange1M, vrange2M, vrange3M, vrange4M, vrange5M, vrange6M;

    public Double maxSpeedKmh, avgSpeedKmh;

    public Integer numDecExpl;
    public Double maxDecMs2;
    public Integer numAccExpl;
    public Double maxAccMs2;

    public Double hmldM;
    public Integer hmldCount;
    public Double hmldRelative;
    public Double hmldTimeMin;

    public Double hidIntervals;
    public Integer numHids;

    public Double hsrM;
    public Integer sprints;
    public Integer numHsr;

    public Double timeVrange4Min;

    public Integer rpe;
}
