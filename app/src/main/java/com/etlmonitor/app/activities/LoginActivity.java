package com.etlmonitor.app.activities;

import android.content.Intent;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.text.TextUtils;
import android.view.View;
import android.view.inputmethod.EditorInfo;
import android.widget.CheckBox;
import android.widget.ProgressBar;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;

import com.etlmonitor.app.R;
import com.etlmonitor.app.utils.Constants;
import com.etlmonitor.app.utils.PreferenceManager;
import com.google.android.material.button.MaterialButton;
import com.google.android.material.textfield.TextInputEditText;
import com.google.android.material.textfield.TextInputLayout;

public class LoginActivity extends AppCompatActivity {

    private TextInputLayout tilUsername, tilPassword;
    private TextInputEditText etUsername, etPassword;
    private CheckBox cbRememberMe;
    private MaterialButton btnLogin;
    private ProgressBar progressBar;
    private TextView tvError;

    private PreferenceManager prefManager;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_login);

        prefManager = new PreferenceManager(this);
        initViews();
        restoreSavedCredentials();
        setListeners();
    }

    private void initViews() {
        tilUsername  = findViewById(R.id.tilUsername);
        tilPassword  = findViewById(R.id.tilPassword);
        etUsername   = findViewById(R.id.etUsername);
        etPassword   = findViewById(R.id.etPassword);
        cbRememberMe = findViewById(R.id.cbRememberMe);
        btnLogin     = findViewById(R.id.btnLogin);
        progressBar  = findViewById(R.id.progressBar);
        tvError      = findViewById(R.id.tvError);
    }

    private void restoreSavedCredentials() {
        if (prefManager.isRememberMe()) {
            String savedUser = prefManager.getUsername();
            if (!TextUtils.isEmpty(savedUser)) {
                etUsername.setText(savedUser);
                cbRememberMe.setChecked(true);
            }
        }
    }

    private void setListeners() {
        btnLogin.setOnClickListener(v -> attemptLogin());

        // Allow pressing Done on keyboard to trigger login
        etPassword.setOnEditorActionListener((v, actionId, event) -> {
            if (actionId == EditorInfo.IME_ACTION_DONE) {
                attemptLogin();
                return true;
            }
            return false;
        });

        // Clear errors on text change
        etUsername.addTextChangedListener(new SimpleTextWatcher(() -> tilUsername.setError(null)));
        etPassword.addTextChangedListener(new SimpleTextWatcher(() -> tilPassword.setError(null)));
    }

    private void attemptLogin() {
        // Reset errors
        tilUsername.setError(null);
        tilPassword.setError(null);
        tvError.setVisibility(View.GONE);

        String username = etUsername.getText() != null ? etUsername.getText().toString().trim() : "";
        String password = etPassword.getText() != null ? etPassword.getText().toString().trim() : "";

        boolean valid = true;

        if (TextUtils.isEmpty(username)) {
            tilUsername.setError(getString(R.string.error_empty_username));
            valid = false;
        }
        if (TextUtils.isEmpty(password)) {
            tilPassword.setError(getString(R.string.error_empty_password));
            valid = false;
        }

        if (!valid) return;

        showLoading(true);

        // Simulate API call with 1.5s delay
        new Handler(Looper.getMainLooper()).postDelayed(() -> {
            showLoading(false);
            if (validateCredentials(username, password)) {
                onLoginSuccess(username);
            } else {
                showError(getString(R.string.error_invalid_credentials));
            }
        }, 1500);
    }

    private boolean validateCredentials(String username, String password) {
        return Constants.DEFAULT_USERNAME.equals(username) &&
               Constants.DEFAULT_PASSWORD.equals(password);
    }

    private void onLoginSuccess(String username) {
        prefManager.setLoggedIn(true);
        prefManager.setUsername(username);
        prefManager.setRememberMe(cbRememberMe.isChecked());

        Intent intent = new Intent(this, MainActivity.class);
        intent.setFlags(Intent.FLAG_ACTIVITY_NEW_TASK | Intent.FLAG_ACTIVITY_CLEAR_TASK);
        startActivity(intent);
        overridePendingTransition(android.R.anim.fade_in, android.R.anim.fade_out);
        finish();
    }

    private void showLoading(boolean show) {
        progressBar.setVisibility(show ? View.VISIBLE : View.GONE);
        btnLogin.setEnabled(!show);
        btnLogin.setText(show ? getString(R.string.login_loading) : getString(R.string.login_button));
    }

    private void showError(String message) {
        tvError.setText(message);
        tvError.setVisibility(View.VISIBLE);
    }

    // -- Simple TextWatcher helper --------------------------------------------
    private static class SimpleTextWatcher implements android.text.TextWatcher {
        private final Runnable action;
        SimpleTextWatcher(Runnable action) { this.action = action; }
        @Override public void beforeTextChanged(CharSequence s, int st, int c, int a) {}
        @Override public void onTextChanged(CharSequence s, int st, int b, int c) {}
        @Override public void afterTextChanged(android.text.Editable s) { action.run(); }
    }
}
