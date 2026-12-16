package ads_mobile_sdk;

import java.util.Objects;

/* JADX INFO: loaded from: classes.dex */
public final class sz2 extends z11 implements h02 {
    private static final sz2 DEFAULT_INSTANCE = null;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final int f14959c = 1;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final int f14960d = 2;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final int f14961e = 3;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final int f14962f = 4;
    private int activeExperimentIdsMemoizedSerializedSize;
    private rk1.c activeExperimentIds_;
    private int architecture_;
    private int bitField0_;
    private int metadataCase_;
    private Object metadata_;

    static {
        sz2 r3 = new sz2();
        DEFAULT_INSTANCE = r3;
        z11.a(sz2.class, r3);
    }

    public sz2() {
        this.metadataCase_ = 0;
        this.activeExperimentIdsMemoizedSerializedSize = -1;
        this.activeExperimentIds_ = z11.i();
    }

    public static qz2 A() {
        return (qz2) DEFAULT_INSTANCE.h();
    }

    static /* bridge */ /* synthetic */ sz2 X() {
        return DEFAULT_INSTANCE;
    }

    static /* bridge */ /* synthetic */ rk1.c v(sz2 r3) {
        return r3.activeExperimentIds_;
    }

    static /* bridge */ /* synthetic */ int w(sz2 r3) {
        return r3.bitField0_;
    }

    static /* bridge */ /* synthetic */ void x(sz2 r3, rk1.c r4) {
        r3.activeExperimentIds_ = r4;
    }

    static /* bridge */ /* synthetic */ void y(sz2 r3, int r4) {
        r3.architecture_ = r4;
    }

    static /* bridge */ /* synthetic */ void z(sz2 r3, int r4) {
        r3.bitField0_ = r4;
    }

    public final void a(tz2 r3) {
        Objects.requireNonNull(r3);
        this.metadata_ = r3;
        this.metadataCase_ = 1;
    }

    public static sz2 x() {
        return DEFAULT_INSTANCE;
    }

    public final rk1.c v() {
        return this.activeExperimentIds_;
    }

    public final to w() {
        to r3 = to.a(this.architecture_);
        if (r3 == null) goto L5;
        return r3;
    L5:
        return to.f15550b;
    }

    public final tz2 y() {
        if (this.metadataCase_ != 1) goto L7;
        return (tz2) this.metadata_;
    L7:
        return tz2.w();
    }

    public final qk2 z() {
        if (this.metadataCase_ != 2) goto L7;
        return (qk2) this.metadata_;
    L7:
        return qk2.v();
    }

    public final void a(qk2 r3) {
        Objects.requireNonNull(r3);
        this.metadata_ = r3;
        this.metadataCase_ = 2;
    }

    public static sz2 a(ev r3) {
        return (sz2) z11.a(DEFAULT_INSTANCE, r3);
    }

    public static sz2 a(byte[] r3, bt0 r4) {
        return (sz2) z11.a(DEFAULT_INSTANCE, r3, r4);
    }

    @Override // ads_mobile_sdk.z11
    public final Object a(z11.d r9, Object r10, Object r11) {
        int r12 = oz2.f11963a[r9.ordinal()];
        if (r12 == 1) goto L23;
        if (r12 == 2) goto L21;
        if (r12 != 3) goto L9;
        Object[] r13 = {"metadata_", "metadataCase_", "bitField0_", tz2.class, qk2.class, "architecture_", so.f14652a, "activeExperimentIds_"};
        return z11.a(DEFAULT_INSTANCE, "\u0004\u0004\u0001\u0001\u0001\u0004\u0004\u0000\u0001\u0000\u0001<\u0000\u0002<\u0000\u0003᠌\u0000\u0004'", r13);
    L9:
        if (r12 == 4) goto L17;
        if (r12 == 5) goto L15;
        return null;
    L15:
        return z11.b(sz2.class);
    L17:
        return DEFAULT_INSTANCE;
    L21:
        return new qz2();
    L23:
        return new sz2();
    }
}
