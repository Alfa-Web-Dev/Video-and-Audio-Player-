package com.google.android.gms.cast.framework.media;

import android.os.IBinder;
import android.os.Parcel;
import android.os.RemoteException;
import com.google.android.gms.dynamic.IObjectWrapper;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes3.dex */
public final class zze extends com.google.android.gms.internal.cast.zza implements zzg {
    zze(IBinder r3) {
        super(r3, "com.google.android.gms.cast.framework.media.INotificationActionsProvider");
    }

    @Override // com.google.android.gms.cast.framework.media.zzg
    public final IObjectWrapper zze() throws RemoteException {
        throw null;
    }

    @Override // com.google.android.gms.cast.framework.media.zzg
    public final List zzf() throws RemoteException {
        Parcel r3 = zzb(3, zza());
        ArrayList r4 = r3.createTypedArrayList(NotificationAction.CREATOR);
        r3.recycle();
        return r4;
    }

    @Override // com.google.android.gms.cast.framework.media.zzg
    public final int[] zzg() throws RemoteException {
        Parcel r3 = zzb(4, zza());
        int[] r4 = r3.createIntArray();
        r3.recycle();
        return r4;
    }
}
