package com.bytedance.sdk.component.qam;

import android.annotation.SuppressLint;
import android.content.Context;
import android.os.Looper;
import android.text.TextUtils;
import android.util.Base64;
import android.webkit.JavascriptInterface;
import android.webkit.WebView;

/* JADX INFO: loaded from: classes2.dex */
public class vpf extends qam {
    static final /* synthetic */ boolean nih = true;
    protected String qgq;
    protected WebView xi;

    static {
    }

    public vpf() {
    }

    @Override // com.bytedance.sdk.component.qam.qam
    @JavascriptInterface
    public void invokeMethod(String r3) {
        super.invokeMethod(r3);
    }

    @SuppressLint({"AddJavascriptInterface"})
    protected void lej() {
        if (nih == false) goto L5;
    L9:
        this.xi.addJavascriptInterface(this, this.qgq);
        return;
    L5:
        if (this.xi != null) goto L9;
        throw new AssertionError();
    }

    @Override // com.bytedance.sdk.component.qam.qam
    @SuppressLint({"JavascriptInterface", "AddJavascriptInterface"})
    protected void nf(xi r3) {
        this.xi = r3.qam;
        this.qgq = r3.lej;
        if (r3.mug == true) goto L6;
        lej();
        return;
    }

    @Override // com.bytedance.sdk.component.qam.qam
    protected Context qam(xi r3) {
        Context r4 = r3.jdl;
        if (r4 == null) goto L5;
        return r4;
    L5:
        WebView r5 = r3.qam;
        if (r5 == null) goto L10;
        return r5.getContext();
    L10:
        throw new IllegalStateException("WebView cannot be null!");
    }

    protected void sh() {
        this.xi.removeJavascriptInterface(this.qgq);
    }

    @Override // com.bytedance.sdk.component.qam.qam
    protected void nf() {
        super.nf();
        sh();
    }

    @Override // com.bytedance.sdk.component.qam.qam
    protected String qam() {
        return this.xi.getUrl();
    }

    @Override // com.bytedance.sdk.component.qam.qam
    protected void qam(String r4, cd r5) {
        if (r5 != null) goto L4;
    L7:
        super.qam(r4, r5);
        return;
    L4:
        if (TextUtils.isEmpty(r5.qgq) == true) goto L7;
        String r6 = r5.qgq;
        String r3 = Base64.encodeToString(r6.getBytes(), 2);
        qam(r4, String.format("javascript:(function(){   const iframe = document.querySelector(atob('%s'));   if (iframe && iframe.contentWindow) {        iframe.contentWindow.postMessage(%s, atob('%s'));   }})()", new Object[]{Base64.encodeToString(String.format("iframe[src=\"%s\"", new Object[]{r6}).getBytes(), 2), r4, r3}));
    }

    @Override // com.bytedance.sdk.component.qam.qam
    protected void qam(String r3) {
        qam(r3, "javascript:" + this.qgq + "._handleMessageFromToutiao(" + r3 + ")");
    }

    private void qam(String r3, final String r4) {
        if (this.wc == false) goto L6;
        return;
    L6:
        if (TextUtils.isEmpty(r4) == false) goto L8;
        return;
    L8:
        Runnable r5 = new AnonymousClass1(this, r4);
        if (Looper.myLooper() == Looper.getMainLooper()) goto L12;
        this.sh.post(r5);
        return;
    L12:
        r5.run();
    }
}
