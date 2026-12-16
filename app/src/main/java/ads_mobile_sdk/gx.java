package ads_mobile_sdk;

import android.content.Context;

/* JADX INFO: loaded from: classes.dex */
public final class gx implements gt0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final n03 f5840a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final n03 f5841b;

    public gx(ok1 r3, qn0 r4) {
        this.f5840a = r3;
        this.f5841b = r4;
    }

    @Override // ads_mobile_sdk.m03
    public final Object get() {
        return new fx((Context) this.f5840a.get(), (c24) this.f5841b.get());
    }
}
