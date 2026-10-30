package com.etlmonitor.app.adapters;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.recyclerview.widget.DiffUtil;
import androidx.recyclerview.widget.ListAdapter;
import androidx.recyclerview.widget.RecyclerView;
import com.etlmonitor.app.R;
import com.etlmonitor.app.models.ETLJob;
import com.etlmonitor.app.utils.StatusUtils;

public class ETLJobAdapter extends ListAdapter<ETLJob, ETLJobAdapter.ViewHolder> {

    public interface OnJobClickListener { void onJobClick(ETLJob job); }
    private OnJobClickListener listener;
    public void setOnJobClickListener(OnJobClickListener l) { this.listener = l; }

    public ETLJobAdapter() { super(DIFF); }

    private static final DiffUtil.ItemCallback<ETLJob> DIFF = new DiffUtil.ItemCallback<ETLJob>() {
        @Override public boolean areItemsTheSame(@NonNull ETLJob o, @NonNull ETLJob n) {
            return o.getJobId().equals(n.getJobId());
        }
        @Override public boolean areContentsTheSame(@NonNull ETLJob o, @NonNull ETLJob n) {
            return o.getStatus().equals(n.getStatus()) && o.getRecordsProcessed() == n.getRecordsProcessed();
        }
    };

    @NonNull @Override
    public ViewHolder onCreateViewHolder(@NonNull ViewGroup p, int t) {
        return new ViewHolder(LayoutInflater.from(p.getContext()).inflate(R.layout.item_etl_job, p, false));
    }

    @Override public void onBindViewHolder(@NonNull ViewHolder h, int pos) {
        ETLJob job = getItem(pos);
        h.bind(job);
        h.itemView.setOnClickListener(v -> { if (listener != null) listener.onJobClick(job); });
    }

    static class ViewHolder extends RecyclerView.ViewHolder {
        TextView tvJobName, tvJobId, tvSource, tvDestination, tvStatus, tvRecords, tvDuration, tvStartTime;
        View statusIndicator;

        ViewHolder(@NonNull View v) {
            super(v);
            tvJobName      = v.findViewById(R.id.tvJobName);
            tvJobId        = v.findViewById(R.id.tvJobId);
            tvSource       = v.findViewById(R.id.tvSource);
            tvDestination  = v.findViewById(R.id.tvDestination);
            tvStatus       = v.findViewById(R.id.tvStatus);
            tvRecords      = v.findViewById(R.id.tvRecords);
            tvDuration     = v.findViewById(R.id.tvDuration);
            tvStartTime    = v.findViewById(R.id.tvStartTime);
            statusIndicator = v.findViewById(R.id.statusIndicator);
        }

        void bind(ETLJob job) {
            Context ctx = itemView.getContext();
            tvJobName.setText(job.getJobName());
            tvJobId.setText("ID: " + job.getJobId());
            tvSource.setText(job.getSource());
            tvDestination.setText(job.getDestination());
            tvStatus.setText(job.getStatus());
            tvRecords.setText(StatusUtils.formatNumber(job.getRecordsProcessed()) + " records");
            tvDuration.setText(job.getDuration() > 0 ? job.getDuration() + "s" : "—");
            tvStartTime.setText(job.getStartTime() != null ? job.getStartTime() : "—");
            int color = StatusUtils.getStatusColor(ctx, job.getStatus());
            tvStatus.setTextColor(color);
            if (statusIndicator != null) statusIndicator.setBackgroundColor(color);
        }
    }
}