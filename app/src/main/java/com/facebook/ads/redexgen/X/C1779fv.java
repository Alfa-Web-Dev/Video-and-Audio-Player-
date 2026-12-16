package com.facebook.ads.redexgen.X;

import android.graphics.Bitmap;
import android.os.Handler;
import android.webkit.RenderProcessGoneDetail;
import android.webkit.WebResourceError;
import android.webkit.WebResourceRequest;
import android.webkit.WebView;
import android.webkit.WebViewClient;
import com.facebook.ads.AdError;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.fv, reason: case insensitive filesystem */
/* JADX INFO: loaded from: assets/audience_network/classes.dex */
public class C1779fv extends WebViewClient {
    public boolean A00;
    public final C1760fb A01;
    public final InterfaceC1778fu A02;
    public final boolean A03;

    public C1779fv(C1760fb r3, InterfaceC1778fu r4, boolean r5) {
        this.A00 = false;
        this.A01 = r3;
        this.A02 = r4;
        this.A03 = r5;
    }

    private void A00() {
        if (this.A03 == false) goto L6;
        this.A02.AGL(AdError.CACHE_ERROR);
        return;
    L6:
        A01();
    }

    private void A01() {
        if (this.A02 == null) goto L6;
        this.A02.AGM();
        return;
    }

    private void A02() {
        A00();
    }

    private void A03() {
        new Handler().postDelayed(new KH(this), this.A01.A0F());
    }

    public static /* synthetic */ void A04(C1779fv r3) {
        r3.A03();
    }

    public static /* synthetic */ void A05(C1779fv r3) {
        r3.A02();
    }

    @Override // android.webkit.WebViewClient
    public final void onPageFinished(WebView r3, String r4) {
        this.A00 = true;
        A01();
    }

    @Override // android.webkit.WebViewClient
    public final void onPageStarted(WebView r3, String r4, Bitmap r5) {
        super.onPageStarted(r3, r4, r5);
        A03();
    }

    @Override // android.webkit.WebViewClient
    public final void onReceivedError(WebView r3, WebResourceRequest r4, WebResourceError r5) {
        this.A00 = true;
        A02();
    }

    @Override // android.webkit.WebViewClient
    public final boolean onRenderProcessGone(WebView r3, RenderProcessGoneDetail r4) {
        AbstractC2609tX.A0D(AbstractC2128lf.A2g);
        A00();
        return true;
    }
}
