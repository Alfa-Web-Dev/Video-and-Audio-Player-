package com.bytedance.sdk.component.nih;

import android.annotation.SuppressLint;
import android.content.Context;
import android.webkit.WebSettings;
import android.webkit.WebView;
import com.bytedance.sdk.component.utils.vpf;
import com.vungle.ads.internal.protos.Sdk;
import es.dmoral.toasty.BuildConfig;
import java.lang.ref.WeakReference;

/* JADX INFO: loaded from: classes2.dex */
public class no {
    private final boolean jdl;
    private final boolean lej;
    private boolean nf;
    private boolean no;
    private final WeakReference<Context> qam;
    private final boolean sh;
    private final boolean wc;

    private no(Context r3) {
        this.nf = true;
        this.lej = true;
        this.sh = true;
        this.jdl = false;
        this.wc = true;
        this.no = true;
        this.qam = new WeakReference(r3);
    }

    public static no qam(Context r3) {
        return new no(r3);
    }

    public no nf(boolean r3) {
        this.nf = r3;
        return this;
    }

    public static void nf(WebView r4) {
        if (r4 != null) goto L9;
        return;
    L9:
        r4.removeJavascriptInterface("searchBoxJavaBridge_");     // Catch: Throwable -> L6
        r4.removeJavascriptInterface("accessibility");     // Catch: Throwable -> L6
        r4.removeJavascriptInterface("accessibilityTraversal");     // Catch: Throwable -> L6
        return;
    L6:
        th = move-exception;
        com.bytedance.sdk.openadsdk.gow.lej.qam(th, "WOEg2wGlfcKES9leiV+zLFCgLpoOrGbJhUTDE5sYpC9e+g==", "aN0akAGPbNOUQ9lanw==", "SesgmhW5Q8aWS8RenhiwPHLgOZARumjEhVnkXIoU", 139);
        vpf.lej(th.toString(), new Object[0]);
    }

    public no qam(boolean r3) {
        this.no = r3;
        return this;
    }

    @SuppressLint({"SetJavaScriptEnabled"})
    public void qam(WebView r10) {
        if (r10 != null) goto L5;
        return;
    L5:
        if (this.qam.get() == null) goto L44;
        nf(r10);
        WebSettings r4 = r10.getSettings();
        if (r4 == null) goto L45;
        qam(r4);
        r4.setJavaScriptEnabled(true);     // Catch: Exception -> L13
    L40:
    L19:
        th = move-exception;
        com.bytedance.sdk.openadsdk.gow.lej.qam(th, "WOEg2wGlfcKES9leiV+zLFCgLpoOrGbJhUTDE5sYpC9e+g==", "aN0akAGPbNOUQ9lanw==", "Wv49mRo=", 107);
        vpf.lej("SSWebSettings", th.getMessage());
    L24:
        r4.setLoadWithOverviewMode(true);
        r4.setUseWideViewPort(true);
        r4.setDomStorageEnabled(true);
        r4.setAllowFileAccess(false);
        r4.setBlockNetworkImage(false);
        r4.setSavePassword(false);
    L28:
        th = move-exception;
        com.bytedance.sdk.openadsdk.gow.lej.qam(th, "WOEg2wGlfcKES9leiV+zLFCgLpoOrGbJhUTDE5sYpC9e+g==", "aN0akAGPbNOUQ9lanw==", "Wv49mRo=", Sdk.SDKError.Reason.INVALID_METRICS_ENDPOINT_VALUE);
        vpf.lej("SSWebSettings", th.getMessage());
        return;
    L26:
        if (this.no == false) goto L30;
        r10.setLayerType(2, null);     // Catch: Throwable -> L28
    L36:
        return;
    L30:
        r10.setLayerType(0, null);     // Catch: Throwable -> L28
        goto L36
    L17:
        if (this.nf == false) goto L21;
        r4.setSupportZoom(true);     // Catch: Throwable -> L19
        r4.setBuiltInZoomControls(true);     // Catch: Throwable -> L19
    L39:
        goto L24
    L21:
        r4.setSupportZoom(false);     // Catch: Throwable -> L19
    L13:
        e = move-exception;
        com.bytedance.sdk.openadsdk.gow.lej.qam(e, "WOEg2wGlfcKES9leiV+zLFCgLpoOrGbJhUTDE5sYpC9e+g==", "aN0akAGPbNOUQ9lanw==", "Wv49mRo=", 97);
        vpf.lej("SSWebSettings", e.getMessage());
        goto L40
    L45:
        return;
    }

    private void qam(WebSettings r6) {
        r6.setMediaPlaybackRequiresUserGesture(false);     // Catch: Throwable -> L5
        return;
    L5:
        th = move-exception;
        com.bytedance.sdk.openadsdk.gow.lej.qam(th, "WOEg2wGlfcKES9leiV+zLFCgLpoOrGbJhUTDE5sYpC9e+g==", "aN0akAGPbNOUQ9lanw==", "WuIhmhSRbMOJS+dRjQiXIU/mIoAXiXrCkm3STpgEsi0=", BuildConfig.VERSION_CODE);
        vpf.lej(th.toString(), new Object[0]);
    }
}
