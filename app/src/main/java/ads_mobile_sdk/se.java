package ads_mobile_sdk;

import java.util.Objects;

/* JADX INFO: loaded from: classes.dex */
public final class se extends z11 implements h02 {
    private static final se DEFAULT_INSTANCE = null;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final int f14416c = 1;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final int f14417d = 2;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final int f14418e = 3;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final int f14419f = 4;
    private int errorCode_;
    private String errorDomain_;
    private int status_;
    private String thirdPartySdkVersion_;

    static {
        se r3 = new se();
        DEFAULT_INSTANCE = r3;
        z11.a(se.class, r3);
    }

    public se() {
        this.errorDomain_ = "";
        this.thirdPartySdkVersion_ = "";
    }

    static /* bridge */ /* synthetic */ se X() {
        return DEFAULT_INSTANCE;
    }

    static /* bridge */ /* synthetic */ void v(se r3, int r4) {
        r3.errorCode_ = r4;
    }

    static /* bridge */ /* synthetic */ void w(se r3, int r4) {
        r3.status_ = r4;
    }

    @Override // ads_mobile_sdk.z11
    public final Object a(z11.d r3, Object r4, Object r5) {
        int r6 = qe.f13002a[r3.ordinal()];
        if (r6 == 1) goto L23;
        if (r6 == 2) goto L21;
        if (r6 != 3) goto L9;
        se r7 = DEFAULT_INSTANCE;
        return z11.a(r7, "\u0004\u0004\u0000\u0000\u0001\u0004\u0004\u0000\u0000\u0000\u0001\f\u0002Ȉ\u0003\u0004\u0004Ȉ", new Object[]{"status_", "errorDomain_", "errorCode_", "thirdPartySdkVersion_"});
    L9:
        if (r6 == 4) goto L17;
        if (r6 == 5) goto L15;
        return null;
    L15:
        return z11.b(se.class);
    L17:
        return DEFAULT_INSTANCE;
    L21:
        return new re();
    L23:
        return new se();
    }

    public final void b(String r3) {
        Objects.requireNonNull(r3);
        this.errorDomain_ = r3;
    }

    public final void c(String r3) {
        this.thirdPartySdkVersion_ = r3;
    }

    public static re v() {
        return (re) DEFAULT_INSTANCE.h();
    }
}
