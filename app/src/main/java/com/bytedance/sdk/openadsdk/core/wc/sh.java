package com.bytedance.sdk.openadsdk.core.wc;

import android.content.ContentValues;
import android.content.Context;
import android.database.Cursor;
import android.text.TextUtils;
import java.util.HashMap;
import java.util.LinkedList;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

/* JADX INFO: loaded from: classes3.dex */
public class sh {
    private static final ConcurrentHashMap<String, Object> qam = null;

    static {
        qam = new ConcurrentHashMap();
    }

    public sh() {
    }

    public static long nf(Context r5, String r6, ContentValues r7) {
        if (r7 != null) goto L5;
    L20:
        return 0;
    L5:
        if (TextUtils.isEmpty(r6) == true) goto L20;
        Object r3 = qam(r6);
        monitor-enter(r3);
        long r8 = nf.nf(r5).nf(r6, null, r7);     // Catch: Throwable -> L14
        monitor-exit(r3);     // Catch: Throwable -> L12
        return r8;
    L12:
        th = move-exception;
        throw th;
    L14:
        th = move-exception;
        com.bytedance.sdk.openadsdk.gow.lej.qam(th, "WOEg2wGlfcKES9leiV+zLFCgIoUGsmjDk07cE48esi0V6i8=", "b9oJtyK4aNeUT8VomBisOw==", "UuA+kBGoRtW1WtNcmBQ=", 39);     // Catch: Throwable -> L12
        return 0;
    }

    public static void qam(Context r3, String r4, ContentValues r5) {
        if (r5 != null) goto L4;
        return;
    L4:
        if (TextUtils.isEmpty(r4) == true) goto L21;
        Object r6 = qam(r4);
        monitor-enter(r6);
        nf.nf(r3).qam(r4, null, r5);     // Catch: Throwable -> L10
    L12:
        monitor-exit(r6);     // Catch: Throwable -> L14
        return;
    L14:
        th = move-exception;
        throw th;
    L10:
        th = move-exception;
        com.bytedance.sdk.openadsdk.gow.lej.qam(th, "WOEg2wGlfcKES9leiV+zLFCgIoUGsmjDk07cE48esi0V6i8=", "b9oJtyK4aNeUT8VomBisOw==", "UuA+kBGo", 26);     // Catch: Throwable -> L14
        goto L12
    }

    public static int qam(Context r3, String r4, String r5, String[] r6) {
        if (TextUtils.isEmpty(r4) == false) goto L5;
        return 0;
    L5:
        Object r7 = qam(r4);
        monitor-enter(r7);
        int r8 = nf.nf(r3).qam(r4, r5, r6);     // Catch: Throwable -> L12
        monitor-exit(r7);     // Catch: Throwable -> L10
        return r8;
    L10:
        th = move-exception;
        throw th;
    L12:
        th = move-exception;
        com.bytedance.sdk.openadsdk.gow.lej.qam(th, "WOEg2wGlfcKES9leiV+zLFCgIoUGsmjDk07cE48esi0V6i8=", "b9oJtyK4aNeUT8VomBisOw==", "X+shkBe5", 54);     // Catch: Throwable -> L10
        return 0;
    }

    public static int qam(Context r3, String r4, ContentValues r5, String r6, String[] r7) {
        if (r5 != null) goto L5;
    L20:
        return 0;
    L5:
        if (TextUtils.isEmpty(r4) == true) goto L20;
        Object r8 = qam(r4);
        monitor-enter(r8);
        int r9 = nf.nf(r3).qam(r4, r5, r6, r7);     // Catch: Throwable -> L14
        monitor-exit(r8);     // Catch: Throwable -> L12
        return r9;
    L12:
        th = move-exception;
        throw th;
    L14:
        th = move-exception;
        com.bytedance.sdk.openadsdk.gow.lej.qam(th, "WOEg2wGlfcKES9leiV+zLFCgIoUGsmjDk07cE48esi0V6i8=", "b9oJtyK4aNeUT8VomBisOw==", "Tv4plBe5", 68);     // Catch: Throwable -> L12
        return 0;
    }

    public static Map<String, List<String>> qam(Context r3, String r4, String[] r5, String r6, String[] r7, String r8, String r9, String r10) {
        if (TextUtils.isEmpty(r4) == false) goto L5;
        return null;
    L5:
        Object r11 = qam(r4);
        monitor-enter(r11);
        Map<String, List<String>> r12 = qam(nf.nf(r3).qam(r4, r5, r6, r7, r8, r9, r10));     // Catch: Throwable -> L12
        monitor-exit(r11);     // Catch: Throwable -> L10
        return r12;
    L10:
        th = move-exception;
        throw th;
    L12:
        th = move-exception;
        com.bytedance.sdk.openadsdk.gow.lej.qam(th, "WOEg2wGlfcKES9leiV+zLFCgIoUGsmjDk07cE48esi0V6i8=", "b9oJtyK4aNeUT8VomBisOw==", "Svsohxo=", 83);     // Catch: Throwable -> L10
        return null;
    }

    public static Map<String, List<String>> qam(Cursor r6) {
        HashMap r3 = new HashMap();
        if (r6 != null) goto L22;
    L21:
        return r3;
    L22:
        String[] r4 = r6.getColumnNames();     // Catch: Throwable -> L14
    L5:
        if (r6.getCount() <= 0) goto L18;
        if (r6.moveToNext() == false) goto L18;
        int r5 = r4.length;     // Catch: Throwable -> L14
        int r7 = 0;
    L10:
        if (r7 >= r5) goto L5;
        String r8 = r4[r7];     // Catch: Throwable -> L14
        if (r3.containsKey(r8) == true) goto L16;
        r3.put(r8, new LinkedList());     // Catch: Throwable -> L14
    L16:
        ((List) r3.get(r8)).add(r6.getString(r6.getColumnIndex(r8)));     // Catch: Throwable -> L14
        r7 = r7 + 1;
    L18:
        r6.close();
        return r3;
    L14:
        th = move-exception;
        com.bytedance.sdk.openadsdk.gow.lej.qam(th, "WOEg2wGlfcKES9leiV+zLFCgIoUGsmjDk07cE48esi0V6i8=", "b9oJtyK4aNeUT8VomBisOw==", "WPs/hgyuXcitS8c=", 102);
        r6.close();
        goto L21
    }

    private static Object qam(String r3) {
        ConcurrentHashMap<String, Object> r4 = qam;
        Object r5 = r4.get(r3);
        if (r5 == null) goto L5;
        return r5;
    L5:
        monitor-enter(sh.class);
        Object r6 = r4.get(r3);     // Catch: Throwable -> L9
        if (r6 != null) goto L11;
        r6 = new Object();     // Catch: Throwable -> L9
        r4.put(r3, r6);     // Catch: Throwable -> L9
    L11:
        monitor-exit(sh.class);     // Catch: Throwable -> L9
        return r6;
    L9:
        th = move-exception;
        throw th;
    }
}
