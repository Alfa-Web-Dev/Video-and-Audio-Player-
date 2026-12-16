package com.facebook.ads.redexgen.X;

import android.webkit.ConsoleMessage;
import android.webkit.WebChromeClient;
import android.webkit.WebView;
import com.facebook.ads.internal.api.BuildConfigApi;
import java.util.Arrays;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.tb, reason: case insensitive filesystem */
/* JADX INFO: loaded from: assets/audience_network/classes.dex */
public class C2613tb extends WebChromeClient {
    public static byte[] A00;

    static {
        A01();
    }

    public static String A00(int r3, int r4, int r5) {
        byte[] r6 = Arrays.copyOfRange(A00, r3, r3 + r4);
        int r7 = 0;
    L4:
        if (r7 >= r6.length) goto L7;
        r6[r7] = (byte) ((r6[r7] - r5) - 68);
        r7 = r7 + 1;
        goto L4
    L7:
        return new String(r6);
    }

    public static void A01() {
        A00 = new byte[]{-91, -47, -48, -43, -47, -50, -57, -126, -49, -57, -43, -43, -61, -55, -57, -100, -126, -102, -67, -81, -78, -73, -68, -75, 110, -66, -64, -67, -75, -64, -77, -63, -63, -120, 110};
    }

    public C2613tb() {
    }

    @Override // android.webkit.WebChromeClient
    public final boolean onConsoleMessage(ConsoleMessage r5) {
        if (BuildConfigApi.isDebug() == false) goto L7;
        String r3 = A00(0, 17, 30) + r5.message();
        return true;
    L7:
        return true;
    }

    @Override // android.webkit.WebChromeClient
    public final void onProgressChanged(WebView r5, int r6) {
        if (BuildConfigApi.isDebug() == false) goto L6;
        String r3 = A00(17, 18, 10) + r6;
        return;
    }
}
