package ads_mobile_sdk;

import kotlinx.coroutines.CoroutineScope;

/* JADX INFO: loaded from: classes.dex */
public final class zj3 implements gt0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final n03 f20033a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final n03 f20034b;

    public zj3(qn0 r3, qn0 r4) {
        this.f20033a = r3;
        this.f20034b = r4;
    }

    @Override // ads_mobile_sdk.m03
    public final Object get() {
        CoroutineScope r3 = (CoroutineScope) this.f20033a.get();
        return new yj3((c24) this.f20034b.get(), r3);
    }
}
