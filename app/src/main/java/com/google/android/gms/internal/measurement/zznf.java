package com.google.android.gms.internal.measurement;

import java.io.IOException;

/* JADX INFO: loaded from: classes3.dex */
public final class zznf {
    private final zzne zza;

    private zznf(zzot r3, Object r4, zzot r5, Object r6) {
        this.zza = new zzne(r3, "", r5, "");
    }

    public static zznf zza(zzot r3, Object r4, zzot r5, Object r6) {
        return new zznf(r3, "", r5, "");
    }

    static void zzb(zzlm r3, zzne r4, Object r5, Object r6) throws IOException {
        zzlw.zzf(r3, r4.zza, 1, r5);
        zzlw.zzf(r3, r4.zzc, 2, r6);
    }

    static int zzc(zzne r3, Object r4, Object r5) {
        zzot r6 = r3.zza;
        zzot r7 = r3.zzc;
        return zzlw.zzh(r6, 1, r4) + zzlw.zzh(r7, 2, r5);
    }

    public final int zzd(int r3, Object r4, Object r5) {
        zzne r6 = this.zza;
        int r7 = zzlm.zzz(r3 << 3);
        int r8 = zzc(r6, r4, r5);
        return r7 + (zzlm.zzz(r8) + r8);
    }

    final zzne zze() {
        return this.zza;
    }
}
