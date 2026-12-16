package com.google.android.gms.cast.internal;

import android.os.Parcel;
import android.os.RemoteException;
import com.google.android.gms.cast.ApplicationMetadata;

/* JADX INFO: loaded from: classes3.dex */
public abstract class zzah extends com.google.android.gms.internal.cast.zzb implements zzai {
    public zzah() {
        super("com.google.android.gms.cast.internal.ICastDeviceControllerListener");
    }

    @Override // com.google.android.gms.internal.cast.zzb
    protected final boolean zza(int r3, Parcel r4, Parcel r5, int r6) throws RemoteException {
        switch(r3) {
            case 1: goto L19;
            case 2: goto L18;
            case 3: goto L17;
            case 4: goto L16;
            case 5: goto L15;
            case 6: goto L14;
            case 7: goto L13;
            case 8: goto L12;
            case 9: goto L11;
            case 10: goto L10;
            case 11: goto L9;
            case 12: goto L8;
            case 13: goto L7;
            case 14: goto L6;
            case 15: goto L5;
            default: goto L3;
        };
    L3:
        return false;
    L5:
        int r7 = r4.readInt();
        com.google.android.gms.internal.cast.zzc.zzb(r4);
        zzo(r7);
        return true;
    L6:
        int r8 = r4.readInt();
        com.google.android.gms.internal.cast.zzc.zzb(r4);
        zzi(r8);
        return true;
    L7:
        zzab r9 = (zzab) com.google.android.gms.internal.cast.zzc.zza(r4, zzab.CREATOR);
        com.google.android.gms.internal.cast.zzc.zzb(r4);
        zzj(r9);
        return true;
    L8:
        zza r10 = (zza) com.google.android.gms.internal.cast.zzc.zza(r4, zza.CREATOR);
        com.google.android.gms.internal.cast.zzc.zzb(r4);
        zzf(r10);
        return true;
    L9:
        String r11 = r4.readString();
        long r12 = r4.readLong();
        com.google.android.gms.internal.cast.zzc.zzb(r4);
        zzl(r11, r12);
        return true;
    L10:
        String r13 = r4.readString();
        long r14 = r4.readLong();
        int r15 = r4.readInt();
        com.google.android.gms.internal.cast.zzc.zzb(r4);
        zzm(r13, r14, r15);
        return true;
    L11:
        int r16 = r4.readInt();
        com.google.android.gms.internal.cast.zzc.zzb(r4);
        zzd(r16);
        return true;
    L12:
        int r17 = r4.readInt();
        com.google.android.gms.internal.cast.zzc.zzb(r4);
        zzg(r17);
        return true;
    L13:
        int r18 = r4.readInt();
        com.google.android.gms.internal.cast.zzc.zzb(r4);
        zze(r18);
        return true;
    L14:
        String r19 = r4.readString();
        byte[] r20 = r4.createByteArray();
        com.google.android.gms.internal.cast.zzc.zzb(r4);
        zzh(r19, r20);
        return true;
    L15:
        String r21 = r4.readString();
        String r22 = r4.readString();
        com.google.android.gms.internal.cast.zzc.zzb(r4);
        zzp(r21, r22);
        return true;
    L16:
        String r23 = r4.readString();
        double r24 = r4.readDouble();
        boolean r25 = com.google.android.gms.internal.cast.zzc.zzf(r4);
        com.google.android.gms.internal.cast.zzc.zzb(r4);
        zzn(r23, r24, r25);
        return true;
    L17:
        int r26 = r4.readInt();
        com.google.android.gms.internal.cast.zzc.zzb(r4);
        zzc(r26);
        return true;
    L18:
        ApplicationMetadata r27 = (ApplicationMetadata) com.google.android.gms.internal.cast.zzc.zza(r4, ApplicationMetadata.CREATOR);
        String r28 = r4.readString();
        String r29 = r4.readString();
        boolean r30 = com.google.android.gms.internal.cast.zzc.zzf(r4);
        com.google.android.gms.internal.cast.zzc.zzb(r4);
        zzb(r27, r28, r29, r30);
        return true;
    L19:
        int r31 = r4.readInt();
        com.google.android.gms.internal.cast.zzc.zzb(r4);
        zzk(r31);
        return true;
    }
}
