package com.google.android.gms.cloudmessaging;

import android.os.Binder;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Message;
import android.os.Parcel;
import android.os.RemoteException;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;

/* JADX INFO: loaded from: classes3.dex */
interface IMessengerCompat extends IInterface {
    public static final String DESCRIPTOR = "com.google.android.gms.iid.IMessengerCompat";
    public static final int TRANSACTION_SEND = 1;

    public static class Impl extends Binder implements IMessengerCompat {
        @Override // android.os.IInterface
        @NonNull
        public IBinder asBinder() {
            throw null;
        }

        @Override // android.os.Binder
        public boolean onTransact(int r3, @NonNull Parcel r4, @Nullable Parcel r5, int r6) throws RemoteException {
            throw null;
        }

        @Override // com.google.android.gms.cloudmessaging.IMessengerCompat
        public void send(@NonNull Message r3) throws RemoteException {
            throw null;
        }
    }

    public static class Proxy implements IMessengerCompat {
        private final IBinder zza;

        Proxy(@NonNull IBinder r3) {
            this.zza = r3;
        }

        @Override // android.os.IInterface
        @NonNull
        public IBinder asBinder() {
            return this.zza;
        }

        @Override // com.google.android.gms.cloudmessaging.IMessengerCompat
        public void send(@NonNull Message r4) throws RemoteException {
            Parcel r3 = Parcel.obtain();
            r3.writeInterfaceToken(IMessengerCompat.DESCRIPTOR);
            r3.writeInt(1);
            r4.writeToParcel(r3, 0);
            this.zza.transact(1, r3, null, 1);     // Catch: Throwable -> L6
            r3.recycle();
            return;
        L6:
            th = move-exception;
            r3.recycle();
            throw th;
        }
    }

    void send(@NonNull Message r3) throws RemoteException;
}
