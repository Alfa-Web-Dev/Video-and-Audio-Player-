package com.google.android.play.core.splitinstall.testing;

import java.util.Map;

/* JADX INFO: loaded from: classes4.dex */
final class zza extends zzu {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private Integer f34783a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private Map f34784b;

    zza() {
    }

    @Override // com.google.android.play.core.splitinstall.testing.zzu
    final zzu a(int r3) {
        this.f34783a = Integer.valueOf(r3);
        return this;
    }

    @Override // com.google.android.play.core.splitinstall.testing.zzu
    final zzu b(Map r3) {
        if (r3 == null) goto L6;
        this.f34784b = r3;
        return this;
    L6:
        throw new NullPointerException("Null splitInstallErrorCodeByModule");
    }

    @Override // com.google.android.play.core.splitinstall.testing.zzu
    final zzv c() {
        if (this.f34784b == null) goto L7;
        return new zzc(this.f34783a, this.f34784b, null);
    L7:
        throw new IllegalStateException("Missing required properties: splitInstallErrorCodeByModule");
    }

    @Override // com.google.android.play.core.splitinstall.testing.zzu
    final Map d() {
        Map r3 = this.f34784b;
        if (r3 == null) goto L6;
        return r3;
    L6:
        throw new IllegalStateException("Property \"splitInstallErrorCodeByModule\" has not been set");
    }
}
