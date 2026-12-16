package ads_mobile_sdk;

import kotlinx.coroutines.CoroutineScope;

/* JADX INFO: loaded from: classes.dex */
public final class u91 implements gt0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final n03 f15895a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final n03 f15896b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final n03 f15897c;

    public u91(n03 r3, n03 r4, n03 r5) {
        this.f15895a = r3;
        this.f15896b = r4;
        this.f15897c = r5;
    }

    @Override // ads_mobile_sdk.m03
    public final Object get() {
        return new t91((CoroutineScope) this.f15895a.get(), (qb2) this.f15896b.get(), this.f15897c);
    }
}
