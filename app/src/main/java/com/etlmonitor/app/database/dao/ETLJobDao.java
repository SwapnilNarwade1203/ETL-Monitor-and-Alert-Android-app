package com.etlmonitor.app.database.dao;

import androidx.lifecycle.LiveData;
import androidx.room.Dao;
import androidx.room.Insert;
import androidx.room.OnConflictStrategy;
import androidx.room.Query;
import androidx.room.Update;

import com.etlmonitor.app.models.ETLJob;

import java.util.List;

@Dao
public interface ETLJobDao {

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    void insertAll(List<ETLJob> jobs);

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    void insert(ETLJob job);

    @Update
    void update(ETLJob job);

    @Query("SELECT * FROM etl_jobs ORDER BY startTime DESC")
    LiveData<List<ETLJob>> getAllJobs();

    @Query("SELECT * FROM etl_jobs ORDER BY startTime DESC")
    List<ETLJob> getAllJobsSync();

    @Query("SELECT * FROM etl_jobs WHERE jobId = :jobId LIMIT 1")
    LiveData<ETLJob> getJobById(String jobId);

    @Query("SELECT * FROM etl_jobs WHERE status = :status ORDER BY startTime DESC")
    LiveData<List<ETLJob>> getJobsByStatus(String status);

    @Query("SELECT * FROM etl_jobs WHERE status = 'FAILED' ORDER BY startTime DESC")
    LiveData<List<ETLJob>> getFailedJobs();

    @Query("SELECT COUNT(*) FROM etl_jobs")
    int getTotalJobCount();

    @Query("SELECT COUNT(*) FROM etl_jobs WHERE status = 'RUNNING'")
    int getRunningJobCount();

    @Query("SELECT COUNT(*) FROM etl_jobs WHERE status = 'SUCCESS'")
    int getSuccessJobCount();

    @Query("SELECT COUNT(*) FROM etl_jobs WHERE status = 'FAILED'")
    int getFailedJobCount();

    @Query("SELECT COUNT(*) FROM etl_jobs WHERE status = 'PENDING'")
    int getPendingJobCount();

    @Query("SELECT AVG(duration) FROM etl_jobs WHERE duration > 0")
    long getAvgExecutionTime();

    @Query("SELECT SUM(recordsProcessed) FROM etl_jobs WHERE executionDate = :date")
    long getTodayProcessedRecords(String date);

    @Query("SELECT SUM(recordsFailed) FROM etl_jobs WHERE executionDate = :date")
    long getTodayFailedRecords(String date);

    @Query("SELECT * FROM etl_jobs WHERE jobName LIKE '%' || :query || '%' OR source LIKE '%' || :query || '%' OR destination LIKE '%' || :query || '%' ORDER BY startTime DESC")
    LiveData<List<ETLJob>> searchJobs(String query);

    @Query("DELETE FROM etl_jobs")
    void deleteAll();
}