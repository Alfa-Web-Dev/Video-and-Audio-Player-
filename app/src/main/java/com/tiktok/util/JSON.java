package com.tiktok.util;

import android.text.TextUtils;
import androidx.annotation.Keep;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import java.util.Iterator;
import java.util.Map;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes6.dex */
@Keep
public final class JSON {
    private static final String TAG = "JSON";

    public JSON() {
    }

    @NonNull
    public static JSONObject build() {
        return new JSONObject();
    }

    @NonNull
    public static JSONArray buildArr() {
        return new JSONArray();
    }

    public static boolean getBoolean(JSONObject r3, String r4) {
        return getBoolean(r3, r4, false);
    }

    public static double getDouble(JSONObject r3, String r4) {
        return getDouble(r3, r4, 0.0d);
    }

    public static int getInt(JSONObject r3, String r4) {
        return getInt(r3, r4, 0);
    }

    @Nullable
    public static JSONObject getJSONObject(JSONArray r3, int r4) {
        return r3.getJSONObject(r4);
    L4:
        return null;
    }

    public static JSONArray getJsonArray(JSONObject r3, String r4) {
        if (r3 != null) goto L10;
        return null;
    L10:
        if (TextUtils.isEmpty(r4) == true) goto L12;
        return r3.optJSONArray(r4);
    L12:
        return null;
    L13:
        return null;
    }

    public static JSONObject getJsonObject(JSONObject r3, String r4) {
        if (r3 != null) goto L10;
        return null;
    L10:
        if (TextUtils.isEmpty(r4) == true) goto L12;
        return r3.optJSONObject(r4);
    L12:
        return null;
    L13:
        return null;
    }

    public static Iterator<String> getKeys(JSONObject r3) {
        if (r3 != null) goto L8;
        return null;
    L8:
        return r3.keys();
    L10:
        return null;
    }

    public static long getLong(JSONObject r3, String r4) {
        return getLong(r3, r4, 0);
    }

    public static Object getObject(JSONObject r3, String r4) {
        return getObject(r3, r4, null);
    }

    public static String getString(JSONObject r3, String r4) {
        return getString(r3, r4, "");
    }

    public static void putArr(JSONArray r3, Object r4) {
        if (r3 == null) goto L9;
        if (r4 == null) goto L10;
        r3.put(r4);     // Catch: Throwable -> L6
        return;
    L11:
        return;
    L10:
        return;
    }

    public static void putBoolean(JSONObject r3, String r4, boolean r5) {
        if (r3 == null) goto L10;
        if (TextUtils.isEmpty(r4) == true) goto L11;
        r3.put(r4, r5);     // Catch: Throwable -> L7
        return;
    L11:
        return;
    L12:
        return;
    }

    public static void putDouble(JSONObject r3, String r4, double r5) {
        if (r3 == null) goto L10;
        if (TextUtils.isEmpty(r4) == true) goto L11;
        r3.put(r4, r5);     // Catch: Throwable -> L7
        return;
    L11:
        return;
    L12:
        return;
    }

    public static void putInt(JSONObject r3, String r4, int r5) {
        if (r3 == null) goto L10;
        if (TextUtils.isEmpty(r4) == true) goto L11;
        r3.put(r4, r5);     // Catch: Throwable -> L7
        return;
    L11:
        return;
    L12:
        return;
    }

    public static void putLong(JSONObject r3, String r4, long r5) {
        if (r3 == null) goto L10;
        if (TextUtils.isEmpty(r4) == true) goto L11;
        r3.put(r4, r5);     // Catch: Throwable -> L7
        return;
    L11:
        return;
    L12:
        return;
    }

    public static void putObject(JSONObject r3, String r4, Object r5) {
        if (r3 == null) goto L10;
        if (TextUtils.isEmpty(r4) == true) goto L11;
        r3.put(r4, r5);     // Catch: Throwable -> L7
        return;
    L11:
        return;
    L12:
        return;
    }

    public static JSONArray remove(JSONArray r3, int r4) {
        JSONArray r5 = new JSONArray();
        if (r4 >= 0) goto L5;
    L16:
        return r3;
    L5:
        if (r4 >= r3.length()) goto L16;
        int r6 = 0;
    L8:
        if (r6 >= r4) goto L11;
        r5.put(r3.getJSONObject(r6));     // Catch: JSONException -> L18
    L10:
        r6 = r6 + 1;
    L11:
        r4 = r4 + 1;
        if (r4 >= r3.length()) goto L15;
        r5.put(r3.getJSONObject(r4));     // Catch: Throwable -> L17
        goto L11
    L15:
        return r5;
    }

    @Nullable
    public static JSONObject build(String r3) {
        return new JSONObject(r3);
    L4:
        return null;
    }

    @Nullable
    public static JSONArray buildArr(String r3) {
        return new JSONArray(r3);
    L4:
        return null;
    }

    public static boolean getBoolean(JSONObject r3, String r4, boolean r5) {
        if (r3 != null) goto L9;
    L7:
        return r5;
    L9:
        if (TextUtils.isEmpty(r4) == true) goto L7;
        return r3.optBoolean(r4, r5);
    }

    public static double getDouble(JSONObject r3, String r4, double r5) {
        if (r3 != null) goto L9;
    L7:
        return r5;
    L9:
        if (TextUtils.isEmpty(r4) == true) goto L7;
        return r3.optDouble(r4, r5);
    }

    public static int getInt(JSONObject r3, String r4, int r5) {
        if (r3 != null) goto L9;
    L7:
        return r5;
    L9:
        if (TextUtils.isEmpty(r4) == true) goto L7;
        return r3.optInt(r4, r5);
    }

    public static long getLong(JSONObject r3, String r4, long r5) {
        if (r3 != null) goto L9;
    L7:
        return r5;
    L9:
        if (TextUtils.isEmpty(r4) == true) goto L7;
        return r3.optLong(r4, r5);
    }

    public static Object getObject(JSONObject r3, String r4, Object r5) {
        if (r3 != null) goto L9;
    L7:
        return r5;
    L9:
        if (TextUtils.isEmpty(r4) == true) goto L7;
        return r3.opt(r4);
    }

    public static String getString(JSONObject r3, String r4, String r5) {
        if (r3 != null) goto L9;
    L7:
        return r5;
    L9:
        if (TextUtils.isEmpty(r4) == true) goto L7;
        return r3.optString(r4, r5);
    }

    @Nullable
    public static JSONObject build(Map<String, String> r3) {
        return new JSONObject(r3);
    L4:
        return null;
    }
}
