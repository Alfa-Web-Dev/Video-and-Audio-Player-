package com.google.android.gms.cast.framework;

import android.os.Parcel;
import android.os.RemoteException;
import com.google.android.gms.cast.LaunchOptions;

/* JADX INFO: loaded from: classes3.dex */
public abstract class zzv extends com.google.android.gms.internal.cast.zzb implements zzw {
    public zzv() {
        super("com.google.android.gms.cast.framework.ICastConnectionController");
    }

    @Override // com.google.android.gms.internal.cast.zzb
    protected final boolean zza(int r3, Parcel r4, Parcel r5, int r6) throws RemoteException {
        if (r3 != 1) goto L5;
        String r7 = r4.readString();
        String r8 = r4.readString();
        com.google.android.gms.internal.cast.zzc.zzb(r4);
        zzc(r7, r8);
        r5.writeNoException();
    L19:
        return true;
    L5:
        if (r3 != 2) goto L7;
        String r9 = r4.readString();
        LaunchOptions r10 = (LaunchOptions) com.google.android.gms.internal.cast.zzc.zza(r4, LaunchOptions.CREATOR);
        com.google.android.gms.internal.cast.zzc.zzb(r4);
        zzd(r9, r10);
        r5.writeNoException();
        goto L19
    L7:
        if (r3 != 3) goto L9;
        String r11 = r4.readString();
        com.google.android.gms.internal.cast.zzc.zzb(r4);
        zze(r11);
        r5.writeNoException();
        goto L19
    L9:
        if (r3 != 4) goto L11;
        int r12 = r4.readInt();
        com.google.android.gms.internal.cast.zzc.zzb(r4);
        zzb(r12);
        r5.writeNoException();
        goto L19
    L11:
        if (r3 == 5) goto L14;
        return false;
    L14:
        r5.writeNoException();
        r5.writeInt(12451000);
        goto L19
    }
}
