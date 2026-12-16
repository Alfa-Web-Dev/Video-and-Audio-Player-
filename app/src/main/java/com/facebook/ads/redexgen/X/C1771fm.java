package com.facebook.ads.redexgen.X;

import android.net.Uri;
import android.text.TextUtils;
import com.facebook.ads.AdSettings;
import com.facebook.ads.RewardData;
import java.util.Arrays;
import java.util.HashMap;
import java.util.Locale;
import java.util.concurrent.Executor;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.fm, reason: case insensitive filesystem */
/* JADX INFO: loaded from: assets/audience_network/classes.dex */
public final class C1771fm {
    public static byte[] A05;
    public static String[] A06;
    public Executor A00;
    public final C0952Hc A01;
    public final InterfaceC2461r9 A02;
    public final InterfaceC2517s3 A03;
    public final String A04;

    public static String A03(int r3, int r4, int r5) {
        byte[] r6 = Arrays.copyOfRange(A05, r3, r3 + r4);
        int r7 = 0;
    L4:
        if (r7 >= r6.length) goto L7;
        r6[r7] = (byte) ((r6[r7] ^ r5) ^ 42);
        r7 = r7 + 1;
        goto L4
    L7:
        return new String(r6);
    }

    public static void A05() {
        byte[] r3 = {99, 114, 114, 107, 102, 104, 116, 116, 112, 115, 58, 47, 47, 119, 119, 119, 46, 37, 115, 46, 102, 97, 99, 101, 98, 111, 111, 107, 46, 99, 111, 109, 47, 97, 117, 100, 105, 101, 110, 99, 101, 95, 110, 101, 116, 119, 111, 114, 107, 47, 115, 101, 114, 118, 101, 114, 95, 115, 105, 100, 101, 95, 114, 101, 119, 97, 114, 100, 76, 80, 80, 84, 87, 30, 11, 11, 83, 83, 83, 10, 66, 69, 71, 65, 70, 75, 75, 79, 10, 71, 75, 73, 11, 69, 81, 64, 77, 65, 74, 71, 65, 123, 74, 65, 80, 83, 75, 86, 79, 11, 87, 65, 86, 82, 65, 86, 123, 87, 77, 64, 65, 123, 86, 65, 83, 69, 86, 64, 67, 80, 120, 124, 97, 108, 97, 100, 120, 117};
        String[] r4 = A06;
        String r5 = r4[4];
        String r6 = r4[6];
        if (r5.length() != r6.length()) goto L5;
        String[] r7 = A06;
        r7[0] = "UxdDTxCBISRzTQMngmIIdhyBS5kV";
        r7[5] = "aUHRRDOUc27Pb9";
        A05 = r3;
        return;
    L5:
        throw new RuntimeException();
    }

    static {
        A06 = new String[]{"4IoXmskrHF1p6dXqKQn3apqXXvi8", "1tZtBqJSVjxeNtOdqegUYYfHC8", "yIG7nuwjW", "6uVpGgk4XMyp6iT3bnZwHJmMch5uofQt", "GVQj", "RdXauxF0SpMDtL", "yOCZ", "m5Wr6psr3K5zQ"};
        A05();
    }

    public C1771fm(C0952Hc r3, InterfaceC2517s3 r4, String r5, InterfaceC2461r9 r6) {
        this.A00 = ExecutorC2433qh.A06;
        this.A01 = r3;
        this.A03 = r4;
        this.A04 = r5;
        this.A02 = r6;
    }

    public static /* synthetic */ C0952Hc A00(C1771fm r3) {
        return r3.A01;
    }

    public static /* synthetic */ InterfaceC2461r9 A01(C1771fm r3) {
        return r3.A02;
    }

    public static /* synthetic */ InterfaceC2517s3 A02(C1771fm r3) {
        return r3.A03;
    }

    public static String A04(RewardData r5, String r6, String r7) {
        if (r5 == null) goto L11;
        String serverSideProxyURL = AdSettings.getUrlPrefix();
        if (serverSideProxyURL != null) goto L6;
    L7:
        String urlPrefix = A03(68, 60, 14);
    L8:
        Uri r3 = AbstractC2354pP.A00(urlPrefix);
        Uri.Builder uriBuilder = new Uri.Builder();
        String urlPrefix2 = r3.getScheme();
        uriBuilder.scheme(urlPrefix2);
        String urlPrefix3 = r3.getAuthority();
        uriBuilder.authority(urlPrefix3);
        String urlPrefix4 = r3.getPath();
        uriBuilder.path(urlPrefix4);
        String urlPrefix5 = r3.getQuery();
        uriBuilder.query(urlPrefix5);
        String urlPrefix6 = r3.getFragment();
        uriBuilder.fragment(urlPrefix6);
        String serverSideProxyURL2 = A03(134, 4, 59);
        String urlPrefix7 = r5.getUserID();
        uriBuilder.appendQueryParameter(serverSideProxyURL2, urlPrefix7);
        String serverSideProxyURL3 = A03(128, 2, 25);
        String urlPrefix8 = r5.getCurrency();
        uriBuilder.appendQueryParameter(serverSideProxyURL3, urlPrefix8);
        String urlPrefix9 = A03(130, 4, 34);
        uriBuilder.appendQueryParameter(urlPrefix9, r6);
        String urlPrefix10 = A03(0, 5, 40);
        uriBuilder.appendQueryParameter(urlPrefix10, r7);
        String urlPrefix11 = uriBuilder.build().toString();
        return urlPrefix11;
    L6:
        if (serverSideProxyURL.isEmpty() == true) goto L7;
        String urlPrefix12 = A03(5, 63, 42);
        urlPrefix = String.format(Locale.US, urlPrefix12, new Object[]{serverSideProxyURL});
        goto L8
    L11:
        return null;
    }

    public final void A06() {
        if (TextUtils.isEmpty(this.A04) == true) goto L6;
        HashMap r3 = new HashMap();
        C1403Zn r4 = new C1403Zn(this.A01, r3);
        r4.A09(new C0807Bm(this));
        r4.A0B(this.A00, new String[]{this.A04});
        return;
    }
}
