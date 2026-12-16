package com.facebook.ads.redexgen.X;

import android.app.Activity;
import android.content.Intent;
import android.graphics.Canvas;
import android.webkit.ValueCallback;
import android.webkit.WebBackForwardList;
import android.webkit.WebChromeClient;
import android.webkit.WebHistoryItem;
import android.webkit.WebSettings;
import android.webkit.WebViewClient;
import java.lang.ref.WeakReference;
import java.util.Arrays;
import java.util.HashSet;
import java.util.Set;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.Ey, reason: case insensitive filesystem */
/* JADX INFO: loaded from: assets/audience_network/classes.dex */
public final class C0897Ey extends AbstractC2609tX {
    public static ValueCallback A08;
    public static boolean A09;
    public static boolean A0A;
    public static byte[] A0B;
    public static final Set<String> A0C = null;
    public long A00;
    public long A01;
    public long A02;
    public long A03;
    public C0952Hc A04;
    public C2596tK A05;
    public InterfaceC2601tP A06;
    public C2604tS A07;

    public static String A03(int r3, int r4, int r5) {
        byte[] r6 = Arrays.copyOfRange(A0B, r3, r3 + r4);
        int r7 = 0;
    L4:
        if (r7 >= r6.length) goto L7;
        r6[r7] = (byte) ((r6[r7] ^ r5) ^ 93);
        r7 = r7 + 1;
        goto L4
    L7:
        return new String(r6);
    }

    public static void A06() {
        A0B = new byte[]{49, 45, 45, 41, 4, 24, 24, 28, 31};
    }

    static {
        A06();
        A0C = new HashSet(2);
        A09 = false;
        A0A = false;
        A0C.add(A03(0, 4, 4));
        A0C.add(A03(4, 5, 49));
    }

    public C0897Ey(C0952Hc r3, Activity r4, InterfaceC2601tP r5) {
        super(r4, r3);
        this.A02 = -1;
        this.A00 = -1;
        this.A03 = -1;
        this.A01 = -1;
        A08(r3, r5);
    }

    public C0897Ey(C0952Hc r3, InterfaceC2601tP r4) {
        super(r3);
        this.A02 = -1;
        this.A00 = -1;
        this.A03 = -1;
        this.A01 = -1;
        A08(r3, r4);
    }

    public static /* synthetic */ ValueCallback A00() {
        return A08;
    }

    public static /* synthetic */ ValueCallback A01(ValueCallback r3) {
        A08 = r3;
        return r3;
    }

    private final C2604tS A02() {
        return new C2604tS(new WeakReference(this.A04), new WeakReference(this.A06), new WeakReference(this.A05));
    }

    public static /* synthetic */ Set A04() {
        return A0C;
    }

    private void A05() {
        if (this.A02 > (-1)) goto L5;
        return;
    L5:
        if (this.A00 > (-1)) goto L7;
        return;
    L7:
        if (this.A01 <= (-1)) goto L12;
        this.A05.A05(false);
        return;
    }

    public static void A07(int r3, int r4, Intent r5) {
        if (A08 != null) goto L6;
        return;
    L6:
        if (r3 != 1001) goto L9;
        A08.onReceiveValue(WebChromeClient.FileChooserParams.parseResult(r4, r5));
        A08 = null;
        return;
    }

    private void A08(C0952Hc r4, InterfaceC2601tP r5) {
        this.A04 = r4;
        this.A06 = r5;
        this.A05 = new C2596tK(this);
        A09 = AbstractC2206mw.A03(this.A04);
        A0A = AbstractC2206mw.A04(this.A04);
        WebSettings r3 = getSettings();
        r3.setSupportZoom(true);
        r3.setBuiltInZoomControls(true);
        r3.setDisplayZoomControls(false);
        r3.setLoadWithOverviewMode(true);
        r3.setUseWideViewPort(true);
        r3.setAllowContentAccess(false);
        r3.setAllowFileAccessFromFileURLs(false);
        r3.setAllowUniversalAccessFromFileURLs(false);
        r3.setAllowFileAccess(false);
        setWebChromeClient(A0G());
        this.A07 = A02();
        setWebViewClient(this.A07);
        AbstractC2428qc.A0H(1114, this);
    }

    public static /* synthetic */ boolean A09() {
        return A0A;
    }

    public static /* synthetic */ boolean A0A() {
        return A09;
    }

    @Override // com.facebook.ads.redexgen.X.AbstractC2609tX
    public final WebChromeClient A0G() {
        return new C2603tR(new WeakReference(this.A04), new WeakReference(this.A06), new WeakReference(this.A05));
    }

    @Override // com.facebook.ads.redexgen.X.AbstractC2609tX
    public final /* bridge */ /* synthetic */ WebViewClient A0H() {
        return A02();
    }

    public final void A0K(long r6) {
        if (this.A00 >= 0) goto L5;
        this.A00 = r6;
    L5:
        A05();
    }

    public final void A0L(long r6) {
        if (this.A01 >= 0) goto L5;
        this.A01 = r6;
    L5:
        A05();
    }

    public final void A0M(long r6) {
        if (this.A02 >= 0) goto L5;
        this.A02 = r6;
    L5:
        A05();
    }

    @Override // com.facebook.ads.redexgen.X.AbstractC2609tX, android.webkit.WebView
    public final void destroy() {
        this.A06 = null;
        AbstractC2615td.A03(this);
        super.destroy();
    }

    public long getDomContentLoadedMs() {
        return this.A00;
    }

    public String getFirstUrl() {
        WebBackForwardList r3 = copyBackForwardList();
        if (r3.getSize() <= 0) goto L9;
        WebHistoryItem r4 = r3.getItemAtIndex(0);
        if (r4 == null) goto L9;
        String r5 = r4.getUrl();
        if (r5 == null) goto L9;
        return r5;
    L9:
        String r6 = getUrl();
        if (r6 == null) goto L13;
        return r6;
    L13:
        return A03(0, 0, 102);
    }

    public long getLoadFinishMs() {
        return this.A01;
    }

    public long getResponseEndMs() {
        return this.A02;
    }

    public long getScrollReadyMs() {
        return this.A03;
    }

    @Override // android.webkit.WebView, android.view.View
    public final void onDraw(Canvas r6) {
        super.onDraw(r6);
        if (this.A03 < 0) goto L5;
        return;
    L5:
        if (computeVerticalScrollRange() <= getHeight()) goto L9;
        this.A03 = System.currentTimeMillis();
        return;
    }

    public void setBrowserNavigationListener(InterfaceC2602tQ r3) {
        this.A07.A05(new WeakReference(r3));
    }
}
