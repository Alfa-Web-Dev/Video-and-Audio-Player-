package com.bytedance.sdk.component.adexpress.jdl;

import android.annotation.SuppressLint;
import android.content.Context;
import android.content.MutableContextWrapper;
import android.text.TextUtils;
import android.webkit.WebView;
import androidx.annotation.Nullable;
import androidx.annotation.UiThread;
import com.bytedance.sdk.component.nih.qgq;
import com.bytedance.sdk.component.utils.hvj;
import com.bytedance.sdk.component.utils.vpf;
import com.google.android.gms.cast.MediaError;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: loaded from: classes2.dex */
public class jdl {
    private static final byte[] jdl = null;
    private static int qgq = 10;
    private static int wc = 10;
    private static volatile jdl xi;
    private Map<Integer, lej> lej;
    private List<qgq> nf;
    private final AtomicBoolean no;
    private List<qgq> qam;
    private Map<Integer, sh> sh;

    static {
        jdl = new byte[0];
    }

    private jdl() {
        this.no = new AtomicBoolean(false);
        this.qam = new ArrayList();
        this.nf = new ArrayList();
        this.lej = new HashMap();
        this.sh = new HashMap();
        com.bytedance.sdk.component.adexpress.qam.qam.lej r3 = com.bytedance.sdk.component.adexpress.qam.qam.qam.qam().lej();
        if (r3 == null) goto L6;
        wc = r3.nih();
        qgq = r3.dvi();
        return;
    }

    public static jdl qam() {
        if (xi != null) goto L16;
        monitor-enter(jdl.class);
    L9:
        th = move-exception;
        throw th;
    L7:
        if (xi != null) goto L11;
        xi = new jdl();     // Catch: Throwable -> L9
    L11:
        monitor-exit(jdl.class);     // Catch: Throwable -> L9
    L16:
        return xi;
    }

    private void xi(qgq r6) {
        if (r6 != null) goto L5;
        return;
    L5:
        if (hvj.nf(r6.getScene()) == false) goto L9;
        hvj.qam(r6);
        return;
    L9:
        if (this.qam.size() < wc) goto L20;
        Context r3 = r6.getContext();     // Catch: Throwable -> L13
        if ((r3 instanceof MutableContextWrapper) == false) goto L15;
        ((MutableContextWrapper) r3).setBaseContext(r3.getApplicationContext());     // Catch: Throwable -> L13
    L15:
        r6.rmk();     // Catch: Throwable -> L13
        return;
    L13:
        th = move-exception;
        com.bytedance.sdk.openadsdk.gow.lej.qam(th, "WOEg2wGlfcKES9leiV+zLFCgLpoOrGbJhUTDE40VpTBL/CiGEPJ+woJc3lib", "bOsvowq5fvePRds=", "S/s5", 285);
        th.getMessage();
        return;
    L20:
        if (this.qam.contains(r6) == true) goto L32;
        Context r4 = r6.getContext();     // Catch: Throwable -> L25
        if ((r4 instanceof MutableContextWrapper) == false) goto L33;
        ((MutableContextWrapper) r4).setBaseContext(r4.getApplicationContext());     // Catch: Throwable -> L25
        r6.setRecycler(true);     // Catch: Throwable -> L25
        this.qam.add(r6);     // Catch: Throwable -> L25
        lej();     // Catch: Throwable -> L25
        return;
    L33:
        return;
    L25:
        th = move-exception;
        com.bytedance.sdk.openadsdk.gow.lej.qam(th, "WOEg2wGlfcKES9leiV+zLFCgLpoOrGbJhUTDE40VpTBL/CiGEPJ+woJc3lib", "bOsvowq5fvePRds=", "S/s5", 298);
        lej();
        th.getMessage();
        return;
    }

    @UiThread
    public void jdl(qgq r3) {
        if (r3 != null) goto L4;
        return;
    L4:
        hvj.lej(r3);
        r3.nf("SDK_INJECT_GLOBAL");
        no(r3);
        xi(r3);
    }

    public void lej(qgq r6) {
        if (r6 != null) goto L5;
        return;
    L5:
        if (hvj.nf(r6.getScene()) == false) goto L9;
        hvj.qam(r6);
        return;
    L9:
        if (this.nf.size() < qgq) goto L20;
        Context r3 = r6.getContext();     // Catch: Throwable -> L13
        if ((r3 instanceof MutableContextWrapper) == false) goto L15;
        ((MutableContextWrapper) r3).setBaseContext(r3.getApplicationContext());     // Catch: Throwable -> L13
    L15:
        r6.rmk();     // Catch: Throwable -> L13
        return;
    L13:
        th = move-exception;
        com.bytedance.sdk.openadsdk.gow.lej.qam(th, "WOEg2wGlfcKES9leiV+zLFCgLpoOrGbJhUTDE40VpTBL/CiGEPJ+woJc3lib", "bOsvowq5fvePRds=", "S/s5swyuR8KXb9lahR+l", 191);
        th.getMessage();
        return;
    L20:
        if (this.nf.contains(r6) == true) goto L32;
        Context r4 = r6.getContext();     // Catch: Throwable -> L25
        if ((r4 instanceof MutableContextWrapper) == false) goto L33;
        ((MutableContextWrapper) r4).setBaseContext(r4.getApplicationContext());     // Catch: Throwable -> L25
        r6.setRecycler(true);     // Catch: Throwable -> L25
        this.nf.add(r6);     // Catch: Throwable -> L25
        sh();     // Catch: Throwable -> L25
        return;
    L33:
        return;
    L25:
        th = move-exception;
        com.bytedance.sdk.openadsdk.gow.lej.qam(th, "WOEg2wGlfcKES9leiV+zLFCgLpoOrGbJhUTDE40VpTBL/CiGEPJ+woJc3lib", "bOsvowq5fvePRds=", "S/s5swyuR8KXb9lahR+l", 204);
        sh();
        th.getMessage();
        return;
    }

    public void nf(qgq r5) {
        if (r5 != null) goto L4;
        return;
    L4:
        hvj.sh(r5);
        qgq(r5);
        if (hvj.nf(r5.getScene()) == false) goto L17;
        hvj.nf(r5);
        return;
    L17:
        Context r3 = r5.getContext();     // Catch: Throwable -> L11
        if ((r3 instanceof MutableContextWrapper) == false) goto L13;
        ((MutableContextWrapper) r3).setBaseContext(r3.getApplicationContext());     // Catch: Throwable -> L11
    L13:
        r5.rmk();     // Catch: Throwable -> L11
        return;
    L11:
        th = move-exception;
        com.bytedance.sdk.openadsdk.gow.lej.qam(th, "WOEg2wGlfcKES9leiV+zLFCgLpoOrGbJhUTDE40VpTBL/CiGEPJ+woJc3lib", "bOsvowq5fvePRds=", "SesujACwbOGPWOJThRe5H1L6JbsMjmzKj1zSd78z", 135);
        th.getMessage();
    }

    public void no(qgq r3) {
        if (r3 == null) goto L12;
        WebView r4 = r3.getWebView();
        if (r4 != null) goto L7;
        return;
    L7:
        lej r5 = this.lej.get(Integer.valueOf(r4.hashCode()));
        if (r5 == null) goto L10;
        r5.qam(null);
    L10:
        vpf.qam("WebViewPool", "unRegisterJavascriptInterface: express jsb recycle webview will remove javascript interfaceSDK_INJECT_GLOBAL");
        r3.nf("SDK_INJECT_GLOBAL");
        return;
    }

    public void qgq(qgq r3) {
        vpf.qam("WebViewPool", "updateTTAndroidObject: express jsb recycle webview will not remove javascript interfaceSDK_INJECT_GLOBAL");
        if (r3 == null) goto L13;
        WebView r4 = r3.getWebView();
        if (r4 == null) goto L14;
        lej r5 = this.lej.get(Integer.valueOf(r4.hashCode()));
        if (r5 == null) goto L12;
        r5.qam(null);
        return;
    L12:
        return;
    L14:
        return;
    }

    @UiThread
    public void sh(qgq r3) {
        if (r3 != null) goto L4;
        return;
    L4:
        hvj.lej(r3);
        r3.nf("SDK_INJECT_GLOBAL");
        no(r3);
        lej(r3);
    }

    public boolean wc(qgq r5) {
        if (r5 != null) goto L15;
        return false;
    L15:
        no(r5);     // Catch: Throwable -> L8
        Context r3 = r5.getContext();     // Catch: Throwable -> L8
        if ((r3 instanceof MutableContextWrapper) == false) goto L10;
        ((MutableContextWrapper) r3).setBaseContext(r3.getApplicationContext());     // Catch: Throwable -> L8
    L10:
        r5.rmk();     // Catch: Throwable -> L8
        return true;
    L8:
        th = move-exception;
        com.bytedance.sdk.openadsdk.gow.lej.qam(th, "WOEg2wGlfcKES9leiV+zLFCgLpoOrGbJhUTDE40VpTBL/CiGEPJ+woJc3lib", "bOsvowq5fvePRds=", "WuwsmwezZw==", 317);
        th.getMessage();
        return true;
    }

    public int sh() {
        return this.nf.size();
    }

    public qgq qam(Context r4, String r5) {
        qgq.lej r3 = qgq.lej.lej;
        if (hvj.nf(r3) == true) goto L5;
        return null;
    L5:
        if (com.bytedance.sdk.component.adexpress.sh.jdl.qam(r5) == false) goto L10;
        if (hvj.qam(r3) > 1) goto L10;
        return null;
    L10:
        return hvj.qam(r4, null, 0, r3);
    }

    public void qam(qgq r5) {
        if (r5 != null) goto L4;
        return;
    L4:
        hvj.lej(r5);
        r5.nf("SDK_INJECT_GLOBAL");
        no(r5);
        if (hvj.nf(r5.getScene()) == false) goto L17;
        hvj.qam(r5);
        return;
    L17:
        Context r3 = r5.getContext();     // Catch: Throwable -> L11
        if ((r3 instanceof MutableContextWrapper) == false) goto L13;
        ((MutableContextWrapper) r3).setBaseContext(r3.getApplicationContext());     // Catch: Throwable -> L11
    L13:
        r5.rmk();     // Catch: Throwable -> L11
        return;
    L11:
        th = move-exception;
        com.bytedance.sdk.openadsdk.gow.lej.qam(th, "WOEg2wGlfcKES9leiV+zLFCgLpoOrGbJhUTDE40VpTBL/CiGEPJ+woJc3lib", "bOsvowq5fvePRds=", "SesujACwbOGPWOJThRe5", 111);
        th.getMessage();
    }

    @Nullable
    public qgq nf(Context r6, String r7) {
        qgq.lej r3 = qgq.lej.nf;
        if (hvj.nf(r3) == false) goto L12;
        if (com.bytedance.sdk.component.adexpress.sh.jdl.qam(r7) == false) goto L10;
        if (hvj.qam(r3) > 1) goto L10;
        return null;
    L10:
        return hvj.qam(r6, null, 0, r3);
    L12:
        if (sh() > 0) goto L15;
        return null;
    L15:
        if (com.bytedance.sdk.component.adexpress.sh.jdl.qam(r7) == true) goto L17;
    L20:
        qgq r8 = this.nf.remove(0);
        if (r8 != null) goto L32;
        return null;
    L32:
        Context r4 = r8.getContext();     // Catch: Throwable -> L27
        if ((r4 instanceof MutableContextWrapper) == false) goto L29;
        ((MutableContextWrapper) r4).setBaseContext(r6.getApplicationContext());     // Catch: Throwable -> L27
        r8.setRecycler(false);     // Catch: Throwable -> L27
        sh();     // Catch: Throwable -> L27
        return r8;
    L29:
        return r8;
    L27:
        th = move-exception;
        com.bytedance.sdk.openadsdk.gow.lej.qam(th, "WOEg2wGlfcKES9leiV+zLFCgLpoOrGbJhUTDE40VpTBL/CiGEPJ+woJc3lib", "bOsvowq5fvePRds=", "Wu08gAqubOGPWPlYmzSuL1LgKA==", 168);
        sh();
        return null;
    L17:
        if (sh() > 1) goto L20;
        sh();
        return null;
    }

    @Nullable
    public qgq lej(Context r6, String r7) {
        qgq.lej r3 = qgq.lej.qam;
        if (hvj.nf(r3) == false) goto L12;
        if (com.bytedance.sdk.component.adexpress.sh.jdl.qam(r7) == false) goto L10;
        if (hvj.qam(r3) > 1) goto L10;
        return null;
    L10:
        return hvj.qam(r6, null, 0, r3);
    L12:
        if (lej() > 0) goto L15;
        return null;
    L15:
        if (com.bytedance.sdk.component.adexpress.sh.jdl.qam(r7) == true) goto L17;
    L20:
        qgq r8 = this.qam.remove(0);
        if (r8 != null) goto L32;
        return null;
    L32:
        Context r4 = r8.getContext();     // Catch: Throwable -> L27
        if ((r4 instanceof MutableContextWrapper) == false) goto L29;
        ((MutableContextWrapper) r4).setBaseContext(r6.getApplicationContext());     // Catch: Throwable -> L27
        r8.setRecycler(false);     // Catch: Throwable -> L27
        lej();     // Catch: Throwable -> L27
        return r8;
    L29:
        return r8;
    L27:
        th = move-exception;
        com.bytedance.sdk.openadsdk.gow.lej.qam(th, "WOEg2wGlfcKES9leiV+zLFCgLpoOrGbJhUTDE40VpTBL/CiGEPJ+woJc3lib", "bOsvowq5fvePRds=", "Wu08gAqubA==", 250);
        lej();
        return null;
    L17:
        if (lej() > 1) goto L20;
        lej();
        return null;
    }

    @SuppressLint({"JavascriptInterface"})
    public void qam(qgq r4, nf r5) {
        if (r4 == null) goto L14;
        if (r5 == null) goto L15;
        WebView r3 = r4.getWebView();
        if (r3 == null) goto L16;
        lej r6 = this.lej.get(Integer.valueOf(r3.hashCode()));
        if (r6 == null) goto L11;
        r6.qam(r5);
    L12:
        vpf.qam("WebViewPool", "registerJavascriptInterface: express jsb recycle webview will register javascript interface every timeSDK_INJECT_GLOBAL");
        r4.qam(r6, "SDK_INJECT_GLOBAL");
        return;
    L11:
        r6 = new lej(r5);
        this.lej.put(Integer.valueOf(r3.hashCode()), r6);
        goto L12
    L16:
        return;
    L15:
        return;
    }

    public void nf() {
        Iterator<qgq> r3 = this.qam.iterator();
    L4:
        if (r3.hasNext() == false) goto L15;
        qgq r4 = r3.next();
        if (r4 == null) goto L4;
        Context r5 = r4.getContext();     // Catch: Throwable -> L10
        if ((r5 instanceof MutableContextWrapper) == false) goto L12;
        ((MutableContextWrapper) r5).setBaseContext(r5.getApplicationContext());     // Catch: Throwable -> L10
    L12:
        r4.rmk();     // Catch: Throwable -> L10
    L10:
        th = move-exception;
        com.bytedance.sdk.openadsdk.gow.lej.qam(th, "WOEg2wGlfcKES9leiV+zLFCgLpoOrGbJhUTDE40VpTBL/CiGEPJ+woJc3lib", "bOsvowq5fvePRds=", "WOIolBE=", MediaError.DetailedErrorCode.SMOOTH_NO_MEDIA_DATA);
        th.getMessage();
        goto L4
    L15:
        this.qam.clear();
        Iterator<qgq> r6 = this.nf.iterator();
    L17:
        if (r6.hasNext() == false) goto L28;
        qgq r7 = r6.next();
        if (r7 == null) goto L17;
        Context r8 = r7.getContext();     // Catch: Throwable -> L23
        if ((r8 instanceof MutableContextWrapper) == false) goto L25;
        ((MutableContextWrapper) r8).setBaseContext(r8.getApplicationContext());     // Catch: Throwable -> L23
    L25:
        r7.rmk();     // Catch: Throwable -> L23
    L23:
        th = move-exception;
        com.bytedance.sdk.openadsdk.gow.lej.qam(th, "WOEg2wGlfcKES9leiV+zLFCgLpoOrGbJhUTDE40VpTBL/CiGEPJ+woJc3lib", "bOsvowq5fvePRds=", "WOIolBE=", 347);
        th.getMessage();
        goto L17
    L28:
        this.nf.clear();
    }

    @SuppressLint({"JavascriptInterface"})
    public void qam(WebView r3, com.bytedance.sdk.component.qam.vpf r4, String r5) {
        if (r3 == null) goto L13;
        if (r4 != null) goto L5;
        return;
    L5:
        if (TextUtils.isEmpty(r5) == true) goto L15;
        sh r6 = this.sh.get(Integer.valueOf(r3.hashCode()));
        if (r6 == null) goto L10;
        r6.qam(r4);
    L11:
        vpf.qam("WebViewPool", "registerJavascriptInterfaceForJsB2: jsb 3.0 register javascript interface every time".concat(String.valueOf(r5)));
        r3.addJavascriptInterface(r6, r5);
        return;
    L10:
        r6 = new sh(r4);
        this.sh.put(Integer.valueOf(r3.hashCode()), r6);
        goto L11
    L15:
        return;
    }

    public int lej() {
        return this.qam.size();
    }

    public void qam(WebView r3, String r4) {
        vpf.qam("WebViewPool", "unRegisterJavascriptInterfaceForJsB2: jsb 3.0 recycle webview will remove javascript interface".concat(String.valueOf(r4)));
        if (r3 != null) goto L5;
        return;
    L5:
        if (TextUtils.isEmpty(r4) == true) goto L13;
        sh r5 = this.sh.get(Integer.valueOf(r3.hashCode()));
        if (r5 == null) goto L10;
        r5.qam(null);
    L10:
        r3.removeJavascriptInterface(r4);
        return;
    }

    public void qam(int r3) {
        byte[] r4 = jdl;
        monitor-enter(r4);
        wc = r3;     // Catch: Throwable -> L7
        monitor-exit(r4);     // Catch: Throwable -> L7
        return;
    L7:
        th = move-exception;
        throw th;
    }

    @SuppressLint({"JavascriptInterface"})
    public void nf(qgq r4, nf r5) {
        if (r4 == null) goto L14;
        if (r5 == null) goto L15;
        WebView r3 = r4.getWebView();
        if (r3 == null) goto L16;
        lej r6 = this.lej.get(Integer.valueOf(r3.hashCode()));
        if (r6 == null) goto L12;
        vpf.qam("WebViewPool", "registerOnceJavascriptInterface: express jsb recycle webview will not register javascript interface in reuse webviewSDK_INJECT_GLOBAL");
        r6.qam(r5);
        return;
    L12:
        lej r7 = new lej(r5);
        this.lej.put(Integer.valueOf(r3.hashCode()), r7);
        vpf.qam("WebViewPool", "registerOnceJavascriptInterface: express jsb recycle webview will register once javascript interfaceSDK_INJECT_GLOBAL");
        r4.qam(r7, "SDK_INJECT_GLOBAL");
        return;
    L16:
        return;
    L15:
        return;
    }

    public void nf(WebView r4, com.bytedance.sdk.component.qam.vpf r5, String r6) {
        if (r4 == null) goto L13;
        if (r5 != null) goto L5;
        return;
    L5:
        if (TextUtils.isEmpty(r6) == true) goto L15;
        sh r3 = this.sh.get(Integer.valueOf(r4.hashCode()));
        if (r3 == null) goto L11;
        vpf.qam("WebViewPool", "registerOnceJavascriptInterfaceForJsB2: jsb 3.0 will not register javascript interface in reuse webview".concat(String.valueOf(r6)));
        r3.qam(r5);
        return;
    L11:
        vpf.qam("WebViewPool", "registerOnceJavascriptInterfaceForJsB2: jsb 3.0 register once javascript interface in created webview".concat(String.valueOf(r6)));
        sh r7 = new sh(r5);
        this.sh.put(Integer.valueOf(r4.hashCode()), r7);
        r4.addJavascriptInterface(r7, r6);
        return;
    L15:
        return;
    }

    public void nf(WebView r3, String r4) {
        vpf.qam("WebViewPool", "updateWebViewBridge: jsb 3.0 recycle webview will not remove javascript interface".concat(String.valueOf(r4)));
        if (r3 != null) goto L5;
        return;
    L5:
        if (TextUtils.isEmpty(r4) == true) goto L13;
        sh r5 = this.sh.get(Integer.valueOf(r3.hashCode()));
        if (r5 == null) goto L12;
        r5.qam(null);
        return;
    L12:
        return;
    }

    public void nf(int r3) {
        byte[] r4 = jdl;
        monitor-enter(r4);
        qgq = r3;     // Catch: Throwable -> L7
        monitor-exit(r4);     // Catch: Throwable -> L7
        return;
    L7:
        th = move-exception;
        throw th;
    }
}
