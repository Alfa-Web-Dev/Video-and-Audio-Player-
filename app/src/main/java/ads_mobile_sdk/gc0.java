package ads_mobile_sdk;

/* JADX INFO: loaded from: classes.dex */
public final class gc0 extends z11 implements h02 {
    private static final gc0 DEFAULT_INSTANCE = null;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final int f5456c = 1;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final int f5457d = 2;
    private int bitField0_;
    private int hashRealtimeThreatType_;
    private int urlRealtimeThreatType_;

    static {
        gc0 r3 = new gc0();
        DEFAULT_INSTANCE = r3;
        z11.a(gc0.class, r3);
    }

    public gc0() {
    }

    static /* bridge */ /* synthetic */ gc0 X() {
        return DEFAULT_INSTANCE;
    }

    @Override // ads_mobile_sdk.z11
    public final Object a(z11.d r3, Object r4, Object r5) {
        int r6 = p90.f12204a[r3.ordinal()];
        if (r6 == 1) goto L23;
        if (r6 == 2) goto L21;
        if (r6 != 3) goto L9;
        ec0 r7 = ec0.f3611a;
        gc0 r8 = DEFAULT_INSTANCE;
        return z11.a(r8, "\u0001\u0002\u0000\u0001\u0001\u0002\u0002\u0000\u0000\u0000\u0001᠌\u0000\u0002᠌\u0001", new Object[]{"bitField0_", "hashRealtimeThreatType_", r7, "urlRealtimeThreatType_", r7});
    L9:
        if (r6 == 4) goto L17;
        if (r6 == 5) goto L15;
        return null;
    L15:
        return z11.b(gc0.class);
    L17:
        return DEFAULT_INSTANCE;
    L21:
        return new dc0();
    L23:
        return new gc0();
    }
}
