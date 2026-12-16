package com.mbridge.msdk.thrid.okhttp;

import java.io.IOException;
import javax.annotation.Nullable;

/* JADX INFO: loaded from: classes5.dex */
public abstract class z {

    static class a extends z {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ u f56872a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ int f56873b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ byte[] f56874c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final /* synthetic */ int f56875d;

        a(u r3, int r4, byte[] r5, int r6) {
            this.f56872a = r3;
            this.f56873b = r4;
            this.f56874c = r5;
            this.f56875d = r6;
        }

        @Override // com.mbridge.msdk.thrid.okhttp.z
        public long a() {
            return this.f56873b;
        }

        @Override // com.mbridge.msdk.thrid.okhttp.z
        @Nullable
        public u b() {
            return this.f56872a;
        }

        @Override // com.mbridge.msdk.thrid.okhttp.z
        public void a(com.mbridge.msdk.thrid.okio.d r4) throws IOException {
            r4.write(this.f56874c, this.f56875d, this.f56873b);
        }
    }

    public z() {
    }

    public static z a(@Nullable u r3, byte[] r4) {
        return a(r3, r4, 0, r4.length);
    }

    public abstract long a() throws IOException;

    public abstract void a(com.mbridge.msdk.thrid.okio.d r3) throws IOException;

    @Nullable
    public abstract u b();

    public static z a(@Nullable u r7, byte[] r8, int r9, int r10) {
        if (r8 == null) goto L6;
        com.mbridge.msdk.thrid.okhttp.internal.c.a(r8.length, r9, r10);
        return new a(r7, r10, r8, r9);
    L6:
        throw new NullPointerException("content == null");
    }
}
