package com.google.android.gms.internal.cast;

import android.os.Bundle;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.RemoteException;

/* JADX INFO: loaded from: classes3.dex */
public abstract class zzak extends zzb implements zzal {
    public zzak() {
        super("com.google.android.gms.cast.framework.internal.IMediaRouter");
    }

    @Override // com.google.android.gms.internal.cast.zzb
    protected final boolean zza(int r3, Parcel r4, Parcel r5, int r6) throws RemoteException {
        switch(r3) {
            case 1: goto L17;
            case 2: goto L16;
            case 3: goto L15;
            case 4: goto L14;
            case 5: goto L13;
            case 6: goto L12;
            case 7: goto L11;
            case 8: goto L10;
            case 9: goto L9;
            case 10: goto L8;
            case 11: goto L7;
            case 12: goto L6;
            case 13: goto L5;
            default: goto L3;
        };
    L3:
        return false;
    L5:
        int r7 = r4.readInt();
        zzc.zzb(r4);
        zzj(r7);
        r5.writeNoException();
        return true;
    L6:
        boolean r8 = zzk();
        r5.writeNoException();
        int r9 = zzc.zza;
        r5.writeInt(r8 ? 1 : 0);
        return true;
    L7:
        zzf();
        r5.writeNoException();
        return true;
    L8:
        r5.writeNoException();
        r5.writeInt(12451000);
        return true;
    L9:
        String r10 = zzc();
        r5.writeNoException();
        r5.writeString(r10);
        return true;
    L10:
        String r11 = r4.readString();
        zzc.zzb(r4);
        Bundle r12 = zzb(r11);
        r5.writeNoException();
        zzc.zzd(r5, r12);
        return true;
    L11:
        boolean r13 = zzl();
        r5.writeNoException();
        int r14 = zzc.zza;
        r5.writeInt(r13 ? 1 : 0);
        return true;
    L12:
        zzh();
        r5.writeNoException();
        return true;
    L13:
        String r15 = r4.readString();
        zzc.zzb(r4);
        zzi(r15);
        r5.writeNoException();
        return true;
    L14:
        Bundle r16 = (Bundle) zzc.zza(r4, Bundle.CREATOR);
        int r17 = r4.readInt();
        zzc.zzb(r4);
        boolean r18 = zzm(r16, r17);
        r5.writeNoException();
        r5.writeInt(r18 ? 1 : 0);
        return true;
    L15:
        Bundle r19 = (Bundle) zzc.zza(r4, Bundle.CREATOR);
        zzc.zzb(r4);
        zzg(r19);
        r5.writeNoException();
        return true;
    L16:
        Bundle r20 = (Bundle) zzc.zza(r4, Bundle.CREATOR);
        int r21 = r4.readInt();
        zzc.zzb(r4);
        zzd(r20, r21);
        r5.writeNoException();
        return true;
    L17:
        Bundle r22 = (Bundle) zzc.zza(r4, Bundle.CREATOR);
        IBinder r23 = r4.readStrongBinder();
        if (r23 != null) goto L20;
        zzan r24 = null;
    L24:
        zzc.zzb(r4);
        zze(r22, r24);
        r5.writeNoException();
        return true;
    L20:
        IInterface r25 = r23.queryLocalInterface("com.google.android.gms.cast.framework.internal.IMediaRouterCallback");
        if ((r25 instanceof zzan) == false) goto L23;
        r24 = (zzan) r25;
        goto L24
    L23:
        r24 = new zzam(r23);
        goto L24
    }
}
