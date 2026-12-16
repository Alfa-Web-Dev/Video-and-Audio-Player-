package com.google.android.gms.cast.framework;

import android.os.Parcel;
import android.os.RemoteException;
import com.google.android.gms.dynamic.IObjectWrapper;

/* JADX INFO: loaded from: classes3.dex */
public abstract class zzap extends com.google.android.gms.internal.cast.zzb implements zzaq {
    public zzap() {
        super("com.google.android.gms.cast.framework.ISessionManagerListener");
    }

    @Override // com.google.android.gms.internal.cast.zzb
    protected final boolean zza(int r3, Parcel r4, Parcel r5, int r6) throws RemoteException {
        switch(r3) {
            case 1: goto L15;
            case 2: goto L14;
            case 3: goto L13;
            case 4: goto L12;
            case 5: goto L11;
            case 6: goto L10;
            case 7: goto L9;
            case 8: goto L8;
            case 9: goto L7;
            case 10: goto L6;
            case 11: goto L5;
            default: goto L3;
        };
    L3:
        return false;
    L5:
        r5.writeNoException();
        r5.writeInt(12451000);
        return true;
    L6:
        IObjectWrapper r7 = IObjectWrapper.Stub.asInterface(r4.readStrongBinder());
        int r8 = r4.readInt();
        com.google.android.gms.internal.cast.zzc.zzb(r4);
        zzk(r7, r8);
        r5.writeNoException();
        return true;
    L7:
        IObjectWrapper r9 = IObjectWrapper.Stub.asInterface(r4.readStrongBinder());
        int r10 = r4.readInt();
        com.google.android.gms.internal.cast.zzc.zzb(r4);
        zze(r9, r10);
        r5.writeNoException();
        return true;
    L8:
        IObjectWrapper r11 = IObjectWrapper.Stub.asInterface(r4.readStrongBinder());
        boolean r12 = com.google.android.gms.internal.cast.zzc.zzf(r4);
        com.google.android.gms.internal.cast.zzc.zzb(r4);
        zzf(r11, r12);
        r5.writeNoException();
        return true;
    L9:
        IObjectWrapper r13 = IObjectWrapper.Stub.asInterface(r4.readStrongBinder());
        String r14 = r4.readString();
        com.google.android.gms.internal.cast.zzc.zzb(r4);
        zzg(r13, r14);
        r5.writeNoException();
        return true;
    L10:
        IObjectWrapper r15 = IObjectWrapper.Stub.asInterface(r4.readStrongBinder());
        int r16 = r4.readInt();
        com.google.android.gms.internal.cast.zzc.zzb(r4);
        zzc(r15, r16);
        r5.writeNoException();
        return true;
    L11:
        IObjectWrapper r17 = IObjectWrapper.Stub.asInterface(r4.readStrongBinder());
        com.google.android.gms.internal.cast.zzc.zzb(r4);
        zzd(r17);
        r5.writeNoException();
        return true;
    L12:
        IObjectWrapper r18 = IObjectWrapper.Stub.asInterface(r4.readStrongBinder());
        int r19 = r4.readInt();
        com.google.android.gms.internal.cast.zzc.zzb(r4);
        zzh(r18, r19);
        r5.writeNoException();
        return true;
    L13:
        IObjectWrapper r20 = IObjectWrapper.Stub.asInterface(r4.readStrongBinder());
        String r21 = r4.readString();
        com.google.android.gms.internal.cast.zzc.zzb(r4);
        zzi(r20, r21);
        r5.writeNoException();
        return true;
    L14:
        IObjectWrapper r22 = IObjectWrapper.Stub.asInterface(r4.readStrongBinder());
        com.google.android.gms.internal.cast.zzc.zzb(r4);
        zzj(r22);
        r5.writeNoException();
        return true;
    L15:
        IObjectWrapper r23 = zzb();
        r5.writeNoException();
        com.google.android.gms.internal.cast.zzc.zze(r5, r23);
        return true;
    }
}
