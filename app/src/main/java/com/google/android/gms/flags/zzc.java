package com.google.android.gms.flags;

import android.os.IBinder;
import android.os.Parcel;
import android.os.RemoteException;
import com.google.android.gms.dynamic.IObjectWrapper;

/* JADX INFO: loaded from: classes3.dex */
public final class zzc extends com.google.android.gms.internal.flags.zza implements zze {
    zzc(IBinder r3) {
        super(r3, "com.google.android.gms.flags.IFlagProvider");
    }

    @Override // com.google.android.gms.flags.zze
    public final boolean getBooleanFlagValue(String r3, boolean r4, int r5) throws RemoteException {
        Parcel r6 = zza();
        r6.writeString(r3);
        com.google.android.gms.internal.flags.zzc.zza(r6, r4);
        r6.writeInt(r5);
        Parcel r7 = zzb(2, r6);
        boolean r8 = com.google.android.gms.internal.flags.zzc.zzc(r7);
        r7.recycle();
        return r8;
    }

    @Override // com.google.android.gms.flags.zze
    public final int getIntFlagValue(String r3, int r4, int r5) throws RemoteException {
        Parcel r6 = zza();
        r6.writeString(r3);
        r6.writeInt(r4);
        r6.writeInt(r5);
        Parcel r7 = zzb(3, r6);
        int r8 = r7.readInt();
        r7.recycle();
        return r8;
    }

    @Override // com.google.android.gms.flags.zze
    public final long getLongFlagValue(String r3, long r4, int r5) throws RemoteException {
        Parcel r6 = zza();
        r6.writeString(r3);
        r6.writeLong(r4);
        r6.writeInt(r5);
        Parcel r7 = zzb(4, r6);
        long r8 = r7.readLong();
        r7.recycle();
        return r8;
    }

    @Override // com.google.android.gms.flags.zze
    public final String getStringFlagValue(String r3, String r4, int r5) throws RemoteException {
        Parcel r6 = zza();
        r6.writeString(r3);
        r6.writeString(r4);
        r6.writeInt(r5);
        Parcel r7 = zzb(5, r6);
        String r8 = r7.readString();
        r7.recycle();
        return r8;
    }

    @Override // com.google.android.gms.flags.zze
    public final void init(IObjectWrapper r3) throws RemoteException {
        Parcel r4 = zza();
        com.google.android.gms.internal.flags.zzc.zzb(r4, r3);
        zzc(1, r4);
    }
}
