package com.etlmonitor.app.fragments;

import android.os.Bundle;
import android.text.Editable;
import android.text.TextWatcher;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.EditText;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.ViewModelProvider;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.etlmonitor.app.R;
import com.etlmonitor.app.adapters.ETLJobAdapter;
import com.etlmonitor.app.viewmodel.JobListViewModel;
import com.google.android.material.chip.Chip;
import com.google.android.material.chip.ChipGroup;

public class JobListFragment extends Fragment {

    private JobListViewModel viewModel;
    private ETLJobAdapter adapter;

    @Nullable @Override
    public View onCreateView(@NonNull LayoutInflater inflater, @Nullable ViewGroup container,
                             @Nullable Bundle savedInstanceState) {
        return inflater.inflate(R.layout.fragment_job_list, container, false);
    }

    @Override
    public void onViewCreated(@NonNull View view, @Nullable Bundle savedInstanceState) {
        super.onViewCreated(view, savedInstanceState);
        viewModel = new ViewModelProvider(this).get(JobListViewModel.class);

        RecyclerView rv   = view.findViewById(R.id.recyclerView);
        EditText etSearch = view.findViewById(R.id.etSearch);
        ChipGroup chips   = view.findViewById(R.id.chipGroup);
        TextView tvEmpty  = view.findViewById(R.id.tvEmptyState);

        adapter = new ETLJobAdapter();
        rv.setLayoutManager(new LinearLayoutManager(getContext()));
        rv.setAdapter(adapter);

        adapter.setOnJobClickListener(job -> {
            JobDetailFragment detail = JobDetailFragment.newInstance(job.getJobId(), job.getJobName());
            requireActivity().getSupportFragmentManager()
                    .beginTransaction()
                    .replace(R.id.fragmentContainer, detail)
                    .addToBackStack("job_detail")
                    .commit();
        });

        viewModel.getFilteredJobs().observe(getViewLifecycleOwner(), jobs -> {
            adapter.submitList(jobs);
            tvEmpty.setVisibility(jobs == null || jobs.isEmpty() ? View.VISIBLE : View.GONE);
        });

        etSearch.addTextChangedListener(new TextWatcher() {
            @Override public void beforeTextChanged(CharSequence s, int st, int c, int a) {}
            @Override public void onTextChanged(CharSequence s, int st, int b, int c) {
                viewModel.search(s.toString());
            }
            @Override public void afterTextChanged(Editable s) {}
        });

        chips.setOnCheckedStateChangeListener((group, checkedIds) -> {
            if (checkedIds.isEmpty()) return;
            Chip chip = view.findViewById(checkedIds.get(0));
            if (chip != null) viewModel.setFilter(chip.getText().toString());
        });
    }
}