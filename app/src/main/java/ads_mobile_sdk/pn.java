package ads_mobile_sdk;

import android.content.Context;

/* JADX INFO: loaded from: classes.dex */
public final class pn implements gt0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final n03 f12489a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final n03 f12490b;

    public pn(ok1 r3, qn0 r4) {
        this.f12489a = r3;
        this.f12490b = r4;
    }

    @Override // ads_mobile_sdk.m03
    public final Object get() {
        return new fn((Context) this.f12489a.get(), (c24) this.f12490b.get());
    }
}
