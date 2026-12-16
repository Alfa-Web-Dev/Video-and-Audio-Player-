package com.mbridge.msdk.thrid.okhttp;

import java.io.Closeable;
import java.io.IOException;
import java.io.InputStream;
import java.nio.charset.Charset;
import javax.annotation.Nullable;

/* JADX INFO: loaded from: classes5.dex */
public abstract class b0 implements Closeable {

    static class a extends b0 {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ u f56233a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ long f56234b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ com.mbridge.msdk.thrid.okio.e f56235c;

        a(u r3, long r4, com.mbridge.msdk.thrid.okio.e r5) {
            this.f56233a = r3;
            this.f56234b = r4;
            this.f56235c = r5;
        }

        @Override // com.mbridge.msdk.thrid.okhttp.b0
        public long k() {
            return this.f56234b;
        }

        @Override // com.mbridge.msdk.thrid.okhttp.b0
        @Nullable
        public u l() {
            return this.f56233a;
        }

        @Override // com.mbridge.msdk.thrid.okhttp.b0
        public com.mbridge.msdk.thrid.okio.e m() {
            return this.f56235c;
        }
    }

    public b0() {
    }

    public static b0 a(@Nullable u r3, byte[] r4) {
        return a(r3, r4.length, new com.mbridge.msdk.thrid.okio.c().a(r4));
    }

    private Charset h() {
        u r3 = l();
        if (r3 == null) goto L7;
        return r3.a(com.mbridge.msdk.thrid.okhttp.internal.c.f56367j);
    L7:
        return com.mbridge.msdk.thrid.okhttp.internal.c.f56367j;
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public void close() {
        com.mbridge.msdk.thrid.okhttp.internal.c.a(m());
    }

    public final InputStream d() {
        return m().j();
    }

    public abstract long k();

    @Nullable
    public abstract u l();

    public abstract com.mbridge.msdk.thrid.okio.e m();

    public final String n() throws IOException {
        com.mbridge.msdk.thrid.okio.e r3 = m();
        String r4 = r3.a(com.mbridge.msdk.thrid.okhttp.internal.c.a(r3, h()));     // Catch: Throwable -> L6
        com.mbridge.msdk.thrid.okhttp.internal.c.a(r3);
        return r4;
    L6:
        th = move-exception;
        com.mbridge.msdk.thrid.okhttp.internal.c.a(r3);
        throw th;
    }

    public static b0 a(@Nullable u r3, long r4, com.mbridge.msdk.thrid.okio.e r5) {
        if (r5 == null) goto L6;
        return new a(r3, r4, r5);
    L6:
        throw new NullPointerException("source == null");
    }
}
