package com.google.android.gms.internal.cast;

import java.util.Arrays;

/* JADX INFO: loaded from: classes3.dex */
public final class zzfe extends zzfb {
    public zzfe() {
        super(4);
    }

    public final zzfe zzb(Object r5) {
        r5.getClass();
        int r3 = this.zzb + 1;
        Object[] r4 = this.zza;
        int r6 = r4.length;
        if (r6 >= r3) goto L6;
        this.zza = Arrays.copyOf(r4, zzfc.zza(r6, r3));
        this.zzc = false;
    L8:
        Object[] r7 = this.zza;
        int r8 = this.zzb;
        this.zzb = r8 + 1;
        r7[r8] = r5;
        return this;
    L6:
        if (this.zzc == false) goto L8;
        this.zza = (Object[]) r4.clone();
        this.zzc = false;
        goto L8
    }

    public final zzfh zzc() {
        this.zzc = true;
        return zzfh.zzi(this.zza, this.zzb);
    }
}
