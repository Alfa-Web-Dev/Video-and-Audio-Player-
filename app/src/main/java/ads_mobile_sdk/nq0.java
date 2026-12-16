package ads_mobile_sdk;

import android.content.Context;

/* JADX INFO: loaded from: classes.dex */
public final class nq0 implements gt0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final n03 f11129a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final n03 f11130b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final n03 f11131c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final n03 f11132d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final n03 f11133e;

    public nq0(ok1 r3, n03 r4, n03 r5, n03 r6, ok1 r7) {
        this.f11129a = r3;
        this.f11130b = r4;
        this.f11131c = r5;
        this.f11132d = r6;
        this.f11133e = r7;
    }

    @Override // ads_mobile_sdk.m03
    public final Object get() {
        return new t84((Context) this.f11129a.get(), (u84) this.f11130b.get(), (ka) this.f11131c.get(), (p84) this.f11132d.get(), ((ab) this.f11133e.get()).A());
    }
}
