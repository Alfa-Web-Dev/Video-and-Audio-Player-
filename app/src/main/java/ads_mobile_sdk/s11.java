package ads_mobile_sdk;

/* JADX INFO: loaded from: classes.dex */
public final class s11 extends z11 implements h02 {
    private static final s11 DEFAULT_INSTANCE = null;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final int f14119c = 1;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final int f14120d = 2;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final int f14121e = 3;
    private int bitField0_;
    private ev bytecode_;
    private tz2 metadata_;
    private ev vm_;

    static {
        s11 r3 = new s11();
        DEFAULT_INSTANCE = r3;
        z11.a(s11.class, r3);
    }

    public s11() {
        ev r3 = ev.f4099b;
        this.vm_ = r3;
        this.bytecode_ = r3;
    }

    static /* bridge */ /* synthetic */ s11 X() {
        return DEFAULT_INSTANCE;
    }

    public static s11 a(byte[] r3, bt0 r4) {
        return (s11) z11.a(DEFAULT_INSTANCE, r3, r4);
    }

    public final ev v() {
        return this.bytecode_;
    }

    public final tz2 w() {
        tz2 r3 = this.metadata_;
        if (r3 == null) goto L5;
        return r3;
    L5:
        return tz2.w();
    }

    public final ev x() {
        return this.vm_;
    }

    @Override // ads_mobile_sdk.z11
    public final Object a(z11.d r3, Object r4, Object r5) {
        int r6 = q11.f12723a[r3.ordinal()];
        if (r6 == 1) goto L23;
        if (r6 == 2) goto L21;
        if (r6 != 3) goto L9;
        s11 r7 = DEFAULT_INSTANCE;
        return z11.a(r7, "\u0004\u0003\u0000\u0001\u0001\u0003\u0003\u0000\u0000\u0000\u0001ဉ\u0000\u0002ည\u0001\u0003ည\u0002", new Object[]{"bitField0_", "metadata_", "vm_", "bytecode_"});
    L9:
        if (r6 == 4) goto L17;
        if (r6 == 5) goto L15;
        return null;
    L15:
        return z11.b(s11.class);
    L17:
        return DEFAULT_INSTANCE;
    L21:
        return new r11();
    L23:
        return new s11();
    }
}
