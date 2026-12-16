package com.mbridge.msdk.tracker.network;

import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.TreeMap;

/* JADX INFO: loaded from: classes5.dex */
public class q {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f57073a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final byte[] f57074b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Map<String, String> f57075c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final List<g> f57076d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final boolean f57077e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final long f57078f;

    public q(int r9, byte[] r10, boolean r11, long r12, List<g> r14) {
        this(r9, r10, a(r14), r14, r11, r12);
    }

    private static Map<String, String> a(List<g> r3) {
        if (r3 != null) goto L6;
        return null;
    L6:
        if (r3.isEmpty() == true) goto L8;
        TreeMap r4 = new TreeMap(String.CASE_INSENSITIVE_ORDER);
        Iterator<g> r5 = r3.iterator();
    L11:
        if (r5.hasNext() == false) goto L13;
        g r6 = r5.next();
        r4.put(r6.a(), r6.b());
        goto L11
    L13:
        return r4;
    L8:
        return Collections.EMPTY_MAP;
    }

    private q(int r3, byte[] r4, Map<String, String> r5, List<g> r6, boolean r7, long r8) {
        this.f57073a = r3;
        this.f57074b = r4;
        this.f57075c = r5;
        if (r6 != null) goto L5;
        this.f57076d = null;
    L6:
        this.f57077e = r7;
        this.f57078f = r8;
        return;
    L5:
        this.f57076d = Collections.unmodifiableList(r6);
        goto L6
    }
}
