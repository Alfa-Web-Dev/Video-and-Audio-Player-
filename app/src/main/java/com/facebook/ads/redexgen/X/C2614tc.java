package com.facebook.ads.redexgen.X;

import android.graphics.Bitmap;
import android.net.Uri;
import android.net.http.SslError;
import android.os.Handler;
import android.util.Log;
import android.webkit.RenderProcessGoneDetail;
import android.webkit.SslErrorHandler;
import android.webkit.WebResourceError;
import android.webkit.WebResourceRequest;
import android.webkit.WebResourceResponse;
import android.webkit.WebView;
import android.webkit.WebViewClient;
import androidx.media3.muxer.WebmConstants;
import com.facebook.ads.internal.api.BuildConfigApi;
import com.facebook.ads.internal.protocol.AdErrorType;
import com.vungle.ads.internal.protos.Sdk;
import java.io.ByteArrayInputStream;
import java.lang.ref.WeakReference;
import java.nio.charset.StandardCharsets;
import java.util.Arrays;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicReference;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.tc, reason: case insensitive filesystem */
/* JADX INFO: loaded from: assets/audience_network/classes.dex */
public class C2614tc extends WebViewClient {
    public static byte[] A0A;
    public static String[] A0B;
    public boolean A00;
    public final C0952Hc A01;
    public final WeakReference<C0888Ep> A02;
    public final WeakReference<InterfaceC2612ta> A03;
    public final WeakReference<AtomicBoolean> A04;
    public final WeakReference<C2419qT> A05;
    public final WeakReference<C1518bf> A06;
    public final AtomicInteger A07;
    public final AtomicReference<String> A08;
    public final boolean A09;

    public static String A01(int r3, int r4, int r5) {
        byte[] r6 = Arrays.copyOfRange(A0A, r3, r3 + r4);
        int r7 = 0;
    L4:
        if (r7 >= r6.length) goto L7;
        r6[r7] = (byte) ((r6[r7] ^ r5) ^ 74);
        r7 = r7 + 1;
        goto L4
    L7:
        return new String(r6);
    }

    public static void A02() {
        A0A = new byte[]{92, 126, 124, 119, 122, 50, 92, 112, 113, 107, 109, 112, 115, 83, 114, 121, 126, 114, 115, 55, 4, 19, 30, 7, 19, 6, 27, 28, 21, 82, 39, 32, 59, 82, 34, 19, 6, 26, 82, 20, 29, 0, 82, 52, 27, 30, 23, 82, 51, 17, 17, 23, 1, 1, 82, 71, 122, 118, 112, 99, 34, 102, 99, 118, 99, 56, 34, 53, 41, 41, 45, 93, 56, 15, 15, 18, 15, 53, 14, 19, 1, 6, 5, 64, 50, 5, 17, 21, 5, 19, 20, 64, 6, 15, 18, 64, 38, 9, 12, 5, 64, 33, 3, 3, 5, 19, 19, 64, 49, 10, 23, 5, 2, 1, 68, 54, 1, 21, 17, 1, 23, 16, 68, 2, 11, 22, 68, 34, 13, 8, 1, 68, 37, 7, 7, 1, 23, 23, 68, 0, 1, 10, 13, 1, 0, 98, 99, 104, 111, 99, 98, 89, 115, 116, 111, 89, 118, 103, 114, 110, 34, 37, 50, 45, 39, 43, 42, 106, 45, 39, 43, 19, 28, 25, 16, 32, 43, 58, 116, 116, 11, 28, 28, 17, 11, 3, 30, 26, 23, 17, 28, 11, 29, 30, 1, 0, 29, 11, 118, 119, 53, 107, 108, 119, 106, 125, 120, 111, 123, 127, 111, 121, 126, 85, 99, 110, 126, 111, 114, 126, 37, 122, 102, 107, 99, 100, 10, 29, 16, 21, 24, 35, 12, 29, 8, 20, 27, 9, 14, 51, 26, 5, 9, 27};
    }

    /* JADX WARN: Failed to parse debug info
    java.lang.ArrayIndexOutOfBoundsException
     */
    public static boolean A09(String r3, List<String> r4) {
        String r5 = r3.toLowerCase(Locale.getDefault());
        Iterator<String> r6 = r4.iterator();
    L4:
        if (r6.hasNext() == false) goto L9;
        if (r5.startsWith(r6.next()) == false) goto L4;
        return true;
    L9:
        return false;
    }

    static {
        A0B = new String[]{"dutFbLT0SJ7F8tp2omMpyLiOAYVHs", "eQZAVGISCoayl61p0XGnY6zF77MwgQ", "oGFUl4XXjxY0ysGh9uHTM5Bs0jmGzYfS", "nw1FzUJk4sGWtK2y2h7dLK31U1IoYOTN", "MQohGS04hBsrr", "rz5lEB2hDVgjaI0SM6Y5mQ12Lmz2ba", "Gakm8d7sZsS0Gn2hVSl3GYNL92Z8TRo6", "Ty7sQNcmLenaFb4R0BQbvtPuiVx7Fgst"};
        A02();
    }

    public C2614tc(C0952Hc r3, WeakReference<InterfaceC2612ta> r4, WeakReference<C1518bf> r5, WeakReference<C2419qT> r6, WeakReference<AtomicBoolean> checkAssetsByJavascriptBridge, WeakReference<C0888Ep> r7, AtomicInteger r8, AtomicReference<String> requestId, boolean r10) {
        this.A00 = false;
        this.A01 = r3;
        this.A03 = r4;
        this.A06 = r5;
        this.A05 = r6;
        this.A04 = checkAssetsByJavascriptBridge;
        this.A02 = r7;
        this.A07 = r8;
        this.A08 = requestId;
        this.A09 = r10;
    }

    private WebResourceResponse A00() {
        String r6 = StandardCharsets.UTF_8.name();
        Map r9 = Collections.singletonMap(A01(0, 13, 85), A01(198, 8, 82));
        ByteArrayInputStream r10 = new ByteArrayInputStream(A01(13, 6, 93).getBytes());
        return new WebResourceResponse(A01(Sdk.SDKError.Reason.AD_RESPONSE_INVALID_TEMPLATE_TYPE_VALUE, 10, 64), r6, 403, A01(13, 6, 93), r9, r10);
    }

    private void A03(int r4, String r5) {
        if (A01(175, 23, 4).equals(r5) == false) goto L6;
        this.A01.A0F().AMI();
        return;
    L6:
        this.A01.A0F().AMJ(r4, r5);
        if (A0B[3].charAt(13) != 'K') goto L9;
        A0B[2] = "XsLUUp7nqHFiRWgs1yCq1ROdvH3XZYI8";
        if (this.A03.get() == null) goto L14;
        this.A03.get().AEw(r4, r5);
        return;
    L14:
        return;
    L9:
        throw new RuntimeException();
    }

    private final void A04(WebResourceRequest r6, WebResourceResponse r7) {
        if (r6.getUrl().toString().toLowerCase(Locale.US).contains(A01(160, 11, 14)) == false) goto L5;
        return;
    L5:
        this.A01.A0F().AMN(r7.getStatusCode(), AbstractC2393q2.A01(r7.getStatusCode(), A01(67, 10, 55), A01(0, 0, 49) + r6.getUrl()));
    }

    public static /* synthetic */ void A05(C2614tc r3, int r4, String r5) {
        r3.A03(r4, r5);
    }

    private void A06(String r9, String r10) {
        JSONObject r7 = new JSONObject();
        r7.put(A01(145, 15, 76), r9);     // Catch: JSONException -> L8
        r7.put(A01(Sdk.SDKError.Reason.PRIVACY_ICON_FALLBACK_ERROR_VALUE, 10, 54), r10);     // Catch: JSONException -> L8
        r7.put(A01(206, 10, 64), this.A08.get());     // Catch: JSONException -> L8
    L5:
        if (this.A01 == null) goto L11;
        this.A01.A08().ABz(A01(WebmConstants.MkvEbmlElement.VOID, 8, 38), AbstractC2128lf.A2c, new C2129lg(AdErrorType.WEB_VIEW_CACHE_FILE_WAS_DENIED.getDefaultErrorMessage(), A01(55, 12, 72) + r7.toString()));
        return;
    }

    private boolean A07(Uri r8) {
        String r4 = r8.getPath();
        String r5 = r8.getScheme();
        if (r4 == null) goto L19;
        if (r5 == null) goto L19;
        String r3 = A01(WebmConstants.MkvEbmlElement.PREV_SIZE, 4, 63);
        String path = A0B[4];
        if (path.length() == 8) goto L24;
        A0B[6] = "e0NZ0IpncKNbspdHVbaE77hYKi1pXgCT";
        if (r5.equals(r3) == false) goto L19;
        if (BuildConfigApi.isDebug() == false) goto L12;
        StringBuilder r6 = new StringBuilder();
        String path2 = A01(19, 36, 56);
        r6.append(path2).append(r4).toString();
    L12:
        List<String> r7 = C2088kz.A09(this.A01);
        boolean r9 = A09(r4, r7);
        if (r9 == false) goto L15;
    L18:
        return r9;
    L15:
        if (BuildConfigApi.isDebug() == false) goto L17;
        StringBuilder r10 = new StringBuilder();
        String path3 = A01(77, 31, 42);
        r10.append(path3).append(r4).toString();
    L17:
        String r11 = C0888Ep.A01();
        String path4 = A01(108, 37, 46);
        Log.w(r11, path4);
        String path5 = r7.toString();
        A06(r4, path5);
    L24:
        throw new RuntimeException();
    L19:
        String scheme = A0B[7];
        if (scheme.charAt(29) == 'S') goto L24;
        A0B[2] = "yXDUwGubOAV6buqiBYARa4GXiUTiAdtJ";
        return true;
    }

    public static /* synthetic */ boolean A08(C2614tc r3) {
        return r3.A00;
    }

    @Override // android.webkit.WebViewClient
    public final void onPageFinished(WebView r4, String r5) {
        InterfaceC1642df r3 = this.A01.A0F();
        if (this.A02.get() == null) goto L17;
        boolean r6 = true;
    L5:
        r3.AMK(r6);
        if (this.A02.get() == null) goto L13;
        if (this.A04.get() == null) goto L13;
        if (this.A04.get().get() == true) goto L13;
        this.A02.get().A0K();
    L13:
        if (this.A03.get() == null) goto L15;
        this.A03.get().AGE();
    L15:
        this.A00 = true;
        return;
    L17:
        r6 = false;
        goto L5
    }

    @Override // android.webkit.WebViewClient
    public final void onPageStarted(WebView r5, String r6, Bitmap r7) {
        super.onPageStarted(r5, r6, r7);
        this.A01.A0F().AML();
        new Handler().postDelayed(new C0889Eq(this), this.A07.get());
    }

    @Override // android.webkit.WebViewClient
    public final void onReceivedError(WebView r3, int r4, String r5, String r6) {
        this.A00 = true;
        A03(r4, r5);
    }

    @Override // android.webkit.WebViewClient
    public final void onReceivedError(WebView r6, WebResourceRequest r7, WebResourceError r8) {
        boolean r3 = C2205mv.A11(this.A01);
        String r4 = A01(0, 0, 49);
        if (r3 == false) goto L5;
    L6:
        this.A00 = true;
        A03(r8.getErrorCode(), r4 + r8.getDescription());
        return;
    L5:
        if (r7.isForMainFrame() == true) goto L6;
        this.A01.A0F().AMM(AbstractC2393q2.A01(r8.getErrorCode(), r4 + r8.getDescription(), r4 + r7.getUrl()));
    }

    @Override // android.webkit.WebViewClient
    public final void onReceivedHttpError(WebView r3, WebResourceRequest r4, WebResourceResponse r5) {
        super.onReceivedHttpError(r3, r4, r5);
        A04(r4, r5);
    }

    @Override // android.webkit.WebViewClient
    public final void onReceivedSslError(WebView r3, SslErrorHandler r4, SslError r5) {
        this.A01.A0F().AMO();
        r4.cancel();
    }

    @Override // android.webkit.WebViewClient
    public final boolean onRenderProcessGone(WebView r3, RenderProcessGoneDetail r4) {
        AbstractC2609tX.A0D(AbstractC2128lf.A2b);
        InterfaceC2612ta adWebViewListener = this.A03.get();
        if (adWebViewListener == null) goto L7;
        adWebViewListener.AHu();
        return true;
    L7:
        return true;
    }

    @Override // android.webkit.WebViewClient
    public final WebResourceResponse shouldInterceptRequest(WebView r3, WebResourceRequest r4) {
        Uri r5 = r4.getUrl();
        if (this.A09 == false) goto L9;
        if (A07(r5) == true) goto L9;
        WebResourceResponse r6 = A00();
        A04(r4, r6);
        return r6;
    L9:
        return super.shouldInterceptRequest(r3, r4);
    }

    @Override // android.webkit.WebViewClient
    public final boolean shouldOverrideUrlLoading(WebView r4, String r5) {
        if (this.A03.get() == null) goto L7;
        this.A03.get().AEN(r5, new C2620ti().A05(this.A06.get()).A04(this.A05.get()).A07());
        return true;
    L7:
        return true;
    }
}
