package com.google.android.gms.internal.cast;

/* JADX INFO: loaded from: classes3.dex */
final class zzrg extends zzrj {
    private final int zzc;

    zzrg(byte[] r3, int r4, int r5) {
        super(r3);
        zzrm.zzj(0, r5, r3.length);
        this.zzc = r5;
    }

    @Override // com.google.android.gms.internal.cast.zzrj, com.google.android.gms.internal.cast.zzrm
    public final byte zza(int r5) {
        int r3 = this.zzc;
        if (((r3 - (r5 + 1)) | r5) >= 0) goto L10;
        if (r5 >= 0) goto L8;
        throw new ArrayIndexOutOfBoundsException("Index < 0: " + r5);
    L8:
        throw new ArrayIndexOutOfBoundsException("Index > length: " + r5 + ", " + r3);
    L10:
        return this.zza[r5];
    }

    @Override // com.google.android.gms.internal.cast.zzrj, com.google.android.gms.internal.cast.zzrm
    final byte zzb(int r3) {
        return this.zza[r3];
    }

    @Override // com.google.android.gms.internal.cast.zzrj
    protected final int zzc() {
        return 0;
    }

    @Override // com.google.android.gms.internal.cast.zzrj, com.google.android.gms.internal.cast.zzrm
    public final int zzd() {
        return this.zzc;
    }
}
