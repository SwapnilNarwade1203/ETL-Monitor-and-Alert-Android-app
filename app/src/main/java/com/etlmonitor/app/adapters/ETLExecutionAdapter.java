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
import com.etlmonitor.app.models.ETLExecution;
import com.etlmonitor.app.utils.StatusUtils;

public class ETLExecutionAdapter extends ListAdapter<ETLExecution, ETLExecutionAdapter.ViewHolder> {

    public ETLExecutionAdapter() { super(DIFF); }

    private static final DiffUtil.ItemCallback<ETLExecution> DIFF = new DiffUtil.ItemCallback<ETLExecution>() {
        @Override public boolean areItemsTheSame(@NonNull ETLExecution o, @NonNull ETLExecution n) {
            return o.getExecutionId().equals(n.getExecutionId());
        }
        @Override public boolean areContentsTheSame(@NonNull ETLExecution o, @NonNull ETLExecution n) {
            return o.getStatus().equals(n.getStatus());
        }
    };

    @NonNull @Override
    public ViewHolder onCreateViewHolder(@NonNull ViewGroup p, int t) {
        return new ViewHolder(LayoutInflater.from(p.getContext()).inflate(R.layout.item_execution, p, false));
    }
    @Override public void onBindViewHolder(@NonNull ViewHolder h, int pos) { h.bind(getItem(pos)); }

    static class ViewHolder extends RecyclerView.ViewHolder {
        TextView tvExecutionId, tvJobId, tvDate, tvStartTime, tvEndTime, tvDuration, tvRecords, tvStatus;
        View statusIndicator;

        ViewHolder(@NonNull View v) {
            super(v);
            tvExecutionId  = v.findViewById(R.id.tvExecutionId);
            tvJobId        = v.findViewById(R.id.tvJobId);
            tvDate         = v.findViewById(R.id.tvDate);
            tvStartTime    = v.findViewById(R.id.tvStartTime);
            tvEndTime      = v.findViewById(R.id.tvEndTime);
            tvDuration     = v.findViewById(R.id.tvDuration);
            tvRecords      = v.findViewById(R.id.tvRecords);
            tvStatus       = v.findViewById(R.id.tvStatus);
            statusIndicator = v.findViewById(R.id.statusIndicator);
        }

        void bind(ETLExecution e) {
            Context ctx = itemView.getContext();
            tvExecutionId.setText(e.getExecutionId());
            tvJobId.setText("Job: " + e.getJobId());
            tvDate.setText(e.getExecutionDate() != null ? e.getExecutionDate() : "—");
            tvStartTime.setText(e.getStartTime() != null ? e.getStartTime() : "—");
            tvEndTime.setText(e.getEndTime() != null ? e.getEndTime() : "—");
            tvDuration.setText(e.getDuration() > 0 ? e.getDuration() + "s" : "—");
            tvRecords.setText(StatusUtils.formatNumber(e.getRecordsLoaded()) + " loaded");
            tvStatus.setText(e.getStatus());
            int color = StatusUtils.getStatusColor(ctx, e.getStatus());
            tvStatus.setTextColor(color);
            if (statusIndicator != null) statusIndicator.setBackgroundColor(color);
        }
    }
}