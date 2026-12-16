package com.facebook.ads.redexgen.X;

import android.util.Log;
import android.webkit.WebResourceRequest;
import android.webkit.WebResourceResponse;
import androidx.media3.muxer.WebmConstants;
import com.bytedance.sdk.openadsdk.TTAdConstant;
import com.vungle.ads.internal.protos.Sdk;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.io.InputStream;
import java.net.URLConnection;
import java.util.Arrays;
import java.util.HashMap;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.0U, reason: invalid class name */
/* JADX INFO: loaded from: assets/audience_network/classes.dex */
public final class C0U {
    public static byte[] A00;
    public static String[] A01;
    public static final String A02 = null;

    public static String A03(int r3, int r4, int r5) {
        byte[] r6 = Arrays.copyOfRange(A00, r3, r3 + r4);
        int r7 = 0;
    L4:
        if (r7 >= r6.length) goto L7;
        r6[r7] = (byte) ((r6[r7] - r5) - 105);
        r7 = r7 + 1;
        goto L4
    L7:
        return new String(r6);
    }

    public static void A04() {
        byte[] r3 = {21, 51, 53, 58, 55, -14, 63, 59, 69, 69, -14, 56, 65, 68, -14, 56, 59, 62, 55, -14, 71, 68, 62, 12, -14, -61, -31, -29, -24, -27, -96, -19, -23, -13, -13, -96, -26, -17, -14, -96, -23, -19, -31, -25, -27, -96, -11, -14, -20, -70, -96, 33, 37, 48, -46, -1, -1, -4, -1, -83, -4, -3, -14, -5, -10, -5, -12, -83, -16, -18, -16, -11, -14, -15, -83, -13, -10, -7, -14, -83, -13, -4, -1, -83, 2, -1, -7, -57, -83, -26, -30, -31, 21, 4, 9, 5, 14, 3, 5, -18, 5, 20, 23, 15, 18, 11, -61, -65, -56, -22, -25, -37, -35, -21, -21, -31, -26, -33, -104, -34, -31, -28, -35, -104, -19, -22, -28, -78, -104, -2, 32, 29, 17, 19, 33, 33, 23, 28, 21, -50, 23, 27, 15, 21, 19, -50, 35, 32, 26, -24, -50, -7, 27, 24, 12, 14, 28, 28, 18, 23, 16, -55, 31, 18, 13, 14, 24, -55, 30, 27, 21, -29, -55, 73, 88, 81, -16, -5, -6, -9, -15};
        String[] r4 = A01;
        String r5 = r4[7];
        String r6 = r4[2];
        if (r5.charAt(12) != r6.charAt(12)) goto L5;
        A01[1] = "7l6kM9ADseoG9RLfCJpKjz7J";
        A00 = r3;
        return;
    L5:
        throw new RuntimeException();
    }

    static {
        A01 = new String[]{"qzld4Qy39Azn7KYrj1sXbPZPr2qv6GgB", "1yyYiWnNu", "Zg1voNH89a01plQdKkVOTIE3hJJ00If9", "AO", "oO", "LhD7lTYtuMCYkgD1PnemOg5ERT23PX0", "YB3LukNHUN2DaV56yaS9yy46zwl6QYin", "pfYbPlfLNAe5pcAyURRpn9lPUi7k7Z7a"};
        A04();
        A02 = C0U.class.getSimpleName();
    }

    public C0U() {
    }

    public static WebResourceResponse A00(C0952Hc r8, C2088kz r9, WebResourceRequest r10, C1R r11, boolean r12) {
        String r3 = r10.getUrl().toString();
        if (r11.A05 == false) goto L31;
        return null;
    L31:
        HashMap r4 = new HashMap();     // Catch: IOException -> L28
        String r5 = URLConnection.guessContentTypeFromName(r3);     // Catch: IOException -> L28
        if (r11.A01.contains(r3) == false) goto L18;
        StringBuilder r6 = new StringBuilder();     // Catch: IOException -> L28
        String url = A03(108, 21, 15);     // Catch: IOException -> L28
        r6.append(url).append(r3).toString();     // Catch: IOException -> L28
        File cachedFile = r9.A0P(r3);     // Catch: IOException -> L28
        if (cachedFile == null) goto L16;
        if (r12 == false) goto L15;
        String url2 = r11.A00;     // Catch: IOException -> L28
        if (r3.equals(url2) == false) goto L15;
        final C0951Hb r7 = r8.A02();     // Catch: IOException -> L28
        final FileInputStream r13 = new FileInputStream(cachedFile);     // Catch: IOException -> L28
        final C0861Do r14 = new C0861Do(r8, r3);     // Catch: IOException -> L28
        return A02(r4, r5, new AnonymousClass25(r7, r13, r14));
    L15:
        return A01(r4, r5, cachedFile);
    L16:
        StringBuilder r15 = new StringBuilder();     // Catch: IOException -> L28
        String url3 = A03(0, 25, 105);     // Catch: IOException -> L28
        r15.append(url3).append(r3).toString();     // Catch: IOException -> L28
    L18:
        if (r11.A02.contains(r3) == false) goto L25;
        StringBuilder r16 = new StringBuilder();     // Catch: IOException -> L28
        String url4 = A03(129, 22, 69);     // Catch: IOException -> L28
        r16.append(url4).append(r3).toString();     // Catch: IOException -> L28
        File r17 = r9.A0Q(r3);     // Catch: IOException -> L28
        if (r17 != null) goto L22;
        StringBuilder r18 = new StringBuilder();     // Catch: IOException -> L28
        String url5 = A03(25, 26, 23);     // Catch: IOException -> L28
        r18.append(url5).append(r3).toString();     // Catch: IOException -> L28
        goto L25
    L22:
        return A01(r4, r5, r17);
    L25:
        if (r11.A03.contains(r3) == false) goto L30;
        StringBuilder r19 = new StringBuilder();     // Catch: IOException -> L28
        String url6 = A03(151, 22, 64);     // Catch: IOException -> L28
        r19.append(url6).append(r3).toString();     // Catch: IOException -> L28
        return AbstractC1655dt.A00(r8, r10, r10.getUrl(), r5, r4);
    L30:
        return null;
    L28:
        e = move-exception;
        StringBuilder r20 = new StringBuilder();
        String url7 = A03(54, 35, 36);
        String mimeType = r20.append(url7).append(r3).toString();
        String url8 = A03(89, 17, 55);
        Log.e(url8, mimeType, e);
        goto L30
    }

    public static WebResourceResponse A01(HashMap<String, String> responseHeaders, String r3, File r4) throws FileNotFoundException {
        return A02(responseHeaders, r3, new FileInputStream(r4));
    }

    public static WebResourceResponse A02(HashMap<String, String> responseHeaders, String r9, InputStream r10) {
        return new WebResourceResponse(r9, null, 200, A03(106, 2, 11), responseHeaders, r10);
    }

    public static void A05(C2097lA r5, String r6, String r7) {
        C2129lg r4 = new C2129lg(A03(51, 3, 116));
        r4.A05(1);
        JSONObject r3 = new JSONObject();     // Catch: JSONException -> L6
        r3.put(A03(WebmConstants.MkvEbmlElement.PIXEL_WIDTH, 2, 31), r6);     // Catch: JSONException -> L6
        r3.put(A03(178, 3, 28), r7);     // Catch: JSONException -> L6
        r4.A07(r3);     // Catch: JSONException -> L6
    L4:
        r5.A08().AC0(A03(TTAdConstant.IMAGE_MODE_VERTICAL_IMG_173, 3, Sdk.SDKError.Reason.INVALID_LOG_ERROR_ENDPOINT_VALUE), AbstractC2128lf.A12, r4);
    }

    public static /* synthetic */ void A06(C2097lA r3, String r4, String r5) {
        A05(r3, r4, r5);
    }
}
