package ads_mobile_sdk;

/* JADX INFO: loaded from: classes.dex */
public final class gq0 implements n03, wv1 {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final Object f5763c = null;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final /* synthetic */ boolean f5764d = true;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public volatile n03 f5765a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public volatile Object f5766b;

    static {
        f5763c = new Object();
    }

    public gq0(n03 r3) {
        this.f5766b = f5763c;
        if (f5764d == true) goto L8;
        if (r3 != null) goto L8;
        throw new AssertionError();
    L8:
        this.f5765a = r3;
    }

    public static wv1 a(n03 r3) {
        if ((r3 instanceof wv1) == true) goto L5;
        r3.getClass();
        return new gq0(r3);
    L5:
        return (wv1) r3;
    }

    @Override // ads_mobile_sdk.m03
    public final Object get() {
        Object r3 = this.f5766b;
        Object r4 = f5763c;
        if (r3 != r4) goto L20;
        monitor-enter(this);
        Object r5 = this.f5766b;     // Catch: Throwable -> L13
        if (r5 != r4) goto L16;
        r5 = this.f5765a.get();     // Catch: Throwable -> L13
        Object r6 = this.f5766b;     // Catch: Throwable -> L13
        if (r6 == r4) goto L15;
        if (r6 == r5) goto L15;
        throw new IllegalStateException("Scoped provider was invoked recursively returning different results: " + r6 + " & " + r5 + ". This is likely due to a circular dependency.");     // Catch: Throwable -> L13
    L15:
        this.f5766b = r5;     // Catch: Throwable -> L13
        this.f5765a = null;     // Catch: Throwable -> L13
    L16:
        monitor-exit(this);
        return r5;
    L13:
        th = move-exception;
        throw th;
    L20:
        return r3;
    }
}
