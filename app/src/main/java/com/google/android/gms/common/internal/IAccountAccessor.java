package com.google.android.gms.common.internal;

import android.accounts.Account;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.RemoteException;
import androidx.annotation.NonNull;

/* JADX INFO: loaded from: classes3.dex */
public interface IAccountAccessor extends IInterface {

    public static abstract class Stub extends com.google.android.gms.internal.common.zzb implements IAccountAccessor {
        public Stub() {
            super("com.google.android.gms.common.internal.IAccountAccessor");
        }

        @NonNull
        public static IAccountAccessor asInterface(@NonNull IBinder r3) {
            if (r3 != null) goto L5;
            return null;
        L5:
            IInterface r4 = r3.queryLocalInterface("com.google.android.gms.common.internal.IAccountAccessor");
            if ((r4 instanceof IAccountAccessor) == false) goto L10;
            return (IAccountAccessor) r4;
        L10:
            return new zzt(r3);
        }

        @Override // com.google.android.gms.internal.common.zzb
        protected final boolean zza(int r3, @NonNull Parcel r4, @NonNull Parcel r5, int r6) throws RemoteException {
            if (r3 != 2) goto L6;
            Account r7 = zzb();
            r5.writeNoException();
            com.google.android.gms.internal.common.zzc.zzd(r5, r7);
            return true;
        L6:
            return false;
        }
    }

    @NonNull
    Account zzb() throws RemoteException;
}
