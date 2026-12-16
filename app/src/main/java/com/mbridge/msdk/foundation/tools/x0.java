package com.mbridge.msdk.foundation.tools;

import android.content.Context;
import android.content.SharedPreferences;

/* JADX INFO: loaded from: classes5.dex */
public class x0 {
    public static Object a(Context r3, String r4, Object r5) {
        if (r3 == null) goto L27;
        if (r5 == null) goto L6;
        String r6 = r5.getClass().getSimpleName();
    L7:
        SharedPreferences r7 = r3.getSharedPreferences("share_date_setting_filter", 0);
        if ("String".equals(r6) == false) goto L12;
        return r7.getString(r4, (String) r5);
    L12:
        if ("Integer".equals(r6) == false) goto L16;
        return Integer.valueOf(r7.getInt(r4, ((Integer) r5).intValue()));
    L16:
        if ("Boolean".equals(r6) == false) goto L20;
        return Boolean.valueOf(r7.getBoolean(r4, ((Boolean) r5).booleanValue()));
    L20:
        if ("Float".equals(r6) == false) goto L24;
        return Float.valueOf(r7.getFloat(r4, ((Float) r5).floatValue()));
    L24:
        if ("Long".equals(r6) == false) goto L27;
        return Long.valueOf(r7.getLong(r4, ((Long) r5).longValue()));
    L6:
        r6 = "";
    L27:
        return r5;
    }

    public static void b(Context r3, String r4, Object r5) {
        String r6 = r5.getClass().getSimpleName();
        if (r3 != null) goto L5;
        return;
    L5:
        SharedPreferences.Editor r7 = r3.getApplicationContext().getSharedPreferences("share_date_setting_filter", 0).edit();
        if ("String".equals(r6) == false) goto L9;
        r7.putString(r4, (String) r5);
    L20:
        r7.apply();
        return;
    L9:
        if ("Integer".equals(r6) == false) goto L12;
        r7.putInt(r4, ((Integer) r5).intValue());
        goto L20
    L12:
        if ("Boolean".equals(r6) == false) goto L15;
        r7.putBoolean(r4, ((Boolean) r5).booleanValue());
        goto L20
    L15:
        if ("Float".equals(r6) == false) goto L18;
        r7.putFloat(r4, ((Float) r5).floatValue());
        goto L20
    L18:
        if ("Long".equals(r6) == false) goto L20;
        r7.putLong(r4, ((Long) r5).longValue());
        goto L20
    }
}
