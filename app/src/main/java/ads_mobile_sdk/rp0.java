package ads_mobile_sdk;

/* JADX INFO: loaded from: classes.dex */
public final class rp0 implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ sp0 f13938a;

    public rp0(sp0 r3) {
        this.f13938a = r3;
    }

    @Override // java.lang.Runnable
    public final void run() {
        sp0 r3 = this.f13938a;
        int r4 = r3.f14677c.getStreamVolume(3);
        int r5 = r3.f14677c.getStreamMaxVolume(3);
        r3.f14678d.getClass();
        if (r5 <= 0) goto L9;
        if (r4 <= 0) goto L9;
        float r6 = r4 / r5;
        if (r6 <= 1.0f) goto L10;
        r6 = 1.0f;
    L10:
        this.f13938a.f14681g.set(false);
        if (((Float) this.f13938a.f14680f.getAndSet(Float.valueOf(r6))).floatValue() == r6) goto L14;
        this.f13938a.f14675a.post(new qp0(this, r6));
        return;
    L14:
        return;
    L9:
        r6 = 0.0f;
        goto L10
    }
}
