package com.etlmonitor.app.repository;

import android.app.Application;
import androidx.lifecycle.LiveData;
import com.etlmonitor.app.api.MockDataProvider;
import com.etlmonitor.app.database.AppDatabase;
import com.etlmonitor.app.database.dao.ETLExecutionDao;
import com.etlmonitor.app.database.dao.ETLJobDao;
import com.etlmonitor.app.database.dao.ETLLogDao;
import com.etlmonitor.app.models.DashboardStats;
import com.etlmonitor.app.models.ETLExecution;
import com.etlmonitor.app.models.ETLJob;
import com.etlmonitor.app.models.ETLLog;
import com.etlmonitor.app.utils.DateUtils;
import java.util.List;
import java.util.concurrent.ExecutorService;

public class ETLRepository {

    private final ETLJobDao jobDao;
    private final ETLExecutionDao executionDao;
    private final ETLLogDao logDao;
    private final ExecutorService executor;

    private final LiveData<List<ETLJob>> allJobs;
    private final LiveData<List<ETLJob>> failedJobs;
    private final LiveData<List<ETLExecution>> allExecutions;
    private final LiveData<List<ETLLog>> allLogs;

    public ETLRepository(Application app) {
        AppDatabase db = AppDatabase.getInstance(app);
        jobDao       = db.etlJobDao();
        executionDao = db.etlExecutionDao();
        logDao       = db.etlLogDao();
        executor     = AppDatabase.databaseWriteExecutor;

        allJobs       = jobDao.getAllJobs();
        failedJobs    = jobDao.getFailedJobs();
        allExecutions = executionDao.getAllExecutions();
        allLogs       = logDao.getAllLogs();

        executor.execute(() -> {
            if (jobDao.getTotalJobCount() == 0) {
                jobDao.insertAll(MockDataProvider.getMockJobs());
                executionDao.insertAll(MockDataProvider.getMockExecutions());
                logDao.insertAll(MockDataProvider.getMockLogs());
            }
        });
    }

    // Jobs
    public LiveData<List<ETLJob>> getAllJobs()                   { return allJobs; }
    public LiveData<List<ETLJob>> getFailedJobs()               { return failedJobs; }
    public LiveData<List<ETLJob>> getJobsByStatus(String s)     { return jobDao.getJobsByStatus(s); }
    public LiveData<ETLJob>       getJobById(String id)         { return jobDao.getJobById(id); }
    public LiveData<List<ETLJob>> searchJobs(String q)          { return jobDao.searchJobs(q); }

    // Dashboard
    public DashboardStats getDashboardStats() {
        String today   = DateUtils.today();
        int total      = jobDao.getTotalJobCount();
        int running    = jobDao.getRunningJobCount();
        int success    = jobDao.getSuccessJobCount();
        int failed     = jobDao.getFailedJobCount();
        int pending    = jobDao.getPendingJobCount();
        long avgTime   = jobDao.getAvgExecutionTime();
        long todayProc = jobDao.getTodayProcessedRecords(today);
        long todayFail = jobDao.getTodayFailedRecords(today);
        return new DashboardStats(total, running, success, failed, pending, avgTime, todayProc, todayFail);
    }

    // Executions
    public LiveData<List<ETLExecution>> getAllExecutions()                      { return allExecutions; }
    public LiveData<List<ETLExecution>> getExecutionsByJob(String id)          { return executionDao.getExecutionsByJob(id); }
    public LiveData<List<ETLExecution>> getExecutionsByStatus(String s)        { return executionDao.getExecutionsByStatus(s); }

    // Logs
    public LiveData<List<ETLLog>> getAllLogs()              { return allLogs; }
    public LiveData<List<ETLLog>> getLogsByJob(String id)  { return logDao.getLogsByJob(id); }
    public LiveData<List<ETLLog>> getLogsByLevel(String l) { return logDao.getLogsByLevel(l); }

    // Write
    public void updateJob(ETLJob job) { executor.execute(() -> jobDao.update(job)); }

    public void retryJob(ETLJob job) {
        executor.execute(() -> {
            job.setRetryCount(job.getRetryCount() + 1);
            job.setStatus("RUNNING");
            job.setErrorMessage(null);
            job.setStartTime(DateUtils.now());
            job.setEndTime(null);
            jobDao.update(job);
        });
    }
}