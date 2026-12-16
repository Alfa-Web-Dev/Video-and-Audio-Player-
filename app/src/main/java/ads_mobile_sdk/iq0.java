package ads_mobile_sdk;

import android.content.Context;

/* JADX INFO: loaded from: classes.dex */
public final class iq0 implements gt0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final n03 f7239a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final n03 f7240b;

    public iq0(ok1 r3, n03 r4) {
        this.f7239a = r3;
        this.f7240b = r4;
    }

    @Override // ads_mobile_sdk.m03
    public final Object get() {
        return new uo((Context) this.f7239a.get(), (ka) this.f7240b.get()).a();
    }
}
