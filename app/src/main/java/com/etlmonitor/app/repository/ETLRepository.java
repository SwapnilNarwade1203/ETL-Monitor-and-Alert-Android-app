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
        jobDao = db.etlJobDao();
        executionDao = db.etlExecutionDao();
        logDao = db.etlLogDao();
        executor = AppDatabase.databaseWriteExecutor;

        allJobs       = jobDao.getAllJobs();
        failedJobs    = jobDao.getFailedJobs();
        allExecutions = executionDao.getAllExecutions();
        allLogs       = logDao.getAllLogs();

        // Seed mock data if empty
        executor.execute(() -> {
            if (jobDao.getTotalJobCount() == 0) {
                jobDao.insertAll(MockDataProvider.getMockJobs());
                executionDao.insertAll(MockDataProvider.getMockExecutions());
                logDao.insertAll(MockDataProvider.getMockLogs());
            }
        });
    }

    // ── Jobs ─────────────────────────────────────────────────────────────────
    public LiveData<List<ETLJob>> getAllJobs() { return allJobs; }
    public LiveData<List<ETLJob>> getFailedJobs() { return failedJobs; }
    public LiveData<List<ETLJob>> getJobsByStatus(String status) { return jobDao.getJobsByStatus(status); }
    public LiveData<ETLJob> getJobById(String jobId) { return jobDao.getJobById(jobId); }
    public LiveData<List<ETLJob>> searchJobs(String query) { return jobDao.searchJobs(query); }

    // ── Dashboard Stats ───────────────────────────────────────────────────────
    public DashboardStats getDashboardStats() {
        String today = DateUtils.today();
        int total    = jobDao.getTotalJobCount();
        int running  = jobDao.getRunningJobCount();
        int success  = jobDao.getSuccessJobCount();
        int failed   = jobDao.getFailedJobCount();
        int pending  = jobDao.getPendingJobCount();
        long avgTime = jobDao.getAvgExecutionTime();
        long todayProcessed = jobDao.getTodayProcessedRecords(today);
        long todayFailed    = jobDao.getTodayFailedRecords(today);
        return new DashboardStats(total,running,success,failed,pending,avgTime,todayProcessed,todayFailed);
    }

    // ── Executions ────────────────────────────────────────────────────────────
    public LiveData<List<ETLExecution>> getAllExecutions() { return allExecutions; }
    public LiveData<List<ETLExecution>> getExecutionsByJob(String jobId) { return executionDao.getExecutionsByJob(jobId); }
    public LiveData<List<ETLExecution>> getExecutionsByStatus(String status) { return executionDao.getExecutionsByStatus(status); }

    // ── Logs ──────────────────────────────────────────────────────────────────
    public LiveData<List<ETLLog>> getAllLogs() { return allLogs; }
    public LiveData<List<ETLLog>> getLogsByJob(String jobId) { return logDao.getLogsByJob(jobId); }
    public LiveData<List<ETLLog>> getLogsByLevel(String level) { return logDao.getLogsByLevel(level); }

    // ── Write ops ────────────────────────────────────────────────────────────
    public void updateJob(ETLJob job) { executor.execute(() -> jobDao.update(job)); }
}