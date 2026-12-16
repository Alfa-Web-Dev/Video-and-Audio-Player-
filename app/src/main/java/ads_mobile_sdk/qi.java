package ads_mobile_sdk;

import java.util.Objects;

/* JADX INFO: loaded from: classes.dex */
public final class qi extends z11 implements h02 {
    private static final qi DEFAULT_INSTANCE = null;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final int f13067c = 1;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final int f13068d = 2;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final int f13069e = 3;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final int f13070f = 4;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final int f13071g = 5;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final int f13072h = 6;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static final int f13073i = 7;
    private String adshieldVersion_;
    private String afmaVersion_;
    private String appIdSignal_;
    private int bitField0_;
    private String cerSignal_;
    private long evtTime_;
    private long uptSignal_;
    private long vcdSignal_;

    static {
        qi r3 = new qi();
        DEFAULT_INSTANCE = r3;
        z11.a(qi.class, r3);
    }

    public qi() {
        this.adshieldVersion_ = "";
        this.afmaVersion_ = "";
        this.appIdSignal_ = "D";
        this.cerSignal_ = "";
    }

    static /* bridge */ /* synthetic */ qi X() {
        return DEFAULT_INSTANCE;
    }

    static /* bridge */ /* synthetic */ int v(qi r3) {
        return r3.bitField0_;
    }

    static /* bridge */ /* synthetic */ void w(qi r3, int r4) {
        r3.bitField0_ = r4;
    }

    static /* bridge */ /* synthetic */ void x(qi r3, long r4) {
        r3.evtTime_ = r4;
    }

    static /* bridge */ /* synthetic */ void y(qi r3, long r4) {
        r3.uptSignal_ = r4;
    }

    static /* bridge */ /* synthetic */ void z(qi r3, long r4) {
        r3.vcdSignal_ = r4;
    }

    @Override // ads_mobile_sdk.z11
    public final Object a(z11.d r9, Object r10, Object r11) {
        int r12 = tg.f15321a[r9.ordinal()];
        if (r12 == 1) goto L23;
        if (r12 == 2) goto L21;
        if (r12 != 3) goto L9;
        qi r13 = DEFAULT_INSTANCE;
        return z11.a(r13, "\u0001\u0007\u0000\u0001\u0001\u0007\u0007\u0000\u0000\u0000\u0001ဈ\u0000\u0002ဈ\u0001\u0003ဂ\u0002\u0004ဈ\u0003\u0005ဂ\u0004\u0006ဂ\u0005\u0007ဈ\u0006", new Object[]{"bitField0_", "adshieldVersion_", "afmaVersion_", "evtTime_", "appIdSignal_", "vcdSignal_", "uptSignal_", "cerSignal_"});
    L9:
        if (r12 == 4) goto L17;
        if (r12 == 5) goto L15;
        return null;
    L15:
        return z11.b(qi.class);
    L17:
        return DEFAULT_INSTANCE;
    L21:
        return new pi();
    L23:
        return new qi();
    }

    public final void b(String r3) {
        Objects.requireNonNull(r3);
        this.bitField0_ |= 2;
        this.afmaVersion_ = r3;
    }

    public final void c(String r3) {
        Objects.requireNonNull(r3);
        this.bitField0_ |= 8;
        this.appIdSignal_ = r3;
    }

    public final void d(String r3) {
        Objects.requireNonNull(r3);
        this.bitField0_ |= 64;
        this.cerSignal_ = r3;
    }

    public static pi v() {
        return (pi) DEFAULT_INSTANCE.h();
    }

    public final void w() {
        this.bitField0_ |= 1;
        this.adshieldVersion_ = "0.1009080615";
    }
}
