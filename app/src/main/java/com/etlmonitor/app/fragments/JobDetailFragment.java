package com.etlmonitor.app.fragments;

import android.graphics.Color;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import android.widget.Toast;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.ViewModelProvider;
import com.etlmonitor.app.R;
import com.etlmonitor.app.models.ETLJob;
import com.etlmonitor.app.utils.StatusUtils;
import com.etlmonitor.app.viewmodel.JobDetailViewModel;
import com.google.android.material.button.MaterialButton;

public class JobDetailFragment extends Fragment {

    private static final String ARG_JOB_ID   = "job_id";
    private static final String ARG_JOB_NAME = "job_name";

    public static JobDetailFragment newInstance(String jobId, String jobName) {
        JobDetailFragment f = new JobDetailFragment();
        Bundle b = new Bundle();
        b.putString(ARG_JOB_ID, jobId);
        b.putString(ARG_JOB_NAME, jobName);
        f.setArguments(b);
        return f;
    }

    private JobDetailViewModel viewModel;
    private String jobId;
    private ETLJob currentJob;

    @Nullable @Override
    public View onCreateView(@NonNull LayoutInflater inflater, @Nullable ViewGroup container,
                             @Nullable Bundle savedInstanceState) {
        return inflater.inflate(R.layout.fragment_job_detail, container, false);
    }

    @Override
    public void onViewCreated(@NonNull View view, @Nullable Bundle savedInstanceState) {
        super.onViewCreated(view, savedInstanceState);
        if (getArguments() != null) jobId = getArguments().getString(ARG_JOB_ID, "");
        viewModel = new ViewModelProvider(this).get(JobDetailViewModel.class);

        MaterialButton btnRetry = view.findViewById(R.id.btnRetry);
        btnRetry.setOnClickListener(v -> {
            if (currentJob != null) {
                viewModel.retryJob(currentJob);
                Toast.makeText(getContext(), "Retry queued for: " + currentJob.getJobName(), Toast.LENGTH_SHORT).show();
            }
        });

        viewModel.getJob(jobId).observe(getViewLifecycleOwner(), job -> {
            if (job != null) { currentJob = job; bindJob(view, job); }
        });
    }

    private void bindJob(View v, ETLJob job) {
        setText(v, R.id.tvJobName, job.getJobName());
        setText(v, R.id.tvJobId, "ID: " + job.getJobId());
        setText(v, R.id.tvPipelineName, job.getPipelineName() != null ? job.getPipelineName() : job.getJobName());
        setText(v, R.id.tvSource, job.getSource());
        setText(v, R.id.tvDestination, job.getDestination());
        setText(v, R.id.tvStartTime, job.getStartTime() != null ? job.getStartTime() : "—");
        setText(v, R.id.tvEndTime, job.getEndTime() != null ? job.getEndTime() : "—");
        setText(v, R.id.tvDuration, job.getDuration() > 0 ? job.getDuration() + " seconds" : "—");
        setText(v, R.id.tvRecordsExtracted, StatusUtils.formatNumber(job.getRecordsExtracted()));
        setText(v, R.id.tvRecordsTransformed, StatusUtils.formatNumber(job.getRecordsTransformed()));
        setText(v, R.id.tvRecordsLoaded, StatusUtils.formatNumber(job.getRecordsLoaded()));
        setText(v, R.id.tvRecordsRejected, StatusUtils.formatNumber(job.getRecordsRejected()));
        setText(v, R.id.tvRecordsFailed, StatusUtils.formatNumber(job.getRecordsFailed()));
        setText(v, R.id.tvErrorCount, String.valueOf(job.getErrorCount()));
        setText(v, R.id.tvErrorMessage, job.getErrorMessage() != null ? job.getErrorMessage() : "None");
        setText(v, R.id.tvStatus, job.getStatus());

        TextView tvStatus = v.findViewById(R.id.tvStatus);
        if (tvStatus != null && getContext() != null)
            tvStatus.setTextColor(StatusUtils.getStatusColor(getContext(), job.getStatus()));

        // Pipeline stages colour
        int stageColor;
        if (getContext() == null) return;
        switch (job.getStatus()) {
            case "SUCCESS": stageColor = StatusUtils.getStatusColor(getContext(), "SUCCESS"); break;
            case "FAILED":  stageColor = StatusUtils.getStatusColor(getContext(), "FAILED");  break;
            case "RUNNING": stageColor = StatusUtils.getStatusColor(getContext(), "RUNNING"); break;
            default:        stageColor = Color.GRAY; break;
        }
        setStageColor(v, R.id.tvStageExtract, stageColor);
        setStageColor(v, R.id.tvStageTransform, stageColor);
        setStageColor(v, R.id.tvStageLoad, stageColor);

        MaterialButton btnRetry = v.findViewById(R.id.btnRetry);
        btnRetry.setVisibility("FAILED".equals(job.getStatus()) ? View.VISIBLE : View.GONE);
    }

    private void setText(View v, int id, String text) {
        TextView tv = v.findViewById(id);
        if (tv != null) tv.setText(text);
    }
    private void setStageColor(View v, int id, int color) {
        View stage = v.findViewById(id);
        if (stage != null) stage.setBackgroundColor(color);
    }
}