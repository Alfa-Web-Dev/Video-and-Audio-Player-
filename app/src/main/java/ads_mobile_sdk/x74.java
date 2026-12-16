package ads_mobile_sdk;

/* JADX INFO: loaded from: classes.dex */
public final class x74 extends z11 implements h02 {
    private static final x74 DEFAULT_INSTANCE = null;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final int f18157c = 1;
    private rk1.f<v74> apiCompats_;

    static {
        x74 r3 = new x74();
        DEFAULT_INSTANCE = r3;
        z11.a(x74.class, r3);
    }

    public x74() {
        this.apiCompats_ = z11.k();
    }

    static /* bridge */ /* synthetic */ x74 X() {
        return DEFAULT_INSTANCE;
    }

    @Override // ads_mobile_sdk.z11
    public final Object a(z11.d r3, Object r4, Object r5) {
        int r6 = t74.f15184a[r3.ordinal()];
        if (r6 == 1) goto L23;
        if (r6 == 2) goto L21;
        if (r6 != 3) goto L9;
        x74 r7 = DEFAULT_INSTANCE;
        return z11.a(r7, "\u0001\u0001\u0000\u0000\u0001\u0001\u0001\u0000\u0001\u0000\u0001\u001b", new Object[]{"apiCompats_", v74.class});
    L9:
        if (r6 == 4) goto L17;
        if (r6 == 5) goto L15;
        return null;
    L15:
        return z11.b(x74.class);
    L17:
        return DEFAULT_INSTANCE;
    L21:
        return new w74();
    L23:
        return new x74();
    }
}
