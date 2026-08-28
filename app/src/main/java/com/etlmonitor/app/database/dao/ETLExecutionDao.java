package com.etlmonitor.app.database.dao;

import androidx.lifecycle.LiveData;
import androidx.room.Dao;
import androidx.room.Insert;
import androidx.room.OnConflictStrategy;
import androidx.room.Query;

import com.etlmonitor.app.models.ETLExecution;

import java.util.List;

@Dao
public interface ETLExecutionDao {

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    void insertAll(List<ETLExecution> executions);

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    void insert(ETLExecution execution);

    @Query("SELECT * FROM etl_executions ORDER BY executionDate DESC, startTime DESC")
    LiveData<List<ETLExecution>> getAllExecutions();

    @Query("SELECT * FROM etl_executions WHERE jobId = :jobId ORDER BY executionDate DESC")
    LiveData<List<ETLExecution>> getExecutionsByJob(String jobId);

    @Query("SELECT * FROM etl_executions WHERE status = :status ORDER BY executionDate DESC")
    LiveData<List<ETLExecution>> getExecutionsByStatus(String status);

    @Query("SELECT * FROM etl_executions WHERE executionDate = :date ORDER BY startTime DESC")
    LiveData<List<ETLExecution>> getExecutionsByDate(String date);

    @Query("DELETE FROM etl_executions")
    void deleteAll();
}