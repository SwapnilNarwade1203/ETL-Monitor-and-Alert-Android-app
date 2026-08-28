package com.etlmonitor.app.models;

public class DashboardStats {
    private int totalJobs;
    private int runningJobs;
    private int successfulJobs;
    private int failedJobs;
    private int pendingJobs;
    private long avgExecutionTime;
    private long todayProcessedRecords;
    private long todayFailedRecords;

    public DashboardStats(int total, int running, int successful, int failed, int pending,
                          long avgTime, long todayProcessed, long todayFailed) {
        this.totalJobs = total;
        this.runningJobs = running;
        this.successfulJobs = successful;
        this.failedJobs = failed;
        this.pendingJobs = pending;
        this.avgExecutionTime = avgTime;
        this.todayProcessedRecords = todayProcessed;
        this.todayFailedRecords = todayFailed;
    }

    public int getTotalJobs() { return totalJobs; }
    public int getRunningJobs() { return runningJobs; }
    public int getSuccessfulJobs() { return successfulJobs; }
    public int getFailedJobs() { return failedJobs; }
    public int getPendingJobs() { return pendingJobs; }
    public long getAvgExecutionTime() { return avgExecutionTime; }
    public long getTodayProcessedRecords() { return todayProcessedRecords; }
    public long getTodayFailedRecords() { return todayFailedRecords; }
}