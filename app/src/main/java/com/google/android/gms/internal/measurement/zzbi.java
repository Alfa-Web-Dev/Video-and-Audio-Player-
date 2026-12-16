package com.google.android.gms.internal.measurement;

import java.util.List;

/* JADX INFO: loaded from: classes3.dex */
public final class zzbi extends zzav {
    public zzbi() {
    }

    @Override // com.google.android.gms.internal.measurement.zzav
    public final zzao zza(String r3, zzg r4, List r5) {
        if (r3 == null) goto L14;
        if (r3.isEmpty() == true) goto L14;
        if (r4.zzd(r3) == false) goto L14;
        zzao r6 = r4.zzh(r3);
        if ((r6 instanceof zzai) == false) goto L12;
        return ((zzai) r6).zza(r4, r5);
    L12:
        throw new IllegalArgumentException(String.format("Function %s is not defined", new Object[]{r3}));
    L14:
        throw new IllegalArgumentException(String.format("Command not found: %s", new Object[]{r3}));
    }
}
