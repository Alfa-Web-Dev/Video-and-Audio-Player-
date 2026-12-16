package com.google.android.gms.measurement.internal;

import android.content.Context;
import android.content.Intent;
import androidx.annotation.MainThread;
import com.google.android.gms.common.internal.Preconditions;

/* JADX INFO: loaded from: classes4.dex */
public final class zzhl {
    private final zza zza;

    public interface zza {
        void doStartService(Context r3, Intent r4);
    }

    public zzhl(zza r3) {
        Preconditions.checkNotNull(r3);
        this.zza = r3;
    }

    @MainThread
    public final void zza(Context r4, Intent r5) {
        zzic r3 = zzic.zzy(r4, null, null);
        zzgu r6 = r3.zzaV();
        if (r5 != null) goto L6;
        r6.zze().zza("Receiver called with null intent");
        return;
    L6:
        r3.zzaU();
        String r7 = r5.getAction();
        r6.zzk().zzb("Local receiver got", r7);
        if ("com.google.android.gms.measurement.UPLOAD".equals(r7) == false) goto L11;
        Intent r8 = new Intent().setClassName(r4, "com.google.android.gms.measurement.AppMeasurementService");
        r8.setAction("com.google.android.gms.measurement.UPLOAD");
        r6.zzk().zza("Starting wakeful intent.");
        this.zza.doStartService(r4, r8);
        return;
    L11:
        if ("com.android.vending.INSTALL_REFERRER".equals(r7) == false) goto L14;
        r6.zze().zza("Install Referrer Broadcasts are deprecated");
        return;
    }
}
