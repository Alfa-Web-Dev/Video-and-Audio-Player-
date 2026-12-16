package com.vungle.ads.internal.network;

/* JADX INFO: loaded from: classes6.dex */
public final class x implements a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ com.vungle.ads.internal.v f81048a;

    public x(com.vungle.ads.internal.w r3) {
        this.f81048a = r3;
    }

    @Override // com.vungle.ads.internal.network.a
    public final void a(o r3) {
        this.f81048a.onSuccess();
    }

    @Override // com.vungle.ads.internal.network.a
    public final void a(Throwable r3) {
        this.f81048a.a();
    }
}
