package com.mbridge.msdk.thrid.okio;

import java.io.IOException;
import java.io.InterruptedIOException;
import java.util.concurrent.TimeUnit;

/* JADX INFO: loaded from: classes5.dex */
public class t {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final t f56933d = null;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private boolean f56934a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private long f56935b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private long f56936c;

    static class a extends t {
        a() {
        }

        @Override // com.mbridge.msdk.thrid.okio.t
        public t a(long r3) {
            return this;
        }

        @Override // com.mbridge.msdk.thrid.okio.t
        public void e() throws IOException {
        }

        @Override // com.mbridge.msdk.thrid.okio.t
        public t a(long r3, TimeUnit r4) {
            return this;
        }
    }

    static {
        f56933d = new a();
    }

    public t() {
    }

    public t a(long r3, TimeUnit r5) {
        if (r3 < 0) goto L10;
        if (r5 == null) goto L8;
        this.f56936c = r5.toNanos(r3);
        return this;
    L8:
        throw new IllegalArgumentException("unit == null");
    L10:
        throw new IllegalArgumentException("timeout < 0: " + r3);
    }

    public t b() {
        this.f56936c = 0;
        return this;
    }

    public long c() {
        if (this.f56934a == false) goto L7;
        return this.f56935b;
    L7:
        throw new IllegalStateException("No deadline");
    }

    public boolean d() {
        return this.f56934a;
    }

    public void e() throws IOException {
        if (Thread.interrupted() == false) goto L5;
        Thread.currentThread().interrupt();
        throw new InterruptedIOException("interrupted");
    L5:
        if (this.f56934a == true) goto L7;
        return;
    L7:
        if ((this.f56935b - System.nanoTime()) <= 0) goto L10;
        return;
    L10:
        throw new InterruptedIOException("deadline reached");
    }

    public long f() {
        return this.f56936c;
    }

    public t a(long r3) {
        this.f56934a = true;
        this.f56935b = r3;
        return this;
    }

    public t a() {
        this.f56934a = false;
        return this;
    }
}
