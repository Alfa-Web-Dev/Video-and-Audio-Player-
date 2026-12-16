package ads_mobile_sdk;

/* JADX INFO: loaded from: classes.dex */
public final class tz2 extends z11 implements h02 {
    private static final tz2 DEFAULT_INSTANCE = null;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final int f15715c = 1;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final int f15716d = 2;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final int f15717e = 3;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final int f15718f = 4;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final int f15719g = 5;
    private int bitField0_;
    private String bytecodeChecksum_;
    private long downloadTimestampSecs_;
    private long expiredTimestampSecs_;
    private long expiryPeriodSecs_;
    private String vmChecksum_;

    static {
        tz2 r3 = new tz2();
        DEFAULT_INSTANCE = r3;
        z11.a(tz2.class, r3);
    }

    public tz2() {
        this.vmChecksum_ = "";
        this.bytecodeChecksum_ = "";
    }

    static /* bridge */ /* synthetic */ tz2 X() {
        return DEFAULT_INSTANCE;
    }

    public static tz2 w() {
        return DEFAULT_INSTANCE;
    }

    @Override // ads_mobile_sdk.z11
    public final Object a(z11.d r7, Object r8, Object r9) {
        int r10 = pz2.f12701a[r7.ordinal()];
        if (r10 == 1) goto L23;
        if (r10 == 2) goto L21;
        if (r10 != 3) goto L9;
        tz2 r11 = DEFAULT_INSTANCE;
        return z11.a(r11, "\u0004\u0005\u0000\u0001\u0001\u0005\u0005\u0000\u0000\u0000\u0001ဈ\u0000\u0002ဈ\u0001\u0003ဃ\u0002\u0004ဃ\u0003\u0005ဃ\u0004", new Object[]{"bitField0_", "vmChecksum_", "bytecodeChecksum_", "expiredTimestampSecs_", "downloadTimestampSecs_", "expiryPeriodSecs_"});
    L9:
        if (r10 == 4) goto L17;
        if (r10 == 5) goto L15;
        return null;
    L15:
        return z11.b(tz2.class);
    L17:
        return DEFAULT_INSTANCE;
    L21:
        return new rz2();
    L23:
        return new tz2();
    }

    public final String v() {
        return this.bytecodeChecksum_;
    }

    public final long x() {
        return this.expiredTimestampSecs_;
    }

    public final String y() {
        return this.vmChecksum_;
    }
}
