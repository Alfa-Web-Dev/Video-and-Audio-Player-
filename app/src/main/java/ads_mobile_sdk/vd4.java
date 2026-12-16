package ads_mobile_sdk;

import android.content.Context;

/* JADX INFO: loaded from: classes.dex */
public final class vd4 implements gt0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final n03 f16636a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final n03 f16637b;

    public vd4(ok1 r3, qn0 r4) {
        this.f16636a = r3;
        this.f16637b = r4;
    }

    @Override // ads_mobile_sdk.m03
    public final Object get() {
        return new ud4((Context) this.f16636a.get(), (c24) this.f16637b.get());
    }
}
