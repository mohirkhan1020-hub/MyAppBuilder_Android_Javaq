package com.myappbuilder.data.local;

import android.content.Context;
import android.content.SharedPreferences;
import androidx.appcompat.app.AppCompatDelegate;

public class PrefsManager {
    private final SharedPreferences prefs;

    public PrefsManager(Context context) {
        prefs = context.getSharedPreferences("myappbuilder_prefs", Context.MODE_PRIVATE);
    }

    public boolean isPro() { return prefs.getBoolean("isPro", false); }
    public void setPro(boolean pro) { prefs.edit().putBoolean("isPro", pro).apply(); }

    public int getWalletBalance() { return prefs.getInt("walletBalance", 1250); }
    public void setWalletBalance(int balance) { prefs.edit().putInt("walletBalance", balance).apply(); }

    public String getUserName() { return prefs.getString("userName", "Alex Developer"); }
    public void setUserName(String name) { prefs.edit().putString("userName", name).apply(); }

    public String getUserEmail() { return prefs.getString("userEmail", "alex@myappbuilder.dev"); }
    public void setUserEmail(String email) { prefs.edit().putString("userEmail", email).apply(); }

    public boolean isDarkTheme() { return prefs.getBoolean("theme_dark", false); }
    public void setDarkTheme(boolean dark) {
        prefs.edit().putBoolean("theme_dark", dark).apply();
        AppCompatDelegate.setDefaultNightMode(dark ? AppCompatDelegate.MODE_NIGHT_YES : AppCompatDelegate.MODE_NIGHT_NO);
    }

    public boolean isNotificationsEnabled() { return prefs.getBoolean("notificationsEnabled", true); }
    public void setNotificationsEnabled(boolean enabled) { prefs.edit().putBoolean("notificationsEnabled", enabled).apply(); }

    public boolean isAutoSave() { return prefs.getBoolean("autoSave", true); }
    public void setAutoSave(boolean autoSave) { prefs.edit().putBoolean("autoSave", autoSave).apply(); }
}
