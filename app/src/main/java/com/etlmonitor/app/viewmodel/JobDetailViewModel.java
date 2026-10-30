package com.etlmonitor.app.viewmodel;

import android.app.Application;
import androidx.annotation.NonNull;
import androidx.lifecycle.AndroidViewModel;
import androidx.lifecycle.LiveData;
import com.etlmonitor.app.models.ETLExecution;
import com.etlmonitor.app.models.ETLJob;
import com.etlmonitor.app.repository.ETLRepository;
import java.util.List;

public class JobDetailViewModel extends AndroidViewModel {
    private final ETLRepository repository;

    public JobDetailViewModel(@NonNull Application application) {
        super(application);
        repository = new ETLRepository(application);
    }

    public LiveData<ETLJob> getJob(String jobId) {
        return repository.getJobById(jobId);
    }

    public LiveData<List<ETLExecution>> getExecutions(String jobId) {
        return repository.getExecutionsByJob(jobId);
    }

    public void retryJob(ETLJob job) {
        repository.retryJob(job);
    }
}