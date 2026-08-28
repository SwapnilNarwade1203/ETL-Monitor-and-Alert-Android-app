package com.etlmonitor.app.fragments;

import android.graphics.Color;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.ViewModelProvider;
import androidx.swiperefreshlayout.widget.SwipeRefreshLayout;

import com.etlmonitor.app.R;
import com.etlmonitor.app.models.DashboardStats;
import com.etlmonitor.app.utils.DateUtils;
import com.etlmonitor.app.viewmodel.DashboardViewModel;
import com.github.mikephil.charting.charts.BarChart;
import com.github.mikephil.charting.charts.PieChart;
import com.github.mikephil.charting.components.Legend;
import com.github.mikephil.charting.components.XAxis;
import com.github.mikephil.charting.data.BarData;
import com.github.mikephil.charting.data.BarDataSet;
import com.github.mikephil.charting.data.BarEntry;
import com.github.mikephil.charting.data.PieData;
import com.github.mikephil.charting.data.PieDataSet;
import com.github.mikephil.charting.data.PieEntry;
import com.github.mikephil.charting.formatter.IndexAxisValueFormatter;

import java.util.ArrayList;
import java.util.List;

public class DashboardFragment extends Fragment {

    private DashboardViewModel viewModel;
    private SwipeRefreshLayout swipeRefresh;
    private TextView tvTotalJobs, tvRunningJobs, tvSuccessJobs, tvFailedJobs;
    private TextView tvPendingJobs, tvAvgTime, tvTodayProcessed, tvTodayFailed, tvLastUpdated;
    private PieChart pieChart;
    private BarChart barChart;

    @Nullable
    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, @Nullable ViewGroup container,
                             @Nullable Bundle savedInstanceState) {
        return inflater.inflate(R.layout.fragment_dashboard, container, false);
    }

    @Override
    public void onViewCreated(@NonNull View view, @Nullable Bundle savedInstanceState) {
        super.onViewCreated(view, savedInstanceState);
        bindViews(view);
        setupCharts();
        setupViewModel();

        swipeRefresh.setColorSchemeResources(R.color.primary, R.color.accent);
        swipeRefresh.setOnRefreshListener(() -> viewModel.refresh());
    }

    private void bindViews(View v) {
        swipeRefresh      = v.findViewById(R.id.swipeRefresh);
        tvTotalJobs       = v.findViewById(R.id.tvTotalJobs);
        tvRunningJobs     = v.findViewById(R.id.tvRunningJobs);
        tvSuccessJobs     = v.findViewById(R.id.tvSuccessJobs);
        tvFailedJobs      = v.findViewById(R.id.tvFailedJobs);
        tvPendingJobs     = v.findViewById(R.id.tvPendingJobs);
        tvAvgTime         = v.findViewById(R.id.tvAvgTime);
        tvTodayProcessed  = v.findViewById(R.id.tvTodayProcessed);
        tvTodayFailed     = v.findViewById(R.id.tvTodayFailed);
        tvLastUpdated     = v.findViewById(R.id.tvLastUpdated);
        pieChart          = v.findViewById(R.id.pieChart);
        barChart          = v.findViewById(R.id.barChart);
    }

    private void setupViewModel() {
        viewModel = new ViewModelProvider(this).get(DashboardViewModel.class);
        viewModel.getDashboardStats().observe(getViewLifecycleOwner(), stats -> {
            if (stats != null) updateStatsUI(stats);
            swipeRefresh.setRefreshing(false);
            tvLastUpdated.setText("Updated: " + DateUtils.now());
        });
        viewModel.getRecentJobs().observe(getViewLifecycleOwner(), jobs -> {
            if (jobs != null) updatePieChart(jobs);
        });
    }

    private void updateStatsUI(DashboardStats s) {
        tvTotalJobs.setText(String.valueOf(s.getTotalJobs()));
        tvRunningJobs.setText(String.valueOf(s.getRunningJobs()));
        tvSuccessJobs.setText(String.valueOf(s.getSuccessfulJobs()));
        tvFailedJobs.setText(String.valueOf(s.getFailedJobs()));
        tvPendingJobs.setText(String.valueOf(s.getPendingJobs()));
        tvAvgTime.setText(DateUtils.formatDuration(s.getAvgExecutionTime()));
        tvTodayProcessed.setText(DateUtils.formatNumber(s.getTodayProcessedRecords()));
        tvTodayFailed.setText(DateUtils.formatNumber(s.getTodayFailedRecords()));
        updateBarChart(s);
    }

    // ── PIE CHART ─────────────────────────────────────────────────────────────
    private void setupCharts() {
        pieChart.setUsePercentValues(true);
        pieChart.getDescription().setEnabled(false);
        pieChart.setHoleRadius(45f);
        pieChart.setTransparentCircleRadius(50f);
        pieChart.setHoleColor(Color.WHITE);
        pieChart.setCenterText("Jobs");
        pieChart.setCenterTextSize(14f);
        pieChart.setCenterTextColor(Color.parseColor("#212121"));
        pieChart.setEntryLabelColor(Color.WHITE);
        pieChart.setEntryLabelTextSize(11f);
        Legend pieLegend = pieChart.getLegend();
        pieLegend.setVerticalAlignment(Legend.LegendVerticalAlignment.BOTTOM);
        pieLegend.setHorizontalAlignment(Legend.LegendHorizontalAlignment.CENTER);
        pieLegend.setOrientation(Legend.LegendOrientation.HORIZONTAL);
        pieLegend.setTextSize(12f);

        // Bar chart defaults
        barChart.getDescription().setEnabled(false);
        barChart.setFitBars(true);
        barChart.getAxisRight().setEnabled(false);
        barChart.getAxisLeft().setGranularity(1f);
        barChart.getAxisLeft().setAxisMinimum(0f);
        barChart.getAxisLeft().setTextColor(Color.parseColor("#757575"));
        XAxis x = barChart.getXAxis();
        x.setPosition(XAxis.XAxisPosition.BOTTOM);
        x.setGranularity(1f);
        x.setDrawGridLines(false);
        x.setTextColor(Color.parseColor("#757575"));
        Legend barLegend = barChart.getLegend();
        barLegend.setTextSize(11f);
    }

    private void updatePieChart(List<com.etlmonitor.app.models.ETLJob> jobs) {
        int success = 0, failed = 0, running = 0, pending = 0;
        for (com.etlmonitor.app.models.ETLJob j : jobs) {
            String s = j.getStatus();
            if ("SUCCESS".equals(s)) success++;
            else if ("FAILED".equals(s)) failed++;
            else if ("RUNNING".equals(s)) running++;
            else pending++;
        }
        List<PieEntry> entries = new ArrayList<>();
        if (success > 0) entries.add(new PieEntry(success, "Success"));
        if (failed  > 0) entries.add(new PieEntry(failed,  "Failed"));
        if (running > 0) entries.add(new PieEntry(running, "Running"));
        if (pending > 0) entries.add(new PieEntry(pending, "Pending"));

        PieDataSet ds = new PieDataSet(entries, "");
        ds.setColors(
            Color.parseColor("#2E7D32"),
            Color.parseColor("#C62828"),
            Color.parseColor("#E65100"),
            Color.parseColor("#37474F")
        );
        ds.setSliceSpace(3f);
        ds.setValueTextSize(12f);
        ds.setValueTextColor(Color.WHITE);

        PieData data = new PieData(ds);
        pieChart.setData(data);
        pieChart.invalidate();
    }

    // ── BAR CHART ─────────────────────────────────────────────────────────────
    private void updateBarChart(DashboardStats s) {
        // Mock 7-day execution counts (realistic-looking demo data)
        int[] dayCounts  = {3, 4, 2, 5, 3, 4, s.getTotalJobs()};
        int[] failCounts = {1, 0, 1, 0, 0, 1, s.getFailedJobs()};
        String[] labels  = new String[7];
        for (int i = 6; i >= 0; i--) labels[6 - i] = DateUtils.dateOffset(i).substring(5);

        List<BarEntry> successEntries = new ArrayList<>();
        List<BarEntry> failEntries    = new ArrayList<>();
        for (int i = 0; i < 7; i++) {
            successEntries.add(new BarEntry(i, dayCounts[i] - failCounts[i]));
            failEntries.add(new BarEntry(i, failCounts[i]));
        }

        BarDataSet dsSuccess = new BarDataSet(successEntries, "Success");
        dsSuccess.setColor(Color.parseColor("#2E7D32"));
        dsSuccess.setValueTextSize(10f);
        BarDataSet dsFail = new BarDataSet(failEntries, "Failed");
        dsFail.setColor(Color.parseColor("#C62828"));
        dsFail.setValueTextSize(10f);

        BarData barData = new BarData(dsSuccess, dsFail);
        float groupSpace = 0.06f, barSpace = 0.02f, barWidth = 0.45f;
        barData.setBarWidth(barWidth);
        barChart.setData(barData);
        barChart.groupBars(0f, groupSpace, barSpace);
        barChart.getXAxis().setValueFormatter(new IndexAxisValueFormatter(labels));
        barChart.getXAxis().setLabelCount(7);
        barChart.getXAxis().setCenterAxisLabels(true);
        barChart.setVisibleXRangeMaximum(7);
        barChart.invalidate();
    }
}