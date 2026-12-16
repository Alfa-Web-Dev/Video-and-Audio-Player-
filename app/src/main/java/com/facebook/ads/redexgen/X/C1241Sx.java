package com.facebook.ads.redexgen.X;

import android.media.MediaCodec;
import com.vungle.ads.internal.protos.Sdk;
import java.util.Arrays;
import org.chromium.net.NetError;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.Sx, reason: case insensitive filesystem */
/* JADX INFO: loaded from: assets/audience_network/classes.dex */
public class C1241Sx extends Exception {
    public static byte[] A05;
    public final C1234Sq A00;
    public final C1241Sx A01;
    public final String A02;
    public final String A03;
    public final boolean A04;

    static {
        A05();
    }

    public static String A03(int r3, int r4, int r5) {
        byte[] r6 = Arrays.copyOfRange(A05, r3, r3 + r4);
        int r7 = 0;
    L4:
        if (r7 >= r6.length) goto L7;
        r6[r7] = (byte) ((r6[r7] - r5) + NetError.ERR_CONNECTION_TIMED_OUT);
        r7 = r7 + 1;
        goto L4
    L7:
        return new String(r6);
    }

    public static void A05() {
        A05 = new byte[]{-49, -61, 4, 37, 35, 47, 36, 37, 50, -32, 41, 46, 41, 52, -32, 38, 33, 41, 44, 37, 36, -6, -32, -15, 18, 16, 28, 17, 18, 31, -51, 22, 27, 22, 33, -51, 19, 14, 22, 25, 18, 17, -25, -51, 8, -24, -73, -85, -14, -2, -4, -67, -11, -16, -14, -12, -15, -2, -2, -6, -67, -16, -13, 2, -67, -16, -3, -13, 1, -2, -8, -13, 7, -67, -4, -12, -13, -8, -16, -62, -67, -12, 7, -2, -1, -5, -16, 8, -12, 1, -67, -4, -12, -13, -8, -16, -14, -2, -13, -12, -14, -67, -36, -12, -13, -8, -16, -46, -2, -13, -12, -14, -31, -12, -3, -13, -12, 1, -12, 1, -18, -5, -14, -12, -20};
    }

    public C1241Sx(C1278Uk r9, Throwable r10, boolean r11, int r12) {
        this(A03(23, 22, 55) + r12 + A03(45, 3, 21) + r9, r10, r9.A0W, r11, null, A02(r12), null);
    }

    public C1241Sx(C1278Uk r10, Throwable r11, boolean r12, C1234Sq r13) {
        String r3 = A03(2, 21, 74) + r13.A03 + A03(0, 2, 45) + r10;
        String r4 = r10.A0W;
        if (N1.A02 < 21) goto L7;
        String r7 = A04(r11);
    L5:
        this(r3, r11, r4, r12, r13, r7, null);
        return;
    L7:
        r7 = null;
        goto L5
    }

    public C1241Sx(String r3, Throwable r4, String r5, boolean r6, C1234Sq r7, String r8, C1241Sx r9) {
        super(r3, r4);
        this.A03 = r5;
        this.A04 = r6;
        this.A00 = r7;
        this.A02 = r8;
        this.A01 = r9;
    }

    private C1241Sx A00(C1241Sx r9) {
        return new C1241Sx(getMessage(), getCause(), this.A03, this.A04, this.A00, this.A02, r9);
    }

    public static /* synthetic */ C1241Sx A01(C1241Sx r3, C1241Sx r4) {
        return r3.A00(r4);
    }

    public static String A02(int r5) {
        if (r5 >= 0) goto L6;
        String r4 = A03(Sdk.SDKError.Reason.TPAT_ERROR_VALUE, 4, 23);
    L4:
        StringBuilder r3 = new StringBuilder();
        String sign = A03(48, 73, 25);
        return r3.append(sign).append(r4).append(Math.abs(r5)).toString();
    L6:
        r4 = A03(0, 0, 52);
        goto L4
    }

    public static String A04(Throwable r3) {
        if ((r3 instanceof MediaCodec.CodecException) == true) goto L5;
        return null;
    L5:
        return ((MediaCodec.CodecException) r3).getDiagnosticInfo();
    }
}
