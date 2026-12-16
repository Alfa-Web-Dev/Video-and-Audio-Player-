package com.google.android.gms.cast.framework;

import android.os.Parcel;
import android.os.RemoteException;
import com.google.android.gms.dynamic.IObjectWrapper;

/* JADX INFO: loaded from: classes3.dex */
public abstract class zzt extends com.google.android.gms.internal.cast.zzb implements zzu {
    public zzt() {
        super("com.google.android.gms.cast.framework.IAppVisibilityListener");
    }

    @Override // com.google.android.gms.internal.cast.zzb
    protected final boolean zza(int r3, Parcel r4, Parcel r5, int r6) throws RemoteException {
        if (r3 != 1) goto L5;
        IObjectWrapper r7 = zzb();
        r5.writeNoException();
        com.google.android.gms.internal.cast.zzc.zze(r5, r7);
    L16:
        return true;
    L5:
        if (r3 != 2) goto L7;
        zzd();
        r5.writeNoException();
        goto L16
    L7:
        if (r3 != 3) goto L9;
        zzc();
        r5.writeNoException();
        goto L16
    L9:
        if (r3 == 4) goto L12;
        return false;
    L12:
        r5.writeNoException();
        r5.writeInt(12451000);
        goto L16
    }
}
