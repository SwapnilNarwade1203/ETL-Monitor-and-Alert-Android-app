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
import com.etlmonitor.app.adapters.ETLLogAdapter;
import com.etlmonitor.app.viewmodel.LogsViewModel;
import com.google.android.material.chip.Chip;
import com.google.android.material.chip.ChipGroup;

public class LogsFragment extends Fragment {

    private LogsViewModel viewModel;
    private ETLLogAdapter adapter;

    @Nullable @Override
    public View onCreateView(@NonNull LayoutInflater inflater, @Nullable ViewGroup container,
                             @Nullable Bundle savedInstanceState) {
        return inflater.inflate(R.layout.fragment_logs, container, false);
    }

    @Override
    public void onViewCreated(@NonNull View view, @Nullable Bundle savedInstanceState) {
        super.onViewCreated(view, savedInstanceState);
        viewModel = new ViewModelProvider(this).get(LogsViewModel.class);

        RecyclerView rv  = view.findViewById(R.id.recyclerView);
        ChipGroup chips  = view.findViewById(R.id.chipGroup);
        TextView tvEmpty = view.findViewById(R.id.tvEmptyState);

        adapter = new ETLLogAdapter();
        rv.setLayoutManager(new LinearLayoutManager(getContext()));
        rv.setAdapter(adapter);

        viewModel.getFilteredLogs().observe(getViewLifecycleOwner(), logs -> {
            adapter.submitList(logs);
            tvEmpty.setVisibility(logs == null || logs.isEmpty() ? View.VISIBLE : View.GONE);
        });

        chips.setOnCheckedStateChangeListener((group, checkedIds) -> {
            if (checkedIds.isEmpty()) return;
            Chip chip = view.findViewById(checkedIds.get(0));
            if (chip != null) viewModel.setFilter(chip.getText().toString());
        });
    }
}