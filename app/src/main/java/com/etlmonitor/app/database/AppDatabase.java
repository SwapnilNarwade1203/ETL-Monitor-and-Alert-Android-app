package com.etlmonitor.app.database;

import android.content.Context;
import androidx.room.Database;
import androidx.room.Room;
import androidx.room.RoomDatabase;
import com.etlmonitor.app.database.dao.ETLExecutionDao;
import com.etlmonitor.app.database.dao.ETLJobDao;
import com.etlmonitor.app.database.dao.ETLLogDao;
import com.etlmonitor.app.models.ETLExecution;
import com.etlmonitor.app.models.ETLJob;
import com.etlmonitor.app.models.ETLLog;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

@Database(
    entities = {ETLJob.class, ETLExecution.class, ETLLog.class},
    version = 2,
    exportSchema = false
)
public abstract class AppDatabase extends RoomDatabase {

    public abstract ETLJobDao etlJobDao();
    public abstract ETLExecutionDao etlExecutionDao();
    public abstract ETLLogDao etlLogDao();

    public static final ExecutorService databaseWriteExecutor =
            Executors.newFixedThreadPool(4);

    private static volatile AppDatabase INSTANCE;

    public static AppDatabase getInstance(Context context) {
        if (INSTANCE == null) {
            synchronized (AppDatabase.class) {
                if (INSTANCE == null) {
                    INSTANCE = Room.databaseBuilder(
                            context.getApplicationContext(),
                            AppDatabase.class,
                            "etl_monitor_db")
                            .fallbackToDestructiveMigration()
                            .build();
                }
            }
        }
        return INSTANCE;
    }
}