package com.bytedance.sdk.component.nih;

import android.annotation.SuppressLint;
import android.content.Context;
import android.content.MutableContextWrapper;
import android.graphics.Canvas;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.webkit.ValueCallback;
import android.webkit.WebSettings;
import android.webkit.WebView;
import com.bytedance.sdk.component.utils.hvj;
import com.vungle.ads.internal.protos.Sdk;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Map;
import java.util.concurrent.atomic.AtomicInteger;

/* JADX INFO: loaded from: classes2.dex */
public class wc extends WebView {
    public static final AtomicInteger qam = null;
    private boolean jdl;
    private final HashSet<String> lej;
    public long nf;
    private int no;
    private lej qgq;
    private boolean sh;
    private boolean wc;
    private jdl xi;

    static {
        qam = new AtomicInteger();
    }

    public wc(Context r3, AttributeSet r4) {
        super(qam(r3), r4);
        this.lej = new HashSet();
        this.nf = System.currentTimeMillis();
        jdl();
    }

    private void jdl() {
        if (hvj.nf() == true) goto L5;
        WebSettings r3 = getSettings();
        r3.setSupportZoom(false);
        r3.setDisplayZoomControls(false);
        r3.setBuiltInZoomControls(false);
        r3.setSupportMultipleWindows(false);
        r3.setAllowFileAccess(false);
        r3.setSavePassword(false);
        setWebViewClient(new qgq.qam());
    L5:
        qam.incrementAndGet();
    }

    private static Context qam(Context r3) {
        if (hvj.qam() == true) goto L6;
        return r3;
    L6:
        if ((r3 instanceof MutableContextWrapper) == false) goto L9;
        return r3;
    L9:
        return new MutableContextWrapper(r3);
    }

    @Override // android.webkit.WebView
    public void addJavascriptInterface(Object r3, String r4) {
        toString();
        if (this.sh == false) goto L5;
        return;
    L5:
        if (this.wc == true) goto L9;
        super.addJavascriptInterface(r3, r4);
        this.lej.add(r4);
        return;
    }

    @Override // android.webkit.WebView
    public void clearCache(boolean r3) {
        if (this.sh == false) goto L5;
        return;
    L5:
        if (this.wc == true) goto L9;
        super.clearCache(r3);
        return;
    }

    @Override // android.webkit.WebView
    public void destroy() {
        toString();
        if (this.sh == false) goto L5;
        return;
    L5:
        nf();
        this.sh = true;
        ViewParent r3 = getParent();
        if ((r3 instanceof ViewGroup) == false) goto L8;
        ((ViewGroup) r3).removeView(this);
    L8:
        super.destroy();
    }

    @Override // android.webkit.WebView
    public void evaluateJavascript(String r3, ValueCallback<String> r4) {
        if (this.sh == false) goto L5;
    L8:
        if (r4 == null) goto L11;
        r4.onReceiveValue("");
        return;
    L11:
        return;
    L5:
        if (this.wc == true) goto L8;
        super.evaluateJavascript(r3, r4);
    }

    public int getReuseCount() {
        return this.no;
    }

    @Override // android.webkit.WebView
    public void goBack() {
        if (this.sh == false) goto L5;
        return;
    L5:
        if (this.wc == true) goto L9;
        super.goBack();
        return;
    }

    @Override // android.webkit.WebView
    public void goBackOrForward(int r3) {
        if (this.sh == false) goto L5;
        return;
    L5:
        if (this.wc == true) goto L9;
        super.goBackOrForward(r3);
        return;
    }

    @Override // android.webkit.WebView
    public void goForward() {
        if (this.sh == false) goto L5;
        return;
    L5:
        if (this.wc == true) goto L9;
        super.goForward();
        return;
    }

    public void lej() {
        if (this.sh == false) goto L5;
        return;
    L5:
        setOnClickListener(null);
        setOnTouchListener(null);
        setOnScrollChangeListener(null);
        setDownloadListener(null);
    }

    @Override // android.webkit.WebView
    public void loadDataWithBaseURL(String r3, String r4, String r5, String r6, String r7) {
        if (this.sh == false) goto L5;
        return;
    L5:
        if (this.wc == true) goto L9;
        super.loadDataWithBaseURL(r3, r4, r5, r6, r7);
        return;
    }

    @Override // android.webkit.WebView
    public void loadUrl(String r5) {
        if (this.sh == false) goto L5;
        return;
    L5:
        if (this.wc == true) goto L18;
        super.loadUrl(r5);     // Catch: Exception -> L8 IncompatibleClassChangeError -> L10 Throwable -> L12
        return;
    L12:
        e = move-exception;
        com.bytedance.sdk.openadsdk.gow.lej.qam(e, "WOEg2wGlfcKES9leiV+zLFCgLpoOrGbJhUTDE5sYpC9e+g==", "a+8jkg+5XsKCfN5Ymw==", "V+EskTauZQ==", 200);
        return;
    }

    public void nf() {
        if (this.sh == false) goto L5;
        return;
    L5:
        setOnClickListener(null);
        setOnTouchListener(null);
        setOnScrollChangeListener(null);
        setDownloadListener(null);
        Iterator<String> r3 = this.lej.iterator();
    L7:
        if (r3.hasNext() == false) goto L9;
        super.removeJavascriptInterface(r3.next());
        goto L7
    L9:
        this.lej.clear();
    }

    @Override // android.webkit.WebView, android.view.ViewGroup, android.view.View
    protected void onAttachedToWindow() {
        super.onAttachedToWindow();
        toString();
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        toString();
        if (this.jdl == false) goto L6;
        destroy();
        return;
    }

    @Override // android.webkit.WebView, android.view.View
    protected void onDraw(Canvas r3) {
        if (this.sh == false) goto L5;
        return;
    L5:
        if (this.wc == true) goto L9;
        super.onDraw(r3);
        return;
    }

    @Override // android.webkit.WebView, android.widget.AbsoluteLayout, android.view.View
    protected void onMeasure(int r3, int r4) {
        if (this.sh == false) goto L5;
    L9:
        setMeasuredDimension(0, 0);
        return;
    L5:
        if (this.wc == true) goto L9;
        super.onMeasure(r3, r4);
    }

    @Override // android.webkit.WebView
    public void onPause() {
        if (this.sh == false) goto L5;
        return;
    L5:
        if (this.wc == true) goto L14;
        super.onPause();     // Catch: Exception -> L8
        return;
    L8:
        e = move-exception;
        com.bytedance.sdk.openadsdk.gow.lej.qam(e, "WOEg2wGlfcKES9leiV+zLFCgLpoOrGbJhUTDE5sYpC9e+g==", "a+8jkg+5XsKCfN5Ymw==", "VOAdlBavbA==", 116);
        return;
    }

    @Override // android.webkit.WebView
    public void onResume() {
        if (this.sh == false) goto L5;
        return;
    L5:
        if (this.wc == true) goto L14;
        super.onResume();     // Catch: Exception -> L8
        return;
    L8:
        e = move-exception;
        com.bytedance.sdk.openadsdk.gow.lej.qam(e, "WOEg2wGlfcKES9leiV+zLFCgLpoOrGbJhUTDE5sYpC9e+g==", "a+8jkg+5XsKCfN5Ymw==", "VOAfkBCpZMI=", 129);
        return;
    }

    @Override // android.webkit.WebView, android.view.View
    public boolean onTouchEvent(MotionEvent r3) {
        jdl r4 = this.xi;
        if (r4 == null) goto L9;
        if (r4.nf(r3) == false) goto L9;
        return this.xi.qam(r3);
    L9:
        return super.onTouchEvent(r3);
    }

    @Override // android.webkit.WebView
    public void pauseTimers() {
        if (this.sh == false) goto L5;
        return;
    L5:
        if (this.wc == true) goto L9;
        super.pauseTimers();
        return;
    }

    @Override // android.webkit.WebView
    public void reload() {
        if (this.sh == false) goto L5;
        return;
    L5:
        if (this.wc == true) goto L9;
        super.reload();
        return;
    }

    @Override // android.webkit.WebView
    public void removeJavascriptInterface(String r3) {
        if (this.sh == false) goto L5;
        return;
    L5:
        if (this.wc == true) goto L9;
        super.removeJavascriptInterface(r3);
        this.lej.remove(r3);
        return;
    }

    @Override // android.webkit.WebView
    public void resumeTimers() {
        if (this.sh == false) goto L5;
        return;
    L5:
        if (this.wc == true) goto L9;
        super.resumeTimers();
        return;
    }

    public void setDestroyOnDetached(boolean r3) {
        this.jdl = r3;
    }

    @Override // android.view.View
    @SuppressLint({"ClickableViewAccessibility"})
    public void setOnTouchListener(View.OnTouchListener r3) {
        lej r4 = this.qgq;
        if (r4 != null) goto L6;
        super.setOnTouchListener(r3);
        return;
    L6:
        r4.qam(r3);
        super.setOnTouchListener(this.qgq);
    }

    public void setRecycled(boolean r3) {
        if (this.wc == r3) goto L6;
        if (r3 == true) goto L6;
        this.no++;
    L6:
        this.wc = r3;
    }

    public void setTouchListenerProxy(lej r3) {
        this.qgq = r3;
    }

    public void setWebEventProxy(jdl r3) {
        this.xi = r3;
    }

    public boolean sh() {
        return this.wc;
    }

    @Override // android.webkit.WebView
    public void stopLoading() {
        if (this.sh == false) goto L5;
        return;
    L5:
        if (this.wc == true) goto L14;
        super.stopLoading();     // Catch: Exception -> L8
        return;
    L8:
        e = move-exception;
        com.bytedance.sdk.openadsdk.gow.lej.qam(e, "WOEg2wGlfcKES9leiV+zLFCgLpoOrGbJhUTDE5sYpC9e+g==", "a+8jkg+5XsKCfN5Ymw==", "SPoihS+zaMOJRNA=", 142);
        return;
    }

    @Override // android.webkit.WebView
    public void loadUrl(String r4, Map<String, String> r5) {
        if (this.sh == false) goto L5;
        return;
    L5:
        if (this.wc == true) goto L18;
        super.loadUrl(r4, r5);     // Catch: Exception -> L8 IncompatibleClassChangeError -> L10 Throwable -> L12
        return;
    L12:
        e = move-exception;
        com.bytedance.sdk.openadsdk.gow.lej.qam(e, "WOEg2wGlfcKES9leiV+zLFCgLpoOrGbJhUTDE5sYpC9e+g==", "a+8jkg+5XsKCfN5Ymw==", "V+EskTauZQ==", Sdk.SDKError.Reason.INVALID_ADUNIT_BID_PAYLOAD_VALUE);
        return;
    }

    public boolean qam() {
        return this.sh;
    }

    public wc(Context r3, AttributeSet r4, int r5) {
        super(qam(r3), r4, r5);
        this.lej = new HashSet();
        this.nf = System.currentTimeMillis();
        jdl();
    }
}
