package com.google.android.gms.internal.fido;

import java.math.RoundingMode;

/* JADX INFO: loaded from: classes3.dex */
public final class zzbh {
    public static int zza(int r5, int r6, RoundingMode r7) {
        r7.getClass();
        if (r6 == 0) goto L35;
        int r3 = r5 / r6;
        int r4 = r5 - (r6 * r3);
        if (r4 == 0) goto L38;
        int r8 = 1;
        int r9 = ((r5 ^ r6) >> 31) | 1;
        switch(zzbg.zza[r7.ordinal()]) {
            case 1: goto L32;
            case 2: goto L36;
            case 3: goto L29;
            case 4: goto L31;
            case 5: goto L26;
            case 6: goto L11;
            case 7: goto L11;
            case 8: goto L11;
            default: goto L10;
        };
    L11:
        int r10 = Math.abs(r4);
        int r11 = r10 - (Math.abs(r6) - r10);
        if (r11 == 0) goto L14;
        if (r11 > 0) goto L31;
        return r3;
    L14:
        if (r7 == RoundingMode.HALF_UP) goto L31;
        if (r7 == RoundingMode.HALF_EVEN) goto L20;
        r8 = 0;
    L20:
        if (((r3 & 1) & r8) != 0) goto L31;
        return r3;
    L26:
        if (r9 > 0) goto L31;
        return r3;
    L29:
        if (r9 < 0) goto L31;
        return r3;
    L32:
        zzbi.zza(false);
        return r3;
    L36:
        return r3;
    L10:
        throw new AssertionError();
    L31:
        return r3 + r9;
    L38:
        return r3;
    L35:
        throw new ArithmeticException("/ by zero");
    }

    public static int zzb(int r3, RoundingMode r4) {
        if (r3 <= 0) goto L19;
        switch(zzbg.zza[r4.ordinal()]) {
            case 1: goto L12;
            case 2: goto L17;
            case 3: goto L17;
            case 4: goto L10;
            case 5: goto L10;
            case 6: goto L7;
            case 7: goto L7;
            case 8: goto L7;
            default: goto L6;
        };
    L7:
        int r5 = Integer.numberOfLeadingZeros(r3);
        return (31 - r5) + ((((-1257966797) >>> r5) - r3) >>> 31);
    L6:
        throw new AssertionError();
    L10:
        return 32 - Integer.numberOfLeadingZeros(r3 - 1);
    L12:
        if (((r3 - 1) & r3) != 0) goto L14;
        boolean r6 = true;
    L15:
        zzbi.zza(r6);
        goto L17
    L14:
        r6 = false;
    L17:
        return 31 - Integer.numberOfLeadingZeros(r3);
    L19:
        throw new IllegalArgumentException("x (0) must be > 0");
    }
}
