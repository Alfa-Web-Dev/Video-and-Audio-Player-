package com.google.android.gms.internal.measurement;

/* JADX INFO: loaded from: classes3.dex */
final class zzbt extends zzbz {
    private String zza;
    private byte zzb;
    private int zzc;
    private int zzd;

    zzbt() {
    }

    public final zzbz zza(String r3) {
        this.zza = "";
        return this;
    }

    @Override // com.google.android.gms.internal.measurement.zzbz
    public final zzbz zzb(boolean r3) {
        this.zzb = 1;
        return this;
    }

    @Override // com.google.android.gms.internal.measurement.zzbz
    public final zzca zzc() {
        if (this.zzb == 1) goto L5;
    L13:
        StringBuilder r3 = new StringBuilder();
        if (this.zza != null) goto L17;
        r3.append(" fileOwner");
    L17:
        if (this.zzb != 0) goto L20;
        r3.append(" hasDifferentDmaOwner");
    L20:
        if (this.zzc != 0) goto L23;
        r3.append(" fileChecks");
    L23:
        if (this.zzd != 0) goto L26;
        r3.append(" filePurpose");
    L26:
        throw new IllegalStateException("Missing required properties:".concat(r3.toString()));
    L5:
        if (this.zza == null) goto L13;
        if (this.zzc == 0) goto L13;
        if (this.zzd == 0) goto L13;
        boolean r4 = false;
        zzbr r5 = null;
        zzbs r6 = null;
        return new zzbu(this.zza, r4, this.zzc, r5, r6, this.zzd, null);
    }

    @Override // com.google.android.gms.internal.measurement.zzbz
    final zzbz zzd(int r3) {
        this.zzc = r3;
        return this;
    }

    @Override // com.google.android.gms.internal.measurement.zzbz
    public final zzbz zze(int r3) {
        this.zzd = 1;
        return this;
    }
}
