package com.etlmonitor.app.fragments;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.ViewModelProvider;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.etlmonitor.app.R;
import com.etlmonitor.app.adapters.ETLExecutionAdapter;
import com.etlmonitor.app.viewmodel.ExecutionHistoryViewModel;
import com.google.android.material.chip.Chip;
import com.google.android.material.chip.ChipGroup;

public class ExecutionHistoryFragment extends Fragment {

    private ExecutionHistoryViewModel viewModel;
    private ETLExecutionAdapter adapter;

    @Nullable @Override
    public View onCreateView(@NonNull LayoutInflater inflater, @Nullable ViewGroup container,
                             @Nullable Bundle savedInstanceState) {
        return inflater.inflate(R.layout.fragment_execution_history, container, false);
    }

    @Override
    public void onViewCreated(@NonNull View view, @Nullable Bundle savedInstanceState) {
        super.onViewCreated(view, savedInstanceState);
        viewModel = new ViewModelProvider(this).get(ExecutionHistoryViewModel.class);

        RecyclerView rv  = view.findViewById(R.id.recyclerView);
        ChipGroup chips  = view.findViewById(R.id.chipGroup);
        TextView tvEmpty = view.findViewById(R.id.tvEmptyState);

        adapter = new ETLExecutionAdapter();
        rv.setLayoutManager(new LinearLayoutManager(getContext()));
        rv.setAdapter(adapter);

        viewModel.getFilteredExecutions().observe(getViewLifecycleOwner(), executions -> {
            adapter.submitList(executions);
            tvEmpty.setVisibility(executions == null || executions.isEmpty() ? View.VISIBLE : View.GONE);
        });

        chips.setOnCheckedStateChangeListener((group, checkedIds) -> {
            if (checkedIds.isEmpty()) return;
            Chip chip = view.findViewById(checkedIds.get(0));
            if (chip != null) viewModel.setFilter(chip.getText().toString());
        });
    }
}