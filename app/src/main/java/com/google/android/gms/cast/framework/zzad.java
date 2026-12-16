package com.google.android.gms.cast.framework;

import android.os.Parcel;
import android.os.RemoteException;
import com.google.android.gms.dynamic.IObjectWrapper;

/* JADX INFO: loaded from: classes3.dex */
public abstract class zzad extends com.google.android.gms.internal.cast.zzb implements zzae {
    public zzad() {
        super("com.google.android.gms.cast.framework.ICastStateListener");
    }

    @Override // com.google.android.gms.internal.cast.zzb
    protected final boolean zza(int r3, Parcel r4, Parcel r5, int r6) throws RemoteException {
        if (r3 != 1) goto L5;
        IObjectWrapper r7 = zzb();
        r5.writeNoException();
        com.google.android.gms.internal.cast.zzc.zze(r5, r7);
    L13:
        return true;
    L5:
        if (r3 != 2) goto L7;
        int r8 = r4.readInt();
        com.google.android.gms.internal.cast.zzc.zzb(r4);
        zzc(r8);
        r5.writeNoException();
        goto L13
    L7:
        if (r3 == 3) goto L10;
        return false;
    L10:
        r5.writeNoException();
        r5.writeInt(12451000);
        goto L13
    }
}
