package com.etlmonitor.app.viewmodel;

import android.app.Application;
import androidx.annotation.NonNull;
import androidx.lifecycle.AndroidViewModel;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.MediatorLiveData;
import androidx.lifecycle.MutableLiveData;
import com.etlmonitor.app.models.ETLJob;
import com.etlmonitor.app.repository.ETLRepository;
import java.util.List;

public class JobListViewModel extends AndroidViewModel {
    private final ETLRepository repository;
    private final MediatorLiveData<List<ETLJob>> filteredJobs = new MediatorLiveData<>();
    private LiveData<List<ETLJob>> currentSource;
    private final MutableLiveData<String> currentFilter = new MutableLiveData<>("ALL");

    public JobListViewModel(@NonNull Application application) {
        super(application);
        repository = new ETLRepository(application);
        applySource(repository.getAllJobs());
    }

    public LiveData<List<ETLJob>> getFilteredJobs() { return filteredJobs; }
    public LiveData<String> getCurrentFilter() { return currentFilter; }

    public void setFilter(String status) {
        currentFilter.setValue(status);
        LiveData<List<ETLJob>> src = "ALL".equals(status)
                ? repository.getAllJobs()
                : repository.getJobsByStatus(status);
        applySource(src);
    }

    public void search(String query) {
        LiveData<List<ETLJob>> src = (query == null || query.trim().isEmpty())
                ? repository.getAllJobs()
                : repository.searchJobs("%" + query.trim() + "%");
        applySource(src);
    }

    private void applySource(LiveData<List<ETLJob>> src) {
        if (currentSource != null) filteredJobs.removeSource(currentSource);
        currentSource = src;
        filteredJobs.addSource(currentSource, filteredJobs::setValue);
    }
}