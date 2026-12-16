package com.google.android.gms.internal.measurement;

import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes3.dex */
public abstract class zzav {
    final List zza;

    protected zzav() {
        this.zza = new ArrayList();
    }

    public abstract zzao zza(String r3, zzg r4, List r5);

    final zzao zzb(String r3) {
        if (this.zza.contains(zzh.zze(r3)) == false) goto L7;
        throw new UnsupportedOperationException("Command not implemented: ".concat(String.valueOf(r3)));
    L7:
        throw new IllegalArgumentException("Command not supported");
    }
}
