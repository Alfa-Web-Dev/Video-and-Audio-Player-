package com.google.android.play.core.appupdate.internal;

import android.os.Bundle;
import android.os.IBinder;
import android.os.Parcel;

/* JADX INFO: loaded from: classes4.dex */
public final class zzd extends zza implements zzf {
    zzd(IBinder r3) {
        super(r3, "com.google.android.play.core.appupdate.protocol.IAppUpdateService");
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.google.android.play.core.appupdate.internal.zzf
    public final void t(String r3, Bundle r4, zzh r5) {
        Parcel r6 = N();
        r6.writeString(r3);
        zzc.c(r6, r4);
        r6.writeStrongBinder(r5);
        O(3, r6);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.google.android.play.core.appupdate.internal.zzf
    public final void v(String r3, Bundle r4, zzh r5) {
        Parcel r6 = N();
        r6.writeString(r3);
        zzc.c(r6, r4);
        r6.writeStrongBinder(r5);
        O(2, r6);
    }
}
