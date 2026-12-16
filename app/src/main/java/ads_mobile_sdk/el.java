package ads_mobile_sdk;

import android.content.Context;

/* JADX INFO: loaded from: classes.dex */
public final class el implements gt0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final n03 f3894a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final n03 f3895b;

    public el(ok1 r3, n03 r4) {
        this.f3894a = r3;
        this.f3895b = r4;
    }

    @Override // ads_mobile_sdk.m03
    public final Object get() {
        return new zk((Context) this.f3894a.get(), (yc1) this.f3895b.get());
    }
}
