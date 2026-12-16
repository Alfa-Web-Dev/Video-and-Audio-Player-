package ads_mobile_sdk;

/* JADX INFO: loaded from: classes.dex */
public final class gy2 extends z11 implements h02 {
    private static final gy2 DEFAULT_INSTANCE = null;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final int f5859c = 1;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final int f5860d = 4;
    private int excessiveBufferType_;
    private int violationReason_;

    static {
        gy2 r3 = new gy2();
        DEFAULT_INSTANCE = r3;
        z11.a(gy2.class, r3);
    }

    public gy2() {
    }

    static /* bridge */ /* synthetic */ gy2 X() {
        return DEFAULT_INSTANCE;
    }

    static /* bridge */ /* synthetic */ void v(gy2 r3, int r4) {
        r3.excessiveBufferType_ = r4;
    }

    static /* bridge */ /* synthetic */ void w(gy2 r3, int r4) {
        r3.violationReason_ = r4;
    }

    @Override // ads_mobile_sdk.z11
    public final Object a(z11.d r3, Object r4, Object r5) {
        int r6 = cy2.f2391a[r3.ordinal()];
        if (r6 == 1) goto L23;
        if (r6 == 2) goto L21;
        if (r6 != 3) goto L9;
        gy2 r7 = DEFAULT_INSTANCE;
        return z11.a(r7, "\u0004\u0002\u0000\u0000\u0001\u0004\u0002\u0000\u0000\u0000\u0001\f\u0004\f", new Object[]{"violationReason_", "excessiveBufferType_"});
    L9:
        if (r6 == 4) goto L17;
        if (r6 == 5) goto L15;
        return null;
    L15:
        return z11.b(gy2.class);
    L17:
        return DEFAULT_INSTANCE;
    L21:
        return new dy2();
    L23:
        return new gy2();
    }

    public static dy2 v() {
        return (dy2) DEFAULT_INSTANCE.h();
    }
}
