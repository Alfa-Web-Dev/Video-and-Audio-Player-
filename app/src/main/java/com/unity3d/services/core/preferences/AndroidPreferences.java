package com.unity3d.services.core.preferences;

import android.content.SharedPreferences;
import com.unity3d.services.core.log.DeviceLog;
import com.unity3d.services.core.properties.ClientProperties;

/* JADX INFO: loaded from: classes6.dex */
public class AndroidPreferences {
    public AndroidPreferences() {
    }

    public static Boolean getBoolean(String r3, String r4) {
        SharedPreferences r5 = ClientProperties.getApplicationContext().getSharedPreferences(r3, 0);
        if (r5 != null) goto L5;
    L10:
        return null;
    L5:
        if (r5.contains(r4) == false) goto L10;
        return Boolean.valueOf(r5.getBoolean(r4, false));
    L8:
        e = move-exception;
        DeviceLog.warning("Unity Ads failed to cast " + r4 + ": " + e.getMessage());
        goto L10
    }

    public static Float getFloat(String r3, String r4) {
        SharedPreferences r5 = ClientProperties.getApplicationContext().getSharedPreferences(r3, 0);
        if (r5 != null) goto L5;
    L11:
        return null;
    L5:
        if (r5.contains(r4) == false) goto L11;
        return Float.valueOf(r5.getFloat(r4, Float.NaN));
    L9:
        e = move-exception;
        DeviceLog.warning("Unity Ads failed to cast " + r4 + ": " + e.getMessage());
        goto L11
    }

    public static Integer getInteger(String r3, String r4) {
        SharedPreferences r5 = ClientProperties.getApplicationContext().getSharedPreferences(r3, 0);
        if (r5 != null) goto L5;
    L11:
        return null;
    L5:
        if (r5.contains(r4) == false) goto L11;
        return Integer.valueOf(r5.getInt(r4, -1));
    L9:
        e = move-exception;
        DeviceLog.warning("Unity Ads failed to cast " + r4 + ": " + e.getMessage());
        goto L11
    }

    public static Long getLong(String r3, String r4) {
        SharedPreferences r5 = ClientProperties.getApplicationContext().getSharedPreferences(r3, 0);
        if (r5 != null) goto L5;
    L11:
        return null;
    L5:
        if (r5.contains(r4) == false) goto L11;
        return Long.valueOf(r5.getLong(r4, -1));
    L9:
        e = move-exception;
        DeviceLog.warning("Unity Ads failed to cast " + r4 + ": " + e.getMessage());
        goto L11
    }

    public static String getString(String r3, String r4) {
        SharedPreferences r5 = ClientProperties.getApplicationContext().getSharedPreferences(r3, 0);
        if (r5 != null) goto L5;
    L10:
        return null;
    L5:
        if (r5.contains(r4) == false) goto L10;
        return r5.getString(r4, "");
    L8:
        e = move-exception;
        DeviceLog.warning("Unity Ads failed to cast " + r4 + ": " + e.getMessage());
        goto L10
    }

    public static boolean hasKey(String r3, String r4) {
        SharedPreferences r5 = ClientProperties.getApplicationContext().getSharedPreferences(r3, 0);
        if (r5 != null) goto L5;
    L8:
        return false;
    L5:
        if (r5.contains(r4) == false) goto L8;
        return true;
    }

    public static void removeKey(String r3, String r4) {
        SharedPreferences r5 = ClientProperties.getApplicationContext().getSharedPreferences(r3, 0);
        if (r5 == null) goto L6;
        SharedPreferences.Editor r6 = r5.edit();
        r6.remove(r4);
        r6.commit();
        return;
    }

    public static void setBoolean(String r3, String r4, Boolean r5) {
        SharedPreferences r6 = ClientProperties.getApplicationContext().getSharedPreferences(r3, 0);
        if (r6 == null) goto L6;
        SharedPreferences.Editor r7 = r6.edit();
        r7.putBoolean(r4, r5.booleanValue());
        r7.commit();
        return;
    }

    public static void setFloat(String r3, String r4, Double r5) {
        SharedPreferences r6 = ClientProperties.getApplicationContext().getSharedPreferences(r3, 0);
        if (r6 == null) goto L6;
        SharedPreferences.Editor r7 = r6.edit();
        r7.putFloat(r4, r5.floatValue());
        r7.commit();
        return;
    }

    public static void setInteger(String r3, String r4, Integer r5) {
        SharedPreferences r6 = ClientProperties.getApplicationContext().getSharedPreferences(r3, 0);
        if (r6 == null) goto L6;
        SharedPreferences.Editor r7 = r6.edit();
        r7.putInt(r4, r5.intValue());
        r7.commit();
        return;
    }

    public static void setLong(String r3, String r4, Long r5) {
        SharedPreferences r6 = ClientProperties.getApplicationContext().getSharedPreferences(r3, 0);
        if (r6 == null) goto L6;
        SharedPreferences.Editor r7 = r6.edit();
        r7.putLong(r4, r5.longValue());
        r7.commit();
        return;
    }

    public static void setString(String r3, String r4, String r5) {
        SharedPreferences r6 = ClientProperties.getApplicationContext().getSharedPreferences(r3, 0);
        if (r6 == null) goto L6;
        SharedPreferences.Editor r7 = r6.edit();
        r7.putString(r4, r5);
        r7.commit();
        return;
    }
}
