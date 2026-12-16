package com.facebook.ads.redexgen.X;

import com.vungle.ads.internal.protos.Sdk;
import java.util.Arrays;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.Ry, reason: case insensitive filesystem */
/* JADX INFO: loaded from: assets/audience_network/classes.dex */
public class C1216Ry implements TQ {
    public static byte[] A00;

    static {
        A01();
    }

    public static String A00(int r3, int r4, int r5) {
        byte[] r6 = Arrays.copyOfRange(A00, r3, r3 + r4);
        int r7 = 0;
    L4:
        if (r7 >= r6.length) goto L7;
        r6[r7] = (byte) ((r6[r7] ^ r5) ^ 63);
        r7 = r7 + 1;
        goto L4
    L7:
        return new String(r6);
    }

    public static void A01() {
        A00 = new byte[]{116, 65, 65, 80, 88, 69, 65, 80, 81, 21, 65, 90, 21, 86, 71, 80, 84, 65, 80, 21, 81, 80, 86, 90, 81, 80, 71, 21, 83, 90, 71, 21, 64, 91, 70, 64, 69, 69, 90, 71, 65, 80, 81, 21, 120, 124, 120, 112, 21, 65, 76, 69, 80, 15, 21, 12, 29, 29, 1, 4, 14, 12, 25, 4, 2, 3, 66, 4, 9, 94, 19, 2, 2, 30, 27, 17, 19, 6, 27, 29, 28, 93, 10, 95, 23, 31, 1, 21, 35, 50, 50, 46, 43, 33, 35, 54, 43, 45, 44, 109, 58, 111, 43, 33, 59, 51, 34, 34, 62, 59, 49, 51, 38, 59, 61, 60, 125, 42, 127, 33, 49, 38, 55, 97, 103};
    }

    public C1216Ry() {
    }

    @Override // com.facebook.ads.redexgen.X.TQ
    public final InterfaceC1398Zi A5s(C1278Uk r6) {
        String r3 = r6.A0W;
        if (r3 != null) goto L5;
    L8:
        StringBuilder r4 = new StringBuilder();
        String mimeType = A00(0, 55, 10);
        throw new IllegalArgumentException(r4.append(mimeType).append(r3).toString());
    L5:
        switch(r3.hashCode()) {
            case -1348231605: goto L19;
            case -1248341703: goto L16;
            case 1154383568: goto L13;
            case 1652648887: goto L10;
            default: goto L6;
        };
    L6:
        byte r5 = -1;
    L7:
        switch(r5) {
            case 0: goto L29;
            case 1: goto L27;
            case 2: goto L25;
            case 3: goto L23;
            default: goto L8;
        };
    L23:
        return new C07348b();
    L25:
        return new C8N();
    L27:
        return new C07358c();
    L29:
        return new C8U();
    L10:
        String mimeType2 = A00(105, 20, 109);
        if (r3.equals(mimeType2) == false) goto L6;
        r5 = 2;
        goto L7
    L13:
        String mimeType3 = A00(70, 18, 77);
        if (r3.equals(mimeType3) == false) goto L6;
        r5 = 1;
        goto L7
    L16:
        String mimeType4 = A00(55, 15, 82);
        if (r3.equals(mimeType4) == false) goto L6;
        r5 = 0;
        goto L7
    L19:
        String mimeType5 = A00(88, 17, Sdk.SDKError.Reason.INVALID_METRICS_ENDPOINT_VALUE);
        if (r3.equals(mimeType5) == false) goto L6;
        r5 = 3;
        goto L7
    }

    @Override // com.facebook.ads.redexgen.X.TQ
    public final boolean ALh(C1278Uk r5) {
        String r3 = r5.A0W;
        String mimeType = A00(55, 15, 82);
        if (mimeType.equals(r3) == true) goto L10;
        String mimeType2 = A00(70, 18, 77);
        if (mimeType2.equals(r3) == true) goto L10;
        String mimeType3 = A00(105, 20, 109);
        if (mimeType3.equals(r3) == true) goto L10;
        String mimeType4 = A00(88, 17, Sdk.SDKError.Reason.INVALID_METRICS_ENDPOINT_VALUE);
        if (mimeType4.equals(r3) == true) goto L10;
        return false;
    L10:
        return true;
    }
}
