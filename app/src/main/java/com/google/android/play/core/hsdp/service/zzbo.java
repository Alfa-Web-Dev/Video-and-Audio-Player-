package com.google.android.play.core.hsdp.service;

import android.content.Context;
import android.content.SharedPreferences;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Set;

/* JADX INFO: loaded from: classes4.dex */
final class zzbo {
    static synchronized List a(Context r8) {
        monitor-enter(zzbo.class);
        Set<String> r9 = r8.getSharedPreferences("hsdp_report_cache", 0).getStringSet("pending_reports", new HashSet());     // Catch: Throwable -> L13
        ArrayList r3 = new ArrayList();     // Catch: Throwable -> L13
        Iterator<String> r10 = r9.iterator();     // Catch: Throwable -> L13
    L5:
        if (r10.hasNext() == false) goto L18;
        String[] r4 = r10.next().split(":", -1);     // Catch: Throwable -> L13
        HsdpReportRequest r6 = null;
        if (r4.length == 3) goto L23;
    L15:
        if (r6 == null) goto L5;
        r3.add(r6);     // Catch: Throwable -> L13
        goto L5
    L23:
        r6 = new HsdpReportRequest(r4[0], Integer.parseInt(r4[1]), Integer.parseInt(r4[2]));     // Catch: Throwable -> L13 NumberFormatException -> L22
        goto L15
    L18:
        monitor-exit(zzbo.class);
        return r3;
    L13:
        th = move-exception;
        throw th;
    }

    static synchronized void b(Context r3, String r4, int r5, int r6) {
        monitor-enter(zzbo.class);
        SharedPreferences r7 = r3.getSharedPreferences("hsdp_report_cache", 0);     // Catch: Throwable -> L7
        HashSet r8 = new HashSet(r7.getStringSet("pending_reports", new HashSet()));     // Catch: Throwable -> L7
        r8.add(d(r4, 4, 5));     // Catch: Throwable -> L7
        r7.edit().putStringSet("pending_reports", r8).apply();     // Catch: Throwable -> L7
        monitor-exit(zzbo.class);
        return;
    L7:
        th = move-exception;
        throw th;
    }

    static synchronized void c(Context r5, List r6) {
        monitor-enter(zzbo.class);
        SharedPreferences r7 = r5.getSharedPreferences("hsdp_report_cache", 0);     // Catch: Throwable -> L8
        HashSet r3 = new HashSet(r7.getStringSet("pending_reports", new HashSet()));     // Catch: Throwable -> L8
        Iterator r8 = r6.iterator();     // Catch: Throwable -> L8
    L6:
        if (r8.hasNext() == false) goto L10;
        HsdpReportRequest r4 = (HsdpReportRequest) r8.next();     // Catch: Throwable -> L8
        r3.remove(d(r4.c(), r4.a(), r4.b()));     // Catch: Throwable -> L8
        goto L6
    L10:
        r7.edit().putStringSet("pending_reports", r3).apply();     // Catch: Throwable -> L8
        monitor-exit(zzbo.class);
        return;
    L8:
        th = move-exception;
        throw th;
    }

    private static String d(String r3, int r4, int r5) {
        return r3 + ':' + r4 + ':' + r5;
    }
}
