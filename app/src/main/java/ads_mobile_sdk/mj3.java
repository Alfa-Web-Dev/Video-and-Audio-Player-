package ads_mobile_sdk;

import kotlinx.coroutines.CoroutineScope;

/* JADX INFO: loaded from: classes.dex */
public final class mj3 implements gt0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final n03 f10340a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final n03 f10341b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final n03 f10342c;

    public mj3(qn0 r3, n03 r4, qn0 r5) {
        this.f10340a = r3;
        this.f10341b = r4;
        this.f10342c = r5;
    }

    @Override // ads_mobile_sdk.m03
    public final Object get() {
        return new lj3((CoroutineScope) this.f10340a.get(), (iz0) this.f10341b.get(), (jj3) this.f10342c.get());
    }
}
