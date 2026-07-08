package com.studyschool.common;

import lombok.Data;

@Data
public class StatisticsResult {
    private int total;
    private double avgScore;
    private int maxScore;
    private int minScore;
    private int passedCount;
    private Integer excellentCount;  // 90 及以上
    private Integer goodCount;       // 80-89
    private Integer midCount;        // 60-79
    private Integer failCount;       // 60 以下

    public StatisticsResult(int total, double avgScore, int maxScore, int minScore, int passedCount) {
        this.total = total;
        this.avgScore = avgScore;
        this.maxScore = maxScore;
        this.minScore = minScore;
        this.passedCount = passedCount;
    }
}
