package com.google.android.play.core.hsdp.protocol;

import android.os.Bundle;
import android.os.IBinder;
import android.os.Parcel;
import java.util.List;

/* JADX INFO: loaded from: classes4.dex */
public final class zzf extends com.google.android.gms.internal.playcore_hsdp.zza implements zzh {
    zzf(IBinder r3) {
        super(r3, "com.google.android.play.core.hsdp.protocol.IHsdpService");
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.google.android.play.core.hsdp.protocol.zzh
    public final void K(String r3, String r4, String r5, Bundle r6, zzj r7) {
        Parcel r8 = zza();
        r8.writeString(r3);
        r8.writeString(r4);
        r8.writeString(r5);
        com.google.android.gms.internal.playcore_hsdp.zzc.zzc(r8, r6);
        r8.writeStrongBinder(r7);
        zzb(2, r8);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.google.android.play.core.hsdp.protocol.zzh
    public final void c(String r3, String r4, Bundle r5, zzj r6) {
        Parcel r7 = zza();
        r7.writeString(r3);
        r7.writeString(r4);
        com.google.android.gms.internal.playcore_hsdp.zzc.zzc(r7, r5);
        r7.writeStrongBinder(r6);
        zzb(3, r7);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.google.android.play.core.hsdp.protocol.zzh
    public final void l(Bundle r3, zzj r4) {
        Parcel r5 = zza();
        com.google.android.gms.internal.playcore_hsdp.zzc.zzc(r5, r3);
        r5.writeStrongBinder(r4);
        zzb(4, r5);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.google.android.play.core.hsdp.protocol.zzh
    public final void u(String r3, List r4, zzl r5) {
        Parcel r6 = zza();
        r6.writeString(r3);
        r6.writeTypedList(r4);
        int r7 = com.google.android.gms.internal.playcore_hsdp.zzc.zza;
        r6.writeStrongBinder(r5);
        zzb(1, r6);
    }

    @Override // com.google.android.play.core.hsdp.protocol.zzh
    public final void w(String r3, List r4) {
        Parcel r5 = zza();
        r5.writeString(r3);
        r5.writeTypedList(r4);
        zzb(5, r5);
    }
}
