package com.google.android.gms.internal.fido;

import android.os.Parcel;
import android.os.RemoteException;
import com.google.android.gms.common.api.Status;
import java.util.ArrayList;

/* JADX INFO: loaded from: classes3.dex */
public abstract class zzf extends zzb implements zzg {
    public zzf() {
        super("com.google.android.gms.fido.fido2.api.ICredentialListCallback");
    }

    @Override // com.google.android.gms.internal.fido.zzb
    protected final boolean zza(int r3, Parcel r4, Parcel r5, int r6) throws RemoteException {
        if (r3 != 1) goto L5;
        ArrayList r7 = zzc.zzb(r4);
        zzc.zzc(r4);
        zzb(r7);
    L10:
        r5.writeNoException();
        return true;
    L5:
        if (r3 == 2) goto L8;
        return false;
    L8:
        Status r8 = (Status) zzc.zza(r4, Status.CREATOR);
        zzc.zzc(r4);
        zzc(r8);
        goto L10
    }
}
