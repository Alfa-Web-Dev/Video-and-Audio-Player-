package ads_mobile_sdk;

import java.util.Objects;

/* JADX INFO: loaded from: classes.dex */
public final class ia0 extends z11 implements h02 {
    private static final ia0 DEFAULT_INSTANCE = null;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final int f6897c = 1;
    private int bitField0_;
    private String clickString_;

    static {
        ia0 r3 = new ia0();
        DEFAULT_INSTANCE = r3;
        z11.a(ia0.class, r3);
    }

    public ia0() {
        this.clickString_ = "";
    }

    static /* bridge */ /* synthetic */ ia0 X() {
        return DEFAULT_INSTANCE;
    }

    public static ha0 v() {
        return (ha0) DEFAULT_INSTANCE.h();
    }

    @Override // ads_mobile_sdk.z11
    public final Object a(z11.d r3, Object r4, Object r5) {
        int r6 = p90.f12204a[r3.ordinal()];
        if (r6 == 1) goto L23;
        if (r6 == 2) goto L21;
        if (r6 != 3) goto L9;
        ia0 r7 = DEFAULT_INSTANCE;
        return z11.a(r7, "\u0001\u0001\u0000\u0001\u0001\u0001\u0001\u0000\u0000\u0000\u0001ဈ\u0000", new Object[]{"bitField0_", "clickString_"});
    L9:
        if (r6 == 4) goto L17;
        if (r6 == 5) goto L15;
        return null;
    L15:
        return z11.b(ia0.class);
    L17:
        return DEFAULT_INSTANCE;
    L21:
        return new ha0();
    L23:
        return new ia0();
    }

    public final void b(String r3) {
        Objects.requireNonNull(r3);
        this.bitField0_ |= 1;
        this.clickString_ = r3;
    }
}
