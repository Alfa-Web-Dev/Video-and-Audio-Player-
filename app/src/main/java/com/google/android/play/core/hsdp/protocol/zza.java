package com.google.android.play.core.hsdp.protocol;

import android.os.Bundle;
import android.os.IBinder;
import android.os.Parcel;

/* JADX INFO: loaded from: classes4.dex */
public final class zza extends com.google.android.gms.internal.playcore_hsdp.zza implements zzc {
    zza(IBinder r3) {
        super(r3, "com.google.android.play.core.hsdp.protocol.IHpoaService");
    }

    @Override // com.google.android.play.core.hsdp.protocol.zzc
    public final void a(Bundle r3) {
        Parcel r4 = zza();
        com.google.android.gms.internal.playcore_hsdp.zzc.zzc(r4, r3);
        zzb(3, r4);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.google.android.play.core.hsdp.protocol.zzc
    public final void e(Bundle r3, zze r4) {
        Parcel r5 = zza();
        com.google.android.gms.internal.playcore_hsdp.zzc.zzc(r5, r3);
        r5.writeStrongBinder(r4);
        zzb(4, r5);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.google.android.play.core.hsdp.protocol.zzc
    public final void j(Bundle r3, zze r4) {
        Parcel r5 = zza();
        com.google.android.gms.internal.playcore_hsdp.zzc.zzc(r5, r3);
        r5.writeStrongBinder(r4);
        zzb(1, r5);
    }

    @Override // com.google.android.play.core.hsdp.protocol.zzc
    public final void zze(Bundle r3) {
        Parcel r4 = zza();
        com.google.android.gms.internal.playcore_hsdp.zzc.zzc(r4, r3);
        zzb(2, r4);
    }
}
