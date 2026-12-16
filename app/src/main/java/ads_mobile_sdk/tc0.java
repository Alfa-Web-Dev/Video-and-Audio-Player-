package ads_mobile_sdk;

/* JADX INFO: loaded from: classes.dex */
public final class tc0 extends z11 implements h02 {
    private static final tc0 DEFAULT_INSTANCE = null;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final int f15259c = 1;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final int f15260d = 2;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final int f15261e = 3;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final int f15262f = 5;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final int f15263g = 6;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final int f15264h = 7;
    private rk1.f<rc0> attribute_;
    private int bitField0_;
    private rk1.c childIds_;
    private int id_;
    private ev innerHtml_;
    private int resourceId_;
    private String tag_;

    static {
        tc0 r3 = new tc0();
        DEFAULT_INSTANCE = r3;
        z11.a(tc0.class, r3);
    }

    public tc0() {
        this.tag_ = "";
        this.childIds_ = z11.i();
        this.attribute_ = z11.k();
        this.innerHtml_ = ev.f4099b;
    }

    static /* bridge */ /* synthetic */ tc0 X() {
        return DEFAULT_INSTANCE;
    }

    @Override // ads_mobile_sdk.z11
    public final Object a(z11.d r9, Object r10, Object r11) {
        int r12 = p90.f12204a[r9.ordinal()];
        if (r12 == 1) goto L23;
        if (r12 == 2) goto L21;
        if (r12 != 3) goto L9;
        tc0 r13 = DEFAULT_INSTANCE;
        return z11.a(r13, "\u0001\u0006\u0000\u0001\u0001\u0007\u0006\u0000\u0002\u0000\u0001င\u0000\u0002ဈ\u0001\u0003\u0016\u0005င\u0002\u0006\u001b\u0007ည\u0003", new Object[]{"bitField0_", "id_", "tag_", "childIds_", "resourceId_", "attribute_", rc0.class, "innerHtml_"});
    L9:
        if (r12 == 4) goto L17;
        if (r12 == 5) goto L15;
        return null;
    L15:
        return z11.b(tc0.class);
    L17:
        return DEFAULT_INSTANCE;
    L21:
        return new sc0();
    L23:
        return new tc0();
    }
}
