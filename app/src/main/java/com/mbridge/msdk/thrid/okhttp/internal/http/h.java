package com.mbridge.msdk.thrid.okhttp.internal.http;

import com.mbridge.msdk.thrid.okhttp.b0;
import com.mbridge.msdk.thrid.okhttp.u;
import javax.annotation.Nullable;

/* JADX INFO: loaded from: classes5.dex */
public final class h extends b0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @Nullable
    private final String f56461a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final long f56462b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final com.mbridge.msdk.thrid.okio.e f56463c;

    public h(@Nullable String r3, long r4, com.mbridge.msdk.thrid.okio.e r5) {
        this.f56461a = r3;
        this.f56462b = r4;
        this.f56463c = r5;
    }

    @Override // com.mbridge.msdk.thrid.okhttp.b0
    public long k() {
        return this.f56462b;
    }

    @Override // com.mbridge.msdk.thrid.okhttp.b0
    public u l() {
        String r3 = this.f56461a;
        if (r3 != null) goto L5;
        return null;
    L5:
        return u.b(r3);
    }

    @Override // com.mbridge.msdk.thrid.okhttp.b0
    public com.mbridge.msdk.thrid.okio.e m() {
        return this.f56463c;
    }
}
