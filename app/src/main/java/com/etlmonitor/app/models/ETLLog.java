package com.etlmonitor.app.models;

import androidx.room.Entity;
import androidx.room.PrimaryKey;

@Entity(tableName = "etl_logs")
public class ETLLog {
    @PrimaryKey(autoGenerate = true)
    private int id;
    private String logId;
    private String jobId;
    private String jobName;
    private String timestamp;
    private String level;
    private String message;

    public ETLLog() {}

    public int getId() { return id; }
    public void setId(int id) { this.id = id; }
    public String getLogId() { return logId; }
    public void setLogId(String logId) { this.logId = logId; }
    public String getJobId() { return jobId; }
    public void setJobId(String jobId) { this.jobId = jobId; }
    public String getJobName() { return jobName; }
    public void setJobName(String jobName) { this.jobName = jobName; }
    public String getTimestamp() { return timestamp; }
    public void setTimestamp(String timestamp) { this.timestamp = timestamp; }
    public String getLevel() { return level; }
    public void setLevel(String level) { this.level = level; }
    public String getMessage() { return message; }
    public void setMessage(String message) { this.message = message; }
}