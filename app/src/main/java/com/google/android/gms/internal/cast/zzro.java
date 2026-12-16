package com.google.android.gms.internal.cast;

/* JADX INFO: loaded from: classes3.dex */
final class zzro extends zzrq {
    private final byte[] zzb;
    private int zzc;
    private int zzd;
    private int zze;

    /* synthetic */ zzro(byte[] r3, int r4, int r5, boolean r6, zzrn r7) {
        super(null);
        this.zze = Integer.MAX_VALUE;
        this.zzb = r3;
        this.zzc = 0;
    }

    public final int zza(int r4) throws zzss {
        int r5 = this.zze;
        this.zze = 0;
        int r3 = this.zzc + this.zzd;
        this.zzc = r3;
        if (r3 <= 0) goto L6;
        this.zzd = r3;
        this.zzc = 0;
        return r5;
    L6:
        this.zzd = 0;
        return r5;
    }
}
