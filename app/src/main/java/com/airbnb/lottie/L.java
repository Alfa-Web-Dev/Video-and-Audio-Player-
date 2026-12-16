package com.airbnb.lottie;

import android.content.Context;
import androidx.annotation.RestrictTo;
import com.airbnb.lottie.configurations.reducemotion.ReducedMotionOption;
import com.airbnb.lottie.configurations.reducemotion.SystemReducedMotionOption;
import com.airbnb.lottie.network.DefaultLottieNetworkFetcher;
import com.airbnb.lottie.network.LottieNetworkCacheProvider;
import com.airbnb.lottie.network.LottieNetworkFetcher;
import com.airbnb.lottie.network.NetworkCache;
import com.airbnb.lottie.network.NetworkFetcher;
import com.airbnb.lottie.utils.LottieTrace;
import java.io.File;

/* JADX INFO: loaded from: classes2.dex */
@RestrictTo({RestrictTo.Scope.LIBRARY})
public class L {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static boolean f22370a = false;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static boolean f22371b = false;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static boolean f22372c = true;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static boolean f22373d = true;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static AsyncUpdates f22374e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private static LottieNetworkFetcher f22375f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private static LottieNetworkCacheProvider f22376g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private static volatile NetworkFetcher f22377h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private static volatile NetworkCache f22378i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private static ThreadLocal f22379j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private static ReducedMotionOption f22380k;

    static {
        f22374e = AsyncUpdates.f22366a;
        f22380k = new SystemReducedMotionOption();
    }

    public static /* synthetic */ File a(Context r3) {
        return new File(r3.getCacheDir(), "lottie_network_cache");
    }

    public static void b(String r3) {
        if (f22371b == true) goto L5;
        return;
    L5:
        g().a(r3);
    }

    public static float c(String r3) {
        if (f22371b == true) goto L7;
        return 0.0f;
    L7:
        return g().b(r3);
    }

    public static AsyncUpdates d() {
        return f22374e;
    }

    public static boolean e() {
        return f22373d;
    }

    public static ReducedMotionOption f() {
        return f22380k;
    }

    private static LottieTrace g() {
        LottieTrace r3 = (LottieTrace) f22379j.get();
        if (r3 != null) goto L6;
        LottieTrace r4 = new LottieTrace();
        f22379j.set(r4);
        return r4;
    L6:
        return r3;
    }

    public static boolean h() {
        return f22371b;
    }

    public static NetworkCache i(Context r3) {
        if (f22372c == true) goto L6;
        return null;
    L6:
        final Context r4 = r3.getApplicationContext();
        NetworkCache r5 = f22378i;
        if (r5 == null) goto L9;
        return r5;
    L9:
        monitor-enter(NetworkCache.class);
        NetworkCache r6 = f22378i;     // Catch: Throwable -> L17
        if (r6 != null) goto L19;
        LottieNetworkCacheProvider r7 = f22376g;     // Catch: Throwable -> L17
        if (r7 != null) goto L16;
        r7 = new a(r4);     // Catch: Throwable -> L17
    L16:
        r6 = new NetworkCache(r7);     // Catch: Throwable -> L17
        f22378i = r6;     // Catch: Throwable -> L17
    L19:
        monitor-exit(NetworkCache.class);     // Catch: Throwable -> L17
        return r6;
    L17:
        th = move-exception;
        throw th;
    }

    public static NetworkFetcher j(Context r3) {
        NetworkFetcher r4 = f22377h;
        if (r4 == null) goto L5;
        return r4;
    L5:
        monitor-enter(NetworkFetcher.class);
        NetworkFetcher r5 = f22377h;     // Catch: Throwable -> L13
        if (r5 != null) goto L15;
        NetworkCache r6 = i(r3);     // Catch: Throwable -> L13
        LottieNetworkFetcher r7 = f22375f;     // Catch: Throwable -> L13
        if (r7 != null) goto L12;
        r7 = new DefaultLottieNetworkFetcher();     // Catch: Throwable -> L13
    L12:
        r5 = new NetworkFetcher(r6, r7);     // Catch: Throwable -> L13
        f22377h = r5;     // Catch: Throwable -> L13
    L15:
        monitor-exit(NetworkFetcher.class);     // Catch: Throwable -> L13
        return r5;
    L13:
        th = move-exception;
        throw th;
    }
}
