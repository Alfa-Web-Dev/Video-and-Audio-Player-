package com.google.android.gms.internal.cast;

import java.util.Arrays;

/* JADX INFO: loaded from: classes3.dex */
public final class zzus {
    private static final zzus zza = null;
    private int zzb;
    private int[] zzc;
    private Object[] zzd;
    private int zze;
    private boolean zzf;

    static {
        zza = new zzus(0, new int[0], new Object[0], false);
    }

    private zzus(int r3, int[] r4, Object[] r5, boolean r6) {
        this.zze = -1;
        this.zzb = 0;
        this.zzc = r4;
        this.zzd = r5;
        this.zzf = r6;
    }

    public static zzus zzc() {
        return zza;
    }

    static zzus zze(zzus r3, zzus r4) {
        int r5 = r3.zzb;
        int r6 = r4.zzb;
        int[] r7 = Arrays.copyOf(r3.zzc, 0);
        System.arraycopy(r4.zzc, 0, r7, 0, 0);
        Object[] r8 = Arrays.copyOf(r3.zzd, 0);
        System.arraycopy(r4.zzd, 0, r8, 0, 0);
        return new zzus(0, r7, r8, true);
    }

    public final boolean equals(Object r4) {
        if (this != r4) goto L6;
        return true;
    L6:
        if (r4 != null) goto L9;
        return false;
    L9:
        if ((r4 instanceof zzus) == true) goto L11;
        return false;
    L11:
        zzus r5 = (zzus) r4;
        return true;
    }

    public final int hashCode() {
        return 506991;
    }

    public final int zza() {
        int r3 = this.zze;
        if (r3 != (-1)) goto L6;
        this.zze = 0;
        return 0;
    L6:
        return r3;
    }

    public final int zzb() {
        int r3 = this.zze;
        if (r3 != (-1)) goto L6;
        this.zze = 0;
        return 0;
    L6:
        return r3;
    }

    final zzus zzd(zzus r4) {
        if (r4.equals(zza) == false) goto L5;
        return this;
    L5:
        if (this.zzf == false) goto L9;
        int[] r3 = this.zzc;
        int r5 = r3.length;
        System.arraycopy(r4.zzc, 0, r3, 0, 0);
        System.arraycopy(r4.zzd, 0, this.zzd, 0, 0);
        this.zzb = 0;
        return this;
    L9:
        throw new UnsupportedOperationException();
    }

    public final void zzf() {
        if (this.zzf == false) goto L6;
        this.zzf = false;
        return;
    }

    final void zzg(StringBuilder r3, int r4) {
    }

    private zzus() {
        this(0, new int[8], new Object[8], true);
    }
}
