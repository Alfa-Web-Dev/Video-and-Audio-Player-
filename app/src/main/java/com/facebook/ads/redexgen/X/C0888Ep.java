package com.facebook.ads.redexgen.X;

import android.graphics.Canvas;
import android.graphics.Path;
import android.graphics.RectF;
import android.os.Handler;
import android.os.Looper;
import android.view.MotionEvent;
import android.webkit.WebChromeClient;
import android.webkit.WebViewClient;
import java.lang.ref.WeakReference;
import java.util.Arrays;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.Ep, reason: case insensitive filesystem */
/* JADX INFO: loaded from: assets/audience_network/classes.dex */
public final class C0888Ep extends AbstractC2609tX {
    public static byte[] A0F;
    public static String[] A0G;
    public static final String A0H = null;
    public float A00;
    public C2419qT A01;
    public AbstractC1528bp A02;
    public C1518bf A03;
    public boolean A04;
    public boolean A05;
    public boolean A06;
    public final Path A07;
    public final RectF A08;
    public final C0952Hc A09;
    public final WeakReference<InterfaceC2612ta> A0A;
    public final AtomicBoolean A0B;
    public final AtomicBoolean A0C;
    public final AtomicInteger A0D;
    public final AtomicReference<String> A0E;

    public static String A02(int r4, int r5, int r6) {
        byte[] r3 = Arrays.copyOfRange(A0F, r4, r4 + r5);
        int r7 = 0;
    L3:
        int r8 = r3.length;
        String[] r9 = A0G;
        if (r9[7].length() != r9[6].length()) goto L6;
        A0G[1] = "qkBM5EbEKD4bLDmS2";
        if (r7 >= r8) goto L11;
        r3[r7] = (byte) ((r3[r7] - r6) - 94);
        r7 = r7 + 1;
        goto L3
    L11:
        return new String(r3);
    L6:
        throw new RuntimeException();
    }

    public static void A04() {
        A0F = new byte[]{0, 35, 2, 46, 45, 51, 49, 46, 43};
    }

    static {
        A0G = new String[]{"8gq0YClbFfezV7VWazRrkmUo5IqHlAe0", "DZEC2fF8R1zbFaxtc", "FhN1N87P5UC3PnJCVDWnxEC", "JmSzPmcyjiRof3lizahs2qZ", "A3Evrr3LcR4BJzz79LIh", "2a6NLKfKqYFtWGCWoigE8lnPrM", "Nz12Z6hGfXPsqa2uThDzH9TN", "eI6gTMB0yvKckA2LC3VZ0zYV"};
        A04();
        A0H = C0888Ep.class.getSimpleName();
    }

    public C0888Ep(C0952Hc r6, WeakReference<InterfaceC2612ta> r7, int r8, String r9) {
        this(r6, r7, r8, false);
        if (C2205mv.A1z(r6) == false) goto L9;
        InterfaceC2238nS r3 = r6.A02().A0B();
        if (r9 != null) goto L7;
        r9 = A02(0, 0, 74);
    L7:
        r3.AM9(this, r9, false, true);
        this.A06 = true;
        return;
    }

    public C0888Ep(C0952Hc r11, WeakReference<InterfaceC2612ta> r12, int r13, boolean r14) {
        super(r11);
        this.A0B = new AtomicBoolean();
        this.A0C = new AtomicBoolean(true);
        this.A07 = new Path();
        this.A08 = new RectF();
        this.A0D = new AtomicInteger(5000);
        this.A0E = new AtomicReference();
        this.A01 = new C2419qT();
        this.A05 = true;
        this.A06 = false;
        this.A09 = r11;
        this.A04 = r14;
        this.A0A = r12;
        this.A02 = new C0892Et(this);
        this.A03 = new C1518bf(this, r13, new WeakReference(this.A02), this.A09);
        setWebChromeClient(A0G());
        setWebViewClient(A0H());
        getSettings().setSupportZoom(false);
        getSettings().setCacheMode(1);
        addJavascriptInterface(new C2611tZ(this, r12.get(), this.A03, this.A0B, this.A0C, this.A09), A02(0, 9, 97));
    }

    public static /* synthetic */ C2419qT A00(C0888Ep r3) {
        return r3.A01;
    }

    public static /* synthetic */ String A01() {
        return A0H;
    }

    public static /* synthetic */ WeakReference A03(C0888Ep r3) {
        return r3.A0A;
    }

    private final boolean A05() {
        return this.A0B.get();
    }

    public static /* synthetic */ boolean A06(C0888Ep r3) {
        return r3.A05;
    }

    @Override // com.facebook.ads.redexgen.X.AbstractC2609tX
    public final WebChromeClient A0G() {
        return new C2613tb();
    }

    @Override // com.facebook.ads.redexgen.X.AbstractC2609tX
    public final WebViewClient A0H() {
        return new C2614tc(this.A09, this.A0A, new WeakReference(this.A03), new WeakReference(this.A01), new WeakReference(this.A0C), new WeakReference(this), this.A0D, this.A0E, this.A04);
    }

    public final void A0K() {
        this.A09.A0F().AMB();
        this.A0B.set(true);
        new Handler(Looper.getMainLooper()).post(new C0890Er(this.A03));
    }

    public final void A0L(int r3, int r4) {
        if (this.A03 == null) goto L6;
        this.A03.A0W(r3);
        this.A03.A0X(r4);
        return;
    }

    @Override // com.facebook.ads.redexgen.X.AbstractC2609tX, android.webkit.WebView
    public final void destroy() {
        if (this.A06 == false) goto L6;
        this.A09.A02().A0B().ALp(this);
    L6:
        if (this.A03 == null) goto L8;
        this.A03.A0V();
        this.A03 = null;
    L8:
        AbstractC2428qc.A0K(this);
        this.A02 = null;
        this.A01 = null;
        AbstractC2615td.A03(this);
        super.destroy();
    }

    public C2419qT getTouchDataRecorder() {
        return this.A01;
    }

    public C1518bf getViewabilityChecker() {
        return this.A03;
    }

    @Override // android.webkit.WebView, android.view.View
    public final void onDraw(Canvas r6) {
        if (this.A00 <= 0.0f) goto L5;
        this.A08.set(0.0f, 0.0f, getWidth(), getHeight());
        this.A07.reset();
        this.A07.addRoundRect(this.A08, this.A00, this.A00, Path.Direction.CW);
        r6.clipPath(this.A07);
    L5:
        super.onDraw(r6);
    }

    @Override // android.webkit.WebView, android.view.View
    public final boolean onTouchEvent(MotionEvent r3) {
        this.A01.A06(this.A09, r3, this, this);
        return super.onTouchEvent(r3);
    }

    @Override // android.webkit.WebView, android.view.View
    public final void onWindowVisibilityChanged(int r6) {
        super.onWindowVisibilityChanged(r6);
        if (this.A0A.get() == null) goto L5;
        this.A0A.get();
    L5:
        if (r6 != 0) goto L14;
        InterfaceC1642df r4 = this.A09.A0F();
        if (AbstractC2505rr.A01(r4.getId()) == false) goto L14;
        String r3 = EnumC2301oW.A04.name();
        if (A0G[1].length() != 17) goto L11;
        String[] r5 = A0G;
        r5[7] = "DtJWCHxLbH6gtxJRxIB1oyEG";
        r5[6] = "cIpyg99BbIZ2paT5Gicx86FT";
        r4.A5E(r3);
        goto L14
    L11:
        throw new RuntimeException();
    L14:
        if (this.A03 != null) goto L16;
        return;
    L16:
        this.A09.A0F().AMP(r6);
        if (r6 != 0) goto L23;
        if (A05() == false) goto L23;
        this.A03.A0U();
        return;
    L23:
        if (r6 != 8) goto L25;
        this.A03.A0V();
        return;
    }

    public void setBlockLocalFileAccessOutsideCache(boolean r3) {
        this.A04 = r3;
    }

    public void setCheckAssetsByJavascriptBridge(boolean r3) {
        this.A0C.set(r3);
    }

    public void setCornerRadius(float r3) {
        this.A00 = r3;
        invalidate();
    }

    public void setLogMultipleImpressions(boolean r3) {
        this.A05 = r3;
    }

    public void setRequestId(String r3) {
        this.A0E.set(r3);
    }

    public void setWebViewTimeoutInMillis(int r3) {
        if (r3 < 0) goto L5;
        this.A0D.set(r3);
        return;
    }
}
