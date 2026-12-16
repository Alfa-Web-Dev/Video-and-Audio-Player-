package com.google.android.gms.internal.measurement;

/* JADX INFO: loaded from: classes3.dex */
final class zzli extends zzlj {
    private int zzb;
    private int zzc;
    private int zzd;

    /* synthetic */ zzli(byte[] r3, int r4, int r5, boolean r6, byte[] r7) {
        super(null);
        this.zzd = Integer.MAX_VALUE;
        this.zzb = 0;
    }

    public final int zza(int r4) throws zzmr {
        int r5 = this.zzd;
        this.zzd = 0;
        int r3 = this.zzb + this.zzc;
        this.zzb = r3;
        if (r3 <= 0) goto L6;
        this.zzc = r3;
        this.zzb = 0;
        return r5;
    L6:
        this.zzc = 0;
        return r5;
    }
}
