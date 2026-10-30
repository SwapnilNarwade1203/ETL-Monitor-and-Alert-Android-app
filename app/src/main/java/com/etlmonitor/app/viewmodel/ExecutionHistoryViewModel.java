package com.etlmonitor.app.viewmodel;

import android.app.Application;
import androidx.annotation.NonNull;
import androidx.lifecycle.AndroidViewModel;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.MediatorLiveData;
import com.etlmonitor.app.models.ETLExecution;
import com.etlmonitor.app.repository.ETLRepository;
import java.util.List;

public class ExecutionHistoryViewModel extends AndroidViewModel {
    private final ETLRepository repository;
    private final MediatorLiveData<List<ETLExecution>> filteredExecutions = new MediatorLiveData<>();
    private LiveData<List<ETLExecution>> currentSource;

    public ExecutionHistoryViewModel(@NonNull Application application) {
        super(application);
        repository = new ETLRepository(application);
        applySource(repository.getAllExecutions());
    }

    public LiveData<List<ETLExecution>> getFilteredExecutions() { return filteredExecutions; }

    public void setFilter(String status) {
        LiveData<List<ETLExecution>> src = "ALL".equals(status)
                ? repository.getAllExecutions()
                : repository.getExecutionsByStatus(status);
        applySource(src);
    }

    private void applySource(LiveData<List<ETLExecution>> src) {
        if (currentSource != null) filteredExecutions.removeSource(currentSource);
        currentSource = src;
        filteredExecutions.addSource(currentSource, filteredExecutions::setValue);
    }
}