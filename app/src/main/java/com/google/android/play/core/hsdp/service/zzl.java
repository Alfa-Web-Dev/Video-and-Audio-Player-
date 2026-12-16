package com.google.android.play.core.hsdp.service;

import android.util.Log;

/* JADX INFO: loaded from: classes4.dex */
final class zzl extends zzm {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final /* synthetic */ HsdpDeepLinkService.AffordanceListener f34533a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final /* synthetic */ zzp f34534b;

    @Override // com.google.android.play.core.hsdp.service.zzm
    protected final void zzc(int r3) {
        Log.e("HpoaClientImpl", "HPOA error: " + r3);
        if (r3 != 9278) goto L6;
        this.f34533a.onError("HPOA internal error");
    L12:
        this.f34534b.d();
        return;
    L6:
        if (r3 != 9279) goto L9;
        this.f34533a.onError("HPOA authentication error");
        goto L12
    L9:
        if (r3 != 9280) goto L11;
        this.f34533a.onError("HPOA invalid parameter");
        goto L12
    L11:
        this.f34533a.onError("HPOA unknown error");
        goto L12
    }

    @Override // com.google.android.play.core.hsdp.service.zzm
    protected final void zzd() {
        this.f34533a.onStop();
        this.f34534b.d();
    }
}
