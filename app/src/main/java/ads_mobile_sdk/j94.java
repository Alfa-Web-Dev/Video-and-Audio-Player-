package ads_mobile_sdk;

import androidx.webkit.WebViewFeature;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes.dex */
public abstract class j94 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final AtomicBoolean f7640a = null;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final AtomicBoolean f7641b = null;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final AtomicBoolean f7642c = null;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final AtomicBoolean f7643d = null;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final AtomicBoolean f7644e = null;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final AtomicBoolean f7645f = null;

    static {
        f7640a = new AtomicBoolean(false);
        f7641b = new AtomicBoolean(true);
        f7642c = new AtomicBoolean(true);
        f7643d = new AtomicBoolean(true);
        f7644e = new AtomicBoolean(true);
        f7645f = new AtomicBoolean(true);
    }

    public static boolean a(aa4 r3) {
        Intrinsics.h(r3, "featureWrapper");
        if (f7641b.get() == true) goto L9;
        return false;
    L9:
        r3.getClass();     // Catch: Throwable -> L7
        Intrinsics.h(WebViewFeature.ADD_QUIC_HINTS_V1, "feature");     // Catch: Throwable -> L7
        return WebViewFeature.isFeatureSupported(WebViewFeature.ADD_QUIC_HINTS_V1);
    L7:
        f7641b.set(false);
        return false;
    }

    public static boolean b(aa4 r3) {
        Intrinsics.h(r3, "featureWrapper");
        if (f7644e.get() == true) goto L9;
        return false;
    L9:
        r3.getClass();     // Catch: Throwable -> L7
        Intrinsics.h(WebViewFeature.PRERENDER_WITH_URL, "feature");     // Catch: Throwable -> L7
        return WebViewFeature.isFeatureSupported(WebViewFeature.PRERENDER_WITH_URL);
    L7:
        f7644e.set(false);
        return false;
    }

    public static boolean c(aa4 r3) {
        Intrinsics.h(r3, "featureWrapper");
        if (f7643d.get() == true) goto L9;
        return false;
    L9:
        r3.getClass();     // Catch: Throwable -> L7
        Intrinsics.h(WebViewFeature.PROFILE_URL_PREFETCH, "feature");     // Catch: Throwable -> L7
        return WebViewFeature.isFeatureSupported(WebViewFeature.PROFILE_URL_PREFETCH);
    L7:
        f7643d.set(false);
        return false;
    }
}
