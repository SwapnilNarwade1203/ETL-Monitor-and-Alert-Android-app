package com.etlmonitor.app.adapters;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.recyclerview.widget.DiffUtil;
import androidx.recyclerview.widget.ListAdapter;
import androidx.recyclerview.widget.RecyclerView;
import com.etlmonitor.app.R;
import com.etlmonitor.app.models.ETLJob;
import com.etlmonitor.app.utils.StatusUtils;

public class AlertsAdapter extends ListAdapter<ETLJob, AlertsAdapter.ViewHolder> {

    public interface OnRetryClickListener { void onRetryClick(ETLJob job); }
    private OnRetryClickListener retryListener;
    public void setOnRetryClickListener(OnRetryClickListener l) { this.retryListener = l; }

    public AlertsAdapter() { super(DIFF); }

    private static final DiffUtil.ItemCallback<ETLJob> DIFF = new DiffUtil.ItemCallback<ETLJob>() {
        @Override public boolean areItemsTheSame(@NonNull ETLJob o, @NonNull ETLJob n) {
            return o.getJobId().equals(n.getJobId());
        }
        @Override public boolean areContentsTheSame(@NonNull ETLJob o, @NonNull ETLJob n) {
            return o.getStatus().equals(n.getStatus()) && o.getRetryCount() == n.getRetryCount();
        }
    };

    @NonNull @Override
    public ViewHolder onCreateViewHolder(@NonNull ViewGroup p, int t) {
        return new ViewHolder(LayoutInflater.from(p.getContext()).inflate(R.layout.item_alert, p, false));
    }
    @Override public void onBindViewHolder(@NonNull ViewHolder h, int pos) {
        ETLJob job = getItem(pos);
        h.bind(job);
        h.btnRetry.setOnClickListener(v -> { if (retryListener != null) retryListener.onRetryClick(job); });
    }

    static class ViewHolder extends RecyclerView.ViewHolder {
        TextView tvJobName, tvJobId, tvFailureTime, tvErrorMessage, tvRetryCount, tvSeverity, tvPipeline;
        Button btnRetry;
        View severityIndicator;

        ViewHolder(@NonNull View v) {
            super(v);
            tvJobName      = v.findViewById(R.id.tvJobName);
            tvJobId        = v.findViewById(R.id.tvJobId);
            tvFailureTime  = v.findViewById(R.id.tvFailureTime);
            tvErrorMessage = v.findViewById(R.id.tvErrorMessage);
            tvRetryCount   = v.findViewById(R.id.tvRetryCount);
            tvSeverity     = v.findViewById(R.id.tvSeverity);
            tvPipeline     = v.findViewById(R.id.tvPipeline);
            btnRetry       = v.findViewById(R.id.btnRetry);
            severityIndicator = v.findViewById(R.id.severityIndicator);
        }

        void bind(ETLJob job) {
            Context ctx = itemView.getContext();
            tvJobName.setText(job.getJobName());
            tvJobId.setText("ID: " + job.getJobId());
            tvPipeline.setText(job.getSource() + " → " + job.getDestination());
            tvFailureTime.setText("Failed: " + (job.getEndTime() != null ? job.getEndTime() : "Unknown"));
            tvErrorMessage.setText(job.getErrorMessage() != null ? job.getErrorMessage() : "Unknown error");
            tvRetryCount.setText("Retries: " + job.getRetryCount());
            tvSeverity.setText(job.getSeverity());
            int sevColor = StatusUtils.getSeverityColor(ctx, job.getSeverity());
            tvSeverity.setTextColor(sevColor);
            if (severityIndicator != null) severityIndicator.setBackgroundColor(sevColor);
        }
    }
}