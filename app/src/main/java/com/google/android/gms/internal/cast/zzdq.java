package com.google.android.gms.internal.cast;

import android.os.Parcel;
import android.os.RemoteException;
import android.view.Surface;

/* JADX INFO: loaded from: classes3.dex */
public abstract class zzdq extends zzb implements zzdr {
    public zzdq() {
        super("com.google.android.gms.cast.remote_display.ICastRemoteDisplayCallbacks");
    }

    @Override // com.google.android.gms.internal.cast.zzb
    protected final boolean zza(int r3, Parcel r4, Parcel r5, int r6) throws RemoteException {
        if (r3 != 1) goto L5;
        int r7 = r4.readInt();
        int r8 = r4.readInt();
        Surface r9 = (Surface) zzc.zza(r4, Surface.CREATOR);
        zzc.zzb(r4);
        zzb(r7, r8, r9);
    L19:
        r5.writeNoException();
        return true;
    L5:
        if (r3 != 2) goto L7;
        int r10 = r4.readInt();
        zzc.zzb(r4);
        zzd(r10);
        goto L19
    L7:
        if (r3 != 3) goto L9;
        zzf();
        goto L19
    L9:
        if (r3 != 4) goto L11;
        zzc();
        goto L19
    L11:
        if (r3 == 5) goto L14;
        return false;
    L14:
        boolean r11 = zzc.zzf(r4);
        zzc.zzb(r4);
        zze(r11);
        goto L19
    }
}
