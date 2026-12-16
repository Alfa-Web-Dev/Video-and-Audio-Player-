package com.vungle.ads.internal.util;

import android.app.Activity;
import android.content.Context;
import android.content.ContextWrapper;
import android.graphics.Bitmap;
import android.graphics.Rect;
import android.os.Build;
import android.os.Handler;
import android.os.Looper;
import android.view.Window;
import android.webkit.WebView;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.Pair;
import kotlin.internal.ProgressionUtilKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes6.dex */
public final class j {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public volatile Function2 f81469a;

    public j() {
    }

    public static final /* synthetic */ void a(j r3, Window r4, Rect r5, Bitmap r6, Function1 r7) {
        r3.getClass();
        a(r4, r5, r6, r7);
    }

    public static final /* synthetic */ void b(j r3) {
        r3.f81469a = null;
    }

    public static final /* synthetic */ Function2 a(j r3) {
        return r3.f81469a;
    }

    public final void a(WebView r8, int r9, com.vungle.ads.internal.ui.q r10) {
        Intrinsics.h(r10, "callback");
        this.f81469a = r10;
        if (r8 != null) goto L9;
        boolean r11 = v.f81488a;
        u.c("BlackScreenDetector", "Black screen detection failed: View not available");
        Function2 r12 = this.f81469a;
        if (r12 == null) goto L7;
        r12.invoke(-1, "View not available");
    L7:
        this.f81469a = null;
        return;
    L9:
        i r6 = new i(r8, this, r9);
        Intrinsics.h(r8, "view");
        Intrinsics.h(r6, "onComplete");
        if (this.f81469a != null) goto L13;
        return;
    L13:
        if (Build.VERSION.SDK_INT < 26) goto L30;
        Context r13 = r8.getContext();
    L16:
        if ((r13 instanceof ContextWrapper) == false) goto L21;
        if ((r13 instanceof Activity) == true) goto L19;
        r13 = ((ContextWrapper) r13).getBaseContext();
        goto L16
    L19:
        Activity r14 = (Activity) r13;
    L22:
        if (r14 == null) goto L24;
        Window r5 = r14.getWindow();
    L25:
        if (r5 != null) goto L28;
        boolean r15 = v.f81488a;
        u.c("BlackScreenDetector", "Activity/Window not found for PixelCopy");
        r6.invoke(null);
        return;
    L28:
        Context r16 = r8.getContext();
        Intrinsics.g(r16, "view.context");
        Lazy r3 = LazyKt.a(LazyThreadSafetyMode.f86117a, new f(r16));
        Handler r17 = z.f81492a;
        z.a(new g(r8, r3, this, r5, r6));
        return;
    L24:
        r5 = null;
        goto L25
    L21:
        r14 = null;
        goto L22
    L30:
        Handler r18 = z.f81492a;
        z.a(new e(r8, r6));
    }

    public static final com.vungle.ads.internal.executor.a a(Lazy r3) {
        return (com.vungle.ads.internal.executor.a) r3.getValue();
    }

    public static void a(Window r3, Rect r4, final Bitmap r5, final Function1 r6) {
        androidx.test.core.view.m.a(r3, r4, r5, new q2.f(r6, r5), new Handler(Looper.getMainLooper()));     // Catch: Throwable -> L4
        return;
    L4:
        th = move-exception;
        boolean r7 = v.f81488a;
        u.a("BlackScreenDetector", "PixelCopy request failed", th);
        r5.recycle();
        r6.invoke(null);
    }

    public static final void a(Function1 r3, Bitmap r4, int r5) {
        Intrinsics.h(r3, "$onComplete");
        Intrinsics.h(r4, "$bitmap");
        if (r5 != 0) goto L6;
        r3.invoke(r4);
        return;
    L6:
        boolean r6 = v.f81488a;
        u.c("BlackScreenDetector", "PixelCopy failed: " + r5);
        r4.recycle();
        r3.invoke(null);
    }

    public static Pair a(Bitmap r7, int r8) {
        if (r7 == null) goto L10;
        int r9 = a(r7, 0.1d, r8, 0.5d);
        if (r9 != (-1)) goto L7;
        String r10 = "Internal calculation error";
    L9:
        return new Pair(Integer.valueOf(r9), r10);
    L7:
        r10 = "";
        goto L9
    L10:
        boolean r11 = v.f81488a;
        u.c("BlackScreenDetector", "Black screen detection failed: Snapshot capture failure");
        return new Pair(-1, "Snapshot capture failure");
    }

    public static int a(Bitmap r12, double r13, int r15, double r16) {
        int r3 = r12.getWidth();
        int r4 = r12.getHeight();
        int r8 = (int) (((double) r3) * r13);
        int r9 = (int) (((double) r4) * r13);
        int r7 = r3 - (r8 * 2);
        int r11 = r4 - (r9 * 2);
        if (r7 <= 0) goto L33;
        if (r11 <= 0) goto L33;
        long r5 = ((long) r7) * ((long) r11);
        if (r5 > 2147483647L) goto L9;
        int r14 = (int) r5;
        int[] r6 = new int[r14];
        r12.getPixels(r6, 0, r7, r8, r9, r7, r11);
        int r17 = r14 - 1;
        if (r15 <= 0) goto L32;
        int r18 = ProgressionUtilKt.c(0, r17, r15);
        if (r18 < 0) goto L27;
        int r10 = 0;
        int r19 = 0;
        int r20 = 0;
    L18:
        r19 = r19 + 1;
        int r21 = r6[r10];
        int r22 = (r21 >> 24) & 255;
        int r23 = (r21 >> 16) & 255;
        int r24 = (r21 >> 8) & 255;
        int r25 = r21 & 255;
        if (r22 > 0) goto L21;
    L25:
        if (r10 == r18) goto L28;
        r10 = r10 + r15;
    L28:
        if (r19 > 0) goto L30;
        return 0;
    L30:
        return (int) ((((long) r20) * ((long) 100)) / ((long) r19));
    L21:
        if (r23 >= 10) goto L25;
        if (r24 >= 10) goto L25;
        if (r25 >= 10) goto L25;
        r20 = r20 + 1;
        goto L25
    L27:
        r19 = 0;
        r20 = 0;
        goto L28
    L32:
        throw new IllegalArgumentException("Step must be positive, was: " + r15 + '.');
    L9:
        if (r13 < r16) goto L12;
        return -1;
    L12:
        return a(r12, r13 * ((double) 2), r15, r16);
    L33:
        return -1;
    }
}
