package ads_mobile_sdk;

import android.content.Context;

/* JADX INFO: loaded from: classes.dex */
public final class jl2 implements gt0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final n03 f7948a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final n03 f7949b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final n03 f7950c;

    public jl2(ok1 r3, n03 r4, n03 r5) {
        this.f7948a = r3;
        this.f7949b = r4;
        this.f7950c = r5;
    }

    @Override // ads_mobile_sdk.m03
    public final Object get() {
        return new il2((Context) this.f7948a.get(), ((Integer) this.f7949b.get()).intValue(), (yc1) this.f7950c.get());
    }
}
