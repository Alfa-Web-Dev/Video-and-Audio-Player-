package com.vungle.ads.internal.presenter;

import com.vungle.ads.VungleError;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes6.dex */
public abstract class c implements b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final b f81130a;

    public c(b r3) {
        Intrinsics.h(r3, "adPlayCallback");
        this.f81130a = r3;
    }

    @Override // com.vungle.ads.internal.presenter.b
    public final void onAdClick(String r3) {
        this.f81130a.onAdClick(r3);
    }

    @Override // com.vungle.ads.internal.presenter.b
    public final void onAdLeftApplication(String r3) {
        this.f81130a.onAdLeftApplication(r3);
    }

    @Override // com.vungle.ads.internal.presenter.b
    public final void onAdRewarded(String r3) {
        this.f81130a.onAdRewarded(r3);
    }

    @Override // com.vungle.ads.internal.presenter.b
    public void onFailure(VungleError r3) {
        Intrinsics.h(r3, "error");
        this.f81130a.onFailure(r3);
    }
}
