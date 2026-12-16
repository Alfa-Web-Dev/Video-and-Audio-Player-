package com.google.android.gms.internal.consent_sdk;

import tv.danmaku.ijk.media.player.IjkMediaMeta;

/* JADX INFO: loaded from: classes3.dex */
final class zzsy {
    static {
        if (zzsw.zzx() == true) goto L5;
        return;
    L5:
        if (zzsw.zzy() == false) goto L9;
        int r3 = zzpc.zza;
        return;
    }

    static int zza(String r8, byte[] r9, int r10, int r11) {
        int r3 = r8.length();
        int r4 = 0;
    L3:
        int r5 = r10 + r11;
        if (r4 >= r3) goto L10;
        int r6 = r4 + r10;
        if (r6 >= r5) goto L10;
        char r7 = r8.charAt(r4);
        if (r7 >= 128) goto L10;
        r9[r6] = (byte) r7;
        r4 = r4 + 1;
    L10:
        if (r4 == r3) goto L12;
        int r12 = r10 + r4;
    L14:
        if (r4 >= r3) goto L51;
        char r13 = r8.charAt(r4);
        if (r13 >= 128) goto L20;
        if (r12 >= r5) goto L20;
        r9[r12] = (byte) r13;
        r12 = r12 + 1;
    L37:
        r4 = r4 + 1;
    L20:
        if (r13 >= 2048) goto L25;
        if (r12 > (r5 - 2)) goto L25;
        r9[r12] = (byte) ((r13 >>> 6) | 960);
        r9[r12 + 1] = (byte) ((r13 & '?') | 128);
        r12 = r12 + 2;
    L25:
        if (r13 < 55296) goto L28;
        if (r13 > 57343) goto L28;
    L31:
        if (r12 > (r5 - 4)) goto L41;
        int r14 = r4 + 1;
        if (r14 == r8.length()) goto L40;
        char r15 = r8.charAt(r14);
        if (Character.isSurrogatePair(r13, r15) == false) goto L38;
        int r16 = r12 + 3;
        int r17 = Character.toCodePoint(r13, r15);
        r9[r12] = (byte) ((r17 >>> 18) | 240);
        r9[r12 + 1] = (byte) (((r17 >>> 12) & 63) | 128);
        r9[r12 + 2] = (byte) (((r17 >>> 6) & 63) | 128);
        r12 = r12 + 4;
        r9[r16] = (byte) ((r17 & 63) | 128);
        r4 = r14;
        goto L37
    L38:
        r4 = r14;
    L40:
        throw new zzsx(r4 - 1, r3);
    L41:
        if (r13 < 55296) goto L50;
        if (r13 > 57343) goto L50;
        int r18 = r4 + 1;
        if (r18 == r8.length()) goto L48;
        if (Character.isSurrogatePair(r13, r8.charAt(r18)) == true) goto L50;
    L48:
        throw new zzsx(r4, r3);
    L50:
        throw new ArrayIndexOutOfBoundsException("Not enough space in output buffer to encode UTF-8 string");
    L28:
        if (r12 > (r5 - 3)) goto L31;
        r9[r12] = (byte) ((r13 >>> '\f') | 480);
        r9[r12 + 1] = (byte) (((r13 >>> 6) & 63) | 128);
        r9[r12 + 2] = (byte) ((r13 & '?') | 128);
        r12 = r12 + 3;
        goto L37
    L51:
        return r12;
    L12:
        return r10 + r3;
    }

    static int zzb(String r8) {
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
        if (r5 >= r3) goto L28;
        char r7 = r8.charAt(r5);
        if (r7 >= 2048) goto L12;
        r6 = r6 + ((127 - r7) >>> 31);
        r5 = r5 + 1;
        goto L8
    L12:
        int r9 = r8.length();
    L13:
        if (r5 >= r9) goto L27;
        char r10 = r8.charAt(r5);
        if (r10 >= 2048) goto L17;
        r4 = r4 + ((127 - r10) >>> 31);
    L26:
        r5 = r5 + 1;
        goto L13
    L17:
        r4 = r4 + 2;
        if (r10 < 55296) goto L26;
        if (r10 > 57343) goto L26;
        if (Character.codePointAt(r8, r5) < 65536) goto L25;
        r5 = r5 + 1;
        goto L26
    L25:
        throw new zzsx(r5, r9);
    L27:
        r6 = r6 + r4;
    L28:
        if (r6 < r3) goto L31;
        return r6;
    L31:
        throw new IllegalArgumentException("UTF-8 length does not fit in int: " + (((long) r6) + IjkMediaMeta.AV_CH_WIDE_RIGHT));
    }
}
