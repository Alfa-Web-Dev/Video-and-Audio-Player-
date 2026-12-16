package com.google.android.gms.internal.cast;

import java.io.IOException;
import java.nio.charset.Charset;

/* JADX INFO: loaded from: classes3.dex */
class zzrj extends zzri {
    protected final byte[] zza;

    zzrj(byte[] r3) {
        r3.getClass();
        this.zza = r3;
    }

    @Override // com.google.android.gms.internal.cast.zzrm
    public final boolean equals(Object r9) {
        if (r9 != this) goto L6;
        return true;
    L6:
        if ((r9 instanceof zzrm) == true) goto L9;
        return false;
    L9:
        if (zzd() == ((zzrm) r9).zzd()) goto L12;
        return false;
    L12:
        if (zzd() != 0) goto L15;
        return true;
    L15:
        if ((r9 instanceof zzrj) == false) goto L38;
        zzrj r10 = (zzrj) r9;
        int r3 = zzk();
        int r4 = r10.zzk();
        if (r3 == 0) goto L22;
        if (r4 == 0) goto L22;
        if (r3 == r4) goto L22;
        return false;
    L22:
        int r5 = zzd();
        if (r5 > r10.zzd()) goto L36;
        if (r5 > r10.zzd()) goto L34;
        byte[] r6 = this.zza;
        byte[] r7 = r10.zza;
        r10.zzc();
        int r11 = 0;
        int r8 = 0;
    L27:
        if (r11 >= r5) goto L32;
        if (r6[r11] != r7[r8]) goto L30;
        r11 = r11 + 1;
        r8 = r8 + 1;
        goto L27
    L30:
        return false;
    L32:
        return true;
    L34:
        throw new IllegalArgumentException("Ran off end of other: 0, " + r5 + ", " + r10.zzd());
    L36:
        throw new IllegalArgumentException("Length too large: " + r5 + zzd());
    L38:
        return r9.equals(this);
    }

    @Override // com.google.android.gms.internal.cast.zzrm
    public byte zza(int r3) {
        return this.zza[r3];
    }

    @Override // com.google.android.gms.internal.cast.zzrm
    byte zzb(int r3) {
        return this.zza[r3];
    }

    protected int zzc() {
        return 0;
    }

    @Override // com.google.android.gms.internal.cast.zzrm
    public int zzd() {
        return this.zza.length;
    }

    @Override // com.google.android.gms.internal.cast.zzrm
    protected final int zze(int r3, int r4, int r5) {
        return zzsq.zzb(r3, this.zza, 0, r5);
    }

    @Override // com.google.android.gms.internal.cast.zzrm
    public final zzrm zzf(int r3, int r4) {
        zzrm.zzj(0, r4, zzd());
        if (r4 != 0) goto L7;
        return zzrm.zzb;
    L7:
        return new zzrg(this.zza, 0, r4);
    }

    @Override // com.google.android.gms.internal.cast.zzrm
    protected final String zzg(Charset r5) {
        return new String(this.zza, 0, zzd(), r5);
    }

    @Override // com.google.android.gms.internal.cast.zzrm
    final void zzh(zzrc r4) throws IOException {
        zzrr r5 = (zzrr) r4;
        r5.zzc(this.zza, 0, zzd());
    }

    @Override // com.google.android.gms.internal.cast.zzrm
    public final boolean zzi() {
        return zzvf.zze(this.zza, 0, zzd());
    }
}
