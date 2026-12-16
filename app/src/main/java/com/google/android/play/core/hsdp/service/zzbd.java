package com.google.android.play.core.hsdp.service;

import android.content.Context;
import android.content.SharedPreferences;
import android.os.Bundle;
import android.util.Log;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import java.util.concurrent.TimeUnit;

/* JADX INFO: loaded from: classes4.dex */
final class zzbd {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final long f34443a = 0;

    static {
        f34443a = TimeUnit.HOURS.toMillis(4);
    }

    static void a(Context r10, Bundle r11) {
        if (r11 == null) goto L74;
        SharedPreferences.Editor r12 = r10.getSharedPreferences("hsdp_feature_cache", 0).edit();
        Iterator<String> r3 = r11.keySet().iterator();
        boolean r4 = false;
    L6:
        if (r3.hasNext() == false) goto L47;
        String r5 = r3.next();
        if (r5 == null) goto L6;
        if (r5.startsWith("flag_") == false) goto L6;
        if ("last_sync_timestamp".equals(r5) == true) goto L6;
        Object r6 = r11.get(r5);
        if ((r6 instanceof Boolean) == true) goto L15;
        if ((r6 instanceof Integer) == true) goto L19;
        if ((r6 instanceof Long) == true) goto L22;
        if ((r6 instanceof Float) == true) goto L25;
        if ((r6 instanceof String[]) == true) goto L28;
        if ((r6 instanceof ArrayList) == true) goto L37;
        if ((r6 instanceof String) == false) goto L6;
        r12.putString(r5, (String) r6);
    L16:
        r4 = true;
        goto L6
    L37:
        ArrayList r7 = (ArrayList) r6;
        HashSet r8 = new HashSet();
        int r9 = r7.size();
        int r13 = 0;
    L38:
        if (r13 >= r9) goto L43;
        Object r14 = r7.get(r13);
        if ((r14 instanceof String) == false) goto L42;
        r8.add((String) r14);
    L42:
        r13 = r13 + 1;
        goto L38
    L43:
        r12.putStringSet(r5, r8);
        goto L16
    L28:
        String[] r15 = (String[]) r6;
        HashSet r16 = new HashSet();
        int r17 = r15.length;
        int r18 = 0;
    L29:
        if (r18 >= r17) goto L34;
        String r19 = r15[r18];
        if (r19 == null) goto L33;
        r16.add(r19);
    L33:
        r18 = r18 + 1;
        goto L29
    L34:
        r12.putStringSet(r5, r16);
        goto L16
    L25:
        r12.putFloat(r5, ((Float) r6).floatValue());
        goto L16
    L22:
        r12.putLong(r5, ((Long) r6).longValue());
        goto L16
    L19:
        r12.putInt(r5, ((Integer) r6).intValue());
        goto L16
    L15:
        r12.putBoolean(r5, ((Boolean) r6).booleanValue());
        goto L16
    L47:
        if (r4 == false) goto L73;
        r12.putLong("last_sync_timestamp", System.currentTimeMillis());
        r12.apply();
        Log.i("HsdpFeatureCache", "Saved HSDP flags from bundle.");
        return;
    L73:
        return;
    }

    static boolean b(Context r7, String r8) {
        SharedPreferences r9 = r7.getSharedPreferences("hsdp_feature_cache", 0);
        long r5 = r9.getLong("last_sync_timestamp", 0);     // Catch: ClassCastException -> L5
    L8:
        if (r5 != 0) goto L24;
        return true;
    L24:
        if (r9.getBoolean(r8, false) == true) goto L18;
        long r10 = System.currentTimeMillis();
        if (r10 < r5) goto L18;
        if ((r10 - r5) > f34443a) goto L18;
        return false;
    L18:
        return true;
    L19:
        e = move-exception;
        Log.w("HsdpFeatureCache", "Feature key '" + r8 + "' is not a boolean in cache.", e);
        return true;
    L5:
        e = move-exception;
        Log.w("HsdpFeatureCache", "Corrupted last sync timestamp in cache.", e);
        r5 = 0;
        goto L8
    }
}
