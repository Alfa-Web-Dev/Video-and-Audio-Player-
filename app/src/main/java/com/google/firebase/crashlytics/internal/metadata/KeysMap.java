package com.google.firebase.crashlytics.internal.metadata;

import com.google.firebase.crashlytics.internal.Logger;
import com.google.firebase.crashlytics.internal.common.CommonUtils;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;

/* JADX INFO: loaded from: classes4.dex */
class KeysMap {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Map f42222a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final int f42223b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final int f42224c;

    public KeysMap(int r3, int r4) {
        this.f42222a = new HashMap();
        this.f42223b = r3;
        this.f42224c = r4;
    }

    private String b(String r3) {
        if (r3 == null) goto L6;
        return c(r3, this.f42224c);
    L6:
        throw new IllegalArgumentException("Custom attribute key must not be null.");
    }

    public static String c(String r3, int r4) {
        if (r3 == null) goto L7;
        String r5 = r3.trim();
        if (r5.length() > r4) goto L6;
        return r5;
    L6:
        return r5.substring(0, r4);
    L7:
        return r3;
    }

    public synchronized Map a() {
        monitor-enter(this);
        Map r3 = Collections.unmodifiableMap(new HashMap(this.f42222a));     // Catch: Throwable -> L6
        monitor-exit(this);
        return r3;
    L6:
        th = move-exception;
        throw th;
    }

    public synchronized boolean d(String r5, String r6) {
        monitor-enter(this);
        String r3 = b(r5);     // Catch: Throwable -> L11
        if (this.f42222a.size() >= this.f42223b) goto L6;
    L13:
        String r7 = c(r6, this.f42224c);     // Catch: Throwable -> L11
        if (CommonUtils.z((String) this.f42222a.get(r3), r7) == false) goto L17;
        monitor-exit(this);
        return false;
    L17:
        Map r4 = this.f42222a;     // Catch: Throwable -> L11
        if (r6 != null) goto L20;
        r7 = "";
    L20:
        r4.put(r3, r7);     // Catch: Throwable -> L11
        monitor-exit(this);
        return true;
    L6:
        if (this.f42222a.containsKey(r3) == true) goto L13;
        Logger.f().k("Ignored entry \"" + r5 + "\" when adding custom keys. Maximum allowable: " + this.f42223b);     // Catch: Throwable -> L11
        monitor-exit(this);
        return false;
    L11:
        th = move-exception;
        throw th;
    }

    public synchronized void e(Map r6) {
        monitor-enter(this);
        Iterator r7 = r6.entrySet().iterator();     // Catch: Throwable -> L12
        int r3 = 0;
    L5:
        if (r7.hasNext() == false) goto L19;
        Map.Entry r4 = (Map.Entry) r7.next();     // Catch: Throwable -> L12
        String r5 = b((String) r4.getKey());     // Catch: Throwable -> L12
        if (this.f42222a.size() < this.f42223b) goto L14;
        if (this.f42222a.containsKey(r5) == true) goto L14;
        r3 = r3 + 1;     // Catch: Throwable -> L12
    L14:
        String r8 = (String) r4.getValue();     // Catch: Throwable -> L12
        Map r9 = this.f42222a;     // Catch: Throwable -> L12
        if (r8 != null) goto L17;
        String r10 = "";
    L18:
        r9.put(r5, r10);     // Catch: Throwable -> L12
        goto L5
    L17:
        r10 = c(r8, this.f42224c);     // Catch: Throwable -> L12
        goto L18
    L19:
        if (r3 <= 0) goto L21;
        Logger.f().k("Ignored " + r3 + " entries when adding custom keys. Maximum allowable: " + this.f42223b);     // Catch: Throwable -> L12
    L21:
        monitor-exit(this);
        return;
    L12:
        th = move-exception;
        throw th;
    }
}
