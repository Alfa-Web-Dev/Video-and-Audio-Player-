package com.google.android.gms.internal.measurement;

import com.google.common.annotations.VisibleForTesting;
import java.util.HashMap;
import java.util.Map;
import java.util.concurrent.Callable;

/* JADX INFO: loaded from: classes3.dex */
public final class zzj {

    @VisibleForTesting
    final Map zza;

    public zzj() {
        this.zza = new HashMap();
    }

    public final void zza(String r3, Callable r4) {
        this.zza.put(r3, r4);
    }
}
