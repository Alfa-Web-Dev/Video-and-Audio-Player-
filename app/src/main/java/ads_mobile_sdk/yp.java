package ads_mobile_sdk;

import kotlinx.coroutines.CoroutineScope;

/* JADX INFO: loaded from: classes.dex */
public final class yp implements gt0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final n03 f19245a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final n03 f19246b;

    public yp(n03 r3, ok1 r4) {
        this.f19245a = r3;
        this.f19246b = r4;
    }

    @Override // ads_mobile_sdk.m03
    public final Object get() {
        return new xp((CoroutineScope) this.f19245a.get(), (j83) this.f19246b.get());
    }
}
