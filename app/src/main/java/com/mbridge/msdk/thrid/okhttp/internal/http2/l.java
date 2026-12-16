package com.mbridge.msdk.thrid.okhttp.internal.http2;

import java.io.IOException;
import java.util.List;

/* JADX INFO: loaded from: classes5.dex */
public interface l {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final l f56673a = null;

    static class a implements l {
        a() {
        }

        @Override // com.mbridge.msdk.thrid.okhttp.internal.http2.l
        public void a(int r3, b r4) {
        }

        @Override // com.mbridge.msdk.thrid.okhttp.internal.http2.l
        public boolean a(int r3, List<c> r4) {
            return true;
        }

        @Override // com.mbridge.msdk.thrid.okhttp.internal.http2.l
        public boolean a(int r3, List<c> r4, boolean r5) {
            return true;
        }

        @Override // com.mbridge.msdk.thrid.okhttp.internal.http2.l
        public boolean a(int r3, com.mbridge.msdk.thrid.okio.e r4, int r5, boolean r6) throws IOException {
            r4.skip(r5);
            return true;
        }
    }

    static {
        f56673a = new a();
    }

    void a(int r3, b r4);

    boolean a(int r3, com.mbridge.msdk.thrid.okio.e r4, int r5, boolean r6) throws IOException;

    boolean a(int r3, List<c> r4);

    boolean a(int r3, List<c> r4, boolean r5);
}
