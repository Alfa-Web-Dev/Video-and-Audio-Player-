package com.google.android.gms.common.internal;

import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.RemoteException;
import com.google.android.gms.dynamic.IObjectWrapper;

/* JADX INFO: loaded from: classes3.dex */
public abstract class zzw extends com.google.android.gms.internal.common.zzb implements zzx {
    public zzw() {
        super("com.google.android.gms.common.internal.ICertData");
    }

    public static zzx zzg(IBinder r3) {
        IInterface r4 = r3.queryLocalInterface("com.google.android.gms.common.internal.ICertData");
        if ((r4 instanceof zzx) == false) goto L7;
        return (zzx) r4;
    L7:
        return new zzv(r3);
    }

    @Override // com.google.android.gms.internal.common.zzb
    protected final boolean zza(int r3, Parcel r4, Parcel r5, int r6) throws RemoteException {
        if (r3 != 1) goto L5;
        IObjectWrapper r7 = zzd();
        r5.writeNoException();
        com.google.android.gms.internal.common.zzc.zze(r5, r7);
    L10:
        return true;
    L5:
        if (r3 == 2) goto L8;
        return false;
    L8:
        int r8 = zze();
        r5.writeNoException();
        r5.writeInt(r8);
        goto L10
    }
}
