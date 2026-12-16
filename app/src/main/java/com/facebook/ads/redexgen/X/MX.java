package com.facebook.ads.redexgen.X;

import android.media.MediaFormat;
import com.facebook.ads.androidx.media3.common.ColorInfo;
import com.vungle.ads.internal.protos.Sdk;
import java.nio.ByteBuffer;
import java.util.Arrays;
import java.util.List;

/* JADX INFO: loaded from: assets/audience_network/classes.dex */
public abstract class MX {
    public static byte[] A00;
    public static String[] A01;

    public static String A00(int r4, int r5, int r6) {
        byte[] r3 = Arrays.copyOfRange(A00, r4, r4 + r5);
        int r7 = 0;
    L3:
        int r8 = r3.length;
        String[] r9 = A01;
        String r10 = r9[7];
        String r11 = r9[6];
        if (r10.length() == r11.length()) goto L11;
        String[] r12 = A01;
        r12[5] = "gX60bN5F4sCW8TusqdUF4ztUEmSZSFK6";
        r12[2] = "vmo615Sie4vfxGGKNuV6tWqzBviQlWUT";
        if (r7 >= r8) goto L9;
        r3[r7] = (byte) ((r3[r7] ^ r6) ^ 47);
        r7 = r7 + 1;
        goto L3
    L9:
        return new String(r3);
    L11:
        throw new RuntimeException();
    }

    public static void A01() {
        A00 = new byte[]{70, 74, 73, 74, 87, 8, 87, 68, 75, 66, 64, 102, 106, 105, 106, 119, 40, 118, 113, 100, 107, 97, 100, 119, 97, 78, 66, 65, 66, 95, 0, 89, 95, 76, 67, 94, 75, 72, 95, 49, 33, 54, 127, 126, 114, 100, 59, 101, 98, 119, 98, 127, 117, 59, 127, 120, 112, 121};
    }

    static {
        A01 = new String[]{"7", "i65AyHoXhr03CZTkwFIsJPOqjFKh7SdZ", "gAbJvAXG7VAvpxzxcYKdDebdKuiKWAVi", "iTegN4CLcHpcAElPiGNAFOSrQgadfB", "gojcFh5YQgZVdw3RfQsPk76OA0q5Wgol", "5975FOL9BJuGMsJl92VFO3rFk8IB4T1W", "B01kqTAHFG", "d3UmOFRYw"};
        A01();
    }

    public static void A02(MediaFormat r5, ColorInfo r6) {
        if (r6 == null) goto L9;
        String r4 = A00(25, 14, 2);
        int r3 = r6.A03;
        String[] r7 = A01;
        String r8 = r7[7];
        String r9 = r7[6];
        if (r8.length() == r9.length()) goto L8;
        A01[1] = "xeL0lPESkp4f5J5FbIAShl1PzrWbveLZ";
        A04(r5, r4, r3);
        A04(r5, A00(11, 14, 42), r6.A02);
        A04(r5, A00(0, 11, 10), r6.A01);
        A05(r5, A00(43, 15, 57), r6.A04);
        return;
    L8:
        throw new RuntimeException();
    }

    public static void A03(MediaFormat r3, String r4, float r5) {
        if (r5 == (-1.0f)) goto L6;
        r3.setFloat(r4, r5);
        return;
    }

    public static void A04(MediaFormat r3, String r4, int r5) {
        if (r5 == (-1)) goto L6;
        r3.setInteger(r4, r5);
        return;
    }

    public static void A05(MediaFormat r3, String r4, byte[] r5) {
        if (r5 == null) goto L5;
        r3.setByteBuffer(r4, ByteBuffer.wrap(r5));
        return;
    }

    public static void A06(MediaFormat r5, List<byte[]> r6) {
        int r4 = 0;
    L3:
        int i3 = r6.size();
        if (r4 >= i3) goto L6;
        r5.setByteBuffer(A00(39, 4, Sdk.SDKError.Reason.INVALID_METRICS_ENDPOINT_VALUE) + r4, ByteBuffer.wrap(r6.get(r4)));
        r4 = r4 + 1;
        goto L3
    }
}
