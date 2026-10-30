package com.etlmonitor.app.viewmodel;

import android.app.Application;
import androidx.annotation.NonNull;
import androidx.lifecycle.AndroidViewModel;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.MediatorLiveData;
import com.etlmonitor.app.models.ETLLog;
import com.etlmonitor.app.repository.ETLRepository;
import java.util.List;

public class LogsViewModel extends AndroidViewModel {
    private final ETLRepository repository;
    private final MediatorLiveData<List<ETLLog>> filteredLogs = new MediatorLiveData<>();
    private LiveData<List<ETLLog>> currentSource;

    public LogsViewModel(@NonNull Application application) {
        super(application);
        repository = new ETLRepository(application);
        applySource(repository.getAllLogs());
    }

    public LiveData<List<ETLLog>> getFilteredLogs() { return filteredLogs; }

    public void setFilter(String level) {
        LiveData<List<ETLLog>> src = "ALL".equals(level)
                ? repository.getAllLogs()
                : repository.getLogsByLevel(level);
        applySource(src);
    }

    private void applySource(LiveData<List<ETLLog>> src) {
        if (currentSource != null) filteredLogs.removeSource(currentSource);
        currentSource = src;
        filteredLogs.addSource(currentSource, filteredLogs::setValue);
    }
}