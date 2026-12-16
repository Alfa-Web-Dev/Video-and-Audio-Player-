package com.google.android.gms.flags;

import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.RemoteException;
import com.google.android.gms.dynamic.IObjectWrapper;

/* JADX INFO: loaded from: classes3.dex */
public abstract class zzd extends com.google.android.gms.internal.flags.zzb implements zze {
    public zzd() {
        super("com.google.android.gms.flags.IFlagProvider");
    }

    public static zze asInterface(IBinder r3) {
        if (r3 != null) goto L5;
        return null;
    L5:
        IInterface r4 = r3.queryLocalInterface("com.google.android.gms.flags.IFlagProvider");
        if ((r4 instanceof zze) == false) goto L10;
        return (zze) r4;
    L10:
        return new zzc(r3);
    }

    @Override // com.google.android.gms.internal.flags.zzb
    protected final boolean zza(int r3, Parcel r4, Parcel r5, int r6) throws RemoteException {
        if (r3 != 1) goto L5;
        init(IObjectWrapper.Stub.asInterface(r4.readStrongBinder()));
        r5.writeNoException();
    L19:
        return true;
    L5:
        if (r3 != 2) goto L7;
        boolean r7 = getBooleanFlagValue(r4.readString(), com.google.android.gms.internal.flags.zzc.zzc(r4), r4.readInt());
        r5.writeNoException();
        com.google.android.gms.internal.flags.zzc.zza(r5, r7);
        goto L19
    L7:
        if (r3 != 3) goto L9;
        int r8 = getIntFlagValue(r4.readString(), r4.readInt(), r4.readInt());
        r5.writeNoException();
        r5.writeInt(r8);
        goto L19
    L9:
        if (r3 != 4) goto L11;
        long r9 = getLongFlagValue(r4.readString(), r4.readLong(), r4.readInt());
        r5.writeNoException();
        r5.writeLong(r9);
        goto L19
    L11:
        if (r3 == 5) goto L14;
        return false;
    L14:
        String r10 = getStringFlagValue(r4.readString(), r4.readString(), r4.readInt());
        r5.writeNoException();
        r5.writeString(r10);
        goto L19
    }
}
