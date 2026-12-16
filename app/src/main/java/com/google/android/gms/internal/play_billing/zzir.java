package com.google.android.gms.internal.play_billing;

import java.io.IOException;
import java.util.Arrays;

/* JADX INFO: loaded from: classes3.dex */
public final class zzir {
    private static final zzir zza = null;
    private int zzb;
    private int[] zzc;
    private Object[] zzd;
    private int zze;
    private boolean zzf;

    static {
        zza = new zzir(0, new int[0], new Object[0], false);
    }

    private zzir(int r3, int[] r4, Object[] r5, boolean r6) {
        this.zze = -1;
        this.zzb = r3;
        this.zzc = r4;
        this.zzd = r5;
        this.zzf = r6;
    }

    public static zzir zzc() {
        return zza;
    }

    static zzir zze(zzir r6, zzir r7) {
        int r3 = r6.zzb + r7.zzb;
        int[] r4 = Arrays.copyOf(r6.zzc, r3);
        System.arraycopy(r7.zzc, 0, r4, r6.zzb, r7.zzb);
        Object[] r5 = Arrays.copyOf(r6.zzd, r3);
        System.arraycopy(r7.zzd, 0, r5, r6.zzb, r7.zzb);
        return new zzir(r3, r4, r5, true);
    }

    static zzir zzf() {
        return new zzir(0, new int[8], new Object[8], true);
    }

    private final void zzm(int r4) {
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
        if ((r9 instanceof zzir) == true) goto L11;
        return false;
    L11:
        zzir r10 = (zzir) r9;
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
        int r10 = ((r4 * 31) + r9) * 31;
        Object[] r11 = this.zzd;
        int r12 = this.zzb;
    L6:
        if (r6 >= r12) goto L9;
        r7 = (r7 * 31) + r11[r6].hashCode();
        r6 = r6 + 1;
        goto L6
    L9:
        return r10 + r7;
    }

    public final int zza() {
        int r3 = this.zze;
        if (r3 != (-1)) goto L29;
        int r4 = 0;
        int r5 = 0;
    L6:
        if (r4 >= this.zzb) goto L27;
        int r6 = this.zzc[r4];
        int r7 = r6 >>> 3;
        int r8 = r6 & 7;
        if (r8 != 0) goto L10;
        int r9 = r7 << 3;
        long r10 = ((Long) this.zzd[r4]).longValue();
        int r11 = zzfx.zzy(r9);
        int r12 = zzfx.zzz(r10);
    L22:
        int r13 = r11 + r12;
    L18:
        r5 = r5 + r13;
        r4 = r4 + 1;
        goto L6
    L10:
        if (r8 != 1) goto L12;
        ((Long) this.zzd[r4]).getClass();
        r13 = zzfx.zzy(r7 << 3) + 8;
        goto L18
    L12:
        if (r8 != 2) goto L14;
        int r14 = r7 << 3;
        zzfp r15 = (zzfp) this.zzd[r4];
        int r16 = zzfx.zzy(r14);
        int r17 = r15.zzd();
        r13 = r16 + (zzfx.zzy(r17) + r17);
        goto L18
    L14:
        if (r8 != 3) goto L16;
        int r18 = zzfx.zzy(r7 << 3);
        r11 = r18 + r18;
        r12 = ((zzir) this.zzd[r4]).zza();
        goto L22
    L16:
        if (r8 != 5) goto L20;
        ((Integer) this.zzd[r4]).getClass();
        r13 = zzfx.zzy(r7 << 3) + 4;
        goto L18
    L20:
        throw new IllegalStateException(new zzha("Protocol message tag had invalid wire type."));
    L27:
        this.zze = r5;
        return r5;
    L29:
        return r3;
    }

    public final int zzb() {
        int r3 = this.zze;
        if (r3 != (-1)) goto L10;
        int r4 = 0;
        int r5 = 0;
    L6:
        if (r4 >= this.zzb) goto L8;
        int r6 = this.zzc[r4] >>> 3;
        zzfp r7 = (zzfp) this.zzd[r4];
        int r8 = zzfx.zzy(8);
        int r9 = zzfx.zzy(16) + zzfx.zzy(r6);
        int r10 = zzfx.zzy(24);
        int r11 = r7.zzd();
        r5 = r5 + (((r8 + r8) + r9) + (r10 + (zzfx.zzy(r11) + r11)));
        r4 = r4 + 1;
        goto L6
    L8:
        this.zze = r5;
        return r5;
    L10:
        return r3;
    }

    final zzir zzd(zzir r7) {
        if (r7.equals(zza) == false) goto L5;
        return this;
    L5:
        zzg();
        int r3 = this.zzb + r7.zzb;
        zzm(r3);
        System.arraycopy(r7.zzc, 0, this.zzc, this.zzb, r7.zzb);
        System.arraycopy(r7.zzd, 0, this.zzd, this.zzb, r7.zzb);
        this.zzb = r3;
        return this;
    }

    final void zzg() {
        if (this.zzf == false) goto L6;
        return;
    L6:
        throw new UnsupportedOperationException();
    }

    public final void zzh() {
        if (this.zzf == false) goto L6;
        this.zzf = false;
        return;
    }

    final void zzi(StringBuilder r4, int r5) {
        int r3 = 0;
    L4:
        if (r3 >= this.zzb) goto L6;
        zzht.zzb(r4, r5, String.valueOf(this.zzc[r3] >>> 3), this.zzd[r3]);
        r3 = r3 + 1;
        goto L4
    }

    final void zzj(int r3, Object r4) {
        zzg();
        zzm(this.zzb + 1);
        int[] r5 = this.zzc;
        int r6 = this.zzb;
        r5[r6] = r3;
        this.zzd[r6] = r4;
        this.zzb = r6 + 1;
    }

    final void zzk(zzji r4) throws IOException {
        int r3 = 0;
    L4:
        if (r3 >= this.zzb) goto L6;
        r4.zzx(this.zzc[r3] >>> 3, this.zzd[r3]);
        r3 = r3 + 1;
        goto L4
    }

    public final void zzl(zzji r6) throws IOException {
        if (this.zzb == 0) goto L25;
        int r3 = 0;
    L6:
        if (r3 >= this.zzb) goto L33;
        int r4 = this.zzc[r3];
        Object r5 = this.zzd[r3];
        int r7 = r4 >>> 3;
        int r8 = r4 & 7;
        if (r8 != 0) goto L10;
        r6.zzt(r7, ((Long) r5).longValue());
    L24:
        r3 = r3 + 1;
        goto L6
    L10:
        if (r8 != 1) goto L12;
        r6.zzm(r7, ((Long) r5).longValue());
        goto L24
    L12:
        if (r8 != 2) goto L14;
        r6.zzd(r7, (zzfp) r5);
        goto L24
    L14:
        if (r8 != 3) goto L16;
        r6.zzG(r7);
        ((zzir) r5).zzl(r6);
        r6.zzh(r7);
        goto L24
    L16:
        if (r8 != 5) goto L19;
        r6.zzk(r7, ((Integer) r5).intValue());
        goto L24
    L19:
        throw new RuntimeException(new zzha("Protocol message tag had invalid wire type."));
    L33:
        return;
    }

    private zzir() {
        this(0, new int[8], new Object[8], true);
    }
}
