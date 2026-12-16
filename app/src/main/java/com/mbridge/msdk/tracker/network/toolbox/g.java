package com.mbridge.msdk.tracker.network.toolbox;

import java.io.ByteArrayInputStream;
import java.io.InputStream;
import java.util.Collections;
import java.util.List;

/* JADX INFO: loaded from: classes5.dex */
public final class g {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final int f57113a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final List<com.mbridge.msdk.tracker.network.g> f57114b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final int f57115c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final InputStream f57116d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final byte[] f57117e;

    public g(int r3, List<com.mbridge.msdk.tracker.network.g> r4) {
        this(r3, r4, -1, null);
    }

    public final InputStream a() {
        InputStream r3 = this.f57116d;
        if (r3 == null) goto L6;
        return r3;
    L6:
        if (this.f57117e != null) goto L8;
        return null;
    L8:
        return new ByteArrayInputStream(this.f57117e);
    }

    public final int b() {
        return this.f57115c;
    }

    public final List<com.mbridge.msdk.tracker.network.g> c() {
        return Collections.unmodifiableList(this.f57114b);
    }

    public final int d() {
        return this.f57113a;
    }

    public g(int r3, List<com.mbridge.msdk.tracker.network.g> r4, int r5, InputStream r6) {
        this.f57113a = r3;
        this.f57114b = r4;
        this.f57115c = r5;
        this.f57116d = r6;
        this.f57117e = null;
    }
}
