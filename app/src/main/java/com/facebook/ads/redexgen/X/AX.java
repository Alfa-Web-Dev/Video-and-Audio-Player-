package com.facebook.ads.redexgen.X;

import android.util.Log;
import com.vungle.ads.internal.protos.Sdk;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.net.ConnectException;
import java.net.HttpURLConnection;
import java.net.Proxy;
import java.net.SocketException;
import java.net.SocketTimeoutException;
import java.net.URL;
import java.security.SecureRandom;
import java.util.Arrays;
import java.util.Locale;
import javax.net.ssl.HttpsURLConnection;
import javax.net.ssl.SSLContext;
import javax.net.ssl.SSLException;
import javax.net.ssl.SSLSession;
import javax.net.ssl.TrustManager;

/* JADX INFO: loaded from: assets/audience_network/classes.dex */
public abstract class AX implements InterfaceC1444aT {
    public static SSLContext A02;
    public static byte[] A03;
    public static String[] A04;
    public final InterfaceC1442aR A00;
    public final boolean A01;

    public static String A00(int r3, int r4, int r5) {
        byte[] r6 = Arrays.copyOfRange(A03, r3, r3 + r4);
        int r7 = 0;
    L4:
        if (r7 >= r6.length) goto L7;
        r6[r7] = (byte) ((r6[r7] - r5) - 14);
        r7 = r7 + 1;
        goto L4
    L7:
        return new String(r6);
    }

    public static void A02() {
        A03 = new byte[]{70, -121, 124, 70, 126, 121, 123, 125, 122, -121, -121, -125, 70, 123, -121, -123, -118, -49, -66, -118, -62, -67, -65, -63, -66, -53, -53, -57, -118, -65, -53, -55, -104, -70, -70, -68, -57, -53, -124, -102, -65, -72, -55, -54, -68, -53, -90, -59, -41, -51, -57, -74, -55, -43, -39, -55, -41, -40, -84, -59, -46, -56, -48, -55, -42, 114, -111, -93, -103, -109, -126, -107, -95, -91, -107, -93, -92, 120, -111, -98, -108, -100, -107, -94, 94, -97, -98, 117, -94, -94, -97, -94, -124, -80, -81, -75, -90, -81, -75, 110, -107, -70, -79, -90, -47, -20, -12, -9, -16, -17, -85, -1, -6, -85, -18, -3, -16, -20, -1, -16, -85, -38, -49, -85, -34, -34, -41, -85, -18, -6, -7, -1, -16, 3, -1, -70, -78, -71, -49, -50, -64, -89, -78};
    }

    static {
        A04 = new String[]{"rzjVC70O4bd9DzHjbWZgWXgUSmVLYSU4", "d5zo8W4K", "Hv98ROwnq0amXTKQof8zpMynpU6nXYzw", "m02wtPmJvn7xvEVIhgILVdsvYaekd1y1", "NwXA6aDXoJPzKJxJycW", "lujFiBBwg3lGF", "5iNla1hEs57TMoL8Mlh58N0Q757SBHKY", "iek06qmxI9TIJY"};
        A02();
    }

    public AX(InterfaceC1442aR r3, boolean r4) {
        this.A00 = r3;
        this.A01 = r4;
    }

    public static SSLContext A01() {
        if (A02 == null) goto L14;
    L8:
        SSLContext r3 = A02;
        if (A04[3].charAt(25) != 'a') goto L11;
        String[] r4 = A04;
        r4[2] = "8hMnjOyTpbJQb1slQ3UyoTsFqj7usGCv";
        r4[6] = "CamiAuKelugehhtOYX0XeGsbVkNLvlHT";
        return r3;
    L11:
        throw new RuntimeException();
    L14:
        TrustManager[] r5 = {new C1456af()};     // Catch: Exception -> L6
        SSLContext r6 = SSLContext.getInstance(A00(135, 3, 88));     // Catch: Exception -> L6
        r6.init(null, r5, new SecureRandom());     // Catch: Exception -> L6
        A02 = r6;     // Catch: Exception -> L6
    L6:
        e = move-exception;
        Log.e(A00(46, 19, 86), A00(104, 31, Sdk.SDKError.Reason.INVALID_METRICS_ENDPOINT_VALUE), e);
        goto L8
    }

    public static void A03(HttpURLConnection r3) {
        if ((r3 instanceof HttpsURLConnection) == false) goto L8;
        SSLContext context = A01();
        if (context == null) goto L9;
        ((HttpsURLConnection) r3).setSSLSocketFactory(context.getSocketFactory());
        ((HttpsURLConnection) r3).setHostnameVerifier(new C1468ar());
        return;
    L9:
        return;
    }

    private boolean A04(C1450aZ r5) {
        Throwable r3 = r5.getCause();
    L3:
        if (r3 == null) goto L16;
        if ((r3 instanceof SocketException) == true) goto L12;
        if ((r3 instanceof SocketTimeoutException) == true) goto L26;
        if ((r3 instanceof ConnectException) == true) goto L27;
        if ((r3 instanceof SSLException) == true) goto L28;
        r3 = r3.getCause();
        goto L3
    L28:
        return true;
    L27:
        return true;
    L26:
        return true;
    L12:
        return true;
    L16:
        if (A04[1].length() == 4) goto L19;
        A04[4] = "Q0cPEPQlPnXr9vF2tAe";
        return false;
    L19:
        Throwable cause = new RuntimeException();
        throw cause;
    }

    public static boolean A05(String r5) {
        String host = new URL(r5).getHost();     // Catch: Exception -> L12
        if (host != null) goto L6;
        return false;
    L6:
        String r3 = host.toLowerCase(Locale.US);     // Catch: Exception -> L12
        if (r3.endsWith(A00(0, 16, 10)) == true) goto L10;
        if (r3.endsWith(A00(16, 16, 78)) == true) goto L10;
        return false;
    L10:
        return true;
    L12:
        return false;
    }

    public static /* synthetic */ boolean A06(String r3, SSLSession r4) {
        return true;
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC1444aT
    public final boolean AEu(C1450aZ r6) {
        InterfaceC1504bR r4 = r6.A00();
        if (this.A00.ABH() == false) goto L6;
        Log.e(AX.class.getSimpleName(), A00(65, 27, 34), r6);
    L6:
        if (r4 == null) goto L11;
        if (r4.A9p() <= 0) goto L11;
        return true;
    L11:
        if (A04(r6) == false) goto L13;
        return true;
    L13:
        return false;
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC1444aT
    public final HttpURLConnection AHz(String r3, Proxy r4) throws IOException {
        URL url = new URL(r3);
        if (r4 != null) goto L11;
        HttpURLConnection uc = (HttpURLConnection) url.openConnection();
    L6:
        if (this.A01 == true) goto L8;
    L10:
        return uc;
    L8:
        if (A05(r3) == false) goto L10;
        A03(uc);
        goto L10
    L11:
        uc = (HttpURLConnection) url.openConnection(r4);
        goto L6
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC1444aT
    public final InputStream AI0(HttpURLConnection r3) throws IOException {
        return r3.getInputStream();
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC1444aT
    public final OutputStream AI1(HttpURLConnection r3) throws IOException {
        return r3.getOutputStream();
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC1444aT
    public final void AIK(HttpURLConnection r5, EnumC1455ae r6, String r7) throws IOException {
        r5.setRequestMethod(r6.A03());
        r5.setDoOutput(r6.A05());
        r5.setDoInput(r6.A04());
        if (r7 == null) goto L5;
        r5.setRequestProperty(A00(92, 12, 51), r7);
    L5:
        r5.setRequestProperty(A00(32, 14, 73), A00(138, 5, 108));
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC1444aT
    public final byte[] AIh(InputStream r8) throws IOException {
        byte[] r6 = new byte[16384];
        ByteArrayOutputStream r5 = new ByteArrayOutputStream();
    L3:
        int r4 = r8.read(r6);
        if (r4 == (-1)) goto L10;
        if (A04[4].length() != 19) goto L8;
        String[] r3 = A04;
        r3[2] = "eO7qbggyddGiOQuVn8N8jDULGwym82oB";
        r3[6] = "iN6CFd4LV6hdOWp44ZZbGtT2nODAuDvC";
        r5.write(r6, 0, r4);
        goto L3
    L8:
        throw new RuntimeException();
    L10:
        r5.flush();
        byte[] data = r5.toByteArray();
        return data;
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC1444aT
    public final void AMT(OutputStream r3, byte[] r4) throws IOException {
        r3.write(r4);
    }
}
