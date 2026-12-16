package com.google.android.gms.internal.location;

import android.app.PendingIntent;
import android.os.Parcel;
import android.os.RemoteException;

/* JADX INFO: loaded from: classes3.dex */
public abstract class zzs extends zzb implements zzt {
    public zzs() {
        super("com.google.android.gms.location.internal.IGeofencerCallbacks");
    }

    @Override // com.google.android.gms.internal.location.zzb
    protected final boolean zza(int r3, Parcel r4, Parcel r5, int r6) throws RemoteException {
        if (r3 != 1) goto L5;
        int r7 = r4.readInt();
        String[] r8 = r4.createStringArray();
        zzc.zzd(r4);
        zzb(r7, r8);
    L13:
        return true;
    L5:
        if (r3 != 2) goto L7;
        int r9 = r4.readInt();
        String[] r10 = r4.createStringArray();
        zzc.zzd(r4);
        zzc(r9, r10);
        goto L13
    L7:
        if (r3 == 3) goto L10;
        return false;
    L10:
        int r11 = r4.readInt();
        PendingIntent r12 = (PendingIntent) zzc.zza(r4, PendingIntent.CREATOR);
        zzc.zzd(r4);
        zzd(r11, r12);
        goto L13
    }
}
