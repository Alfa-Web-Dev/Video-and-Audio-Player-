package com.vungle.ads.internal.presenter;

import android.content.Context;
import android.os.Handler;
import android.webkit.WebView;
import com.vungle.ads.internal.model.m0;
import com.vungle.ads.internal.model.n3;
import java.util.LinkedHashMap;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.locks.ReentrantLock;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes6.dex */
public abstract class k0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final ReentrantLock f81155a = null;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final LinkedHashMap f81156b = null;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final AtomicBoolean f81157c = null;

    static {
        f81155a = new ReentrantLock();
        f81156b = new LinkedHashMap();
        f81157c = new AtomicBoolean(false);
    }

    public static final /* synthetic */ AtomicBoolean a() {
        return f81157c;
    }

    public static final /* synthetic */ LinkedHashMap b() {
        return f81156b;
    }

    public static void a(Context r11, m0 r12, n3 r13, String r14, com.vungle.ads.internal.model.j0 r15, com.vungle.ads.internal.load.f r16, Long r17) {
        Intrinsics.h(r11, "context");
        Intrinsics.h(r12, "adv");
        Intrinsics.h(r13, "placement");
        Intrinsics.h(r14, "templatePath");
        Intrinsics.h(r16, "delegate");
        ReentrantLock r10 = f81155a;
        r10.lock();
        boolean r3 = com.vungle.ads.internal.util.v.f81488a;     // Catch: Throwable -> L6
        StringBuilder r4 = new StringBuilder();     // Catch: Throwable -> L6
        r4.append("Preload webview start. Cache size: ");     // Catch: Throwable -> L6
        LinkedHashMap r5 = f81156b;     // Catch: Throwable -> L6
        r4.append(r5.size());     // Catch: Throwable -> L6
        com.vungle.ads.internal.util.u.a("WebViewManager", r4.toString());     // Catch: Throwable -> L6
        String r8 = r12.h();     // Catch: Throwable -> L6
        if (r5.containsKey(r8) == true) goto L8;
        Handler r6 = com.vungle.ads.internal.util.z.f81492a;     // Catch: Throwable -> L6
        com.vungle.ads.internal.util.z.a(new i0(r11, r12, r13, r16, r17, r14, r8, r15));     // Catch: Throwable -> L6
    L8:
        Unit r18 = Unit.f86163a;     // Catch: Throwable -> L6
        r10.unlock();
        return;
    L6:
        th = move-exception;
        r10.unlock();
        throw th;
    }

    public static WebView a(Context r4, String r5) {
        Intrinsics.h(r4, "context");
        ReentrantLock r3 = f81155a;
        r3.lock();
        LinkedHashMap r6 = f81156b;     // Catch: Throwable -> L7
        f0 r7 = (f0) r6.get(r5);     // Catch: Throwable -> L7
        if (r7 == null) goto L9;
        boolean r8 = com.vungle.ads.internal.util.v.f81488a;     // Catch: Throwable -> L7
        com.vungle.ads.internal.util.u.a("WebViewManager", "Reusing cached webview. Cache size: " + r6.size());     // Catch: Throwable -> L7
        WebView r9 = r7.a();     // Catch: Throwable -> L7
    L11:
        r3.unlock();
        return r9;
    L9:
        boolean r10 = com.vungle.ads.internal.util.v.f81488a;     // Catch: Throwable -> L7
        com.vungle.ads.internal.util.u.a("WebViewManager", "Creating new webview. Cache size: " + r6.size());     // Catch: Throwable -> L7
        r9 = new WebView(r4);     // Catch: Throwable -> L7
    L7:
        th = move-exception;
        r3.unlock();
        throw th;
    }

    public static void a(Context r3) {
        Intrinsics.h(r3, "context");
        if (f81157c.compareAndSet(false, true) == true) goto L6;
        boolean r4 = com.vungle.ads.internal.util.v.f81488a;
        com.vungle.ads.internal.util.u.a("WebViewManager", "Prewarm already done, skip");
        return;
    L6:
        Context r5 = r3.getApplicationContext();
        Handler r6 = com.vungle.ads.internal.util.z.f81492a;
        com.vungle.ads.internal.util.z.a(new j0(r5));
    }

    public static com.vungle.ads.internal.ui.x a(m0 r3, n3 r4, com.vungle.ads.internal.executor.j r5, com.vungle.ads.internal.platform.f r6) {
        Intrinsics.h(r3, "advertisement");
        Intrinsics.h(r4, "placement");
        Intrinsics.h(r5, "offloadExecutor");
        Intrinsics.h(r6, "platform");
        ReentrantLock r7 = f81155a;
        r7.lock();
        f0 r8 = (f0) f81156b.get(r3.h());     // Catch: Throwable -> L6
        if (r8 == null) goto L8;
        com.vungle.ads.internal.ui.x r9 = r8.b();     // Catch: Throwable -> L6
    L9:
        if (r9 != null) goto L11;
        r9 = new com.vungle.ads.internal.ui.x(r3, r4, r5, r6);     // Catch: Throwable -> L6
    L11:
        r7.unlock();
        return r9;
    L8:
        r9 = null;
    L6:
        th = move-exception;
        r7.unlock();
        throw th;
    }

    public static void a(String r3) {
        Intrinsics.h(r3, "key");
        ReentrantLock r4 = f81155a;
        r4.lock();
        f81156b.remove(r3);     // Catch: Throwable -> L6
        Unit r5 = Unit.f86163a;     // Catch: Throwable -> L6
        r4.unlock();
        return;
    L6:
        th = move-exception;
        r4.unlock();
        throw th;
    }
}
