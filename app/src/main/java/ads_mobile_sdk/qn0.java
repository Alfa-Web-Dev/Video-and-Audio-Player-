package ads_mobile_sdk;

/* JADX INFO: loaded from: classes.dex */
public final class qn0 implements gt0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public n03 f13165a;

    public qn0() {
    }

    public static void a(n03 r3, n03 r4) {
        qn0 r5 = (qn0) r3;
        if (r5.f13165a != null) goto L7;
        r5.f13165a = r4;
        return;
    L7:
        throw new IllegalStateException();
    }

    @Override // ads_mobile_sdk.m03
    public final Object get() {
        n03 r3 = this.f13165a;
        if (r3 == null) goto L7;
        return r3.get();
    L7:
        throw new IllegalStateException();
    }
}
