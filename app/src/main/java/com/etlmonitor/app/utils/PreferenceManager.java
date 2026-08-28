package com.etlmonitor.app.utils;

import android.content.Context;
import android.content.SharedPreferences;

public class PreferenceManager {

    private final SharedPreferences prefs;

    public PreferenceManager(Context context) {
        prefs = context.getSharedPreferences(Constants.PREF_FILE, Context.MODE_PRIVATE);
    }

    public void setLoggedIn(boolean loggedIn) {
        prefs.edit().putBoolean(Constants.PREF_IS_LOGGED_IN, loggedIn).apply();
    }

    public boolean isLoggedIn() {
        return prefs.getBoolean(Constants.PREF_IS_LOGGED_IN, false);
    }

    public void setUsername(String username) {
        prefs.edit().putString(Constants.PREF_USERNAME, username).apply();
    }

    public String getUsername() {
        return prefs.getString(Constants.PREF_USERNAME, "");
    }

    public void setRememberMe(boolean remember) {
        prefs.edit().putBoolean(Constants.PREF_REMEMBER_ME, remember).apply();
    }

    public boolean isRememberMe() {
        return prefs.getBoolean(Constants.PREF_REMEMBER_ME, false);
    }

    public void logout() {
        prefs.edit()
            .putBoolean(Constants.PREF_IS_LOGGED_IN, false)
            .apply();
    }

    public void clearAll() {
        prefs.edit().clear().apply();
    }
}
