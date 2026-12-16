package ads_mobile_sdk;

import java.io.InputStream;
import java.util.Collections;
import java.util.Map;

/* JADX INFO: loaded from: classes.dex */
public final class h8 extends z11 implements h02 {
    private static final h8 DEFAULT_INSTANCE = null;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final int f6009c = 1;
    private vx1<String, b7> queryIdToAdQualityDataMap_;

    static {
        h8 r3 = new h8();
        DEFAULT_INSTANCE = r3;
        z11.a(h8.class, r3);
    }

    public h8() {
        this.queryIdToAdQualityDataMap_ = vx1.b();
    }

    static /* bridge */ /* synthetic */ h8 X() {
        return DEFAULT_INSTANCE;
    }

    public static h8 a(InputStream r3) {
        return (h8) z11.a(DEFAULT_INSTANCE, r3);
    }

    static /* bridge */ /* synthetic */ vx1 v(h8 r3) {
        return r3.queryIdToAdQualityDataMap_;
    }

    static /* bridge */ /* synthetic */ void w(h8 r3, vx1 r4) {
        r3.queryIdToAdQualityDataMap_ = r4;
    }

    public final Map x() {
        return Collections.unmodifiableMap(this.queryIdToAdQualityDataMap_);
    }

    public static h8 v() {
        return DEFAULT_INSTANCE;
    }

    @Override // ads_mobile_sdk.z11
    public final Object a(z11.d r3, Object r4, Object r5) {
        int r6 = f8.f4384a[r3.ordinal()];
        if (r6 == 1) goto L23;
        if (r6 == 2) goto L21;
        if (r6 != 3) goto L9;
        Object[] r7 = {"queryIdToAdQualityDataMap_", sx1.a(sd4.a.f14392k, "", sd4.a.f14394m, b7.A())};
        return z11.a(DEFAULT_INSTANCE, "\u0004\u0001\u0000\u0000\u0001\u0001\u0001\u0001\u0000\u0000\u00012", r7);
    L9:
        if (r6 == 4) goto L17;
        if (r6 == 5) goto L15;
        return null;
    L15:
        return z11.b(h8.class);
    L17:
        return DEFAULT_INSTANCE;
    L21:
        return new g8();
    L23:
        return new h8();
    }

    public final int w() {
        return this.queryIdToAdQualityDataMap_.size();
    }
}
