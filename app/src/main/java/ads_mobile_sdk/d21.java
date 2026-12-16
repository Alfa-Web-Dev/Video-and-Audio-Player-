package ads_mobile_sdk;

import android.app.Application;
import android.content.Context;
import android.content.SharedPreferences;
import android.webkit.WebSettings;
import com.google.android.libraries.ads.mobile.sdk.common.AdActivity;
import com.google.android.libraries.ads.mobile.sdk.initialization.InitializationConfig;
import java.util.concurrent.LinkedBlockingQueue;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;
import kotlin.time.Duration;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineScopeKt;
import kotlinx.coroutines.ExecutorsKt;

/* JADX INFO: loaded from: classes.dex */
public final class d21 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final /* synthetic */ d21 f2446a = null;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final vv1 f2447b = null;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static boolean f2448c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final AtomicBoolean f2449d = null;

    static {
        f2446a = new d21();
        f2447b = new vv1();
        f2449d = new AtomicBoolean(false);
    }

    public d21() {
    }

    public static final void a(Context r3) {
        SharedPreferences r4 = r3.getSharedPreferences("GoogleMobileAds", 0);
        int r5 = r4.getInt("early_webview_init_count", 0);
        if (r5 <= 0) goto L9;
        Intrinsics.e(r4);     // Catch: Throwable -> L6
        SharedPreferences.Editor r6 = r4.edit();     // Catch: Throwable -> L6
        r6.putInt("early_webview_init_count", r5 - 1);     // Catch: Throwable -> L6
        r6.apply();     // Catch: Throwable -> L6
        WebSettings.getDefaultUserAgent(r3);     // Catch: Throwable -> L6
        return;
    L10:
        return;
    }

    public static e21 a(Context r13, InitializationConfig r14, boolean r15) {
        Intrinsics.h(r13, "context");
        Intrinsics.h(AdActivity.class, "adActivityClass");
        Context r3 = r13.getApplicationContext();
        if ((r3 instanceof Application) == false) goto L25;
        if (r15 == true) goto L7;
    L9:
        f2448c = false;
        vv1 r16 = f2447b;
        b21 r4 = new b21(r13, r3);
        Intrinsics.h(r4, "block");
        monitor-enter(r16);
    L14:
        th = move-exception;
        throw th;
    L12:
        if (r16.f17118a != null) goto L16;
        r16.f17118a = r4.invoke();     // Catch: Throwable -> L14
    L16:
        Object r17 = r16.f17118a;     // Catch: Throwable -> L14
        if (r17 != null) goto L19;
        Intrinsics.y("backingField");     // Catch: Throwable -> L14
        r17 = Unit.f86163a;     // Catch: Throwable -> L14
    L19:
        monitor-exit(r16);
        e21 r18 = (e21) r17;
        ((yc1) ((vh0) r18).f16700d.get()).f18965a = r14;
        return r18;
    L7:
        if (f2449d.compareAndSet(false, true) == false) goto L9;
        int r19 = g10.f5233l;
        long r5 = Duration.f90994b.c();
        Intrinsics.h("WebView", "poolName");
        m14 r12 = new m14(null, "WebView");
        Intrinsics.h(r12, "threadFactory");
        ThreadPoolExecutor r6 = new ThreadPoolExecutor(1, 1, Duration.E(r5), TimeUnit.SECONDS, new LinkedBlockingQueue(), r12);
        Intrinsics.h(r6, "executorService");
        Intrinsics.h(r12, "threadFactory");
        Intrinsics.h(r6, "delegate");
        BuildersKt.d(CoroutineScopeKt.a(ExecutorsKt.c(new f10(r6))), null, null, new c21(r3, null), 3, null);
        goto L9
    L25:
        throw new IllegalArgumentException("The provided application context is not an instance of Application. The Google Mobile Ads SDK should not be used from contexts like BroadcastReceivers, only Services and Activities.");
    }

    public static e21 a() {
        if (f2448c == true) goto L7;
        return (e21) f2447b.a("MobileAds.initialize must be called before using the Google Mobile Ads SDK.");
    L7:
        throw new IllegalStateException("The Google Mobile Ads SDK is stopped. Please call MobileAds.initialize again.");
    }
}
