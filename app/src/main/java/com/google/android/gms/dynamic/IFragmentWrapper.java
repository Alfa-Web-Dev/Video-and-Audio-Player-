package com.google.android.gms.dynamic;

import android.content.Intent;
import android.os.Bundle;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.RemoteException;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.google.android.gms.internal.common.zzc;

/* JADX INFO: loaded from: classes3.dex */
public interface IFragmentWrapper extends IInterface {

    public static abstract class Stub extends com.google.android.gms.internal.common.zzb implements IFragmentWrapper {
        public Stub() {
            super("com.google.android.gms.dynamic.IFragmentWrapper");
        }

        @NonNull
        public static IFragmentWrapper asInterface(@NonNull IBinder r3) {
            if (r3 != null) goto L5;
            return null;
        L5:
            IInterface r4 = r3.queryLocalInterface("com.google.android.gms.dynamic.IFragmentWrapper");
            if ((r4 instanceof IFragmentWrapper) == false) goto L10;
            return (IFragmentWrapper) r4;
        L10:
            return new zza(r3);
        }

        @Override // com.google.android.gms.internal.common.zzb
        protected final boolean zza(int r3, @NonNull Parcel r4, @NonNull Parcel r5, int r6) throws RemoteException {
            switch(r3) {
                case 2: goto L30;
                case 3: goto L29;
                case 4: goto L28;
                case 5: goto L27;
                case 6: goto L26;
                case 7: goto L25;
                case 8: goto L24;
                case 9: goto L23;
                case 10: goto L22;
                case 11: goto L21;
                case 12: goto L20;
                case 13: goto L19;
                case 14: goto L18;
                case 15: goto L17;
                case 16: goto L16;
                case 17: goto L15;
                case 18: goto L14;
                case 19: goto L13;
                case 20: goto L12;
                case 21: goto L11;
                case 22: goto L10;
                case 23: goto L9;
                case 24: goto L8;
                case 25: goto L7;
                case 26: goto L6;
                case 27: goto L5;
                default: goto L3;
            };
        L3:
            return false;
        L5:
            IObjectWrapper r7 = IObjectWrapper.Stub.asInterface(r4.readStrongBinder());
            zzc.zzf(r4);
            zzA(r7);
            r5.writeNoException();
            return true;
        L6:
            Intent r8 = (Intent) zzc.zzb(r4, Intent.CREATOR);
            int r9 = r4.readInt();
            zzc.zzf(r4);
            zzz(r8, r9);
            r5.writeNoException();
            return true;
        L7:
            Intent r10 = (Intent) zzc.zzb(r4, Intent.CREATOR);
            zzc.zzf(r4);
            zzy(r10);
            r5.writeNoException();
            return true;
        L8:
            boolean r11 = zzc.zza(r4);
            zzc.zzf(r4);
            zzx(r11);
            r5.writeNoException();
            return true;
        L9:
            boolean r12 = zzc.zza(r4);
            zzc.zzf(r4);
            zzw(r12);
            r5.writeNoException();
            return true;
        L10:
            boolean r13 = zzc.zza(r4);
            zzc.zzf(r4);
            zzv(r13);
            r5.writeNoException();
            return true;
        L11:
            boolean r14 = zzc.zza(r4);
            zzc.zzf(r4);
            zzu(r14);
            r5.writeNoException();
            return true;
        L12:
            IObjectWrapper r15 = IObjectWrapper.Stub.asInterface(r4.readStrongBinder());
            zzc.zzf(r4);
            zzt(r15);
            r5.writeNoException();
            return true;
        L13:
            boolean r16 = zzs();
            r5.writeNoException();
            int r17 = zzc.zza;
            r5.writeInt(r16 ? 1 : 0);
            return true;
        L14:
            boolean r18 = zzr();
            r5.writeNoException();
            int r19 = zzc.zza;
            r5.writeInt(r18 ? 1 : 0);
            return true;
        L15:
            boolean r20 = zzq();
            r5.writeNoException();
            int r21 = zzc.zza;
            r5.writeInt(r20 ? 1 : 0);
            return true;
        L16:
            boolean r22 = zzp();
            r5.writeNoException();
            int r23 = zzc.zza;
            r5.writeInt(r22 ? 1 : 0);
            return true;
        L17:
            boolean r24 = zzo();
            r5.writeNoException();
            int r25 = zzc.zza;
            r5.writeInt(r24 ? 1 : 0);
            return true;
        L18:
            boolean r26 = zzn();
            r5.writeNoException();
            int r27 = zzc.zza;
            r5.writeInt(r26 ? 1 : 0);
            return true;
        L19:
            boolean r28 = zzm();
            r5.writeNoException();
            int r29 = zzc.zza;
            r5.writeInt(r28 ? 1 : 0);
            return true;
        L20:
            IObjectWrapper r30 = zzl();
            r5.writeNoException();
            zzc.zze(r5, r30);
            return true;
        L21:
            boolean r31 = zzk();
            r5.writeNoException();
            int r32 = zzc.zza;
            r5.writeInt(r31 ? 1 : 0);
            return true;
        L22:
            int r33 = zzj();
            r5.writeNoException();
            r5.writeInt(r33);
            return true;
        L23:
            IFragmentWrapper r34 = zzi();
            r5.writeNoException();
            zzc.zze(r5, r34);
            return true;
        L24:
            String r35 = zzh();
            r5.writeNoException();
            r5.writeString(r35);
            return true;
        L25:
            boolean r36 = zzg();
            r5.writeNoException();
            int r37 = zzc.zza;
            r5.writeInt(r36 ? 1 : 0);
            return true;
        L26:
            IObjectWrapper r38 = zzf();
            r5.writeNoException();
            zzc.zze(r5, r38);
            return true;
        L27:
            IFragmentWrapper r39 = zze();
            r5.writeNoException();
            zzc.zze(r5, r39);
            return true;
        L28:
            int r40 = zzd();
            r5.writeNoException();
            r5.writeInt(r40);
            return true;
        L29:
            Bundle r41 = zzc();
            r5.writeNoException();
            zzc.zzd(r5, r41);
            return true;
        L30:
            IObjectWrapper r42 = zzb();
            r5.writeNoException();
            zzc.zze(r5, r42);
            return true;
        }
    }

    void zzA(@NonNull IObjectWrapper r3) throws RemoteException;

    @NonNull
    IObjectWrapper zzb() throws RemoteException;

    @Nullable
    Bundle zzc() throws RemoteException;

    int zzd() throws RemoteException;

    @Nullable
    IFragmentWrapper zze() throws RemoteException;

    @NonNull
    IObjectWrapper zzf() throws RemoteException;

    boolean zzg() throws RemoteException;

    @Nullable
    String zzh() throws RemoteException;

    @Nullable
    IFragmentWrapper zzi() throws RemoteException;

    int zzj() throws RemoteException;

    boolean zzk() throws RemoteException;

    @NonNull
    IObjectWrapper zzl() throws RemoteException;

    boolean zzm() throws RemoteException;

    boolean zzn() throws RemoteException;

    boolean zzo() throws RemoteException;

    boolean zzp() throws RemoteException;

    boolean zzq() throws RemoteException;

    boolean zzr() throws RemoteException;

    boolean zzs() throws RemoteException;

    void zzt(@NonNull IObjectWrapper r3) throws RemoteException;

    void zzu(boolean r3) throws RemoteException;

    void zzv(boolean r3) throws RemoteException;

    void zzw(boolean r3) throws RemoteException;

    void zzx(boolean r3) throws RemoteException;

    void zzy(@NonNull Intent r3) throws RemoteException;

    void zzz(@NonNull Intent r3, int r4) throws RemoteException;
}
