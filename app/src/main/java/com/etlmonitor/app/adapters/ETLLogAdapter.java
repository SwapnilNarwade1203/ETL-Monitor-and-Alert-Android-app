package com.etlmonitor.app.adapters;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.core.content.ContextCompat;
import androidx.recyclerview.widget.DiffUtil;
import androidx.recyclerview.widget.ListAdapter;
import androidx.recyclerview.widget.RecyclerView;
import com.etlmonitor.app.R;
import com.etlmonitor.app.models.ETLLog;

public class ETLLogAdapter extends ListAdapter<ETLLog, ETLLogAdapter.ViewHolder> {

    public ETLLogAdapter() { super(DIFF); }

    private static final DiffUtil.ItemCallback<ETLLog> DIFF = new DiffUtil.ItemCallback<ETLLog>() {
        @Override public boolean areItemsTheSame(@NonNull ETLLog o, @NonNull ETLLog n) {
            return o.getLogId() == n.getLogId();
        }
        @Override public boolean areContentsTheSame(@NonNull ETLLog o, @NonNull ETLLog n) {
            return o.getMessage().equals(n.getMessage()) && o.getLevel().equals(n.getLevel());
        }
    };

    @NonNull @Override
    public ViewHolder onCreateViewHolder(@NonNull ViewGroup p, int t) {
        return new ViewHolder(LayoutInflater.from(p.getContext()).inflate(R.layout.item_log, p, false));
    }
    @Override public void onBindViewHolder(@NonNull ViewHolder h, int pos) { h.bind(getItem(pos)); }

    static class ViewHolder extends RecyclerView.ViewHolder {
        TextView tvTimestamp, tvJobId, tvLevel, tvMessage;
        View levelIndicator;

        ViewHolder(@NonNull View v) {
            super(v);
            tvTimestamp   = v.findViewById(R.id.tvTimestamp);
            tvJobId       = v.findViewById(R.id.tvJobId);
            tvLevel       = v.findViewById(R.id.tvLevel);
            tvMessage     = v.findViewById(R.id.tvMessage);
            levelIndicator = v.findViewById(R.id.levelIndicator);
        }

        void bind(ETLLog log) {
            Context ctx = itemView.getContext();
            tvTimestamp.setText(log.getTimestamp());
            tvJobId.setText(log.getJobId());
            tvLevel.setText(log.getLevel());
            tvMessage.setText(log.getMessage());
            int color = getLevelColor(ctx, log.getLevel());
            tvLevel.setTextColor(color);
            if (levelIndicator != null) levelIndicator.setBackgroundColor(color);
        }

        int getLevelColor(Context ctx, String level) {
            if (level == null) return ContextCompat.getColor(ctx, R.color.text_secondary);
            switch (level.toUpperCase()) {
                case "ERROR":   return ContextCompat.getColor(ctx, R.color.log_error);
                case "WARNING": return ContextCompat.getColor(ctx, R.color.log_warning);
                case "INFO":    return ContextCompat.getColor(ctx, R.color.log_info);
                default:        return ContextCompat.getColor(ctx, R.color.log_debug);
            }
        }
    }
}