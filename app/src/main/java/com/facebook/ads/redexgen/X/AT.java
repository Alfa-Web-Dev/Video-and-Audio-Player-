package com.facebook.ads.redexgen.X;

import android.util.Log;
import java.io.IOException;
import java.net.HttpURLConnection;
import java.util.Arrays;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: assets/audience_network/classes.dex */
public final class AT implements InterfaceC1504bR {
    public static byte[] A04;
    public int A00;
    public String A01;
    public Map<String, List<String>> A02;
    public byte[] A03;

    static {
        A01();
    }

    public static String A00(int r3, int r4, int r5) {
        byte[] r6 = Arrays.copyOfRange(A04, r3, r3 + r4);
        int r7 = 0;
    L4:
        if (r7 >= r6.length) goto L7;
        r6[r7] = (byte) ((r6[r7] - r5) - 65);
        r7 = r7 + 1;
        goto L4
    L7:
        return new String(r6);
    }

    public static void A01() {
        A04 = new byte[]{-79, -56, -41, -38, -46, -43, -50, -125, -56, -43, -43, -46, -43};
    }

    public AT(HttpURLConnection r6, byte[] r7) {
        this.A00 = r6.getResponseCode();     // Catch: IOException -> L4
        this.A01 = r6.getURL().toString();     // Catch: IOException -> L4
    L6:
        this.A02 = r6.getHeaderFields();
        this.A03 = r7;
        return;
    L4:
        e = move-exception;
        Log.e(getClass().getSimpleName(), A00(0, 13, 34), e);
        goto L6
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC1504bR
    public final byte[] A7c() {
        return this.A03;
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC1504bR
    public final String A7d() {
        if (this.A03 != null) goto L5;
        return null;
    L5:
        return new String(this.A03);
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC1504bR
    public final Map<String, List<String>> A8q() {
        return this.A02;
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC1504bR
    public final int A9p() {
        return this.A00;
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC1504bR
    public final String getUrl() {
        return this.A01;
    }
}
