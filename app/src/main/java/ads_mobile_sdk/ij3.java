package ads_mobile_sdk;

import kotlinx.coroutines.CoroutineScope;

/* JADX INFO: loaded from: classes.dex */
public final class ij3 implements gt0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final n03 f7095a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final n03 f7096b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final n03 f7097c;

    public ij3(qn0 r3, n03 r4, qn0 r5) {
        this.f7095a = r3;
        this.f7096b = r4;
        this.f7097c = r5;
    }

    @Override // ads_mobile_sdk.m03
    public final Object get() {
        return new hj3((CoroutineScope) this.f7095a.get(), (iz0) this.f7096b.get(), (jj3) this.f7097c.get());
    }
}
