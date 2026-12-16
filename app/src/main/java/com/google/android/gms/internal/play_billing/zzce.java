package com.google.android.gms.internal.play_billing;

import java.util.Arrays;
import java.util.Objects;

/* JADX INFO: loaded from: classes3.dex */
public final class zzce extends zzbv {
    public zzce() {
        super(4);
    }

    public final zzce zzb(Object r4) {
        r4.getClass();
        int r3 = this.zza.length;
        int r5 = zzbw.zza(r3, this.zzb + 1);
        if (r5 <= r3) goto L5;
    L6:
        this.zza = Arrays.copyOf(this.zza, r5);
        this.zzc = false;
    L7:
        Object[] r6 = this.zza;
        int r7 = this.zzb;
        this.zzb = r7 + 1;
        r6[r7] = r4;
        return this;
    L5:
        if (this.zzc == false) goto L7;
        goto L6
    }

    public final zzcf zzc() {
        int r3 = this.zzb;
        if (r3 == 0) goto L11;
        if (r3 == 1) goto L8;
        zzcf r4 = zzcf.zzj(r3, this.zza);
        this.zzb = r4.size();
        this.zzc = true;
        return r4;
    L8:
        Object r5 = this.zza[0];
        Objects.requireNonNull(r5);
        return new zzcr(r5);
    L11:
        return zzcp.zza;
    }
}
