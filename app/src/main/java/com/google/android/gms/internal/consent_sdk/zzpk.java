package com.google.android.gms.internal.consent_sdk;

import java.io.IOException;

/* JADX INFO: loaded from: classes3.dex */
class zzpk extends zzpj {
    protected final byte[] zza;

    zzpk(byte[] r3) {
        super(null);
        r3.getClass();
        this.zza = r3;
    }

    @Override // com.google.android.gms.internal.consent_sdk.zzpm
    public byte zza(int r3) {
        return this.zza[r3];
    }

    @Override // com.google.android.gms.internal.consent_sdk.zzpm
    byte zzb(int r3) {
        return this.zza[r3];
    }

    protected int zzc() {
        return 0;
    }

    @Override // com.google.android.gms.internal.consent_sdk.zzpm
    public int zzd() {
        return this.zza.length;
    }

    @Override // com.google.android.gms.internal.consent_sdk.zzpm
    protected final int zze(int r3, int r4, int r5) {
        return zzqs.zzb(r3, this.zza, 0, r5);
    }

    @Override // com.google.android.gms.internal.consent_sdk.zzpm
    public final zzpm zzf(int r3, int r4) {
        zzpm.zzi(0, 47, zzd());
        return new zzph(this.zza, 0, 47);
    }

    @Override // com.google.android.gms.internal.consent_sdk.zzpm
    final void zzg(zzpe r4) throws IOException {
        int r3 = zzd();
        r4.zza(this.zza, 0, r3);
    }

    @Override // com.google.android.gms.internal.consent_sdk.zzpm
    protected final boolean zzh(zzpm r8) {
        if ((r8 instanceof zzpk) == false) goto L21;
        int r3 = zzd();
        if (r3 > r8.zzd()) goto L19;
        if (r3 > r8.zzd()) goto L17;
        zzpk r9 = (zzpk) r8;
        byte[] r4 = this.zza;
        byte[] r5 = r9.zza;
        r9.zzc();
        int r6 = 0;
        int r7 = 0;
    L9:
        if (r6 >= r3) goto L14;
        if (r4[r6] != r5[r7]) goto L12;
        r6 = r6 + 1;
        r7 = r7 + 1;
        goto L9
    L12:
        return false;
    L14:
        return true;
    L17:
        throw new IllegalArgumentException("Ran off end of other: 0, " + r3 + ", " + r8.zzd());
    L19:
        throw new IllegalArgumentException("Length too large: " + r3 + zzd());
    L21:
        return r8.zzh(this);
    }
}
