package com.google.android.gms.internal.auth;

/* JADX INFO: loaded from: classes3.dex */
final class zzdz extends zzec {
    private final int zzc;

    zzdz(byte[] r3, int r4, int r5) {
        super(r3);
        zzef.zzi(0, r5, r3.length);
        this.zzc = r5;
    }

    @Override // com.google.android.gms.internal.auth.zzec, com.google.android.gms.internal.auth.zzef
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

    @Override // com.google.android.gms.internal.auth.zzec, com.google.android.gms.internal.auth.zzef
    final byte zzb(int r3) {
        return this.zza[r3];
    }

    @Override // com.google.android.gms.internal.auth.zzec
    protected final int zzc() {
        return 0;
    }

    @Override // com.google.android.gms.internal.auth.zzec, com.google.android.gms.internal.auth.zzef
    public final int zzd() {
        return this.zzc;
    }
}
