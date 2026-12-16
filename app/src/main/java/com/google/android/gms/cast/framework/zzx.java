package com.google.android.gms.cast.framework;

import android.os.Bundle;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.RemoteException;
import java.util.Map;

/* JADX INFO: loaded from: classes3.dex */
public final class zzx extends com.google.android.gms.internal.cast.zza implements zzz {
    zzx(IBinder r3) {
        super(r3, "com.google.android.gms.cast.framework.ICastContext");
    }

    @Override // com.google.android.gms.cast.framework.zzz
    public final int zze() throws RemoteException {
        Parcel r3 = zzb(13, zza());
        int r4 = r3.readInt();
        r3.recycle();
        return r4;
    }

    @Override // com.google.android.gms.cast.framework.zzz
    public final Bundle zzf() throws RemoteException {
        Parcel r3 = zzb(1, zza());
        Bundle r4 = (Bundle) com.google.android.gms.internal.cast.zzc.zza(r3, Bundle.CREATOR);
        r3.recycle();
        return r4;
    }

    @Override // com.google.android.gms.cast.framework.zzz
    public final zzag zzg() throws RemoteException {
        Parcel r3 = zzb(6, zza());
        IBinder r4 = r3.readStrongBinder();
        if (r4 != null) goto L5;
        zzag r5 = null;
    L9:
        r3.recycle();
        return r5;
    L5:
        IInterface r6 = r4.queryLocalInterface("com.google.android.gms.cast.framework.IDiscoveryManager");
        if ((r6 instanceof zzag) == false) goto L8;
        r5 = (zzag) r6;
        goto L9
    L8:
        r5 = new zzaf(r4);
        goto L9
    }

    @Override // com.google.android.gms.cast.framework.zzz
    public final zzao zzh() throws RemoteException {
        Parcel r3 = zzb(5, zza());
        IBinder r4 = r3.readStrongBinder();
        if (r4 != null) goto L5;
        zzao r5 = null;
    L9:
        r3.recycle();
        return r5;
    L5:
        IInterface r6 = r4.queryLocalInterface("com.google.android.gms.cast.framework.ISessionManager");
        if ((r6 instanceof zzao) == false) goto L8;
        r5 = (zzao) r6;
        goto L9
    L8:
        r5 = new zzan(r4);
        goto L9
    }

    @Override // com.google.android.gms.cast.framework.zzz
    public final void zzi(zzu r3) throws RemoteException {
        Parcel r4 = zza();
        com.google.android.gms.internal.cast.zzc.zze(r4, r3);
        zzc(3, r4);
    }

    @Override // com.google.android.gms.cast.framework.zzz
    public final void zzj(boolean r3) throws RemoteException {
        Parcel r4 = zza();
        int r5 = com.google.android.gms.internal.cast.zzc.zza;
        r4.writeInt(0);
        zzc(14, r4);
    }

    @Override // com.google.android.gms.cast.framework.zzz
    public final void zzk(String r3, Map r4) throws RemoteException {
        Parcel r5 = zza();
        r5.writeString(r3);
        r5.writeMap(r4);
        zzc(11, r5);
    }
}
