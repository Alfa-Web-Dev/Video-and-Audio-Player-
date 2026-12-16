package ads_mobile_sdk;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes.dex */
public final class wv0 implements gt0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final n03 f17907a;

    public wv0(n03 r3) {
        this.f17907a = r3;
    }

    @Override // ads_mobile_sdk.m03
    public final Object get() {
        he0 r3 = (he0) this.f17907a.get();
        Intrinsics.h(r3, "customCloseGmsgHandler");
        return new c70(r3);
    }
}
