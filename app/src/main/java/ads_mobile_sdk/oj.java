package ads_mobile_sdk;

import java.io.InputStream;
import java.util.Collections;
import java.util.Map;

/* JADX INFO: loaded from: classes.dex */
public final class oj extends z11 implements h02 {
    private static final oj DEFAULT_INSTANCE = null;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final int f11679c = 1;
    private vx1<String, i31> logs_;

    static {
        oj r3 = new oj();
        DEFAULT_INSTANCE = r3;
        z11.a(oj.class, r3);
    }

    public oj() {
        this.logs_ = vx1.b();
    }

    static /* bridge */ /* synthetic */ oj X() {
        return DEFAULT_INSTANCE;
    }

    public static oj a(InputStream r3) {
        return (oj) z11.a(DEFAULT_INSTANCE, r3);
    }

    static /* bridge */ /* synthetic */ vx1 v(oj r3) {
        return r3.logs_;
    }

    static /* bridge */ /* synthetic */ void w(oj r3, vx1 r4) {
        r3.logs_ = r4;
    }

    public static oj v() {
        return DEFAULT_INSTANCE;
    }

    @Override // ads_mobile_sdk.z11
    public final Object a(z11.d r3, Object r4, Object r5) {
        int r6 = mj.f10309a[r3.ordinal()];
        if (r6 == 1) goto L23;
        if (r6 == 2) goto L21;
        if (r6 != 3) goto L9;
        Object[] r7 = {"logs_", sx1.a(sd4.a.f14392k, "", sd4.a.f14394m, i31.v())};
        return z11.a(DEFAULT_INSTANCE, "\u0004\u0001\u0000\u0000\u0001\u0001\u0001\u0001\u0000\u0000\u00012", r7);
    L9:
        if (r6 == 4) goto L17;
        if (r6 == 5) goto L15;
        return null;
    L15:
        return z11.b(oj.class);
    L17:
        return DEFAULT_INSTANCE;
    L21:
        return new nj();
    L23:
        return new oj();
    }

    public final Map w() {
        return Collections.unmodifiableMap(this.logs_);
    }
}
