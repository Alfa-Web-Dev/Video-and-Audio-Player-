package org.jaudiotagger.tag.vorbiscomment.util;

import com.inmobi.media.core.config.models.AdConfig;
import java.nio.charset.StandardCharsets;

/* JADX INFO: loaded from: classes6.dex */
public class Base64Coder {
    private static final char[] map1 = null;
    private static final byte[] map2 = null;

    static {
        map1 = new char[64];
        int r3 = 0;
        char r4 = 'A';
        int r5 = 0;
    L4:
        if (r4 > 'Z') goto L6;
        map1[r5] = r4;
        r4 = (char) (r4 + 1);
        r5 = r5 + 1;
        goto L4
    L6:
        char r6 = 'a';
    L8:
        if (r6 > 'z') goto L10;
        map1[r5] = r6;
        r6 = (char) (r6 + 1);
        r5 = r5 + 1;
        goto L8
    L10:
        char r7 = '0';
    L12:
        if (r7 > '9') goto L14;
        map1[r5] = r7;
        r7 = (char) (r7 + 1);
        r5 = r5 + 1;
        goto L12
    L14:
        char[] r8 = map1;
        r8[r5] = '+';
        r8[r5 + 1] = '/';
        map2 = new byte[128];
        int r9 = 0;
    L15:
        byte[] r10 = map2;
        if (r9 >= r10.length) goto L18;
        r10[r9] = -1;
        r9 = r9 + 1;
    L18:
        if (r3 >= 64) goto L20;
        map2[map1[r3]] = (byte) r3;
        r3 = r3 + 1;
        goto L18
    }

    public Base64Coder() {
    }

    public static byte[] decode(String r3) {
        return decode(r3.toCharArray());
    }

    public static String encode(String r3) {
        return new String(encode(r3.getBytes(StandardCharsets.ISO_8859_1)));
    }

    public static byte[] decode(char[] r12) {
        int r3 = r12.length;
        if ((r3 % 4) != 0) goto L43;
    L4:
        if (r3 <= 0) goto L8;
        if (r12[r3 - 1] != '=') goto L8;
        r3 = r3 - 1;
    L8:
        int r4 = (r3 * 3) / 4;
        byte[] r5 = new byte[r4];
        int r6 = 0;
        int r7 = 0;
    L9:
        if (r6 >= r3) goto L41;
        char r8 = r12[r6];
        int r9 = r6 + 2;
        char r10 = r12[r6 + 1];
        if (r8 != '\r') goto L15;
        if (r10 != '\n') goto L15;
        r6 = r9;
    L15:
        char r11 = 'A';
        if (r9 >= r3) goto L18;
        r6 = r6 + 3;
        char r13 = r12[r9];
    L19:
        if (r6 >= r3) goto L22;
        r11 = r12[r6];
        r6 = r6 + 1;
    L22:
        if (r8 > 127) goto L40;
        if (r10 > 127) goto L40;
        if (r13 > 127) goto L40;
        if (r11 > 127) goto L40;
        byte[] r14 = map2;
        byte r15 = r14[r8];
        byte r16 = r14[r10];
        byte r17 = r14[r13];
        byte r18 = r14[r11];
        if (r15 < 0) goto L38;
        if (r16 < 0) goto L38;
        if (r17 < 0) goto L38;
        if (r18 < 0) goto L38;
        int r19 = (r15 << 2) | (r16 >>> 4);
        int r20 = ((r16 & 15) << 4) | (r17 >>> 2);
        int r21 = ((r17 & 3) << 6) | r18;
        int r22 = r7 + 1;
        r5[r7] = (byte) r19;
        if (r22 >= r4) goto L34;
        r5[r22] = (byte) r20;
        r22 = r7 + 2;
    L34:
        if (r22 < r4) goto L35;
        r7 = r22;
        goto L9
    L35:
        r7 = r22 + 1;
        r5[r22] = (byte) r21;
    L38:
        throw new IllegalArgumentException("Illegal character in Base64 encoded data.");
    L40:
        throw new IllegalArgumentException("Illegal character in Base64 encoded data.");
    L18:
        r6 = r9;
        r13 = 'A';
        goto L19
    L41:
        return r5;
    L43:
        throw new IllegalArgumentException("Length of Base64 encoded input string is not a multiple of 4.");
    }

    public static char[] encode(byte[] r12) {
        int r3 = r12.length;
        int r4 = ((r3 * 4) + 2) / 3;
        char[] r5 = new char[((r3 + 2) / 3) * 4];
        int r6 = 0;
        int r7 = 0;
    L3:
        if (r6 >= r3) goto L19;
        int r8 = r6 + 1;
        byte r9 = r12[r6];
        int r10 = r9 & AdConfig.NETWORK_LOAD_LIMIT_DISABLED;
        if (r8 >= r3) goto L7;
        int r11 = r6 + 2;
        int r13 = r12[r8] & AdConfig.NETWORK_LOAD_LIMIT_DISABLED;
    L8:
        if (r11 >= r3) goto L10;
        int r14 = r11 + 1;
        int r15 = r12[r11] & AdConfig.NETWORK_LOAD_LIMIT_DISABLED;
    L11:
        int r16 = ((r9 & 3) << 4) | (r13 >>> 4);
        int r17 = ((r13 & 15) << 2) | (r15 >>> 6);
        int r18 = r15 & 63;
        char[] r19 = map1;
        r5[r7] = r19[r10 >>> 2];
        int r20 = r7 + 2;
        r5[r7 + 1] = r19[r16];
        char r21 = '=';
        if (r20 >= r4) goto L14;
        char r22 = r19[r17];
    L15:
        r5[r20] = r22;
        int r23 = r7 + 3;
        if (r23 >= r4) goto L18;
        r21 = r19[r18];
    L18:
        r5[r23] = r21;
        r7 = r7 + 4;
        r6 = r14;
        goto L3
    L14:
        r22 = '=';
        goto L15
    L10:
        r14 = r11;
        r15 = 0;
        goto L11
    L7:
        r11 = r8;
        r13 = 0;
        goto L8
    L19:
        return r5;
    }
}
