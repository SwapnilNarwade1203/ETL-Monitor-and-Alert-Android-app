package com.etlmonitor.app.api;

import com.etlmonitor.app.models.ETLExecution;
import com.etlmonitor.app.models.ETLJob;
import com.etlmonitor.app.models.ETLLog;
import java.util.List;
import retrofit2.Call;
import retrofit2.http.GET;
import retrofit2.http.POST;
import retrofit2.http.Path;

public interface ApiService {
    @GET("api/jobs")
    Call<List<ETLJob>> getAllJobs();

    @GET("api/jobs/{id}")
    Call<ETLJob> getJobById(@Path("id") String jobId);

    @GET("api/jobs/{id}/executions")
    Call<List<ETLExecution>> getJobExecutions(@Path("id") String jobId);

    @GET("api/jobs/{id}/logs")
    Call<List<ETLLog>> getJobLogs(@Path("id") String jobId);

    @GET("api/jobs/failed")
    Call<List<ETLJob>> getFailedJobs();

    @POST("api/jobs/{id}/retry")
    Call<ETLJob> retryJob(@Path("id") String jobId);
}