package com.facebook.ads.redexgen.X;

import androidx.media3.container.Mp4Box;
import androidx.media3.extractor.mp4.Sniffer;
import com.facebook.video.heroplayer.exocustom.MetaExoPlayerCustomization;
import java.io.IOException;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.b8, reason: case insensitive filesystem */
/* JADX INFO: loaded from: assets/audience_network/classes.dex */
@MetaExoPlayerCustomization
public abstract class AbstractC1485b8 {
    public static String[] A00;
    public static final int[] A01 = null;

    static {
        A00 = new String[]{"byjuLDSAzhwRGO7eKKPI3or4AjnenBfg", "BT7bwZqbuVe6NV2hX8Ecfp0mExchBrJu", "aAG2C4tSMMggRHfXlZpibIt7s3KN1quw", "20ZxdlGZmGUMkXVcBqc3NOAHKm2atkKo", "d84S0i0AZIa6E3JHHu7iVpzB1yidxeR7", "LrYdV1XxeE5MkXAYS54WiQwkvWuBaZAe", "Si4gdBsV7XbcFojchbGSMgBQBQBK0sit", "BYheausTDQAkRyRY2BEjJPVsFpUkSvHM"};
        A01 = new int[]{1769172845, 1769172786, 1769172787, 1769172788, 1769172789, 1769172790, 1769172793, Mp4Box.TYPE_avc1, Mp4Box.TYPE_hvc1, Mp4Box.TYPE_hev1, Mp4Box.TYPE_av01, 1836069937, 1836069938, 862401121, 862401122, 862417462, 862417718, 862414134, 862414646, 1295275552, 1295270176, 1714714144, 1801741417, 1295275600, Sniffer.BRAND_QUICKTIME, 1297305174, 1684175153, 1769172332, 1885955686};
    }

    public static boolean A00(int r6, boolean r7) {
        if ((r6 >>> 8) != 3368816) goto L6;
        return true;
    L6:
        if (r6 != 1751476579) goto L9;
        if (r7 == false) goto L9;
        return true;
    L9:
        int[] r4 = A01;
        int r3 = r4.length;
        int r5 = 0;
    L10:
        if (r5 >= r3) goto L15;
        if (r4[r5] == r6) goto L13;
        r5 = r5 + 1;
        goto L10
    L13:
        return true;
    L15:
        return false;
    }

    public static boolean A01(Q3 r3) throws IOException {
        return A03(r3, true, false);
    }

    public static boolean A02(Q3 r3, boolean r4) throws IOException {
        return A03(r3, false, r4);
    }

    public static boolean A03(Q3 r18, boolean r19, boolean r20) throws IOException {
        long r6 = r18.A90();
        long inputLength = 4096;
        if (r6 != (-1)) goto L5;
    L6:
        int r11 = (int) inputLength;
        C1084Mk r10 = new C1084Mk(64);
        int r9 = 0;
        boolean r110 = false;
        boolean r15 = false;
    L8:
        if (r9 >= r11) goto L13;
        int r8 = 8;
        r10.A0d(8);
        boolean r3 = r18.AI8(r10.A0l(), 0, 8, true);
        String[] r4 = A00;
        if (r4[2].charAt(4) == r4[3].charAt(4)) goto L75;
        A00[5] = "m00lnZKg3AS2XW8qA0V7ArZlWhVusfYO";
        if (r3 == false) goto L13;
        long r5 = r10.A0Q();
        int headerSize = r10.A0C();
        if (r5 != 1) goto L27;
        r8 = 16;
        r18.AI7(r10.A0l(), 8, 8);
        r10.A0e(16);
        r5 = r10.A0P();
    L22:
        long r7 = r8;
        if (A00[0].charAt(4) != 'L') goto L25;
        A00[5] = "UtmF8gcvAmDE2tg754qnRZQuWqRLyGBv";
        if (r5 < r7) goto L33;
        r9 = r9 + r8;
        if (headerSize == 1836019574) goto L37;
        if (headerSize == 1836019558) goto L46;
        if (headerSize == 1836475768) goto L46;
        if (((((long) r9) + r5) - ((long) r8)) >= r11) goto L13;
        int atomDataSize = (int) (r5 - ((long) r8));
        r9 = r9 + atomDataSize;
        if (headerSize == 1718909296) goto L52;
        if (atomDataSize == 0) goto L8;
        r18.A4X(atomDataSize);
        goto L8
    L52:
        if (atomDataSize < 8) goto L53;
        r10.A0d(atomDataSize);
        r18.AI7(r10.A0l(), 0, atomDataSize);
        int bytesToSearch = atomDataSize / 4;
        int r12 = 0;
    L56:
        if (r12 >= bytesToSearch) goto L66;
        if (r12 != 1) goto L64;
        int brandsCount = A00[0].charAt(4);
        if (brandsCount != 76) goto L62;
        String[] r13 = A00;
        r13[2] = "dzqLaRrB8roYzptOlyeuWukPOQGnaBr5";
        r13[3] = "tCGCFdpd4Lxzt3Z9CL7bUlzjSUebpCXv";
        r10.A0g(4);
    L70:
        r12 = r12 + 1;
        goto L56
    L62:
        throw new RuntimeException();
    L64:
        if (A00(r10.A0C(), r20) == false) goto L70;
        r110 = true;
    L66:
        if (r110 == true) goto L8;
        return false;
    L53:
        return false;
    L46:
        r15 = true;
        goto L13
    L37:
        r11 = r11 + ((int) r5);
        if (r6 == (-1)) goto L8;
        if (r11 <= r6) goto L8;
        r11 = (int) r6;
        goto L8
    L33:
        return false;
    L25:
        throw new RuntimeException();
    L27:
        if (r5 != 0) goto L22;
        long r16 = r18.A90();
        if (r16 == (-1)) goto L22;
        r5 = (r16 - r18.A9L()) + ((long) 8);
        goto L22
    L75:
        throw new RuntimeException();
    L13:
        if (r110 == true) goto L15;
    L18:
        return false;
    L15:
        if (r19 != r15) goto L18;
        return true;
    L5:
        if (r6 > 4096) goto L6;
        inputLength = r6;
        goto L6
    }
}
