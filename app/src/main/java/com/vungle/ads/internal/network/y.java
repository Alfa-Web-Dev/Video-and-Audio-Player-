package com.vungle.ads.internal.network;

/* JADX INFO: loaded from: classes6.dex */
public final class y implements a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ com.vungle.ads.internal.v f81049a;

    public y(com.vungle.ads.internal.x r3) {
        this.f81049a = r3;
    }

    @Override // com.vungle.ads.internal.network.a
    public final void a(o r3) {
        this.f81049a.onSuccess();
    }

    @Override // com.vungle.ads.internal.network.a
    public final void a(Throwable r3) {
        this.f81049a.a();
    }
}
