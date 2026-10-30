package com.etlmonitor.app.viewmodel;

import android.app.Application;
import androidx.annotation.NonNull;
import androidx.lifecycle.AndroidViewModel;
import androidx.lifecycle.LiveData;
import com.etlmonitor.app.models.ETLJob;
import com.etlmonitor.app.repository.ETLRepository;
import java.util.List;

public class AlertsViewModel extends AndroidViewModel {
    private final ETLRepository repository;

    public AlertsViewModel(@NonNull Application application) {
        super(application);
        repository = new ETLRepository(application);
    }

    public LiveData<List<ETLJob>> getFailedJobs() {
        return repository.getFailedJobs();
    }

    public void retryJob(ETLJob job) {
        repository.retryJob(job);
    }
}