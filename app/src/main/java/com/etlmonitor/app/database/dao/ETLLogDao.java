package com.etlmonitor.app.database.dao;

import androidx.lifecycle.LiveData;
import androidx.room.Dao;
import androidx.room.Insert;
import androidx.room.OnConflictStrategy;
import androidx.room.Query;

import com.etlmonitor.app.models.ETLLog;

import java.util.List;

@Dao
public interface ETLLogDao {

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    void insertAll(List<ETLLog> logs);

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    void insert(ETLLog log);

    @Query("SELECT * FROM etl_logs ORDER BY timestamp DESC")
    LiveData<List<ETLLog>> getAllLogs();

    @Query("SELECT * FROM etl_logs WHERE jobId = :jobId ORDER BY timestamp DESC")
    LiveData<List<ETLLog>> getLogsByJob(String jobId);

    @Query("SELECT * FROM etl_logs WHERE level = :level ORDER BY timestamp DESC")
    LiveData<List<ETLLog>> getLogsByLevel(String level);

    @Query("SELECT * FROM etl_logs WHERE jobId = :jobId AND level = :level ORDER BY timestamp DESC")
    LiveData<List<ETLLog>> getLogsByJobAndLevel(String jobId, String level);

    @Query("DELETE FROM etl_logs")
    void deleteAll();
}