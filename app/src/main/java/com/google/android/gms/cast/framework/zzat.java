package com.google.android.gms.cast.framework;

import android.os.Bundle;
import android.os.Parcel;
import android.os.RemoteException;
import com.google.android.gms.dynamic.IObjectWrapper;

/* JADX INFO: loaded from: classes3.dex */
public abstract class zzat extends com.google.android.gms.internal.cast.zzb implements zzau {
    public zzat() {
        super("com.google.android.gms.cast.framework.ISessionProxy");
    }

    @Override // com.google.android.gms.internal.cast.zzb
    protected final boolean zza(int r3, Parcel r4, Parcel r5, int r6) throws RemoteException {
        switch(r3) {
            case 1: goto L13;
            case 2: goto L12;
            case 3: goto L11;
            case 4: goto L10;
            case 5: goto L9;
            case 6: goto L8;
            case 7: goto L7;
            case 8: goto L6;
            case 9: goto L5;
            default: goto L3;
        };
    L3:
        return false;
    L5:
        Bundle r7 = (Bundle) com.google.android.gms.internal.cast.zzc.zza(r4, Bundle.CREATOR);
        com.google.android.gms.internal.cast.zzc.zzb(r4);
        zzi(r7);
        r5.writeNoException();
        return true;
    L6:
        Bundle r8 = (Bundle) com.google.android.gms.internal.cast.zzc.zza(r4, Bundle.CREATOR);
        com.google.android.gms.internal.cast.zzc.zzb(r4);
        zze(r8);
        r5.writeNoException();
        return true;
    L7:
        Bundle r9 = (Bundle) com.google.android.gms.internal.cast.zzc.zza(r4, Bundle.CREATOR);
        com.google.android.gms.internal.cast.zzc.zzb(r4);
        zzf(r9);
        r5.writeNoException();
        return true;
    L8:
        r5.writeNoException();
        r5.writeInt(12451000);
        return true;
    L9:
        long r10 = zzb();
        r5.writeNoException();
        r5.writeLong(r10);
        return true;
    L10:
        boolean r11 = com.google.android.gms.internal.cast.zzc.zzf(r4);
        com.google.android.gms.internal.cast.zzc.zzb(r4);
        zzd(r11);
        r5.writeNoException();
        return true;
    L11:
        Bundle r12 = (Bundle) com.google.android.gms.internal.cast.zzc.zza(r4, Bundle.CREATOR);
        com.google.android.gms.internal.cast.zzc.zzb(r4);
        zzg(r12);
        r5.writeNoException();
        return true;
    L12:
        Bundle r13 = (Bundle) com.google.android.gms.internal.cast.zzc.zza(r4, Bundle.CREATOR);
        com.google.android.gms.internal.cast.zzc.zzb(r4);
        zzh(r13);
        r5.writeNoException();
        return true;
    L13:
        IObjectWrapper r14 = zzc();
        r5.writeNoException();
        com.google.android.gms.internal.cast.zzc.zze(r5, r14);
        return true;
    }
}
