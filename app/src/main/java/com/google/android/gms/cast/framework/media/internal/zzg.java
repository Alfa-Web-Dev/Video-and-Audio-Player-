package com.google.android.gms.cast.framework.media.internal;

import android.graphics.Bitmap;
import android.net.Uri;
import android.os.IBinder;
import android.os.Parcel;
import android.os.RemoteException;

/* JADX INFO: loaded from: classes3.dex */
public final class zzg extends com.google.android.gms.internal.cast.zza implements zzi {
    zzg(IBinder r3) {
        super(r3, "com.google.android.gms.cast.framework.media.internal.IFetchBitmapTask");
    }

    @Override // com.google.android.gms.cast.framework.media.internal.zzi
    public final Bitmap zze(Uri r3) throws RemoteException {
        Parcel r4 = zza();
        com.google.android.gms.internal.cast.zzc.zzc(r4, r3);
        Parcel r5 = zzb(1, r4);
        Bitmap r6 = (Bitmap) com.google.android.gms.internal.cast.zzc.zza(r5, Bitmap.CREATOR);
        r5.recycle();
        return r6;
    }
}
