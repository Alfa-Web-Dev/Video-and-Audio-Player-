package com.google.android.gms.internal.auth;

import java.util.Arrays;

/* JADX INFO: loaded from: classes3.dex */
public final class zzha {
    private static final zzha zza = null;
    private int zzb;
    private int[] zzc;
    private Object[] zzd;
    private boolean zze;

    static {
        zza = new zzha(0, new int[0], new Object[0], false);
    }

    private zzha(int r3, int[] r4, Object[] r5, boolean r6) {
        this.zzb = r3;
        this.zzc = r4;
        this.zzd = r5;
        this.zze = r6;
    }

    public static zzha zza() {
        return zza;
    }

    static zzha zzc(zzha r6, zzha r7) {
        int r3 = r6.zzb + r7.zzb;
        int[] r4 = Arrays.copyOf(r6.zzc, r3);
        System.arraycopy(r7.zzc, 0, r4, r6.zzb, r7.zzb);
        Object[] r5 = Arrays.copyOf(r6.zzd, r3);
        System.arraycopy(r7.zzd, 0, r5, r6.zzb, r7.zzb);
        return new zzha(r3, r4, r5, true);
    }

    static zzha zzd() {
        return new zzha(0, new int[8], new Object[8], true);
    }

    private final void zzi(int r4) {
        int[] r3 = this.zzc;
        if (r4 <= r3.length) goto L12;
        int r5 = this.zzb;
        int r6 = r5 + (r5 / 2);
        if (r6 < r4) goto L8;
        r4 = r6;
    L8:
        if (r4 >= 8) goto L10;
        r4 = 8;
    L10:
        this.zzc = Arrays.copyOf(r3, r4);
        this.zzd = Arrays.copyOf(this.zzd, r4);
        return;
    }

    public final boolean equals(Object r9) {
        if (this != r9) goto L6;
        return true;
    L6:
        if (r9 != null) goto L9;
        return false;
    L9:
        if ((r9 instanceof zzha) == true) goto L11;
        return false;
    L11:
        zzha r10 = (zzha) r9;
        int r3 = this.zzb;
        if (r3 != r10.zzb) goto L25;
        int[] r4 = this.zzc;
        int[] r5 = r10.zzc;
        int r6 = 0;
    L14:
        if (r6 >= r3) goto L19;
        if (r4[r6] != r5[r6]) goto L25;
        r6 = r6 + 1;
        goto L14
    L19:
        Object[] r7 = this.zzd;
        Object[] r11 = r10.zzd;
        int r8 = this.zzb;
        int r12 = 0;
    L20:
        if (r12 >= r8) goto L24;
        if (r7[r12].equals(r11[r12]) == false) goto L25;
        r12 = r12 + 1;
        goto L20
    L24:
        return true;
    L25:
        return false;
    }

    public final int hashCode() {
        int r3 = this.zzb;
        int r4 = r3 + 527;
        int[] r5 = this.zzc;
        int r6 = 0;
        int r7 = 17;
        int r8 = 0;
        int r9 = 17;
    L3:
        if (r8 >= r3) goto L5;
        r9 = (r9 * 31) + r5[r8];
        r8 = r8 + 1;
        goto L3
    L5:
        int r10 = (r4 * 31) + r9;
        Object[] r11 = this.zzd;
        int r12 = this.zzb;
    L6:
        if (r6 >= r12) goto L9;
        r7 = (r7 * 31) + r11[r6].hashCode();
        r6 = r6 + 1;
        goto L6
    L9:
        return (r10 * 31) + r7;
    }

    final zzha zzb(zzha r7) {
        if (r7.equals(zza) == false) goto L5;
        return this;
    L5:
        zze();
        int r3 = this.zzb + r7.zzb;
        zzi(r3);
        System.arraycopy(r7.zzc, 0, this.zzc, this.zzb, r7.zzb);
        System.arraycopy(r7.zzd, 0, this.zzd, this.zzb, r7.zzb);
        this.zzb = r3;
        return this;
    }

    final void zze() {
        if (this.zze == false) goto L6;
        return;
    L6:
        throw new UnsupportedOperationException();
    }

    public final void zzf() {
        if (this.zze == false) goto L6;
        this.zze = false;
        return;
    }

    final void zzg(StringBuilder r4, int r5) {
        int r3 = 0;
    L4:
        if (r3 >= this.zzb) goto L6;
        zzfz.zzb(r4, r5, String.valueOf(this.zzc[r3] >>> 3), this.zzd[r3]);
        r3 = r3 + 1;
        goto L4
    }

    final void zzh(int r3, Object r4) {
        zze();
        zzi(this.zzb + 1);
        int[] r5 = this.zzc;
        int r6 = this.zzb;
        r5[r6] = r3;
        this.zzd[r6] = r4;
        this.zzb = r6 + 1;
    }

    private zzha() {
        this(0, new int[8], new Object[8], true);
    }
}
