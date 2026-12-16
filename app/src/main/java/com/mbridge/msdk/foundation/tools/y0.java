package com.mbridge.msdk.foundation.tools;

import android.content.Context;
import android.content.SharedPreferences;

/* JADX INFO: loaded from: classes5.dex */
public class y0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    static FastKV f54260a;

    static {
    }

    public static Object a(Context r8, String r9, Object r10) {
        if (r8 == null) goto L56;
        if (r10 == null) goto L6;
        String r3 = r10.getClass().getSimpleName();
    L8:
        if (com.mbridge.msdk.foundation.controller.d.a().e() == false) goto L15;
        if (f54260a != null) goto L15;
        f54260a = new FastKV.Builder(com.mbridge.msdk.foundation.same.directory.e.b(com.mbridge.msdk.foundation.same.directory.c.f53819l), "share_date").build();     // Catch: Exception -> L13
    L13:
        f54260a = null;
    L15:
        if (f54260a != null) goto L58;
        SharedPreferences r11 = r8.getSharedPreferences("share_date", 0);
        if ("String".equals(r3) == false) goto L41;
        return r11.getString(r9, (String) r10);
    L41:
        if ("Integer".equals(r3) == false) goto L45;
        return Integer.valueOf(r11.getInt(r9, ((Integer) r10).intValue()));
    L45:
        if ("Boolean".equals(r3) == false) goto L49;
        return Boolean.valueOf(r11.getBoolean(r9, ((Boolean) r10).booleanValue()));
    L49:
        if ("Float".equals(r3) == false) goto L53;
        return Float.valueOf(r11.getFloat(r9, ((Float) r10).floatValue()));
    L53:
        if ("Long".equals(r3) == false) goto L56;
        return Long.valueOf(r11.getLong(r9, ((Long) r10).longValue()));
    L58:
        if ("String".equals(r3) == false) goto L21;
        return f54260a.getString(r9, (String) r10);
    L21:
        if ("Integer".equals(r3) == false) goto L25;
        return Integer.valueOf(f54260a.getInt(r9, ((Integer) r10).intValue()));
    L25:
        if ("Boolean".equals(r3) == false) goto L29;
        return Boolean.valueOf(f54260a.getBoolean(r9, ((Boolean) r10).booleanValue()));
    L29:
        if ("Float".equals(r3) == false) goto L33;
        return Float.valueOf(f54260a.getFloat(r9, ((Float) r10).floatValue()));
    L33:
        if ("Long".equals(r3) == false) goto L56;
        return Long.valueOf(f54260a.getLong(r9, ((Long) r10).longValue()));
    L6:
        r3 = "";
    L56:
        return r10;
    }

    public static void b(Context r8, String r9, Object r10) {
        String r3 = r10.getClass().getSimpleName();
        if (r8 != null) goto L6;
        return;
    L6:
        if (com.mbridge.msdk.foundation.controller.d.a().e() == false) goto L13;
        if (f54260a != null) goto L13;
        f54260a = new FastKV.Builder(com.mbridge.msdk.foundation.same.directory.e.b(com.mbridge.msdk.foundation.same.directory.c.f53819l), "share_date").build();     // Catch: Exception -> L11
    L11:
        f54260a = null;
    L13:
        if (f54260a != null) goto L51;
        SharedPreferences.Editor r11 = r8.getApplicationContext().getSharedPreferences("share_date", 0).edit();
        if ("String".equals(r3) == false) goto L34;
        r11.putString(r9, (String) r10);
    L45:
        r11.apply();
        return;
    L34:
        if ("Integer".equals(r3) == false) goto L37;
        r11.putInt(r9, ((Integer) r10).intValue());
        goto L45
    L37:
        if ("Boolean".equals(r3) == false) goto L40;
        r11.putBoolean(r9, ((Boolean) r10).booleanValue());
        goto L45
    L40:
        if ("Float".equals(r3) == false) goto L43;
        r11.putFloat(r9, ((Float) r10).floatValue());
        goto L45
    L43:
        if ("Long".equals(r3) == false) goto L45;
        r11.putLong(r9, ((Long) r10).longValue());
        goto L45
    L51:
        if ("String".equals(r3) == false) goto L18;
        f54260a.putString(r9, (String) r10);     // Catch: Exception -> L47
    L50:
        return;
    L18:
        if ("Integer".equals(r3) == false) goto L21;
        f54260a.putInt(r9, ((Integer) r10).intValue());     // Catch: Exception -> L47
        goto L50
    L21:
        if ("Boolean".equals(r3) == false) goto L24;
        f54260a.putBoolean(r9, ((Boolean) r10).booleanValue());     // Catch: Exception -> L47
        goto L50
    L24:
        if ("Float".equals(r3) == false) goto L27;
        f54260a.putFloat(r9, ((Float) r10).floatValue());     // Catch: Exception -> L47
        goto L50
    L27:
        if ("Long".equals(r3) == false) goto L50;
        f54260a.putLong(r9, ((Long) r10).longValue());     // Catch: Exception -> L47
    }
}
