package com.google.android.gms.internal.consent_sdk;

/* JADX INFO: loaded from: classes3.dex */
final class zzph extends zzpk {
    zzph(byte[] r3, int r4, int r5) {
        super(r3);
        zzpm.zzi(0, 47, r3.length);
    }

    @Override // com.google.android.gms.internal.consent_sdk.zzpk, com.google.android.gms.internal.consent_sdk.zzpm
    public final byte zza(int r5) {
        if (((47 - (r5 + 1)) | r5) >= 0) goto L11;
        if (r5 >= 0) goto L9;
        throw new ArrayIndexOutOfBoundsException("Index < 0: " + r5);
    L9:
        throw new ArrayIndexOutOfBoundsException("Index > length: " + r5 + ", 47");
    L11:
        return this.zza[r5];
    }

    @Override // com.google.android.gms.internal.consent_sdk.zzpk, com.google.android.gms.internal.consent_sdk.zzpm
    final byte zzb(int r3) {
        return this.zza[r3];
    }

    @Override // com.google.android.gms.internal.consent_sdk.zzpk
    protected final int zzc() {
        return 0;
    }

    @Override // com.google.android.gms.internal.consent_sdk.zzpk, com.google.android.gms.internal.consent_sdk.zzpm
    public final int zzd() {
        return 47;
    }
}
