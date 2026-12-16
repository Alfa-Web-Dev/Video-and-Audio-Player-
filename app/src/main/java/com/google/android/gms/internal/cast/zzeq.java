package com.google.android.gms.internal.cast;

import java.io.Serializable;
import javax.annotation.CheckForNull;

/* JADX INFO: loaded from: classes3.dex */
public abstract class zzeq implements Serializable {
    zzeq() {
    }

    public static zzeq zzb(@CheckForNull Object r3) {
        if (r3 != null) goto L6;
        return zzem.zza;
    L6:
        return new zzev(r3);
    }

    @CheckForNull
    public abstract Object zza();
}
