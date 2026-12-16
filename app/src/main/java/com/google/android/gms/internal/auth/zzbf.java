package com.google.android.gms.internal.auth;

import android.os.Parcel;
import android.os.RemoteException;
import com.google.android.gms.auth.api.proxy.ProxyResponse;

/* JADX INFO: loaded from: classes3.dex */
public abstract class zzbf extends zzb implements zzbg {
    public zzbf() {
        super("com.google.android.gms.auth.api.internal.IAuthCallbacks");
    }

    @Override // com.google.android.gms.internal.auth.zzb
    protected final boolean zza(int r3, Parcel r4, Parcel r5, int r6) throws RemoteException {
        if (r3 != 1) goto L5;
        ProxyResponse r7 = (ProxyResponse) zzc.zza(r4, ProxyResponse.CREATOR);
        zzc.zzb(r4);
        zzb(r7);
    L10:
        r5.writeNoException();
        return true;
    L5:
        if (r3 == 2) goto L8;
        return false;
    L8:
        String r8 = r4.readString();
        zzc.zzb(r4);
        zzc(r8);
        goto L10
    }
}
