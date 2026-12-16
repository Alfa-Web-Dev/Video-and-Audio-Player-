package com.google.android.gms.auth.account;

import android.os.IBinder;
import android.os.IInterface;

/* JADX INFO: loaded from: classes3.dex */
public abstract class zzd extends com.google.android.gms.internal.auth.zzb implements zze {
    public static zze zzb(IBinder r3) {
        if (r3 != null) goto L5;
        return null;
    L5:
        IInterface r4 = r3.queryLocalInterface("com.google.android.gms.auth.account.IWorkAccountService");
        if ((r4 instanceof zze) == false) goto L10;
        return (zze) r4;
    L10:
        return new zzc(r3);
    }
}
