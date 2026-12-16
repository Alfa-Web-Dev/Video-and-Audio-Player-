package com.google.android.gms.cast.framework;

import android.os.Parcel;
import android.os.RemoteException;
import com.google.android.gms.dynamic.IObjectWrapper;

/* JADX INFO: loaded from: classes3.dex */
public abstract class zzar extends com.google.android.gms.internal.cast.zzb implements zzas {
    public zzar() {
        super("com.google.android.gms.cast.framework.ISessionProvider");
    }

    @Override // com.google.android.gms.internal.cast.zzb
    protected final boolean zza(int r3, Parcel r4, Parcel r5, int r6) throws RemoteException {
        if (r3 != 1) goto L5;
        String r7 = r4.readString();
        com.google.android.gms.internal.cast.zzc.zzb(r4);
        IObjectWrapper r8 = zzb(r7);
        r5.writeNoException();
        com.google.android.gms.internal.cast.zzc.zze(r5, r8);
    L16:
        return true;
    L5:
        if (r3 != 2) goto L7;
        boolean r9 = zzd();
        r5.writeNoException();
        int r10 = com.google.android.gms.internal.cast.zzc.zza;
        r5.writeInt(r9 ? 1 : 0);
        goto L16
    L7:
        if (r3 != 3) goto L9;
        String r11 = zzc();
        r5.writeNoException();
        r5.writeString(r11);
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
