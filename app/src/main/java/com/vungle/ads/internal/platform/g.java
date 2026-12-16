package com.vungle.ads.internal.platform;

import android.content.Context;
import android.webkit.WebSettings;
import android.webkit.WebView;
import androidx.core.util.Consumer;
import com.vungle.ads.internal.model.j0;
import com.vungle.ads.internal.util.u;
import com.vungle.ads.internal.util.v;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes6.dex */
public abstract class g {
    public static void a(Context r3, Consumer r4) {
        Intrinsics.h(r3, "context");
        Intrinsics.h(r4, "consumer");
        Result.Companion r5 = Result.f86128b;     // Catch: Throwable -> L5
        Object r6 = Result.b(WebSettings.getDefaultUserAgent(r3));     // Catch: Throwable -> L5
    L8:
        if (Result.i(r6) == false) goto L10;
        r4.accept((String) r6);
    L10:
        Throwable r7 = Result.f(r6);
        if (r7 == null) goto L16;
        boolean r8 = v.f81488a;
        u.a("WebViewUtil", "Failed to get user agent", r7);
        r4.accept(null);
        return;
    L16:
        return;
    L5:
        th = move-exception;
        Result.Companion r9 = Result.f86128b;
        r6 = Result.b(ResultKt.a(th));
        goto L8
    }

    public static void a(WebView r4, j0 r5) {
        Intrinsics.h(r4, "webView");
        WebSettings r3 = r4.getSettings();
        Intrinsics.g(r3, "webView.settings");
        int r6 = 0;
        r3.setBuiltInZoomControls(false);
        int r7 = 1;
        r3.setJavaScriptEnabled(true);
        r3.setLoadWithOverviewMode(true);
        r3.setSaveFormData(true);
        r3.setUseWideViewPort(false);
        r3.setAllowFileAccess(true);
        if (r5 == null) goto L7;
        Boolean r8 = r5.a();
        if (r8 == null) goto L7;
        boolean r9 = r8.booleanValue();
    L8:
        r3.setAllowFileAccessFromFileURLs(r9);
        if (r5 == null) goto L13;
        Boolean r10 = r5.b();
        if (r10 == null) goto L13;
        boolean r11 = r10.booleanValue();
    L14:
        r3.setAllowUniversalAccessFromFileURLs(r11);
        r4.setVisibility(4);
        r3.setMediaPlaybackRequiresUserGesture(false);
        if (r5 == null) goto L17;
        Integer r12 = r5.c();
    L18:
        if (r12 != null) goto L21;
    L23:
        if (r12 == null) goto L28;
        r7 = 2;
        if (r12.intValue() != 2) goto L28;
    L22:
        r6 = r7;
    L28:
        r4.setLayerType(r6, null);
        return;
    L21:
        if (r12.intValue() != 1) goto L23;
    L17:
        r12 = null;
    L13:
        r11 = false;
    L7:
        r9 = false;
        goto L8
    }
}
