package ads_mobile_sdk;

/* JADX INFO: loaded from: classes.dex */
public final class s74 extends z11 implements h02 {
    private static final s74 DEFAULT_INSTANCE = null;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final int f14270c = 1;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final int f14271d = 2;
    private int bitField0_;
    private int protocolNumber_;
    private int variant_;

    static {
        s74 r3 = new s74();
        DEFAULT_INSTANCE = r3;
        z11.a(s74.class, r3);
    }

    public s74() {
    }

    static /* bridge */ /* synthetic */ s74 X() {
        return DEFAULT_INSTANCE;
    }

    public static s74 v() {
        return DEFAULT_INSTANCE;
    }

    @Override // ads_mobile_sdk.z11
    public final Object a(z11.d r3, Object r4, Object r5) {
        int r6 = q74.f12898a[r3.ordinal()];
        if (r6 == 1) goto L23;
        if (r6 == 2) goto L21;
        if (r6 != 3) goto L9;
        s74 r7 = DEFAULT_INSTANCE;
        return z11.a(r7, "\u0004\u0002\u0000\u0001\u0001\u0002\u0002\u0000\u0000\u0000\u0001င\u0000\u0002င\u0001", new Object[]{"bitField0_", "protocolNumber_", "variant_"});
    L9:
        if (r6 == 4) goto L17;
        if (r6 == 5) goto L15;
        return null;
    L15:
        return z11.b(s74.class);
    L17:
        return DEFAULT_INSTANCE;
    L21:
        return new r74();
    L23:
        return new s74();
    }

    public final int w() {
        return this.protocolNumber_;
    }

    public final int x() {
        return this.variant_;
    }
}
