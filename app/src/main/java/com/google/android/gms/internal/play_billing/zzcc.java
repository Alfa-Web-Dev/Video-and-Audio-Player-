package com.google.android.gms.internal.play_billing;

import java.util.Arrays;

/* JADX INFO: loaded from: classes3.dex */
public final class zzcc {
    Object[] zza;
    int zzb;
    zzcb zzc;

    public zzcc() {
        this.zza = new Object[8];
        this.zzb = 0;
    }

    public final zzcc zza(Object r4, Object r5) {
        int r3 = this.zzb + 1;
        Object[] r6 = this.zza;
        int r7 = r6.length;
        int r8 = r3 + r3;
        if (r8 <= r7) goto L5;
        this.zza = Arrays.copyOf(r6, zzbw.zza(r7, r8));
    L5:
        zzbt.zza(r4, r5);
        Object[] r9 = this.zza;
        int r10 = this.zzb;
        int r11 = r10 + r10;
        r9[r11] = r4;
        r9[r11 + 1] = r5;
        this.zzb = r10 + 1;
        return this;
    }

    public final zzcd zzb() {
        zzcb r3 = this.zzc;
        if (r3 != null) goto L10;
        zzco r4 = zzco.zzg(this.zzb, this.zza, this);
        zzcb r5 = this.zzc;
        if (r5 != null) goto L8;
        return r4;
    L8:
        throw r5.zza();
    L10:
        throw r3.zza();
    }
}
