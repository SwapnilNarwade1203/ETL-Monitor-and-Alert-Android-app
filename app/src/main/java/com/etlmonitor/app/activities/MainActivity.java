package com.etlmonitor.app.activities;

import android.content.DialogInterface;
import android.os.Bundle;
import android.view.MenuItem;
import androidx.annotation.NonNull;
import androidx.appcompat.app.ActionBarDrawerToggle;
import androidx.appcompat.app.AlertDialog;
import androidx.appcompat.app.AppCompatActivity;
import androidx.appcompat.widget.Toolbar;
import androidx.drawerlayout.widget.DrawerLayout;
import androidx.fragment.app.Fragment;
import com.etlmonitor.app.R;
import com.etlmonitor.app.fragments.AlertsFragment;
import com.etlmonitor.app.fragments.DashboardFragment;
import com.etlmonitor.app.fragments.ExecutionHistoryFragment;
import com.etlmonitor.app.fragments.JobListFragment;
import com.etlmonitor.app.fragments.LogsFragment;
import com.etlmonitor.app.notifications.NotificationHelper;
import com.etlmonitor.app.utils.PreferenceManager;
import com.google.android.material.navigation.NavigationView;

public class MainActivity extends AppCompatActivity
        implements NavigationView.OnNavigationItemSelectedListener {

    private DrawerLayout drawerLayout;
    private ActionBarDrawerToggle toggle;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        NotificationHelper.createNotificationChannels(this);

        Toolbar toolbar = findViewById(R.id.toolbar);
        setSupportActionBar(toolbar);

        drawerLayout = findViewById(R.id.drawerLayout);
        toggle = new ActionBarDrawerToggle(
                this, drawerLayout, toolbar,
                R.string.nav_open, R.string.nav_close);
        drawerLayout.addDrawerListener(toggle);
        toggle.syncState();

        NavigationView nav = findViewById(R.id.navigationView);
        nav.setNavigationItemSelectedListener(this);

        if (savedInstanceState == null) {
            loadFragment(new DashboardFragment(), "Dashboard");
            nav.setCheckedItem(R.id.nav_dashboard);
        }
    }

    @Override
    public boolean onNavigationItemSelected(@NonNull MenuItem item) {
        drawerLayout.closeDrawers();
        int id = item.getItemId();
        if (id == R.id.nav_dashboard) {
            loadFragment(new DashboardFragment(), "Dashboard");
        } else if (id == R.id.nav_jobs) {
            loadFragment(new JobListFragment(), "ETL Jobs");
        } else if (id == R.id.nav_history) {
            loadFragment(new ExecutionHistoryFragment(), "Execution History");
        } else if (id == R.id.nav_alerts) {
            loadFragment(new AlertsFragment(), "Alerts & Failures");
        } else if (id == R.id.nav_logs) {
            loadFragment(new LogsFragment(), "ETL Logs");
        } else if (id == R.id.nav_logout) {
            showLogoutDialog();
        }
        return true;
    }

    private void loadFragment(Fragment fragment, String title) {
        if (getSupportActionBar() != null) getSupportActionBar().setTitle(title);
        getSupportFragmentManager()
                .beginTransaction()
                .replace(R.id.fragmentContainer, fragment)
                .commit();
    }

    private void showLogoutDialog() {
        new AlertDialog.Builder(this)
                .setTitle("Logout")
                .setMessage("Are you sure you want to logout?")
                .setPositiveButton("Logout", (dialog, which) -> {
                    PreferenceManager prefs = new PreferenceManager(this);
                    prefs.setRememberMe(false);
                    startActivity(new android.content.Intent(this, LoginActivity.class));
                    finish();
                })
                .setNegativeButton("Cancel", null)
                .show();
    }

    @Override
    public void onBackPressed() {
        if (drawerLayout.isDrawerOpen(
                androidx.core.view.GravityCompat.START)) {
            drawerLayout.closeDrawers();
        } else {
            super.onBackPressed();
        }
    }
}