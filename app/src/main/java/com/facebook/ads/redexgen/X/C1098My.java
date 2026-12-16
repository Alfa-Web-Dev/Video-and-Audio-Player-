package com.facebook.ads.redexgen.X;

import android.util.Log;
import androidx.media3.muxer.WebmConstants;
import com.vungle.ads.internal.protos.Sdk;
import java.io.BufferedInputStream;
import java.io.IOException;
import java.io.InputStream;
import java.net.HttpURLConnection;
import java.net.URL;
import java.util.Arrays;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.My, reason: case insensitive filesystem */
/* JADX INFO: loaded from: assets/audience_network/classes.dex */
public final class C1098My implements InterfaceC1634dX {
    public static String A07;
    public static byte[] A08;
    public static String[] A09;
    public int A00;
    public InputStream A01;
    public HttpURLConnection A02;
    public final String A03;
    public volatile int A04;
    public volatile int A05;
    public volatile String A06;

    public static String A01(int r4, int r5, int r6) {
        byte[] r7 = Arrays.copyOfRange(A08, r4, r4 + r5);
        int r8 = 0;
    L4:
        if (r8 >= r7.length) goto L11;
        byte r3 = (byte) ((r7[r8] - r6) - 93);
        if (A09[7].charAt(10) == 'N') goto L9;
        A09[3] = "xmylGJpTyqy6yVXTtCE3KaogQJsBWdto";
        r7[r8] = r3;
        r8 = r8 + 1;
        goto L4
    L9:
        throw new RuntimeException();
    L11:
        return new String(r7);
    }

    public static void A04() {
        A08 = new byte[]{-65, 8, 18, -65, 8, 13, 19, 4, 17, 17, 20, 15, 19, 4, 3, -65, 19, 14, -65, -45, 42, 28, 39, 27, -45, 34, 25, 25, 38, 24, 39, -45, -19, -31, 36, 48, 47, 53, 38, 47, 53, -18, 45, 38, 47, 40, 53, 41, -5, -31, -100, -84, -110, -43, -31, -32, -32, -41, -43, -26, -37, -31, -32, -110, -37, -27, -110, -45, -44, -27, -41, -32, -26, -109, 8, 52, 51, 57, 42, 51, 57, -27, 46, 51, 43, 52, -27, 43, 52, 55, -27, 37, -1, 44, 44, 41, 44, -38, 30, 35, 45, 29, 41, 40, 40, 31, 29, 46, 35, 40, 33, -38, 2, 46, 46, 42, 15, 44, 38, -3, 41, 40, 40, 31, 29, 46, 35, 41, 40, -17, 28, 28, 25, 28, -54, 16, 15, 30, 13, 18, 19, 24, 17, -54, 19, 24, 16, 25, -54, 16, 28, 25, 23, -54, -31, 14, 14, 11, 14, -68, 11, 12, 1, 10, 5, 10, 3, -68, -1, 11, 10, 10, 1, -1, 16, 5, 11, 10, -68, 2, 11, 14, -68, 10, 55, 55, 52, 55, -27, 55, 42, 38, 41, 46, 51, 44, -27, 41, 38, 57, 38, -27, 43, 55, 52, 50, -27, -50, -6, -6, -10, -37, -8, -14, -39, -11, -5, -8, -23, -21, 1, -5, -8, -14, -61, -83, -38, -3, -15, -17, 2, -9, -3, -4, 18, 51, 40, 49, -29, 38, 50, 49, 49, 40, 38, 55, 44, 50, 49, -29, -21, -6, 7, 0, -2, -53, -34, -38, -35, -103, -36, -24, -25, -19, -34, -25, -19, -103, -30, -25, -33, -24, -103, -33, -21, -24, -26, -103, 15, 34, 30, 33, 38, 43, 36, -35, 48, 44, 50, 47, 32, 34, -35, 27, 54, 54, -25, 52, 40, 53, 64, -25, 57, 44, 43, 48, 57, 44, 42, 59, 58, 1, -25, -9, -47, -73, 4, 0, 4, -4, -47, -73, 62, 85, 80, 65, 79, 25, 49};
    }

    static {
        A09 = new String[]{"0sQYFfkZHHeVMKUBSEw8nV", "OMjsYZjecgzBPFsO2qu9DXSbxh5JXpo7", "UT2rHb55ERwVxNOqpRWPVvfe1UkWVyPP", "dnZnJ0uYb7k8tLcQy7f3QyFDUQrwjEiR", "oxpcdWRNT0kUjhHWpmvIkR5l", "M5dLDfrAE2TxcxVuZGCd0hZ7u7RiqVG3", "YVmAwTI", "30bRwIya64cDsyZ9K4ZP4bQrXzvqCneG"};
        A04();
        A07 = C1098My.class.getSimpleName();
    }

    public C1098My(String r3) {
        this(r3, C1632dV.A01(r3));
    }

    public C1098My(String r3, int r4) {
        this(r3);
        this.A00 = r4;
    }

    public C1098My(String r3, String r4) {
        this.A05 = Integer.MIN_VALUE;
        this.A00 = -1;
        this.A03 = (String) AbstractC1633dW.A00(r3);
        this.A06 = r4;
    }

    private int A00(HttpURLConnection r3, int r4, int r5) throws IOException {
        int r6 = r3.getContentLength();
        if (r5 != 200) goto L6;
        return r6;
    L6:
        if (r5 != 206) goto L10;
        return r6 + r4;
    L10:
        return this.A05;
    }

    private HttpURLConnection A02(int r9, int r10) throws IOException, N2 {
        int r4 = 0;
        String r6 = this.A03;
    L3:
        StringBuilder r3 = new StringBuilder().append(A01(234, 16, 102));
        if (r9 <= 0) goto L27;
        String r5 = A01(19, 13, 86) + r9;
    L6:
        r3.append(r5).append(A01(15, 4, 66)).append(r6).toString();
        HttpURLConnection r7 = (HttpURLConnection) new URL(r6).openConnection();
        if (r9 <= 0) goto L9;
        r7.setRequestProperty(A01(250, 5, 60), A01(322, 6, 127) + r9 + A01(50, 1, 18));
    L9:
        if (r10 <= 0) goto L11;
        r7.setConnectTimeout(r10);
        r7.setReadTimeout(r10);
    L11:
        int code = r7.getResponseCode();
        this.A04 = code;
        String[] r8 = A09;
        String url = r8[1];
        String r11 = r8[5];
        int r12 = url.charAt(4);
        int redirectCount = r11.charAt(4);
        if (r12 == redirectCount) goto L31;
        String[] r13 = A09;
        r13[2] = "PLgwygtF0FJvu0SiSas8utQP577qcxnM";
        r13[0] = "YPLv6eSsZkmOoYsRk43xhT";
        if (code != 301) goto L16;
    L19:
        int code2 = 1;
    L20:
        if (code2 == 0) goto L23;
        r6 = r7.getHeaderField(A01(Sdk.SDKError.Reason.PRIVACY_ICON_FALLBACK_ERROR_VALUE, 8, 49));
        r4 = r4 + 1;
        r7.disconnect();
    L23:
        if (r4 > 5) goto L28;
        if (code2 != 0) goto L3;
        return r7;
    L28:
        String url2 = A01(293, 20, 106) + r4;
        throw new N2(url2);
    L16:
        if (code == 302) goto L19;
        if (code == 303) goto L19;
        code2 = 0;
        goto L20
    L31:
        throw new RuntimeException();
    L27:
        r5 = A01(0, 0, 78);
        goto L6
    }

    private void A03() throws N2 {
        String r3 = A01(255, 23, 28) + this.A03;
        HttpURLConnection r7 = null;
        InputStream r6 = null;
        r7 = A02(0, 10000);     // Catch: IOException -> L11 Throwable -> L17
        this.A05 = r7.getContentLength();     // Catch: IOException -> L11 Throwable -> L17
        this.A06 = r7.getContentType();     // Catch: IOException -> L11 Throwable -> L17
        r6 = r7.getInputStream();     // Catch: IOException -> L11 Throwable -> L17
        Log.i(A07, A01(74, 18, 104) + this.A03 + A01(313, 9, 58) + this.A06 + A01(32, 18, 100) + this.A05);     // Catch: IOException -> L11 Throwable -> L17
        C1632dV.A05(r6);
        String[] r4 = A09;
        if (r4[6].length() == r4[4].length()) goto L10;
        A09[3] = "wXbsZKrVFoHdOYHZfC25A956bVUh0jFV";
        if (r7 == null) goto L22;
    L15:
        r7.disconnect();
    L22:
        return;
    L10:
        throw new RuntimeException();
    L17:
        th = move-exception;
        C1632dV.A05(r6);
        if (r7 == null) goto L21;
        r7.disconnect();
    L21:
        throw th;
    L11:
        e = move-exception;
        Log.e(A07, A01(129, 25, 77) + this.A03, e);     // Catch: Throwable -> L17
        C1632dV.A05(r6);
        if (r7 == null) goto L22;
        goto L15
    }

    private final void A05(int r6, int r7) throws N2 {
        this.A02 = A02(r6, r7);     // Catch: IOException -> L4
        this.A06 = this.A02.getContentType();     // Catch: IOException -> L4
        this.A01 = new BufferedInputStream(this.A02.getInputStream(), 8192);     // Catch: IOException -> L4
        this.A05 = A00(this.A02, r6, this.A02.getResponseCode());     // Catch: IOException -> L4
        return;
    L4:
        e = move-exception;
        throw new N2(A01(WebmConstants.MkvEbmlElement.FLAG_INTERLACED, 29, 63) + this.A03 + A01(19, 13, 86) + r6, e);
    }

    public final int A06() {
        return this.A04;
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC1634dX
    public final void AHx(int r3) throws N2 {
        A05(r3, this.A00);
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC1634dX
    public final void close() throws N2 {
        if (this.A02 != null) goto L9;
        return;
    L9:
        this.A02.disconnect();     // Catch: NullPointerException -> L5
        return;
    L5:
        e = move-exception;
        throw new N2(A01(92, 37, 93), e);
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC1634dX
    public final synchronized int length() throws N2 {
        monitor-enter(this);
    L9:
        th = move-exception;
        throw th;
    L4:
        if (this.A05 != Integer.MIN_VALUE) goto L6;
        A03();     // Catch: Throwable -> L9
    L6:
        int r3 = this.A05;     // Catch: Throwable -> L9
        monitor-exit(this);
        return r3;
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC1634dX
    public final int read(byte[] r6) throws N2 {
        InputStream r4 = this.A01;
        String r3 = A01(WebmConstants.MkvEbmlElement.CUE_TRACK_POSITIONS, 24, 104);
        if (r4 == null) goto L13;
        return this.A01.read(r6, 0, r6.length);
    L9:
        e = move-exception;
        final String r5 = A01(278, 15, 96) + this.A03 + A01(0, 15, 66);
        throw new AnonymousClass86(r5, e);
    L6:
        e = move-exception;
        throw new N2(r3 + this.A03, e);
    L13:
        throw new N2(r3 + this.A03 + A01(51, 23, 21));
    }

    public final String toString() {
        return A01(207, 19, 41) + this.A03 + A01(Sdk.SDKError.Reason.EMBEDDED_BROWSER_NAVIGATION_FAILED_VALUE, 1, 87);
    }
}
