package com.google.android.gms.internal.common;

import java.util.Iterator;

/* JADX INFO: loaded from: classes3.dex */
public final class zzad extends zzaa {
    public zzad() {
        super(4);
    }

    public final zzad zzb(Object r3) {
        super.zza(r3);
        return this;
    }

    public final zzad zzc(Iterator r3) {
    L3:
        if (r3.hasNext() == false) goto L5;
        super.zza(r3.next());
        goto L3
    L5:
        return this;
    }

    public final zzah zzd() {
        this.zzc = true;
        return zzah.zzq(this.zza, this.zzb);
    }

    zzad(int r3) {
        super(4);
    }
}
