package ads_mobile_sdk;

import java.util.Objects;

/* JADX INFO: loaded from: classes.dex */
public final class q9 extends z11 implements h02 {
    private static final q9 DEFAULT_INSTANCE = null;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final int f12921c = 1;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final int f12922d = 2;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final int f12923e = 3;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final int f12924f = 4;
    private int bitField0_;
    private String checksum_;
    private long createTimeMs_;
    private String filename_;
    private int status_;

    static {
        q9 r3 = new q9();
        DEFAULT_INSTANCE = r3;
        z11.a(q9.class, r3);
    }

    public q9() {
        this.filename_ = "";
        this.checksum_ = "";
    }

    static /* bridge */ /* synthetic */ q9 X() {
        return DEFAULT_INSTANCE;
    }

    static /* bridge */ /* synthetic */ int v(q9 r3) {
        return r3.bitField0_;
    }

    static /* bridge */ /* synthetic */ void w(q9 r3, int r4) {
        r3.bitField0_ = r4;
    }

    static /* bridge */ /* synthetic */ void x(q9 r3, long r4) {
        r3.createTimeMs_ = r4;
    }

    static /* bridge */ /* synthetic */ void y(q9 r3, int r4) {
        r3.status_ = r4;
    }

    public static p9 z() {
        return (p9) DEFAULT_INSTANCE.h();
    }

    @Override // ads_mobile_sdk.z11
    public final Object a(z11.d r3, Object r4, Object r5) {
        int r6 = n9.f10694a[r3.ordinal()];
        if (r6 == 1) goto L23;
        if (r6 == 2) goto L21;
        if (r6 != 3) goto L9;
        q9 r7 = DEFAULT_INSTANCE;
        return z11.a(r7, "\u0004\u0004\u0000\u0001\u0001\u0004\u0004\u0000\u0000\u0000\u0001ለ\u0000\u0002ဂ\u0001\u0003ለ\u0002\u0004ဌ\u0003", new Object[]{"bitField0_", "filename_", "createTimeMs_", "checksum_", "status_"});
    L9:
        if (r6 == 4) goto L17;
        if (r6 == 5) goto L15;
        return null;
    L15:
        return z11.b(q9.class);
    L17:
        return DEFAULT_INSTANCE;
    L21:
        return new p9();
    L23:
        return new q9();
    }

    public final void b(String r3) {
        Objects.requireNonNull(r3);
        this.bitField0_ |= 4;
        this.checksum_ = r3;
    }

    public final void c(String r3) {
        Objects.requireNonNull(r3);
        this.bitField0_ |= 1;
        this.filename_ = r3;
    }

    public final String v() {
        return this.checksum_;
    }

    public final long w() {
        return this.createTimeMs_;
    }

    public final String x() {
        return this.filename_;
    }

    public final o9 y() {
        int r3 = this.status_;
        if (r3 != 0) goto L5;
        o9 r4 = o9.f11482b;
    L12:
        if (r4 == null) goto L14;
        return r4;
    L14:
        return o9.f11485e;
    L5:
        if (r3 != 1) goto L7;
        r4 = o9.f11483c;
        goto L12
    L7:
        if (r3 == 2) goto L9;
        r4 = null;
        goto L12
    L9:
        r4 = o9.f11484d;
        goto L12
    }
}
