package ads_mobile_sdk;

/* JADX INFO: loaded from: classes.dex */
public final class li3 implements gt0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final n03 f9454a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final n03 f9455b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final n03 f9456c;

    public li3(n03 r3, n03 r4, ok1 r5) {
        this.f9454a = r3;
        this.f9455b = r4;
        this.f9456c = r5;
    }

    @Override // ads_mobile_sdk.m03
    public final Object get() {
        wv1 r3 = gq0.a(this.f9454a);
        wv1 r4 = gq0.a(this.f9455b);
        if (((ab) this.f9456c.get()).E() == false) goto L5;
        ki3 r5 = (ki3) r3.get();
    L7:
        return (ki3) ou2.c(r5);
    L5:
        r5 = (ki3) r4.get();
        goto L7
    }
}
