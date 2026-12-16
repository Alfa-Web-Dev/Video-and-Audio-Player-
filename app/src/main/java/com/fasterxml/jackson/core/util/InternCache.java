package com.fasterxml.jackson.core.util;

import java.util.LinkedHashMap;
import java.util.Map;

/* JADX INFO: loaded from: classes3.dex */
public final class InternCache extends LinkedHashMap<String, String> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final InternCache f32078a = null;

    static {
        f32078a = new InternCache();
    }

    private InternCache() {
        super(100, 0.8f, true);
    }

    public synchronized String b(String r3) {
        monitor-enter(this);
        String r4 = get(r3);     // Catch: Throwable -> L7
        if (r4 != null) goto L9;
        r4 = r3.intern();     // Catch: Throwable -> L7
        put(r4, r4);     // Catch: Throwable -> L7
    L9:
        monitor-exit(this);
        return r4;
    L7:
        th = move-exception;
        throw th;
    }

    @Override // java.util.LinkedHashMap
    protected boolean removeEldestEntry(Map.Entry<String, String> r3) {
        if (size() <= 100) goto L6;
        return true;
    L6:
        return false;
    }
}
