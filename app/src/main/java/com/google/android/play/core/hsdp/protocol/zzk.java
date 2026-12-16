package com.google.android.play.core.hsdp.protocol;

import android.os.Bundle;
import android.os.Parcel;

/* JADX INFO: loaded from: classes4.dex */
public abstract class zzk extends com.google.android.gms.internal.playcore_hsdp.zzb implements zzl {
    public zzk() {
        super("com.google.android.play.core.hsdp.protocol.IHsdpServicePrewarmListener");
    }

    @Override // com.google.android.gms.internal.playcore_hsdp.zzb
    protected final boolean zza(int r3, Parcel r4, Parcel r5, int r6) {
        if (r3 != 1) goto L5;
        Bundle r7 = (Bundle) com.google.android.gms.internal.playcore_hsdp.zzc.zza(r4, Bundle.CREATOR);
        com.google.android.gms.internal.playcore_hsdp.zzc.zzb(r4);
        a(r7);
    L10:
        return true;
    L5:
        if (r3 == 2) goto L8;
        return false;
    L8:
        Bundle r8 = (Bundle) com.google.android.gms.internal.playcore_hsdp.zzc.zza(r4, Bundle.CREATOR);
        com.google.android.gms.internal.playcore_hsdp.zzc.zzb(r4);
        zzb(r8);
        goto L10
    }
}
