package com.etlmonitor.app.models;

import androidx.room.Entity;
import androidx.room.PrimaryKey;

@Entity(tableName = "etl_executions")
public class ETLExecution {
    @PrimaryKey(autoGenerate = true)
    private int id;
    private String executionId;
    private String jobId;
    private String jobName;
    private String executionDate;
    private String startTime;
    private String endTime;
    private long duration;
    private String status;
    private long recordsExtracted;
    private long recordsTransformed;
    private long recordsLoaded;
    private long recordsRejected;

    public ETLExecution() {}

    public int getId() { return id; }
    public void setId(int id) { this.id = id; }
    public String getExecutionId() { return executionId; }
    public void setExecutionId(String executionId) { this.executionId = executionId; }
    public String getJobId() { return jobId; }
    public void setJobId(String jobId) { this.jobId = jobId; }
    public String getJobName() { return jobName; }
    public void setJobName(String jobName) { this.jobName = jobName; }
    public String getExecutionDate() { return executionDate; }
    public void setExecutionDate(String executionDate) { this.executionDate = executionDate; }
    public String getStartTime() { return startTime; }
    public void setStartTime(String startTime) { this.startTime = startTime; }
    public String getEndTime() { return endTime; }
    public void setEndTime(String endTime) { this.endTime = endTime; }
    public long getDuration() { return duration; }
    public void setDuration(long duration) { this.duration = duration; }
    public String getStatus() { return status; }
    public void setStatus(String status) { this.status = status; }
    public long getRecordsExtracted() { return recordsExtracted; }
    public void setRecordsExtracted(long recordsExtracted) { this.recordsExtracted = recordsExtracted; }
    public long getRecordsTransformed() { return recordsTransformed; }
    public void setRecordsTransformed(long recordsTransformed) { this.recordsTransformed = recordsTransformed; }
    public long getRecordsLoaded() { return recordsLoaded; }
    public void setRecordsLoaded(long recordsLoaded) { this.recordsLoaded = recordsLoaded; }
    public long getRecordsRejected() { return recordsRejected; }
    public void setRecordsRejected(long recordsRejected) { this.recordsRejected = recordsRejected; }
}