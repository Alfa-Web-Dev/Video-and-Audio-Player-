package com.google.android.gms.cast.framework;

import androidx.annotation.Nullable;
import com.google.android.gms.cast.internal.Logger;
import com.google.android.gms.common.internal.ShowFirstParty;
import com.google.android.gms.dynamic.IObjectWrapper;

/* JADX INFO: loaded from: classes3.dex */
@ShowFirstParty
public final class zzs {
    private static final Logger zza = null;
    private final zzag zzb;

    static {
        zza = new Logger("DiscoveryManager");
    }

    zzs(zzag r3) {
        this.zzb = r3;
    }

    @Nullable
    public final IObjectWrapper zza() {
        return this.zzb.zze();
    L4:
        e = move-exception;
        zza.d(e, "Unable to call %s on %s.", new Object[]{"getWrappedThis", zzag.class.getSimpleName()});
        return null;
    }
}
