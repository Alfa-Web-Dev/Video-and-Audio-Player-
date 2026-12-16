package ads_mobile_sdk;

import java.util.Objects;

/* JADX INFO: loaded from: classes.dex */
public final class sw1 extends z11 implements h02 {
    private static final sw1 DEFAULT_INSTANCE = null;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final int f14889c = 1;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final int f14890d = 2;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final int f14891e = 3;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final int f14892f = 4;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final int f14893g = 5;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final int f14894h = 6;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static final int f14895i = 7;
    private int bitField0_;
    private String debugInfo_;
    private long eventCount_;
    private long eventId_;
    private String exceptionName_;
    private long runtimeMs_;
    private String stackTrace_;
    private int status_;

    static {
        sw1 r3 = new sw1();
        DEFAULT_INSTANCE = r3;
        z11.a(sw1.class, r3);
    }

    public sw1() {
        this.exceptionName_ = "";
        this.stackTrace_ = "";
        this.debugInfo_ = "";
    }

    static /* bridge */ /* synthetic */ void A(sw1 r3, int r4) {
        r3.status_ = r4;
    }

    static /* bridge */ /* synthetic */ sw1 X() {
        return DEFAULT_INSTANCE;
    }

    static /* bridge */ /* synthetic */ int v(sw1 r3) {
        return r3.bitField0_;
    }

    static /* bridge */ /* synthetic */ void w(sw1 r3, int r4) {
        r3.bitField0_ = r4;
    }

    static /* bridge */ /* synthetic */ void x(sw1 r3, long r4) {
        r3.eventCount_ = r4;
    }

    static /* bridge */ /* synthetic */ void y(sw1 r3, long r4) {
        r3.eventId_ = r4;
    }

    static /* bridge */ /* synthetic */ void z(sw1 r3, long r4) {
        r3.runtimeMs_ = r4;
    }

    @Override // ads_mobile_sdk.z11
    public final Object a(z11.d r10, Object r11, Object r12) {
        int r13 = qw1.f13364a[r10.ordinal()];
        if (r13 == 1) goto L23;
        if (r13 == 2) goto L21;
        if (r13 != 3) goto L9;
        Object[] r14 = {"bitField0_", "eventId_", "runtimeMs_", "status_", aw3.f772a, "exceptionName_", "stackTrace_", "eventCount_", "debugInfo_"};
        return z11.a(DEFAULT_INSTANCE, "\u0004\u0007\u0000\u0001\u0001\u0007\u0007\u0000\u0000\u0000\u0001ဂ\u0000\u0002ဂ\u0001\u0003᠌\u0002\u0004ဈ\u0003\u0005ဈ\u0004\u0006ဂ\u0005\u0007ဈ\u0006", r14);
    L9:
        if (r13 == 4) goto L17;
        if (r13 == 5) goto L15;
        return null;
    L15:
        return z11.b(sw1.class);
    L17:
        return DEFAULT_INSTANCE;
    L21:
        return new rw1();
    L23:
        return new sw1();
    }

    public final void b(String r3) {
        Objects.requireNonNull(r3);
        this.bitField0_ |= 64;
        this.debugInfo_ = r3;
    }

    public final void c(String r3) {
        this.bitField0_ |= 8;
        this.exceptionName_ = r3;
    }

    public final void d(String r3) {
        Objects.requireNonNull(r3);
        this.bitField0_ |= 16;
        this.stackTrace_ = r3;
    }

    public static rw1 v() {
        return (rw1) DEFAULT_INSTANCE.h();
    }
}
