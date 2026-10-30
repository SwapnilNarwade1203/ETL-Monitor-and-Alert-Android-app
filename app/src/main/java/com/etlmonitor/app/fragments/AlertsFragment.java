package com.etlmonitor.app.fragments;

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
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.etlmonitor.app.R;
import com.etlmonitor.app.adapters.AlertsAdapter;
import com.etlmonitor.app.viewmodel.AlertsViewModel;

public class AlertsFragment extends Fragment {

    private AlertsViewModel viewModel;
    private AlertsAdapter adapter;

    @Nullable @Override
    public View onCreateView(@NonNull LayoutInflater inflater, @Nullable ViewGroup container,
                             @Nullable Bundle savedInstanceState) {
        return inflater.inflate(R.layout.fragment_alerts, container, false);
    }

    @Override
    public void onViewCreated(@NonNull View view, @Nullable Bundle savedInstanceState) {
        super.onViewCreated(view, savedInstanceState);
        viewModel = new ViewModelProvider(this).get(AlertsViewModel.class);

        RecyclerView rv  = view.findViewById(R.id.recyclerView);
        TextView tvEmpty = view.findViewById(R.id.tvEmptyState);
        TextView tvBadge = view.findViewById(R.id.tvAlertCount);

        adapter = new AlertsAdapter();
        rv.setLayoutManager(new LinearLayoutManager(getContext()));
        rv.setAdapter(adapter);

        adapter.setOnRetryClickListener(job -> {
            viewModel.retryJob(job);
            Toast.makeText(getContext(), "Retrying: " + job.getJobName(), Toast.LENGTH_SHORT).show();
        });

        viewModel.getFailedJobs().observe(getViewLifecycleOwner(), jobs -> {
            adapter.submitList(jobs);
            boolean empty = jobs == null || jobs.isEmpty();
            tvEmpty.setVisibility(empty ? View.VISIBLE : View.GONE);
            if (tvBadge != null) tvBadge.setText(empty ? "0 alerts" : jobs.size() + " active alerts");
        });
    }
}