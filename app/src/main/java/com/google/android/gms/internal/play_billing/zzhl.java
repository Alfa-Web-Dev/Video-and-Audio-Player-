package com.google.android.gms.internal.play_billing;

import java.io.IOException;

/* JADX INFO: loaded from: classes3.dex */
public final class zzhl {
    private final zzhk zza;

    private zzhl(zzjg r3, Object r4, zzjg r5, Object r6) {
        this.zza = new zzhk(r3, "", r5, r6);
    }

    static int zzb(zzhk r3, Object r4, Object r5) {
        zzjg r6 = r3.zza;
        zzjg r7 = r3.zzc;
        return zzgh.zza(r6, 1, r4) + zzgh.zza(r7, 2, r5);
    }

    public static zzhl zzd(zzjg r3, Object r4, zzjg r5, Object r6) {
        return new zzhl(r3, "", r5, r6);
    }

    static void zze(zzfx r3, zzhk r4, Object r5, Object r6) throws IOException {
        zzgh.zzi(r3, r4.zza, 1, r5);
        zzgh.zzi(r3, r4.zzc, 2, r6);
    }

    public final int zza(int r3, Object r4, Object r5) {
        zzhk r6 = this.zza;
        int r7 = zzfx.zzy(r3 << 3);
        int r8 = zzb(r6, r4, r5);
        return r7 + (zzfx.zzy(r8) + r8);
    }

    final zzhk zzc() {
        return this.zza;
    }
}
