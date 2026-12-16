package ads_mobile_sdk;

import com.bytedance.sdk.component.pglcrypt.PglCryptUtils;
import com.google.android.libraries.ads.mobile.sdk.initialization.InitializationConfig;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes.dex */
public final class yc1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public volatile InitializationConfig f18965a;

    public yc1() {
    }

    public final InitializationConfig a() {
        InitializationConfig r3 = this.f18965a;
        if (r3 != null) goto L15;
        Intrinsics.h("InitializationConfig is requested but null. MobileAds.initialize() must be called first.", PglCryptUtils.KEY_MESSAGE);
        j21.b("InitializationConfig is requested but null. MobileAds.initialize() must be called first.", null);
        IllegalStateException r4 = new IllegalStateException("InitializationConfig is requested but null. MobileAds.initialize() must be called first.");
        r4.printStackTrace();
        cv r5 = bv.f1540a;
        if (r5 != cv.f2319b) goto L7;
        throw r4;
    L7:
        if (r5 != cv.f2320c) goto L9;
        throw r4;
    L9:
        if (r5 != cv.f2318a) goto L15;
        c24 r6 = a24.f97a;
        if (r6 == null) goto L15;
        ((i24) r6).a("InitializationConfig is requested but null. MobileAds.initialize() must be called first.", r4);
        return r3;
    L15:
        return r3;
    }
}
