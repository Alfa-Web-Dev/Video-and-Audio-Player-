package ads_mobile_sdk;

import java.io.InputStream;
import java.util.Objects;

/* JADX INFO: loaded from: classes.dex */
public final class vi3 extends z11 implements h02 {
    private static final vi3 DEFAULT_INSTANCE = null;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final int f16876c = 1;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final int f16877d = 2;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final int f16878e = 3;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final int f16879f = 4;
    private int bitField0_;
    private String cachedJseSdkCore_;
    private String cachedSdkCore_;
    private long jseLastUpdateTimeMs_;
    private long lastUpdateTimeMs_;

    static {
        vi3 r3 = new vi3();
        DEFAULT_INSTANCE = r3;
        z11.a(vi3.class, r3);
    }

    public vi3() {
        this.cachedSdkCore_ = "";
        this.cachedJseSdkCore_ = "";
    }

    static /* bridge */ /* synthetic */ vi3 X() {
        return DEFAULT_INSTANCE;
    }

    public static vi3 a(InputStream r3) {
        return (vi3) z11.a(DEFAULT_INSTANCE, r3);
    }

    static /* bridge */ /* synthetic */ int v(vi3 r3) {
        return r3.bitField0_;
    }

    static /* bridge */ /* synthetic */ void w(vi3 r3, int r4) {
        r3.bitField0_ = r4;
    }

    static /* bridge */ /* synthetic */ void x(vi3 r3, long r4) {
        r3.jseLastUpdateTimeMs_ = r4;
    }

    static /* bridge */ /* synthetic */ void y(vi3 r3, long r4) {
        r3.lastUpdateTimeMs_ = r4;
    }

    public final void b(String r3) {
        Objects.requireNonNull(r3);
        this.bitField0_ |= 4;
        this.cachedJseSdkCore_ = r3;
    }

    public final void c(String r3) {
        Objects.requireNonNull(r3);
        this.bitField0_ |= 1;
        this.cachedSdkCore_ = r3;
    }

    public final long z() {
        return this.lastUpdateTimeMs_;
    }

    public static vi3 x() {
        return DEFAULT_INSTANCE;
    }

    @Override // ads_mobile_sdk.z11
    public final Object a(z11.d r3, Object r4, Object r5) {
        int r6 = ti3.f15401a[r3.ordinal()];
        if (r6 == 1) goto L23;
        if (r6 == 2) goto L21;
        if (r6 != 3) goto L9;
        vi3 r7 = DEFAULT_INSTANCE;
        return z11.a(r7, "\u0004\u0004\u0000\u0001\u0001\u0004\u0004\u0000\u0000\u0000\u0001ለ\u0000\u0002ဂ\u0001\u0003ለ\u0002\u0004ဂ\u0003", new Object[]{"bitField0_", "cachedSdkCore_", "lastUpdateTimeMs_", "cachedJseSdkCore_", "jseLastUpdateTimeMs_"});
    L9:
        if (r6 == 4) goto L17;
        if (r6 == 5) goto L15;
        return null;
    L15:
        return z11.b(vi3.class);
    L17:
        return DEFAULT_INSTANCE;
    L21:
        return new ui3();
    L23:
        return new vi3();
    }

    public final String v() {
        return this.cachedJseSdkCore_;
    }

    public final String w() {
        return this.cachedSdkCore_;
    }

    public final long y() {
        return this.jseLastUpdateTimeMs_;
    }
}
