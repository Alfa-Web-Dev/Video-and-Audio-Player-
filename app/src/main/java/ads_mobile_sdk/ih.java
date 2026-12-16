package ads_mobile_sdk;

/* JADX INFO: loaded from: classes.dex */
public final class ih extends z11 implements h02 {
    private static final ih DEFAULT_INSTANCE = null;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final int f7034c = 1;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final int f7035d = 2;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final int f7036e = 3;
    private int bitField0_;
    private int isPhysicalInput_;
    private long source_;
    private int verified_;

    static {
        ih r3 = new ih();
        DEFAULT_INSTANCE = r3;
        z11.a(ih.class, r3);
    }

    public ih() {
        this.source_ = -1;
        this.isPhysicalInput_ = 1000;
        this.verified_ = 1000;
    }

    static /* bridge */ /* synthetic */ ih X() {
        return DEFAULT_INSTANCE;
    }

    static /* bridge */ /* synthetic */ int v(ih r3) {
        return r3.bitField0_;
    }

    static /* bridge */ /* synthetic */ void w(ih r3, int r4) {
        r3.bitField0_ = r4;
    }

    static /* bridge */ /* synthetic */ void x(ih r3, int r4) {
        r3.isPhysicalInput_ = r4;
    }

    static /* bridge */ /* synthetic */ void y(ih r3, long r4) {
        r3.source_ = r4;
    }

    static /* bridge */ /* synthetic */ void z(ih r3, int r4) {
        r3.verified_ = r4;
    }

    @Override // ads_mobile_sdk.z11
    public final Object a(z11.d r7, Object r8, Object r9) {
        int r10 = tg.f15321a[r7.ordinal()];
        if (r10 == 1) goto L23;
        if (r10 == 2) goto L21;
        if (r10 != 3) goto L9;
        ni r3 = ni.f10816a;
        ih r11 = DEFAULT_INSTANCE;
        return z11.a(r11, "\u0001\u0003\u0000\u0001\u0001\u0003\u0003\u0000\u0000\u0000\u0001ဂ\u0000\u0002᠌\u0001\u0003᠌\u0002", new Object[]{"bitField0_", "source_", "isPhysicalInput_", r3, "verified_", r3});
    L9:
        if (r10 == 4) goto L17;
        if (r10 == 5) goto L15;
        return null;
    L15:
        return z11.b(ih.class);
    L17:
        return DEFAULT_INSTANCE;
    L21:
        return new hh();
    L23:
        return new ih();
    }

    public static hh v() {
        return (hh) DEFAULT_INSTANCE.h();
    }
}
