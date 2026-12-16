package ads_mobile_sdk;

import java.io.InputStream;
import java.util.Collections;
import java.util.Map;
import java.util.Objects;

/* JADX INFO: loaded from: classes.dex */
public final class r1 extends z11 implements h02 {
    private static final r1 DEFAULT_INSTANCE = null;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final int f13458c = 1;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final int f13459d = 2;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final int f13460e = 3;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final int f13461f = 4;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final int f13462g = 5;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final int f13463h = 6;
    private int androidApiVersion_;
    private int bitField0_;
    private String consentStringHash_;
    private String deviceModel_;
    private String packageName_;
    private vx1<String, vz0> pools_;
    private long versionCode_;

    static {
        r1 r3 = new r1();
        DEFAULT_INSTANCE = r3;
        z11.a(r1.class, r3);
    }

    public r1() {
        this.pools_ = vx1.b();
        this.packageName_ = "";
        this.deviceModel_ = "";
        this.consentStringHash_ = "";
    }

    static /* bridge */ /* synthetic */ void A(r1 r3, long r4) {
        r3.versionCode_ = r4;
    }

    static /* bridge */ /* synthetic */ r1 X() {
        return DEFAULT_INSTANCE;
    }

    public static r1 a(InputStream r3) {
        return (r1) z11.a(DEFAULT_INSTANCE, r3);
    }

    static /* bridge */ /* synthetic */ int v(r1 r3) {
        return r3.bitField0_;
    }

    static /* bridge */ /* synthetic */ vx1 w(r1 r3) {
        return r3.pools_;
    }

    static /* bridge */ /* synthetic */ void x(r1 r3, int r4) {
        r3.androidApiVersion_ = r4;
    }

    static /* bridge */ /* synthetic */ void y(r1 r3, int r4) {
        r3.bitField0_ = r4;
    }

    static /* bridge */ /* synthetic */ void z(r1 r3, vx1 r4) {
        r3.pools_ = r4;
    }

    public final long B() {
        return this.versionCode_;
    }

    public final void b(String r3) {
        Objects.requireNonNull(r3);
        this.bitField0_ |= 16;
        this.consentStringHash_ = r3;
    }

    public final void c(String r3) {
        Objects.requireNonNull(r3);
        this.bitField0_ |= 4;
        this.deviceModel_ = r3;
    }

    public final void d(String r3) {
        Objects.requireNonNull(r3);
        this.bitField0_ |= 1;
        this.packageName_ = r3;
    }

    public static r1 x() {
        return DEFAULT_INSTANCE;
    }

    public final Map A() {
        return Collections.unmodifiableMap(this.pools_);
    }

    @Override // ads_mobile_sdk.z11
    public final Object a(z11.d r10, Object r11, Object r12) {
        int r13 = p1.f12005a[r10.ordinal()];
        if (r13 == 1) goto L23;
        if (r13 == 2) goto L21;
        if (r13 != 3) goto L9;
        Object[] r14 = {"bitField0_", "pools_", sx1.a(sd4.a.f14392k, "", sd4.a.f14394m, vz0.w()), "packageName_", "versionCode_", "deviceModel_", "androidApiVersion_", "consentStringHash_"};
        return z11.a(DEFAULT_INSTANCE, "\u0004\u0006\u0000\u0001\u0001\u0006\u0006\u0001\u0000\u0000\u00012\u0002ለ\u0000\u0003ဂ\u0001\u0004ለ\u0002\u0005င\u0003\u0006ለ\u0004", r14);
    L9:
        if (r13 == 4) goto L17;
        if (r13 == 5) goto L15;
        return null;
    L15:
        return z11.b(r1.class);
    L17:
        return DEFAULT_INSTANCE;
    L21:
        return new q1();
    L23:
        return new r1();
    }

    public final int v() {
        return this.androidApiVersion_;
    }

    public final String w() {
        return this.consentStringHash_;
    }

    public final String y() {
        return this.deviceModel_;
    }

    public final String z() {
        return this.packageName_;
    }
}
