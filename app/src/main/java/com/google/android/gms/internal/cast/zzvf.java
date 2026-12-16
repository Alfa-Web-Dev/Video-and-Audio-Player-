package com.google.android.gms.internal.cast;

import tv.danmaku.ijk.media.player.IjkMediaMeta;

/* JADX INFO: loaded from: classes3.dex */
final class zzvf {
    private static final zzvc zza = null;

    static {
        if (zzvb.zzx() == true) goto L5;
    L7:
        zza = new zzvd();
        return;
    L5:
        if (zzvb.zzy() == false) goto L7;
        int r3 = zzrb.zza;
        goto L7
    }

    static /* bridge */ /* synthetic */ int zza(byte[] r6, int r7, int r8) {
        int r9 = r8 - r7;
        byte r3 = r6[r7 - 1];
        if (r9 != 0) goto L5;
        if (r3 <= (-12)) goto L27;
        return -1;
    L27:
        return r3;
    L5:
        if (r9 != 1) goto L7;
        byte r10 = r6[r7];
        if (r3 > (-12)) goto L24;
        if (r10 <= (-65)) goto L23;
        return -1;
    L23:
        return (r10 << 8) ^ r3;
    L24:
        return -1;
    L7:
        if (r9 != 2) goto L17;
        byte r11 = r6[r7];
        byte r12 = r6[r7 + 1];
        if (r3 > (-12)) goto L15;
        if (r11 > (-65)) goto L15;
        if (r12 <= (-65)) goto L14;
        return -1;
    L14:
        return (r12 << 16) ^ ((r11 << 8) ^ r3);
    L15:
        return -1;
    L17:
        throw new AssertionError();
    }

    static int zzb(CharSequence r7, byte[] r8, int r9, int r10) {
        int r3 = r7.length();
        int r4 = 0;
    L3:
        int r5 = r9 + r10;
        if (r4 >= r3) goto L10;
        int r6 = r4 + r9;
        if (r6 >= r5) goto L10;
        char r11 = r7.charAt(r4);
        if (r11 >= 128) goto L10;
        r8[r6] = (byte) r11;
        r4 = r4 + 1;
    L10:
        if (r4 == r3) goto L12;
        int r12 = r9 + r4;
    L14:
        if (r4 >= r3) goto L51;
        char r13 = r7.charAt(r4);
        if (r13 >= 128) goto L20;
        if (r12 >= r5) goto L20;
        r8[r12] = (byte) r13;
        r12 = r12 + 1;
    L37:
        r4 = r4 + 1;
    L20:
        if (r13 >= 2048) goto L25;
        if (r12 > (r5 - 2)) goto L25;
        int r14 = r12 + 1;
        r8[r12] = (byte) ((r13 >>> 6) | 960);
        r12 = r12 + 2;
        r8[r14] = (byte) ((r13 & '?') | 128);
    L25:
        if (r13 < 55296) goto L28;
        if (r13 > 57343) goto L28;
    L31:
        if (r12 > (r5 - 4)) goto L41;
        int r15 = r4 + 1;
        if (r15 == r7.length()) goto L40;
        char r16 = r7.charAt(r15);
        if (Character.isSurrogatePair(r13, r16) == false) goto L38;
        int r17 = Character.toCodePoint(r13, r16);
        r8[r12] = (byte) ((r17 >>> 18) | 240);
        r8[r12 + 1] = (byte) (((r17 >>> 12) & 63) | 128);
        int r18 = r12 + 3;
        r8[r12 + 2] = (byte) (((r17 >>> 6) & 63) | 128);
        r12 = r12 + 4;
        r8[r18] = (byte) ((r17 & 63) | 128);
        r4 = r15;
        goto L37
    L38:
        r4 = r15;
    L40:
        throw new zzve(r4 - 1, r3);
    L41:
        if (r13 < 55296) goto L50;
        if (r13 > 57343) goto L50;
        int r19 = r4 + 1;
        if (r19 == r7.length()) goto L48;
        if (Character.isSurrogatePair(r13, r7.charAt(r19)) == true) goto L50;
    L48:
        throw new zzve(r4, r3);
    L50:
        throw new ArrayIndexOutOfBoundsException("Failed writing " + r13 + " at index " + r12);
    L28:
        if (r12 > (r5 - 3)) goto L31;
        r8[r12] = (byte) ((r13 >>> '\f') | 480);
        int r20 = r12 + 2;
        r8[r12 + 1] = (byte) (((r13 >>> 6) & 63) | 128);
        r12 = r12 + 3;
        r8[r20] = (byte) ((r13 & '?') | 128);
        goto L37
    L51:
        return r12;
    L12:
        return r9 + r3;
    }

    static int zzc(CharSequence r8) {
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
        throw new zzve(r5, r9);
    L27:
        r6 = r6 + r4;
    L28:
        if (r6 < r3) goto L31;
        return r6;
    L31:
        throw new IllegalArgumentException("UTF-8 length does not fit in int: " + (((long) r6) + IjkMediaMeta.AV_CH_WIDE_RIGHT));
    }

    static boolean zzd(byte[] r3) {
        return zza.zzb(r3, 0, r3.length);
    }

    static boolean zze(byte[] r3, int r4, int r5) {
        return zza.zzb(r3, 0, r5);
    }
}
