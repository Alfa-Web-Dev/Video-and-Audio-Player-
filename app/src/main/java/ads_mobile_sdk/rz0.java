package ads_mobile_sdk;

import kotlinx.coroutines.CoroutineScope;

/* JADX INFO: loaded from: classes.dex */
public final class rz0 implements gt0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final n03 f14091a;

    public rz0(n03 r3) {
        this.f14091a = r3;
    }

    @Override // ads_mobile_sdk.m03
    public final Object get() {
        return new qz0((CoroutineScope) this.f14091a.get());
    }
}
