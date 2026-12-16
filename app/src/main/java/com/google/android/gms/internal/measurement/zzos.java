package com.google.android.gms.internal.measurement;

import com.vungle.ads.internal.protos.Sdk;
import tv.danmaku.ijk.media.player.IjkMediaMeta;

/* JADX INFO: loaded from: classes3.dex */
final class zzos {
    public static final /* synthetic */ int zza = 0;

    static {
        if (zzop.zza() == true) goto L5;
        return;
    L5:
        if (zzop.zzb() == false) goto L9;
        int r3 = zzkv.zza;
        return;
    }

    /* JADX WARN: Multi-variable type inference failed */
    static boolean zza(byte[] r6, int r7, int r8) {
    L2:
        if (r7 >= r8) goto L6;
        if (r6[r7] < 0) goto L6;
        r7 = r7 + 1;
    L6:
        if (r7 >= r8) goto L92;
    L8:
        if (r7 >= r8) goto L93;
        int r3 = r7 + 1;
        int r4 = r6[r7];
        if (r4 < 0) goto L12;
        r7 = r3;
        goto L8
    L12:
        if (r4 < (-32)) goto L13;
        if (r4 < (-16)) goto L23;
        if (r3 >= (r8 - 2)) goto L38;
        int r5 = r7 + 2;
        int r9 = r6[r3];
        if (r9 > (-65)) goto L88;
        if ((((r4 << 28) + (r9 + Sdk.SDKError.Reason.ASSET_REQUEST_ERROR_VALUE)) >> 30) != 0) goto L89;
        int r10 = r7 + 3;
        if (r6[r5] > (-65)) goto L90;
        r7 = r7 + 4;
        if (r6[r10] <= (-65)) goto L8;
        return false;
    L90:
        return false;
    L89:
        return false;
    L88:
        return false;
    L38:
        r4 = zzd(r6, r3, r8);
    L39:
        if (r4 != 0) goto L50;
        return true;
    L50:
        return false;
    L23:
        if (r3 >= (r8 - 1)) goto L24;
        int r11 = r7 + 2;
        char r12 = r6[r3];
        if (r12 > (-65)) goto L86;
        if (r4 != (-32)) goto L31;
        if (r12 >= (-96)) goto L31;
        return false;
    L31:
        if (r4 != (-19)) goto L33;
        if (r12 < (-96)) goto L33;
        return false;
    L33:
        r7 = r7 + 3;
        if (r6[r11] <= (-65)) goto L8;
        return false;
    L86:
        return false;
    L24:
        r4 = zzd(r6, r3, r8);
        goto L39
    L13:
        if (r3 >= r8) goto L39;
        if (r4 < (-62)) goto L82;
        r7 = r7 + 2;
        if (r6[r3] <= (-65)) goto L8;
        return false;
    L82:
        return false;
    L93:
        return true;
    L92:
        return true;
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
        throw new zzor(r5, r9);
    L27:
        r6 = r6 + r4;
    L28:
        if (r6 < r3) goto L30;
        return r6;
    L30:
        long r11 = ((long) r6) + IjkMediaMeta.AV_CH_WIDE_RIGHT;
        StringBuilder r12 = new StringBuilder(String.valueOf(r11).length() + 34);
        r12.append("UTF-8 length does not fit in int: ");
        r12.append(r11);
        throw new IllegalArgumentException(r12.toString());
    }

    static int zzc(String r8, byte[] r9, int r10, int r11) {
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
        throw new zzor(r4 - 1, r3);
    L41:
        if (r13 < 55296) goto L49;
        if (r13 > 57343) goto L49;
        int r18 = r4 + 1;
        if (r18 == r8.length()) goto L48;
        if (Character.isSurrogatePair(r13, r8.charAt(r18)) == true) goto L49;
    L48:
        throw new zzor(r4, r3);
    L49:
        StringBuilder r19 = new StringBuilder((String.valueOf(r13).length() + 25) + String.valueOf(r12).length());
        r19.append("Failed writing ");
        r19.append(r13);
        r19.append(" at index ");
        r19.append(r12);
        throw new ArrayIndexOutOfBoundsException(r19.toString());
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

    static /* synthetic */ int zzd(byte[] r5, int r6, int r7) {
        int r8 = r7 - r6;
        byte r3 = r5[r6 - 1];
        if (r8 != 0) goto L5;
        if (r3 > (-12)) goto L29;
        return r3;
    L29:
        return -1;
    L5:
        if (r8 != 1) goto L7;
        byte r9 = r5[r6];
        if (r3 > (-12)) goto L28;
        if (r9 <= (-65)) goto L22;
        return -1;
    L22:
        return (r9 << 8) ^ r3;
    L28:
        return -1;
    L7:
        if (r8 != 2) goto L16;
        byte r10 = r5[r6];
        byte r11 = r5[r6 + 1];
        if (r3 > (-12)) goto L25;
        if (r10 > (-65)) goto L27;
        if (r11 <= (-65)) goto L14;
        return -1;
    L14:
        return (r11 << 16) ^ ((r10 << 8) ^ r3);
    L27:
        return -1;
    L25:
        return -1;
    L16:
        throw new AssertionError();
    }
}
