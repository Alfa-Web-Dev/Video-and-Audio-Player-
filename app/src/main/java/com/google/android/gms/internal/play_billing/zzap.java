package com.google.android.gms.internal.play_billing;

import android.os.Bundle;
import android.os.IBinder;
import android.os.Parcel;
import android.os.RemoteException;
import com.google.android.gms.cast.RemoteMediaPlayer;

/* JADX INFO: loaded from: classes3.dex */
public final class zzap extends zzau implements zzar {
    zzap(IBinder r3) {
        super(r3, "com.android.vending.billing.IInAppBillingService");
    }

    @Override // com.google.android.gms.internal.play_billing.zzar
    public final int zza(int r3, String r4, String r5) throws RemoteException {
        Parcel r6 = zzu();
        r6.writeInt(3);
        r6.writeString(r4);
        r6.writeString(r5);
        Parcel r7 = zzv(5, r6);
        int r8 = r7.readInt();
        r7.recycle();
        return r8;
    }

    @Override // com.google.android.gms.internal.play_billing.zzar
    public final int zzb(int r3, String r4, String r5) throws RemoteException {
        Parcel r6 = zzu();
        r6.writeInt(r3);
        r6.writeString(r4);
        r6.writeString(r5);
        Parcel r7 = zzv(1, r6);
        int r8 = r7.readInt();
        r7.recycle();
        return r8;
    }

    @Override // com.google.android.gms.internal.play_billing.zzar
    public final int zzc(int r3, String r4, String r5, Bundle r6) throws RemoteException {
        Parcel r7 = zzu();
        r7.writeInt(r3);
        r7.writeString(r4);
        r7.writeString(r5);
        zzaw.zzb(r7, r6);
        Parcel r8 = zzv(10, r7);
        int r9 = r8.readInt();
        r8.recycle();
        return r9;
    }

    @Override // com.google.android.gms.internal.play_billing.zzar
    public final Bundle zzd(int r3, String r4, String r5, Bundle r6) throws RemoteException {
        Parcel r7 = zzu();
        r7.writeInt(9);
        r7.writeString(r4);
        r7.writeString(r5);
        zzaw.zzb(r7, r6);
        Parcel r8 = zzv(902, r7);
        Bundle r9 = (Bundle) zzaw.zza(r8, Bundle.CREATOR);
        r8.recycle();
        return r9;
    }

    @Override // com.google.android.gms.internal.play_billing.zzar
    public final Bundle zze(int r3, String r4, String r5, Bundle r6) throws RemoteException {
        Parcel r7 = zzu();
        r7.writeInt(9);
        r7.writeString(r4);
        r7.writeString(r5);
        zzaw.zzb(r7, r6);
        Parcel r8 = zzv(12, r7);
        Bundle r9 = (Bundle) zzaw.zza(r8, Bundle.CREATOR);
        r8.recycle();
        return r9;
    }

    @Override // com.google.android.gms.internal.play_billing.zzar
    public final Bundle zzf(int r3, String r4, String r5, String r6, String r7) throws RemoteException {
        Parcel r8 = zzu();
        r8.writeInt(3);
        r8.writeString(r4);
        r8.writeString(r5);
        r8.writeString(r6);
        r8.writeString(null);
        Parcel r9 = zzv(3, r8);
        Bundle r10 = (Bundle) zzaw.zza(r9, Bundle.CREATOR);
        r9.recycle();
        return r10;
    }

    @Override // com.google.android.gms.internal.play_billing.zzar
    public final Bundle zzg(int r3, String r4, String r5, String r6, String r7, Bundle r8) throws RemoteException {
        Parcel r9 = zzu();
        r9.writeInt(r3);
        r9.writeString(r4);
        r9.writeString(r5);
        r9.writeString(r6);
        r9.writeString(null);
        zzaw.zzb(r9, r8);
        Parcel r10 = zzv(8, r9);
        Bundle r11 = (Bundle) zzaw.zza(r10, Bundle.CREATOR);
        r10.recycle();
        return r11;
    }

    @Override // com.google.android.gms.internal.play_billing.zzar
    public final Bundle zzh(int r3, String r4, String r5, String r6) throws RemoteException {
        Parcel r7 = zzu();
        r7.writeInt(3);
        r7.writeString(r4);
        r7.writeString(r5);
        r7.writeString(r6);
        Parcel r8 = zzv(4, r7);
        Bundle r9 = (Bundle) zzaw.zza(r8, Bundle.CREATOR);
        r8.recycle();
        return r9;
    }

    @Override // com.google.android.gms.internal.play_billing.zzar
    public final Bundle zzi(int r3, String r4, String r5, String r6, Bundle r7) throws RemoteException {
        Parcel r8 = zzu();
        r8.writeInt(r3);
        r8.writeString(r4);
        r8.writeString(r5);
        r8.writeString(r6);
        zzaw.zzb(r8, r7);
        Parcel r9 = zzv(11, r8);
        Bundle r10 = (Bundle) zzaw.zza(r9, Bundle.CREATOR);
        r9.recycle();
        return r10;
    }

    @Override // com.google.android.gms.internal.play_billing.zzar
    public final Bundle zzj(int r3, String r4, String r5, Bundle r6, Bundle r7) throws RemoteException {
        Parcel r8 = zzu();
        r8.writeInt(r3);
        r8.writeString(r4);
        r8.writeString(r5);
        zzaw.zzb(r8, r6);
        zzaw.zzb(r8, r7);
        Parcel r9 = zzv(901, r8);
        Bundle r10 = (Bundle) zzaw.zza(r9, Bundle.CREATOR);
        r9.recycle();
        return r10;
    }

    @Override // com.google.android.gms.internal.play_billing.zzar
    public final void zzk(int r3, String r4, Bundle r5, zzx r6) throws RemoteException {
        Parcel r7 = zzu();
        r7.writeInt(21);
        r7.writeString(r4);
        zzaw.zzb(r7, r5);
        zzaw.zzc(r7, r6);
        zzx(1501, r7);
    }

    @Override // com.google.android.gms.internal.play_billing.zzar
    public final void zzl(int r3, String r4, Bundle r5, zzz r6) throws RemoteException {
        Parcel r7 = zzu();
        r7.writeInt(22);
        r7.writeString(r4);
        zzaw.zzb(r7, r5);
        zzaw.zzc(r7, r6);
        zzx(1801, r7);
    }

    @Override // com.google.android.gms.internal.play_billing.zzar
    public final void zzm(Bundle r3, zzac r4) throws RemoteException {
        Parcel r5 = zzu();
        zzaw.zzb(r5, r3);
        zzaw.zzc(r5, r4);
        zzx(2001, r5);
    }

    @Override // com.google.android.gms.internal.play_billing.zzar
    public final void zzn(int r3, String r4, Bundle r5, zzae r6) throws RemoteException {
        Parcel r7 = zzu();
        r7.writeInt(r3);
        r7.writeString(r4);
        zzaw.zzb(r7, r5);
        zzaw.zzc(r7, r6);
        zzx(1601, r7);
    }

    @Override // com.google.android.gms.internal.play_billing.zzar
    public final void zzo(int r3, String r4, Bundle r5, zzag r6) throws RemoteException {
        Parcel r7 = zzu();
        r7.writeInt(18);
        r7.writeString(r4);
        zzaw.zzb(r7, r5);
        zzaw.zzc(r7, r6);
        zzw(1301, r7);
    }

    @Override // com.google.android.gms.internal.play_billing.zzar
    public final void zzp(int r3, String r4, Bundle r5, zzai r6) throws RemoteException {
        Parcel r7 = zzu();
        r7.writeInt(r3);
        r7.writeString(r4);
        zzaw.zzb(r7, r5);
        zzaw.zzc(r7, r6);
        zzx(1901, r7);
    }

    @Override // com.google.android.gms.internal.play_billing.zzar
    public final void zzq(int r3, String r4, Bundle r5, zzak r6) throws RemoteException {
        Parcel r7 = zzu();
        r7.writeInt(25);
        r7.writeString(r4);
        zzaw.zzb(r7, r5);
        zzaw.zzc(r7, r6);
        zzx(RemoteMediaPlayer.STATUS_CANCELED, r7);
    }

    @Override // com.google.android.gms.internal.play_billing.zzar
    public final void zzr(int r3, String r4, Bundle r5, zzam r6) throws RemoteException {
        Parcel r7 = zzu();
        r7.writeInt(21);
        r7.writeString(r4);
        zzaw.zzb(r7, r5);
        zzaw.zzc(r7, r6);
        zzx(1401, r7);
    }

    @Override // com.google.android.gms.internal.play_billing.zzar
    public final void zzs(int r3, String r4, Bundle r5, zzao r6) throws RemoteException {
        Parcel r7 = zzu();
        r7.writeInt(24);
        r7.writeString(r4);
        zzaw.zzb(r7, r5);
        zzaw.zzc(r7, r6);
        zzx(1701, r7);
    }

    @Override // com.google.android.gms.internal.play_billing.zzar
    public final void zzt(int r3, String r4, Bundle r5, zzat r6) throws RemoteException {
        Parcel r7 = zzu();
        r7.writeInt(12);
        r7.writeString(r4);
        zzaw.zzb(r7, r5);
        zzaw.zzc(r7, r6);
        zzw(1201, r7);
    }
}
