package com.facebook.ads.redexgen.X;

import android.os.Bundle;
import java.util.Arrays;

/* JADX INFO: loaded from: assets/audience_network/classes.dex */
public final class IU {
    public static byte[] A04;
    public static String[] A05;
    public final Integer A00;
    public final Integer A01;
    public final Integer A02;
    public final Integer A03;

    public static String A00(int r3, int r4, int r5) {
        byte[] r6 = Arrays.copyOfRange(A04, r3, r3 + r4);
        int r7 = 0;
    L4:
        if (r7 >= r6.length) goto L7;
        r6[r7] = (byte) ((r6[r7] - r5) - 52);
        r7 = r7 + 1;
        goto L4
    L7:
        return new String(r6);
    }

    public static void A01() {
        A04 = new byte[]{-93, -80, -90, -76, -79, -85, -90, 112, -75, -73, -78, -78, -79, -76, -74, 112, -91, -73, -75, -74, -79, -81, -74, -93, -92, -75, 112, -89, -70, -74, -76, -93, 112, -107, -121, -123, -111, -112, -122, -125, -108, -101, -95, -106, -111, -111, -114, -124, -125, -108, -95, -123, -111, -114, -111, -108, -17, -4, -14, 0, -3, -9, -14, -68, 1, 3, -2, -2, -3, 0, 2, -68, -15, 3, 1, 2, -3, -5, 2, -17, -16, 1, -68, -13, 6, 2, 0, -17, -68, -30, -35, -35, -38, -48, -49, -32, -19, -47, -35, -38, -35, -32, -91, -78, -88, -74, -77, -83, -88, -68, 114, -90, -74, -77, -69, -73, -87, -74, 114, -89, -71, -73, -72, -77, -79, -72, -91, -90, -73, 114, -87, -68, -72, -74, -91, 114, -110, -123, -102, -115, -117, -123, -104, -115, -109, -110, -93, -122, -123, -106, -93, -121, -109, -112, -109, -106, -12, 1, -9, 5, 2, -4, -9, 11, -63, -11, 5, 2, 10, 6, -8, 5, -63, -10, 8, 6, 7, 2, 0, 7, -12, -11, 6, -63, -8, 11, 7, 5, -12, -63, -31, -44, -23, -36, -38, -44, -25, -36, -30, -31, -14, -43, -44, -27, -14, -41, -36, -23, -36, -41, -40, -27, -14, -42, -30, -33, -30, -27};
    }

    static {
        A05 = new String[]{"FtGjCSaauj8LvUqeje", "pB9718RTy3RZ2jRHSDaX4QoIl91sbnAH", "Qm3nix3oZnFLoPJvp2hjll7yll4CTpp5", "UbiojY7xyTWzvvH91uBFCrXRY6Y3ZCVN", "gzPvwD1IMwv3COVvALAzVtTNirGPAMDz", "j", "z4CEqdwMJZY3iPYPRY9NAf8ZGFiVZY5r", "3uj3JHZQIgtYpPF3abk9lW5VtDVAiudq"};
        A01();
    }

    public IU(Integer r3, Integer r4, Integer r5, Integer r6) {
        this.A03 = r3;
        this.A02 = r4;
        this.A00 = r5;
        this.A01 = r6;
    }

    public final Bundle A02() {
        Bundle r4 = new Bundle();
        if (this.A03 == null) goto L6;
        int r3 = this.A03.intValue();
        r4.putInt(A00(56, 46, 90), r3);
    L6:
        if (this.A02 == null) goto L9;
        int r5 = this.A02.intValue();
        r4.putInt(A00(0, 56, 14), r5);
    L9:
        if (this.A00 == null) goto L11;
        int r6 = this.A00.intValue();
        r4.putInt(A00(102, 54, 16), r6);
    L11:
        Integer r7 = this.A01;
        String[] r8 = A05;
        String r9 = r8[1];
        String r10 = r8[3];
        if (r9.charAt(8) != r10.charAt(8)) goto L14;
        String[] r11 = A05;
        r11[1] = "eaAhs0x5yNbGeVEb97wVbSpysq8OTqOW";
        r11[3] = "075ZtzWNywiYzUp69f8VDPsMDUQT2Zbm";
        if (r7 == null) goto L18;
        int r12 = this.A01.intValue();
        r4.putInt(A00(156, 62, 95), r12);
    L18:
        return r4;
    L14:
        throw new RuntimeException();
    }
}
