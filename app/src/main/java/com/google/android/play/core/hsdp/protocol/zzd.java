package com.google.android.play.core.hsdp.protocol;

import android.os.Bundle;
import android.os.Parcel;

/* JADX INFO: loaded from: classes4.dex */
public abstract class zzd extends com.google.android.gms.internal.playcore_hsdp.zzb implements zze {
    public zzd() {
        super("com.google.android.play.core.hsdp.protocol.IHpoaServiceListener");
    }

    @Override // com.google.android.gms.internal.playcore_hsdp.zzb
    protected final boolean zza(int r3, Parcel r4, Parcel r5, int r6) {
        if (r3 != 1) goto L6;
        Bundle r7 = (Bundle) com.google.android.gms.internal.playcore_hsdp.zzc.zza(r4, Bundle.CREATOR);
        com.google.android.gms.internal.playcore_hsdp.zzc.zzb(r4);
        zzb(r7);
        return true;
    L6:
        return false;
    }
}
