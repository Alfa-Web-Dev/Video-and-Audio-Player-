package ads_mobile_sdk;

import java.util.concurrent.Executor;

/* JADX INFO: loaded from: classes.dex */
public final class yv1 implements gt0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final n03 f19389a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final n03 f19390b;

    public yv1(n03 r3, n03 r4) {
        this.f19389a = r3;
        this.f19390b = r4;
    }

    @Override // ads_mobile_sdk.m03
    public final Object get() {
        return new xv1((Executor) this.f19389a.get(), (zy) this.f19390b.get());
    }
}
