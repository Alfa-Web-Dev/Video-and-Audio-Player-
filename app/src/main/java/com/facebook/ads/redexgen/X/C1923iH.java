package com.facebook.ads.redexgen.X;

import com.vungle.ads.internal.protos.Sdk;
import java.util.Arrays;
import javax.annotation.Nullable;
import org.chromium.net.NetError;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.iH, reason: case insensitive filesystem */
/* JADX INFO: loaded from: assets/audience_network/classes.dex */
public class C1923iH {
    public static byte[] A04;
    public static String[] A05;
    public int A00;
    public int A01;
    public int A02;

    @Nullable
    public Object A03;

    public static String A01(int r3, int r4, int r5) {
        byte[] r6 = Arrays.copyOfRange(A04, r3, r3 + r4);
        int r7 = 0;
    L4:
        if (r7 >= r6.length) goto L7;
        r6[r7] = (byte) ((r6[r7] - r5) + NetError.ERR_PROXY_AUTH_UNSUPPORTED);
        r7 = r7 + 1;
        goto L4
    L7:
        return new String(r6);
    }

    public static void A02() {
        A04 = new byte[]{-77, -9, -63, -34, 37, -20, -62, -62, -35, -4, 18, 21, 21, 20, -21, 82, 91, 4, -1, 85, 80};
    }

    static {
        A05 = new String[]{"QuaalhDpDah20LX2wxgS6m2LJMNg0MsY", "Kv65PDKGzQbP8opzJD3T0Bs4qFkMuEvW", "yAGu2U2W7yMlSo0lcdd0QNLvUGBJ2w5m", "aJo4Pz0hsbQrFibFt4ypJbnLPuINPYvA", "18JvwLOKolmi3RAuIpcsWcjyGiEhXJWG", "AlJwV0uWjEUfV5LlQyKVHG51mucaZZJu", "um2uWSM0iR5xPcbZFnmwGsQ9sHGc90", "QpR6AGAR"};
        A02();
    }

    public C1923iH(@Nullable int r3, int r4, int r5, Object r6) {
        this.A00 = r3;
        this.A02 = r4;
        this.A01 = r5;
        this.A03 = r6;
    }

    private final String A00() {
        switch(this.A00) {
            case 1: goto L17;
            case 2: goto L10;
            case 3: goto L5;
            case 4: goto L9;
            case 5: goto L5;
            case 6: goto L5;
            case 7: goto L5;
            case 8: goto L7;
            default: goto L5;
        };
    L10:
        String[] r3 = A05;
        String r4 = r3[4];
        String r5 = r3[0];
        if (r4.charAt(8) == r5.charAt(8)) goto L15;
        A05[1] = "xbTSMp8fvBEENljIQe5QRmpFAlAe0spq";
        return A01(17, 2, 31);
    L15:
        throw new RuntimeException();
    L5:
        return A01(6, 2, 16);
    L7:
        return A01(15, 2, Sdk.SDKError.Reason.ASSET_WRITE_ERROR_VALUE);
    L9:
        return A01(19, 2, 109);
    L17:
        return A01(10, 3, 62);
    }

    public final boolean equals(@Nullable Object r7) {
        if (this != r7) goto L6;
        return true;
    L6:
        if (r7 != null) goto L8;
    L9:
        return false;
    L8:
        if (getClass() != r7.getClass()) goto L9;
        C1923iH r8 = (C1923iH) r7;
        if (this.A00 == r8.A00) goto L14;
        return false;
    L14:
        if (this.A00 != 8) goto L23;
        if (Math.abs(this.A01 - this.A02) != 1) goto L23;
        if (this.A01 != r8.A02) goto L23;
        if (this.A02 != r8.A01) goto L23;
        return true;
    L23:
        if (this.A01 == r8.A01) goto L26;
        return false;
    L26:
        if (this.A02 == r8.A02) goto L29;
        return false;
    L29:
        if (this.A03 != null) goto L31;
        Object r3 = r8.A03;
        if (A05[2].charAt(7) == 'q') goto L40;
        A05[6] = "4VD3xUS92qaUHk8jcTCUJI3HU1kIkp";
        if (r3 == null) goto L38;
        return false;
    L38:
        return true;
    L40:
        throw new RuntimeException();
    L31:
        if (this.A03.equals(r8.A03) == true) goto L38;
        return false;
    }

    public final int hashCode() {
        int result = this.A00;
        int r3 = result * 31;
        int result2 = this.A02;
        return ((r3 + result2) * 31) + this.A01;
    }

    public final String toString() {
        return Integer.toHexString(System.identityHashCode(this)) + A01(8, 1, 15) + A00() + A01(3, 3, 63) + this.A02 + A01(13, 2, 62) + this.A01 + A01(0, 3, 20) + this.A03 + A01(9, 1, 44);
    }
}
