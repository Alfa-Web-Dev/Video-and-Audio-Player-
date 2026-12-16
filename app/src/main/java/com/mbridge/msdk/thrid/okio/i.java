package com.mbridge.msdk.thrid.okio;

import java.io.IOException;
import java.util.concurrent.TimeUnit;

/* JADX INFO: loaded from: classes5.dex */
public class i extends t {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private t f56899e;

    public i(t r3) {
        if (r3 == null) goto L7;
        this.f56899e = r3;
        return;
    L7:
        throw new IllegalArgumentException("delegate == null");
    }

    public final i a(t r3) {
        if (r3 == null) goto L6;
        this.f56899e = r3;
        return this;
    L6:
        throw new IllegalArgumentException("delegate == null");
    }

    @Override // com.mbridge.msdk.thrid.okio.t
    public t b() {
        return this.f56899e.b();
    }

    @Override // com.mbridge.msdk.thrid.okio.t
    public long c() {
        return this.f56899e.c();
    }

    @Override // com.mbridge.msdk.thrid.okio.t
    public boolean d() {
        return this.f56899e.d();
    }

    @Override // com.mbridge.msdk.thrid.okio.t
    public void e() throws IOException {
        this.f56899e.e();
    }

    public final t g() {
        return this.f56899e;
    }

    @Override // com.mbridge.msdk.thrid.okio.t
    public t a(long r3, TimeUnit r4) {
        return this.f56899e.a(r3, r4);
    }

    @Override // com.mbridge.msdk.thrid.okio.t
    public t a(long r3) {
        return this.f56899e.a(r3);
    }

    @Override // com.mbridge.msdk.thrid.okio.t
    public t a() {
        return this.f56899e.a();
    }
}
