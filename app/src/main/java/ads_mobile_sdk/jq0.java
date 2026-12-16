package ads_mobile_sdk;

import android.content.Context;

/* JADX INFO: loaded from: classes.dex */
public final class jq0 implements gt0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final n03 f8044a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final n03 f8045b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final n03 f8046c;

    public jq0(ok1 r3, n03 r4, n03 r5) {
        this.f8044a = r3;
        this.f8045b = r4;
        this.f8046c = r5;
    }

    @Override // ads_mobile_sdk.m03
    public final Object get() {
        Context r3 = (Context) this.f8044a.get();
        wv1 r4 = gq0.a(this.f8045b);
        b34 r5 = (b34) this.f8046c.get();
        return new fz2(r3, r3.getSharedPreferences("pcvmspf2", 0), r4, r5);
    }
}
