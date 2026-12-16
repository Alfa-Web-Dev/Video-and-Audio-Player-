package com.inmobi.media;

import android.app.Activity;
import android.app.Application;
import android.content.Context;
import android.webkit.WebSettings;
import java.io.File;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.CoroutineScopeKt;
import kotlinx.coroutines.ExecutorsKt;
import org.jaudiotagger.tag.id3.AbstractID3v1Tag;

/* JADX INFO: loaded from: classes5.dex */
public abstract class Ji {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static Context f46860a = null;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static String f46861b = "";

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static String f46862c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final AtomicBoolean f46863d = null;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final Lazy f46864e = null;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static boolean f46865f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final ExecutorService f46866g = null;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final CoroutineScope f46867h = null;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static int f46868i;

    static {
        String r3 = Ji.class.getSimpleName();
        f46863d = new AtomicBoolean();
        f46864e = LazyKt.b(new i0.e2());
        Intrinsics.g(r3, AbstractID3v1Tag.TAG);
        Intrinsics.h(r3, "name");
        ExecutorService r4 = Executors.newSingleThreadExecutor(new B9(r3, false));
        f46866g = r4;
        Intrinsics.g(r4, "COMPONENT_SERVICE");
        f46867h = CoroutineScopeKt.a(ExecutorsKt.c(r4));
    }

    public static final C3360xc a() {
        return new C3360xc();
    }

    public static String b(Context r4) {
        String r3 = "";
        if (r4 != null) goto L27;
        Context r5 = null;
    L8:
        String r6 = WebSettings.getDefaultUserAgent(r5);     // Catch: Exception -> L5
        Intrinsics.e(r6);     // Catch: Exception -> L5
        return r6;
    L5:
        e = move-exception;
    L14:
        e = move-exception;
        Intrinsics.g("Ji", AbstractID3v1Tag.TAG);
        e.getMessage();
        Lazy r7 = P9.f47230a;
        P9.a(new L2(e));
        String r8 = System.getProperty("http.agent");     // Catch: Exception -> L24
        if (r8 == null) goto L22;
        r3 = r8;
    L22:
        Intrinsics.g("Ji", AbstractID3v1Tag.TAG);     // Catch: Exception -> L24
    L26:
        return r3;
    L24:
        e = move-exception;
        Intrinsics.g("Ji", AbstractID3v1Tag.TAG);
        e.getMessage();
        Intrinsics.g("Ji", AbstractID3v1Tag.TAG);
        Lazy r9 = P9.f47230a;
        AbstractC2984i9.a(e);
    L12:
        e = move-exception;
        Intrinsics.g("Ji", AbstractID3v1Tag.TAG);
        e.getMessage();
        goto L26
    L11:
        throw new Zk(e.getMessage());     // Catch: Exception -> L12 Zk -> L14
    L27:
        r5 = r4.getApplicationContext();     // Catch: Exception -> L5
        goto L8
    }

    public static boolean c(Context r3) {
        return true;
    }

    public static final boolean d() {
        if (f46868i != 2) goto L6;
        return true;
    L6:
        return false;
    }

    public static void a(Context r3) {
        Intrinsics.h(r3, "context");
    L9:
        e = move-exception;
        Intrinsics.g("Ji", AbstractID3v1Tag.TAG);
        e.getMessage();
        return;
    L4:
        if (r3 == null) goto L6;
        File r4 = r3.getFilesDir();     // Catch: Exception -> L9
    L7:
        T6.a(new File(r4, "im_cached_content"));     // Catch: Exception -> L9
        return;
    L6:
        r4 = null;
        goto L7
    }

    public static final String c() {
        if (f46861b.length() != 0) goto L6;
        f46861b = b(f46860a);
    L6:
        return f46861b;
    }

    public static final void a(Context r3, Application.ActivityLifecycleCallbacks r4) {
        Intrinsics.h(r4, "lifecycleCallbacks");
        if ((r3 instanceof Activity) == true) goto L5;
        return;
    L5:
        Activity r5 = (Activity) r3;
        r5.getApplication().unregisterActivityLifecycleCallbacks(r4);
        r5.getApplication().registerActivityLifecycleCallbacks(r4);
    }

    public static String b() {
        Context r3 = f46860a;
        if (r3 == null) goto L6;
        ConcurrentHashMap r4 = Ea.f46485b;
        Ea r5 = Da.a(r3, "coppa_store");
        Intrinsics.h("im_accid", "key");
        return r5.f46486a.getString("im_accid", null);
    L6:
        return null;
    }
}
