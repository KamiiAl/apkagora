package com.example.agorausers.util;

import android.content.Context;
import android.content.SharedPreferences;

public class SessionManager {
    private static final String PREF_NAME = "agora_session";
    private static final String KEY_USER_ID = "user_id";
    private static final String KEY_USER_ROLE = "user_role";
    private SharedPreferences prefs;

    public SessionManager(Context ctx) {
        prefs = ctx.getSharedPreferences(PREF_NAME, Context.MODE_PRIVATE);
    }

    public void saveSession(long userId, String role) {
        SharedPreferences.Editor e = prefs.edit();
        e.putLong(KEY_USER_ID, userId);
        e.putString(KEY_USER_ROLE, role);
        e.apply();
    }

    public long getUserId() {
        return prefs.getLong(KEY_USER_ID, -1);
    }

    public String getUserRole() {
        return prefs.getString(KEY_USER_ROLE, null);
    }

    public void clearSession() {
        SharedPreferences.Editor e = prefs.edit();
        e.clear();
        e.apply();
    }

    public boolean isLoggedIn() {
        return getUserId() != -1;
    }
}