package ads_mobile_sdk;

import java.util.Set;

/* JADX INFO: loaded from: classes.dex */
public final class pv3 implements gt0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final n03 f12659a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final n03 f12660b;

    public pv3(n03 r3, yk3 r4) {
        this.f12659a = r3;
        this.f12660b = r4;
    }

    @Override // ads_mobile_sdk.m03
    public final Object get() {
        return new ov3((jv3) this.f12659a.get(), (Set) this.f12660b.get());
    }
}
