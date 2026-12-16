package com.google.android.gms.internal.consent_sdk;

import android.webkit.WebView;
import androidx.annotation.GuardedBy;

/* JADX INFO: loaded from: classes3.dex */
public final class zzda {

    @GuardedBy("WebViewUtil.class")
    private static Boolean zza;

    private zzda() {
    }

    public static void zza(WebView r3, String r4) {
        monitor-enter(zzda.class);
    L9:
        th = move-exception;
        throw th;
    L6:
        if (zza == null) goto L23;
    L12:
        boolean r5 = zza.booleanValue();     // Catch: Throwable -> L9
        monitor-exit(zzda.class);     // Catch: Throwable -> L9
        if (r5 == false) goto L17;
        r3.evaluateJavascript(r4, null);
        return;
    L17:
        r3.loadUrl("javascript:".concat(r4));
        return;
    L23:
        r3.evaluateJavascript("(function(){})()", null);     // Catch: Throwable -> L9 IllegalStateException -> L11
        zza = Boolean.TRUE;     // Catch: Throwable -> L9 IllegalStateException -> L11
    L11:
        zza = Boolean.FALSE;     // Catch: Throwable -> L9
        goto L12
    }
}
