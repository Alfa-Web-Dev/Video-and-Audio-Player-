package com.facebook.ads.redexgen.X;

import android.os.Handler;
import android.os.Looper;
import android.util.Log;
import android.webkit.JavascriptInterface;
import java.lang.ref.WeakReference;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.tZ, reason: case insensitive filesystem */
/* JADX INFO: loaded from: assets/audience_network/classes.dex */
public class C2611tZ {
    public static String[] A07;
    public final String A00;
    public final WeakReference<AtomicBoolean> A01;
    public final WeakReference<AtomicBoolean> A02;
    public final WeakReference<InterfaceC1642df> A03;
    public final WeakReference<InterfaceC2612ta> A04;
    public final WeakReference<C1518bf> A05;
    public final WeakReference<C0888Ep> A06;

    static {
        A07 = new String[]{"FOFLIt4izaDLaQDOMIXk8qYNT283z5pM", "oiToeohcscvINDKXEsytRf9HFldaqPXB", "4ipPd9h88IiL3d99rWL92oIsRR1k6HBA", "hPx", "0GhefH5NzI2ypbPnqUG75Cq8VmhNX1", "2b6", "snO0JYp8WiAdMwbOevXppfTs6iFhTSIS", "awSLBYFe7Md8cHgboMT9P3Pgh1wlsZGE"};
    }

    public C2611tZ(C0888Ep r3, InterfaceC2612ta r4, C1518bf r5, AtomicBoolean r6, AtomicBoolean r7, C0952Hc r8) {
        this.A00 = C2611tZ.class.getSimpleName();
        this.A06 = new WeakReference(r3);
        this.A04 = new WeakReference(r4);
        this.A05 = new WeakReference(r5);
        this.A01 = new WeakReference(r6);
        this.A02 = new WeakReference(r7);
        this.A03 = new WeakReference(r8.A0F());
    }

    private InterfaceC1642df A00() {
        InterfaceC1642df funnel = this.A03.get();
        if (funnel == null) goto L5;
        return funnel;
    L5:
        return new C1082Mi();
    }

    @JavascriptInterface
    public void alert(String r3) {
        Log.e(this.A00, r3);
    }

    @JavascriptInterface
    public String getAnalogInfo() {
        return AbstractC2395q4.A01(C2138lp.A02());
    }

    @JavascriptInterface
    public void logFunnel(int r3, String r4) {
        A00().AMC(r3, r4);
    }

    @JavascriptInterface
    public void onMainAssetLoaded() {
        A00().AMD();
        if (this.A06.get() != null) goto L5;
        return;
    L5:
        if (this.A01.get() != null) goto L7;
        return;
    L7:
        if (this.A02.get() == null) goto L23;
        boolean r3 = this.A02.get().get();
        String[] r4 = A07;
        String r5 = r4[4];
        String r6 = r4[5];
        if (r5.length() == r6.length()) goto L21;
        A07[1] = "xXjDpbk5Vvc7CvrBd08NYXaJ46SIZN7q";
        if (r3 == false) goto L24;
        this.A01.get().set(true);
        A00().AME();
        if (this.A06.get().isShown() == false) goto L16;
        A00().AMF();
        new Handler(Looper.getMainLooper()).post(new C0890Er(this.A05));
    L16:
        InterfaceC2612ta r7 = this.A04.get();
        if (r7 == null) goto L25;
        new Handler(Looper.getMainLooper()).post(new RunnableC2610tY(this, r7));
        return;
    L25:
        return;
    L24:
        return;
    L21:
        throw new RuntimeException();
    }

    @JavascriptInterface
    public void onPageInitialized() {
        C0888Ep webView = this.A06.get();
        if (webView != null) goto L5;
    L6:
        A00().AMG(true);
        return;
    L5:
        if (webView.A0J() == true) goto L6;
        InterfaceC2612ta listener = this.A04.get();
        if (listener == null) goto L12;
        A00().AMG(false);
        listener.AGE();
        return;
    L12:
        A00().AMG(true);
    }
}
