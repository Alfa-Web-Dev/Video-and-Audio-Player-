package com.facebook.ads.redexgen.X;

import com.inmobi.media.core.config.models.AdConfig;
import com.vungle.ads.internal.protos.Sdk;
import java.io.IOException;
import java.util.Arrays;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.ac, reason: case insensitive filesystem */
/* JADX INFO: loaded from: assets/audience_network/classes.dex */
public final class C1453ac {
    public static byte[] A03;
    public static String[] A04;
    public static final long[] A05 = null;
    public int A00;
    public int A01;
    public final byte[] A02;

    public static String A02(int r4, int r5, int r6) {
        byte[] r7 = Arrays.copyOfRange(A03, r4, r4 + r5);
        int r8 = 0;
    L4:
        if (r8 >= r7.length) goto L11;
        int r3 = r7[r8] - r6;
        String[] r9 = A04;
        if (r9[1].length() != r9[4].length()) goto L8;
        A04[7] = "22rUvuXjwgyrpPKYGMZNZI1h4r";
        r7[r8] = (byte) (r3 - 34);
        r8 = r8 + 1;
        goto L4
    L8:
        throw new RuntimeException();
    L11:
        return new String(r7);
    }

    public static void A03() {
        A03 = new byte[]{-19, 14, -65, 21, 0, 11, 8, 3, -65, 21, 0, 17, 8, 13, 19, -65, 11, 4, 13, 6, 19, 7, -65, 12, 0, 18, 10, -65, 5, 14, 20, 13, 3};
    }

    static {
        A04 = new String[]{"Vs06DC9LHlP6nyu6Er7ul", "jn2l57RtHEsBzWvf", "sK4KgX9TYmFIqf4rNQDI4", "mbkGbmAZhWCeA1cnyzo8UhyYoFRvOSTP", "33xs35lHLZRpHyyr", "7pUFieMu9", "ApWal8vdP111uvOqJz2mkeUtKmBZZfpN", "4x5wKXs3ZKwzqSUsfKBflT081d"};
        A03();
        A05 = new long[]{128, 64, 32, 16, 8, 4, 2, 1};
    }

    public C1453ac() {
        this.A02 = new byte[8];
    }

    public static int A00(int r7) {
        int r5 = 0;
    L3:
        int varIntLength = A05.length;
        if (r5 >= varIntLength) goto L12;
        if ((A05[r5] & ((long) r7)) != 0) goto L8;
        r5 = r5 + 1;
        goto L3
    L8:
        return r5 + 1;
    L12:
        return -1;
    }

    public static long A01(byte[] r8, int r9, boolean r10) {
        long r3 = ((long) r8[0]) & 255;
        if (r10 == false) goto L5;
        long varint = ~A05[r9 - 1];
        r3 = r3 & varint;
    L5:
        int i3 = 1;
    L6:
        if (i3 >= r9) goto L8;
        long varint2 = r8[i3];
        r3 = (r3 << 8) | (varint2 & 255);
        i3 = i3 + 1;
        goto L6
    L8:
        return r3;
    }

    public final int A04() {
        return this.A00;
    }

    public final long A05(Q3 r6, boolean r7, boolean r8, int r9) throws IOException {
        if (this.A01 == 0) goto L5;
    L15:
        int firstByte = this.A00;
        if (firstByte <= r9) goto L20;
        this.A01 = 0;
        return -2;
    L20:
        if (this.A00 == 1) goto L22;
        r6.readFully(this.A02, 1, this.A00 - 1);
    L22:
        this.A01 = 0;
        return A01(this.A02, this.A00, r8);
    L5:
        if (r6.AIf(this.A02, 0, 1, r7) == false) goto L7;
        int firstByte2 = this.A02[0] & AdConfig.NETWORK_LOAD_LIMIT_DISABLED;
        this.A00 = A00(firstByte2);
        if (this.A00 == (-1)) goto L25;
        this.A01 = 1;
        goto L15
    L25:
        throw new IllegalStateException(A02(0, 33, Sdk.SDKError.Reason.INVALID_METRICS_ENDPOINT_VALUE));
    L7:
        if (A04[7].length() != 26) goto L9;
        A04[7] = "1gfFMCzlWRYZYIL0Sl6pryqlN6";
        return -1;
    L9:
        throw new RuntimeException();
    }

    public final void A06() {
        this.A01 = 0;
        this.A00 = 0;
    }
}
