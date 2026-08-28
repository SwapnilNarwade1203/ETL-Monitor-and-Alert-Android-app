package com.etlmonitor.app.models;

import androidx.room.Entity;
import androidx.room.PrimaryKey;

@Entity(tableName = "etl_jobs")
public class ETLJob {
    @PrimaryKey(autoGenerate = true)
    private int id;
    private String jobId;
    private String jobName;
    private String pipelineName;
    private String source;
    private String destination;
    private String status;
    private String startTime;
    private String endTime;
    private long duration;
    private long recordsProcessed;
    private long recordsFailed;
    private long recordsExtracted;
    private long recordsTransformed;
    private long recordsLoaded;
    private long recordsRejected;
    private String errorMessage;
    private int errorCount;
    private int retryCount;
    private String executionDate;
    private String severity;

    public ETLJob() {}

    public int getId() { return id; }
    public void setId(int id) { this.id = id; }
    public String getJobId() { return jobId; }
    public void setJobId(String jobId) { this.jobId = jobId; }
    public String getJobName() { return jobName; }
    public void setJobName(String jobName) { this.jobName = jobName; }
    public String getPipelineName() { return pipelineName; }
    public void setPipelineName(String pipelineName) { this.pipelineName = pipelineName; }
    public String getSource() { return source; }
    public void setSource(String source) { this.source = source; }
    public String getDestination() { return destination; }
    public void setDestination(String destination) { this.destination = destination; }
    public String getStatus() { return status; }
    public void setStatus(String status) { this.status = status; }
    public String getStartTime() { return startTime; }
    public void setStartTime(String startTime) { this.startTime = startTime; }
    public String getEndTime() { return endTime; }
    public void setEndTime(String endTime) { this.endTime = endTime; }
    public long getDuration() { return duration; }
    public void setDuration(long duration) { this.duration = duration; }
    public long getRecordsProcessed() { return recordsProcessed; }
    public void setRecordsProcessed(long recordsProcessed) { this.recordsProcessed = recordsProcessed; }
    public long getRecordsFailed() { return recordsFailed; }
    public void setRecordsFailed(long recordsFailed) { this.recordsFailed = recordsFailed; }
    public long getRecordsExtracted() { return recordsExtracted; }
    public void setRecordsExtracted(long recordsExtracted) { this.recordsExtracted = recordsExtracted; }
    public long getRecordsTransformed() { return recordsTransformed; }
    public void setRecordsTransformed(long recordsTransformed) { this.recordsTransformed = recordsTransformed; }
    public long getRecordsLoaded() { return recordsLoaded; }
    public void setRecordsLoaded(long recordsLoaded) { this.recordsLoaded = recordsLoaded; }
    public long getRecordsRejected() { return recordsRejected; }
    public void setRecordsRejected(long recordsRejected) { this.recordsRejected = recordsRejected; }
    public String getErrorMessage() { return errorMessage; }
    public void setErrorMessage(String errorMessage) { this.errorMessage = errorMessage; }
    public int getErrorCount() { return errorCount; }
    public void setErrorCount(int errorCount) { this.errorCount = errorCount; }
    public int getRetryCount() { return retryCount; }
    public void setRetryCount(int retryCount) { this.retryCount = retryCount; }
    public String getExecutionDate() { return executionDate; }
    public void setExecutionDate(String executionDate) { this.executionDate = executionDate; }
    public String getSeverity() { return severity; }
    public void setSeverity(String severity) { this.severity = severity; }
}