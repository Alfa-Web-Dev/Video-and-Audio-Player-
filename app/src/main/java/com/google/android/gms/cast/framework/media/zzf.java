package com.google.android.gms.cast.framework.media;

import android.os.Parcel;
import android.os.RemoteException;
import com.google.android.gms.dynamic.IObjectWrapper;
import java.util.List;

/* JADX INFO: loaded from: classes3.dex */
public abstract class zzf extends com.google.android.gms.internal.cast.zzb implements zzg {
    public zzf() {
        super("com.google.android.gms.cast.framework.media.INotificationActionsProvider");
    }

    @Override // com.google.android.gms.internal.cast.zzb
    protected final boolean zza(int r3, Parcel r4, Parcel r5, int r6) throws RemoteException {
        if (r3 != 1) goto L5;
        r5.writeNoException();
        r5.writeInt(12451000);
    L16:
        return true;
    L5:
        if (r3 != 2) goto L7;
        IObjectWrapper r7 = zze();
        r5.writeNoException();
        com.google.android.gms.internal.cast.zzc.zze(r5, r7);
        goto L16
    L7:
        if (r3 != 3) goto L9;
        List r8 = zzf();
        r5.writeNoException();
        r5.writeTypedList(r8);
        goto L16
    L9:
        if (r3 == 4) goto L12;
        return false;
    L12:
        int[] r9 = zzg();
        r5.writeNoException();
        r5.writeIntArray(r9);
        goto L16
    }
}
