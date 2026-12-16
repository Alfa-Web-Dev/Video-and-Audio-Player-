package com.google.android.gms.internal.consent_sdk;

/* JADX INFO: loaded from: classes3.dex */
public final class zzrj {
    private final zzri zza;

    private zzrj(zzsz r3, Object r4, zzsz r5, Object r6) {
        this.zza = new zzri(r3, "", r5, r6);
    }

    static int zzb(zzri r3, Object r4, Object r5) {
        zzsz r6 = r3.zza;
        zzsz r7 = r3.zzb;
        return zzqf.zza(r6, 1, r4) + zzqf.zza(r7, 2, r5);
    }

    public static zzrj zzd(zzsz r3, Object r4, zzsz r5, Object r6) {
        return new zzrj(r3, "", r5, r6);
    }

    public final int zza(int r3, Object r4, Object r5) {
        zzri r6 = this.zza;
        int r7 = zzpv.zzC(r3 << 3);
        int r8 = zzb(r6, r4, r5);
        return r7 + (zzpv.zzC(r8) + r8);
    }

    final zzri zzc() {
        return this.zza;
    }
}
