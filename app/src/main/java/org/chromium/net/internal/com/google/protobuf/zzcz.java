package org.chromium.net.internal.com.google.protobuf;

import java.nio.charset.StandardCharsets;
import tv.danmaku.ijk.media.player.IjkMediaMeta;

/* JADX INFO: loaded from: classes7.dex */
final class zzcz {
    static {
        int r3 = zzf.f98520b;
    }

    static int a(String r10, byte[] r11, int r12, int r13) {
        int r3 = r10.length();
        int r4 = 0;
    L3:
        int r5 = r12 + r13;
        if (r4 >= r3) goto L10;
        int r6 = r4 + r12;
        if (r6 >= r5) goto L10;
        char r7 = r10.charAt(r4);
        if (r7 >= 128) goto L10;
        r11[r6] = (byte) r7;
        r4 = r4 + 1;
    L10:
        if (r4 == r3) goto L12;
        int r8 = r12 + r4;
    L14:
        if (r4 >= r3) goto L51;
        char r9 = r10.charAt(r4);
        if (r9 >= 128) goto L20;
        if (r8 >= r5) goto L20;
        r11[r8] = (byte) r9;
        r8 = r8 + 1;
    L38:
        r4 = r4 + 1;
    L20:
        if (r9 >= 2048) goto L25;
        if (r8 > (r5 - 2)) goto L25;
        r11[r8] = (byte) ((r9 >>> 6) | 960);
        r11[r8 + 1] = (byte) ((r9 & '?') | 128);
        r8 = r8 + 2;
    L25:
        if (r9 < 55296) goto L28;
        if (r9 > 57343) goto L28;
    L31:
        if (r8 > (r5 - 4)) goto L41;
        r4 = r4 + 1;
        if (r4 == r10.length()) goto L40;
        char r14 = r10.charAt(r4);
        if (Character.isSurrogatePair(r9, r14) == false) goto L40;
        int r15 = r8 + 3;
        int r16 = Character.toCodePoint(r9, r14);
        r11[r8] = (byte) ((r16 >>> 18) | 240);
        r11[r8 + 1] = (byte) (((r16 >>> 12) & 63) | 128);
        r11[r8 + 2] = (byte) (((r16 >>> 6) & 63) | 128);
        r8 = r8 + 4;
        r11[r15] = (byte) ((r16 & 63) | 128);
    L40:
        return zzcx.a(r10, r11, r12, r13);
    L41:
        if (r9 < 55296) goto L50;
        if (r9 > 57343) goto L50;
        int r17 = r4 + 1;
        if (r17 == r10.length()) goto L48;
        if (Character.isSurrogatePair(r9, r10.charAt(r17)) == true) goto L50;
    L48:
        return zzcx.a(r10, r11, r12, r13);
    L50:
        throw new ArrayIndexOutOfBoundsException("Not enough space in output buffer to encode UTF-8 string");
    L28:
        if (r8 > (r5 - 3)) goto L31;
        r11[r8] = (byte) ((r9 >>> '\f') | 480);
        r11[r8 + 1] = (byte) (((r9 >>> 6) & 63) | 128);
        r11[r8 + 2] = (byte) ((r9 & '?') | 128);
        r8 = r8 + 3;
        goto L38
    L51:
        return r8;
    L12:
        return r12 + r3;
    }

    static int b(String r8) {
        int r3 = r8.length();
        int r4 = 0;
        int r5 = 0;
    L3:
        if (r5 >= r3) goto L7;
        if (r8.charAt(r5) >= 128) goto L7;
        r5 = r5 + 1;
    L7:
        int r6 = r3;
    L8:
        if (r5 >= r3) goto L30;
        char r7 = r8.charAt(r5);
        if (r7 >= 2048) goto L34;
        r6 = r6 + ((127 - r7) >>> 31);
        r5 = r5 + 1;
        goto L8
    L34:
        int r9 = r8.length();     // Catch: zzcy -> L28
    L13:
        if (r5 >= r9) goto L27;
        char r10 = r8.charAt(r5);     // Catch: zzcy -> L28
        if (r10 >= 2048) goto L17;
        r4 = r4 + ((127 - r10) >>> 31);     // Catch: zzcy -> L28
    L26:
        r5 = r5 + 1;
        goto L13
    L17:
        r4 = r4 + 2;     // Catch: zzcy -> L28
        if (r10 < 55296) goto L26;
        if (r10 > 57343) goto L26;
        if (Character.codePointAt(r8, r5) < 65536) goto L25;
        r5 = r5 + 1;     // Catch: zzcy -> L28
        goto L26
    L25:
        throw new zzcy(r5, r9);     // Catch: zzcy -> L28
    L27:
        r6 = r6 + r4;
    L29:
        return r8.getBytes(StandardCharsets.UTF_8).length;
    L30:
        if (r6 < r3) goto L33;
        return r6;
    L33:
        throw new IllegalArgumentException("UTF-8 length does not fit in int: " + (((long) r6) + IjkMediaMeta.AV_CH_WIDE_RIGHT));
    }

    static String c(byte[] r7, int r8, int r9) {
        if (r9 == 0) goto L42;
        int r3 = r7.length;
        if ((((r3 - r8) - r9) | (r8 | r9)) < 0) goto L41;
        int r4 = r8 + r9;
        char[] r5 = new char[r9];
        int r6 = 0;
    L6:
        if (r8 >= r4) goto L10;
        byte r10 = r7[r8];
        if (zzcv.d(r10) == false) goto L10;
        r8 = r8 + 1;
        r5[r6] = (char) r10;
        r6 = r6 + 1;
    L10:
        int r11 = r6;
    L11:
        if (r8 >= r4) goto L39;
        int r12 = r8 + 1;
        byte r13 = r7[r8];
        if (zzcv.d(r13) == true) goto L14;
        if (r13 < (-32)) goto L21;
        if (r13 < (-16)) goto L29;
        if (r12 >= (r4 - 2)) goto L37;
        byte r14 = r7[r12];
        int r15 = r8 + 3;
        byte r16 = r7[r8 + 2];
        r8 = r8 + 4;
        zzcv.c(r13, r14, r16, r7[r15], r5, r11);
        r11 = r11 + 2;
        goto L11
    L37:
        throw new zzbe("Protocol message had invalid UTF-8.");
    L29:
        if (r12 >= (r4 - 1)) goto L32;
        int r17 = r11 + 1;
        int r18 = r8 + 2;
        r8 = r8 + 3;
        zzcv.b(r13, r7[r12], r7[r18], r5, r11);
    L23:
        r11 = r17;
        goto L11
    L32:
        throw new zzbe("Protocol message had invalid UTF-8.");
    L21:
        if (r12 >= r4) goto L25;
        r17 = r11 + 1;
        r8 = r8 + 2;
        zzcv.a(r13, r7[r12], r5, r11);
        goto L23
    L25:
        throw new zzbe("Protocol message had invalid UTF-8.");
    L14:
        r5[r11] = (char) r13;
        r11 = r11 + 1;
        r8 = r12;
    L15:
        if (r8 >= r4) goto L11;
        byte r19 = r7[r8];
        if (zzcv.d(r19) == false) goto L11;
        r8 = r8 + 1;
        r5[r11] = (char) r19;
        r11 = r11 + 1;
        goto L15
    L39:
        return new String(r5, 0, r11);
    L41:
        throw new ArrayIndexOutOfBoundsException(String.format("buffer length=%d, index=%d, size=%d", new Object[]{Integer.valueOf(r3), Integer.valueOf(r8), Integer.valueOf(r9)}));
    L42:
        return "";
    }
}
