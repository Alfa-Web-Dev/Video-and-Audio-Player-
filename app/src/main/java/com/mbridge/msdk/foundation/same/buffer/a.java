package com.mbridge.msdk.foundation.same.buffer;

import java.util.Collection;
import java.util.HashSet;
import java.util.LinkedHashMap;
import java.util.Map;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes5.dex */
public class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final LinkedHashMap<String, JSONObject> f53785a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final int f53786b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private int f53787c;

    public a(int r4) {
        if (r4 <= 0) goto L7;
        this.f53786b = r4;
        this.f53785a = new LinkedHashMap(0, 0.75f, true);
        return;
    L7:
        throw new IllegalArgumentException("maxSize <= 0");
    }

    private int b(String r3, JSONObject r4) {
        return 1;
    }

    public final boolean a(String r3, JSONObject r4) {
        if (r3 == null) goto L16;
        if (r4 == null) goto L16;
        monitor-enter(this);
        this.f53787c += b(r3, r4);     // Catch: Throwable -> L8
        JSONObject r5 = this.f53785a.put(r3, r4);     // Catch: Throwable -> L8
        if (r5 == null) goto L10;
        this.f53787c -= b(r3, r5);     // Catch: Throwable -> L8
    L10:
        monitor-exit(this);     // Catch: Throwable -> L8
        a(this.f53786b);
        return true;
    L8:
        th = move-exception;
        throw th;
    L16:
        throw new NullPointerException("key == null || value == null");
    }

    public final synchronized String toString() {
        monitor-enter(this);
        String r3 = String.format("LruCache[maxSize=%d]", new Object[]{Integer.valueOf(this.f53786b)});     // Catch: Throwable -> L6
        monitor-exit(this);
        return r3;
    L6:
        th = move-exception;
        throw th;
    }

    public final JSONObject a(String r3) {
        if (r3 == null) goto L11;
        monitor-enter(this);
        JSONObject r4 = this.f53785a.get(r3);     // Catch: Throwable -> L7
        monitor-exit(this);     // Catch: Throwable -> L7
        return r4;
    L7:
        th = move-exception;
        throw th;
    L11:
        throw new NullPointerException("key == null");
    }

    public Collection<String> a() {
        monitor-enter(this);
        HashSet r3 = new HashSet(this.f53785a.keySet());     // Catch: Throwable -> L6
        monitor-exit(this);     // Catch: Throwable -> L6
        return r3;
    L6:
        th = move-exception;
        throw th;
    }

    private void a(int r4) {
    L2:
        monitor-enter(this);
    L10:
        th = move-exception;
        throw th;
    L4:
        if (this.f53787c < 0) goto L28;
        if (this.f53785a.isEmpty() == false) goto L13;
        if (this.f53787c != 0) goto L28;
    L13:
        if (this.f53787c <= r4) goto L25;
        if (this.f53785a.isEmpty() == true) goto L25;
        Map.Entry<String, JSONObject> r3 = this.f53785a.entrySet().iterator().next();     // Catch: Throwable -> L10
        if (r3 == null) goto L19;
        String r5 = r3.getKey();     // Catch: Throwable -> L10
        int r6 = b(r5, r3.getValue());     // Catch: Throwable -> L31
        JSONObject r7 = this.f53785a.remove(r5);     // Catch: Throwable -> L31
        this.f53787c -= r6;     // Catch: Throwable -> L31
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
}
