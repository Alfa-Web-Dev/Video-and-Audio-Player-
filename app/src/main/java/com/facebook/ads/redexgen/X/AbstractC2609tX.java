package com.facebook.ads.redexgen.X;

import android.app.Activity;
import android.util.Log;
import android.webkit.CookieManager;
import android.webkit.WebChromeClient;
import android.webkit.WebView;
import android.webkit.WebViewClient;
import com.inmobi.media.core.config.models.AdConfig;
import java.util.Arrays;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.tX, reason: case insensitive filesystem */
/* JADX INFO: loaded from: assets/audience_network/classes.dex */
public abstract class AbstractC2609tX extends WebView {
    public static byte[] A01;
    public static String[] A02;
    public static final String A03 = null;
    public boolean A00;

    public static String A0B(int r3, int r4, int r5) {
        byte[] r6 = Arrays.copyOfRange(A01, r3, r3 + r4);
        int r7 = 0;
    L4:
        if (r7 >= r6.length) goto L7;
        r6[r7] = (byte) ((r6[r7] ^ r5) ^ 105);
        r7 = r7 + 1;
        goto L4
    L7:
        return new String(r6);
    }

    public static void A0C() {
        A01 = new byte[]{87, 112, 120, 125, 116, 117, 49, 101, 126, 49, 120, 127, 120, 101, 120, 112, 125, 120, 107, 116, 49, 82, 126, 126, 122, 120, 116, 92, 112, 127, 112, 118, 116, 99, 63, 92, 93, 43, 104, 121, 106, 120, 99, 110, 111, 27, 16, 7, 16, 2, 18, 3, 24, 1, 5, 75, 82, 64, 71, 122, 83, 76, 64, 82};
    }

    public abstract WebChromeClient A0G();

    public abstract WebViewClient A0H();

    static {
        A02 = new String[]{"wCfyxoFTZ1jJ20JoleL2PfrggSS6BF65", "Rc2rUHoB5tN3gwl7phNiRTFEm74RUGaD", "k3E8g92vqjz0P264LqfNkGJlcmiFj3XN", "5IFC", "4VKGug1amLvDa4cy8fz1MnlZuIkeI9i2", "ilhy", "oZlIL0UAu4uBBRacqgrbUbhUTaUcQiCc", "IlF4AsfZVSat8w0D1JV7TLHsmvDiF9Hf"};
        A0C();
        A03 = AbstractC2609tX.class.getSimpleName();
    }

    public AbstractC2609tX(Activity r3, C0952Hc r4) {
        super(r3);
        A0E(r4);
    }

    public AbstractC2609tX(C0952Hc r3) {
        super(r3);
        A0E(r3);
    }

    public static void A0D(int r5) {
        C0951Hb context = AbstractC2096l9.A00();
        if (context == null) goto L6;
        InterfaceC2127le r4 = context.A08();
        C2129lg r3 = new C2129lg(A0B(35, 10, 98));
        r4.ABz(A0B(56, 8, 76), r5, r3);
        return;
    }

    private void A0E(C2097lA r7) {
        setWebChromeClient(A0G());
        setWebViewClient(A0H());
        AbstractC2615td.A04(this);
        getSettings().setJavaScriptEnabled(true);
        getSettings().setDomStorageEnabled(true);
        getSettings().setMediaPlaybackRequiresUserGesture(false);
        if (r7.A05().AB6() == false) goto L5;
        setWebContentsDebuggingEnabled(true);
    L5:
        setHorizontalScrollBarEnabled(false);
        setHorizontalScrollbarOverlay(false);
        setVerticalScrollBarEnabled(false);
        setVerticalScrollbarOverlay(false);
        CookieManager.getInstance().setAcceptThirdPartyCookies(this, true);     // Catch: Exception -> L7
        return;
    L7:
        String r4 = A03;
        String[] r3 = A02;
        String r5 = r3[5];
        String r6 = r3[3];
        if (r5.length() == r6.length()) goto L11;
        Exception e3 = new RuntimeException();
        throw e3;
    L11:
        String[] r8 = A02;
        r8[2] = "3PNmPrSUWzxeiAB5I9EQOdArp4AOyYx8";
        r8[1] = "IwiUK4Jj6dujXEYBYevDXKu5TYuHUrzl";
        Log.w(r4, A0B(0, 35, AdConfig.DEFAULT_PING_V2_INTERVAL_NORMAL));
    }

    private void A0F(String r5) {
        loadUrl(A0B(45, 11, 24) + r5);
    }

    public final void A0I(String r3) {
        evaluateJavascript(r3, null);     // Catch: IllegalStateException -> L4
        return;
    L4:
        A0F(r3);
    }

    public final boolean A0J() {
        return this.A00;
    }

    @Override // android.webkit.WebView
    public void destroy() {
        this.A00 = true;
        super.destroy();
    }
}
