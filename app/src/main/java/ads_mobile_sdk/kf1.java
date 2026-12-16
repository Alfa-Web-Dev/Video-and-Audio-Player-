package ads_mobile_sdk;

import java.util.concurrent.ExecutorService;

/* JADX INFO: loaded from: classes.dex */
public final class kf1 implements gt0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final n03 f8585a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final n03 f8586b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final n03 f8587c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final n03 f8588d;

    public kf1(yk3 r3, yk3 r4, ok1 r5, n03 r6) {
        this.f8585a = r3;
        this.f8586b = r4;
        this.f8587c = r5;
        this.f8588d = r6;
    }

    @Override // ads_mobile_sdk.m03
    public final Object get() {
        return new jf1(gq0.a(this.f8585a), gq0.a(this.f8586b), (ExecutorService) this.f8587c.get(), gq0.a(this.f8588d));
    }
}
