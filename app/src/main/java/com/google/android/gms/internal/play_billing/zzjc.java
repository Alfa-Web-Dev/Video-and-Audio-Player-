package com.google.android.gms.internal.play_billing;

/* JADX INFO: loaded from: classes3.dex */
final class zzjc {
    public static final /* synthetic */ int zza = 0;

    static {
        int r3 = zzfc.zza;
    }

    static int zza(String r10, byte[] r11, int r12, int r13) {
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
        return zziz.zza(r10, r11, r12, r13);
    L41:
        if (r9 < 55296) goto L50;
        if (r9 > 57343) goto L50;
        int r17 = r4 + 1;
        if (r17 == r10.length()) goto L48;
        if (Character.isSurrogatePair(r9, r10.charAt(r17)) == true) goto L50;
    L48:
        return zziz.zza(r10, r11, r12, r13);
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

    static boolean zzb(byte[] r8, int r9, int r10) {
    L2:
        if (r9 >= r10) goto L7;
        if (r8[r9] < 0) goto L7;
        r9 = r9 + 1;
    L7:
        if (r9 < r10) goto L9;
        return true;
    L9:
        if (r9 >= r10) goto L10;
        int r3 = r9 + 1;
        byte r4 = r8[r9];
        if (r4 < 0) goto L14;
        r9 = r3;
        goto L9
    L14:
        if (r4 < (-32)) goto L15;
        if (r4 < (-16)) goto L25;
        if (r3 >= (r10 - 2)) goto L44;
        int r5 = r9 + 2;
        byte r6 = r8[r3];
        if (r6 > (-65)) goto L53;
        if ((((r4 << 28) + (r6 + 112)) >> 30) != 0) goto L53;
        int r7 = r9 + 3;
        if (r8[r5] > (-65)) goto L53;
        r9 = r9 + 4;
        if (r8[r7] <= (-65)) goto L9;
    L53:
        return false;
    L44:
        return false;
    L25:
        if (r3 >= (r10 - 1)) goto L26;
        int r11 = r9 + 2;
        byte r12 = r8[r3];
        if (r12 > (-65)) goto L41;
        if (r4 != (-32)) goto L35;
        if (r12 >= (-96)) goto L35;
        return false;
    L35:
        if (r4 != (-19)) goto L39;
        if (r12 < (-96)) goto L39;
        return false;
    L39:
        r9 = r9 + 3;
        if (r8[r11] <= (-65)) goto L9;
    L41:
        return false;
    L26:
        return false;
    L15:
        if (r3 >= r10) goto L16;
        if (r4 < (-62)) goto L21;
        r9 = r9 + 2;
        if (r8[r3] <= (-65)) goto L9;
    L21:
        return false;
    L16:
        return false;
    L10:
        return true;
    }
}
