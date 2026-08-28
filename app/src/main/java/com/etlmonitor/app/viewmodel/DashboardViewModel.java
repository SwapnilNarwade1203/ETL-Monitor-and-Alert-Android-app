package com.etlmonitor.app.viewmodel;

import android.app.Application;

import androidx.annotation.NonNull;
import androidx.lifecycle.AndroidViewModel;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.MutableLiveData;

import com.etlmonitor.app.database.AppDatabase;
import com.etlmonitor.app.models.DashboardStats;
import com.etlmonitor.app.models.ETLJob;
import com.etlmonitor.app.repository.ETLRepository;

import java.util.List;

public class DashboardViewModel extends AndroidViewModel {

    private final ETLRepository repository;
    private final MutableLiveData<DashboardStats> dashboardStats = new MutableLiveData<>();
    private final LiveData<List<ETLJob>> recentJobs;

    public DashboardViewModel(@NonNull Application application) {
        super(application);
        repository = new ETLRepository(application);
        recentJobs = repository.getAllJobs();
        loadStats();
    }

    public void loadStats() {
        AppDatabase.databaseWriteExecutor.execute(() -> {
            DashboardStats stats = repository.getDashboardStats();
            dashboardStats.postValue(stats);
        });
    }

    public LiveData<DashboardStats> getDashboardStats() { return dashboardStats; }
    public LiveData<List<ETLJob>> getRecentJobs() { return recentJobs; }
    public void refresh() { loadStats(); }
}