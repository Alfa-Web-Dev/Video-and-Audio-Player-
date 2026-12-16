package ads_mobile_sdk;

import kotlinx.coroutines.CoroutineScope;

/* JADX INFO: loaded from: classes.dex */
public final class e84 implements gt0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final n03 f3531a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final n03 f3532b;

    public e84(qn0 r3, n03 r4) {
        this.f3531a = r3;
        this.f3532b = r4;
    }

    @Override // ads_mobile_sdk.m03
    public final Object get() {
        return new d84((c24) this.f3531a.get(), (CoroutineScope) this.f3532b.get());
    }
}
