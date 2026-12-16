package com.mbridge.msdk.click.retry;

import java.util.Collection;
import java.util.HashSet;
import java.util.LinkedHashMap;
import java.util.Map;

/* JADX INFO: loaded from: classes5.dex */
public class c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final LinkedHashMap<String, b> f51788a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final int f51789b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private int f51790c;

    public c(int r4) {
        if (r4 <= 0) goto L7;
        this.f51789b = r4;
        this.f51788a = new LinkedHashMap(0, 0.75f, true);
        return;
    L7:
        throw new IllegalArgumentException("maxSize <= 0");
    }

    private int b(String r3, b r4) {
        return 1;
    }

    public final b a(String r3) {
        if (r3 == null) goto L16;
        monitor-enter(this);
        b r4 = this.f51788a.get(r3);     // Catch: Throwable -> L8
        if (r4 == null) goto L10;
        monitor-exit(this);     // Catch: Throwable -> L8
        return r4;
    L10:
        monitor-exit(this);     // Catch: Throwable -> L8
        return null;
    L8:
        th = move-exception;
        throw th;
    L16:
        throw new NullPointerException("key == null");
    }

    public final synchronized String toString() {
        monitor-enter(this);
        String r3 = String.format("LruCache[maxSize=%d]", new Object[]{Integer.valueOf(this.f51789b)});     // Catch: Throwable -> L6
        monitor-exit(this);
        return r3;
    L6:
        th = move-exception;
        throw th;
    }

    public final void b(String r3) {
        if (r3 == null) goto L14;
        monitor-enter(this);
        b r4 = this.f51788a.remove(r3);     // Catch: Throwable -> L7
        if (r4 == null) goto L9;
        this.f51790c -= b(r3, r4);     // Catch: Throwable -> L7
    L9:
        monitor-exit(this);     // Catch: Throwable -> L7
        return;
    L7:
        th = move-exception;
        throw th;
    L14:
        throw new NullPointerException("key == null");
    }

    public final boolean a(String r3, b r4) {
        if (r3 == null) goto L16;
        if (r4 == null) goto L16;
        monitor-enter(this);
        this.f51790c += b(r3, r4);     // Catch: Throwable -> L8
        b r5 = this.f51788a.put(r3, r4);     // Catch: Throwable -> L8
        if (r5 == null) goto L10;
        this.f51790c -= b(r3, r5);     // Catch: Throwable -> L8
    L10:
        monitor-exit(this);     // Catch: Throwable -> L8
        a(this.f51789b);
        return true;
    L8:
        th = move-exception;
        throw th;
    L16:
        throw new NullPointerException("key == null || value == null");
    }

    private void a(int r4) {
    L2:
        monitor-enter(this);
    L10:
        th = move-exception;
        throw th;
    L4:
        if (this.f51790c < 0) goto L28;
        if (this.f51788a.isEmpty() == false) goto L13;
        if (this.f51790c != 0) goto L28;
    L13:
        if (this.f51790c <= r4) goto L25;
        if (this.f51788a.isEmpty() == true) goto L25;
        Map.Entry<String, b> r3 = this.f51788a.entrySet().iterator().next();     // Catch: Throwable -> L10
        if (r3 == null) goto L19;
        String r5 = r3.getKey();     // Catch: Throwable -> L10
        int r6 = b(r5, r3.getValue());     // Catch: Throwable -> L31
        this.f51788a.remove(r5);     // Catch: Throwable -> L31
        this.f51790c -= r6;     // Catch: Throwable -> L31
    L23:
        monitor-exit(this);     // Catch: Throwable -> L10
        goto L2
    L19:
        monitor-exit(this);     // Catch: Throwable -> L10
        return;
    L25:
        monitor-exit(this);     // Catch: Throwable -> L10
        return;
    L28:
        throw new IllegalStateException(getClass().getName() + ".sizeOf() is reporting inconsistent results!");     // Catch: Throwable -> L10
    }

    public Collection<String> a() {
        monitor-enter(this);
        HashSet r3 = new HashSet(this.f51788a.keySet());     // Catch: Throwable -> L6
        monitor-exit(this);     // Catch: Throwable -> L6
        return r3;
    L6:
        th = move-exception;
        throw th;
    }
}
