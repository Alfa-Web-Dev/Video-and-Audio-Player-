package com.google.android.gms.internal.fido;

import java.math.RoundingMode;
import java.util.Arrays;
import javax.annotation.CheckForNull;

/* JADX INFO: loaded from: classes3.dex */
final class zzbb {
    final int zza;
    final int zzb;
    final int zzc;
    final int zzd;
    private final String zze;
    private final char[] zzf;
    private final byte[] zzg;
    private final boolean zzh;

    zzbb(String r10, char[] r11) {
        byte[] r3 = new byte[128];
        Arrays.fill(r3, (byte) -1);
        int r4 = 0;
    L4:
        if (r4 >= r11.length) goto L14;
        char r5 = r11[r4];
        boolean r6 = true;
        if (r5 >= 128) goto L8;
        boolean r7 = true;
    L9:
        zzam.zzd(r7, "Non-ASCII character: %s", r5);
        if (r3[r5] == (-1)) goto L13;
        r6 = false;
    L13:
        zzam.zzd(r6, "Duplicate character: %s", r5);
        r3[r5] = (byte) r4;
        r4 = r4 + 1;
        goto L4
    L8:
        r7 = false;
        goto L9
    L14:
        this(r10, r11, r3, false);
    }

    static /* bridge */ /* synthetic */ char[] zzc(zzbb r3) {
        return r3.zzf;
    }

    public final boolean equals(@CheckForNull Object r3) {
        if ((r3 instanceof zzbb) == true) goto L5;
    L8:
        return false;
    L5:
        if (Arrays.equals(this.zzf, ((zzbb) r3).zzf) == false) goto L8;
        return true;
    }

    public final int hashCode() {
        return Arrays.hashCode(this.zzf) + 1237;
    }

    public final String toString() {
        return this.zze;
    }

    final char zza(int r3) {
        return this.zzf[r3];
    }

    public final boolean zzb(char r3) {
        if (this.zzg[61] == (-1)) goto L6;
        return true;
    L6:
        return false;
    }

    private zzbb(String r4, char[] r5, byte[] r6, boolean r7) {
        this.zze = r4;
        r5.getClass();
        this.zzf = r5;
        int r8 = r5.length;     // Catch: ArithmeticException -> L10
        int r9 = zzbh.zzb(r8, RoundingMode.UNNECESSARY);     // Catch: ArithmeticException -> L10
        this.zzb = r9;     // Catch: ArithmeticException -> L10
        int r10 = Integer.numberOfTrailingZeros(r9);
        int r3 = 1 << (3 - r10);
        this.zzc = r3;
        this.zzd = r9 >> r10;
        this.zza = r8 - 1;
        this.zzg = r6;
        boolean[] r11 = new boolean[r3];
        int r12 = 0;
    L6:
        if (r12 >= this.zzd) goto L8;
        r11[zzbh.zza(r12 * 8, this.zzb, RoundingMode.CEILING)] = true;
        r12 = r12 + 1;
        goto L6
    L8:
        this.zzh = false;
        return;
    L10:
        e = move-exception;
        throw new IllegalArgumentException("Illegal alphabet length " + r5.length, e);
    }
}
