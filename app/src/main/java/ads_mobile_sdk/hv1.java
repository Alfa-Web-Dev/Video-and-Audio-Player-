package ads_mobile_sdk;

import java.util.Objects;

/* JADX INFO: loaded from: classes.dex */
public final class hv1 extends z11 implements h02 {
    private static final hv1 DEFAULT_INSTANCE = null;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final int f6598c = 1;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final int f6599d = 2;
    private String functionName_;
    private int numIsolates_;

    static {
        hv1 r3 = new hv1();
        DEFAULT_INSTANCE = r3;
        z11.a(hv1.class, r3);
    }

    public hv1() {
        this.functionName_ = "";
    }

    static /* bridge */ /* synthetic */ hv1 X() {
        return DEFAULT_INSTANCE;
    }

    static /* bridge */ /* synthetic */ void v(hv1 r3, int r4) {
        r3.numIsolates_ = r4;
    }

    @Override // ads_mobile_sdk.z11
    public final Object a(z11.d r3, Object r4, Object r5) {
        int r6 = fv1.f5148a[r3.ordinal()];
        if (r6 == 1) goto L23;
        if (r6 == 2) goto L21;
        if (r6 != 3) goto L9;
        hv1 r7 = DEFAULT_INSTANCE;
        return z11.a(r7, "\u0004\u0002\u0000\u0000\u0001\u0002\u0002\u0000\u0000\u0000\u0001Ȉ\u0002\u0004", new Object[]{"functionName_", "numIsolates_"});
    L9:
        if (r6 == 4) goto L17;
        if (r6 == 5) goto L15;
        return null;
    L15:
        return z11.b(hv1.class);
    L17:
        return DEFAULT_INSTANCE;
    L21:
        return new gv1();
    L23:
        return new hv1();
    }

    public final void b(String r3) {
        Objects.requireNonNull(r3);
        this.functionName_ = r3;
    }

    public static gv1 v() {
        return (gv1) DEFAULT_INSTANCE.h();
    }
}
