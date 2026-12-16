package com.google.android.play.core.splitinstall.internal;

import java.security.cert.X509Certificate;

/* JADX INFO: loaded from: classes4.dex */
final class zzg extends zzh {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final byte[] f34737b;

    public zzg(X509Certificate r3, byte[] r4) {
        super(r3);
        this.f34737b = r4;
    }

    @Override // com.google.android.play.core.splitinstall.internal.zzh, java.security.cert.Certificate
    public final byte[] getEncoded() {
        return this.f34737b;
    }
}
