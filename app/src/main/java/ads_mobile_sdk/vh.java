package ads_mobile_sdk;

/* JADX INFO: loaded from: classes.dex */
public final class vh extends z11 implements h02 {
    private static final vh DEFAULT_INSTANCE = null;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final int f16686c = 1;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final int f16687d = 2;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final int f16688e = 3;
    private int bitField0_;
    private long screenBrightnessMode_;
    private long screenBrightness_;
    private long screenOffTimeout_;

    static {
        vh r3 = new vh();
        DEFAULT_INSTANCE = r3;
        z11.a(vh.class, r3);
    }

    public vh() {
        this.screenBrightness_ = -1;
        this.screenBrightnessMode_ = -1;
        this.screenOffTimeout_ = -1;
    }

    static /* bridge */ /* synthetic */ vh X() {
        return DEFAULT_INSTANCE;
    }

    @Override // ads_mobile_sdk.z11
    public final Object a(z11.d r3, Object r4, Object r5) {
        int r6 = tg.f15321a[r3.ordinal()];
        if (r6 == 1) goto L23;
        if (r6 == 2) goto L21;
        if (r6 != 3) goto L9;
        vh r7 = DEFAULT_INSTANCE;
        return z11.a(r7, "\u0001\u0003\u0000\u0001\u0001\u0003\u0003\u0000\u0000\u0000\u0001ဂ\u0000\u0002ဂ\u0001\u0003ဂ\u0002", new Object[]{"bitField0_", "screenBrightness_", "screenBrightnessMode_", "screenOffTimeout_"});
    L9:
        if (r6 == 4) goto L17;
        if (r6 == 5) goto L15;
        return null;
    L15:
        return z11.b(vh.class);
    L17:
        return DEFAULT_INSTANCE;
    L21:
        return new uh();
    L23:
        return new vh();
    }
}
