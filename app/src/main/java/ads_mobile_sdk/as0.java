package ads_mobile_sdk;

import java.util.Objects;

/* JADX INFO: loaded from: classes.dex */
public final class as0 extends z11 implements h02 {
    private static final as0 DEFAULT_INSTANCE = null;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final int f696c = 1;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final int f697d = 2;
    private int bitField0_;
    private String eoid_;
    private long timestampMs_;

    static {
        as0 r3 = new as0();
        DEFAULT_INSTANCE = r3;
        z11.a(as0.class, r3);
    }

    public as0() {
        this.eoid_ = "";
    }

    static /* bridge */ /* synthetic */ as0 X() {
        return DEFAULT_INSTANCE;
    }

    static /* bridge */ /* synthetic */ int v(as0 r3) {
        return r3.bitField0_;
    }

    static /* bridge */ /* synthetic */ void w(as0 r3, int r4) {
        r3.bitField0_ = r4;
    }

    static /* bridge */ /* synthetic */ void x(as0 r3, long r4) {
        r3.timestampMs_ = r4;
    }

    public static zr0 y() {
        return (zr0) DEFAULT_INSTANCE.h();
    }

    @Override // ads_mobile_sdk.z11
    public final Object a(z11.d r3, Object r4, Object r5) {
        int r6 = yr0.f19294a[r3.ordinal()];
        if (r6 == 1) goto L23;
        if (r6 == 2) goto L21;
        if (r6 != 3) goto L9;
        as0 r7 = DEFAULT_INSTANCE;
        return z11.a(r7, "\u0004\u0002\u0000\u0001\u0001\u0002\u0002\u0000\u0000\u0000\u0001ለ\u0000\u0002ဂ\u0001", new Object[]{"bitField0_", "eoid_", "timestampMs_"});
    L9:
        if (r6 == 4) goto L17;
        if (r6 == 5) goto L15;
        return null;
    L15:
        return z11.b(as0.class);
    L17:
        return DEFAULT_INSTANCE;
    L21:
        return new zr0();
    L23:
        return new as0();
    }

    public final void b(String r3) {
        Objects.requireNonNull(r3);
        this.bitField0_ |= 1;
        this.eoid_ = r3;
    }

    public static as0 v() {
        return DEFAULT_INSTANCE;
    }

    public final String w() {
        return this.eoid_;
    }

    public final long x() {
        return this.timestampMs_;
    }
}
