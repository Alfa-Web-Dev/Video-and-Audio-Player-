package com.facebook.ppml.receiver;

import android.os.Binder;
import android.os.Bundle;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.Parcelable;
import android.os.RemoteException;

/* JADX INFO: loaded from: classes3.dex */
public interface IReceiverService extends IInterface {
    public static final String DESCRIPTOR = "com.facebook.ppml.receiver.IReceiverService";

    public static class Default implements IReceiverService {
        public Default() {
        }

        @Override // android.os.IInterface
        public IBinder asBinder() {
            return null;
        }

        @Override // com.facebook.ppml.receiver.IReceiverService
        public int sendEvents(Bundle r3) throws RemoteException {
            return 0;
        }
    }

    public static abstract class Stub extends Binder implements IReceiverService {
        static final int TRANSACTION_sendEvents = 1;

        private static class Proxy implements IReceiverService {
            private IBinder mRemote;

            Proxy(IBinder r3) {
                this.mRemote = r3;
            }

            @Override // android.os.IInterface
            public IBinder asBinder() {
                return this.mRemote;
            }

            public String getInterfaceDescriptor() {
                return IReceiverService.DESCRIPTOR;
            }

            @Override // com.facebook.ppml.receiver.IReceiverService
            public int sendEvents(Bundle r5) throws RemoteException {
                Parcel r3 = Parcel.obtain();
                Parcel r4 = Parcel.obtain();
                r3.writeInterfaceToken(IReceiverService.DESCRIPTOR);     // Catch: Throwable -> L6
                _Parcel.access$100(r3, r5, 0);     // Catch: Throwable -> L6
                this.mRemote.transact(1, r3, r4, 0);     // Catch: Throwable -> L6
                r4.readException();     // Catch: Throwable -> L6
                int r6 = r4.readInt();     // Catch: Throwable -> L6
                r4.recycle();
                r3.recycle();
                return r6;
            L6:
                th = move-exception;
                r4.recycle();
                r3.recycle();
                throw th;
            }
        }

        public Stub() {
            attachInterface(this, IReceiverService.DESCRIPTOR);
        }

        public static IReceiverService asInterface(IBinder r3) {
            if (r3 != null) goto L5;
            return null;
        L5:
            IInterface r4 = r3.queryLocalInterface(IReceiverService.DESCRIPTOR);
            if (r4 == null) goto L12;
            if ((r4 instanceof IReceiverService) == false) goto L12;
            return (IReceiverService) r4;
        L12:
            return new Proxy(r3);
        }

        @Override // android.os.IInterface
        public IBinder asBinder() {
            return this;
        }

        @Override // android.os.Binder
        public boolean onTransact(int r4, Parcel r5, Parcel r6, int r7) throws RemoteException {
            if (r4 < 1) goto L8;
            if (r4 > 16777215) goto L8;
            r5.enforceInterface(IReceiverService.DESCRIPTOR);
        L8:
            if (r4 != 1598968902) goto L11;
            r6.writeString(IReceiverService.DESCRIPTOR);
            return true;
        L11:
            if (r4 != 1) goto L13;
            int r8 = sendEvents((Bundle) _Parcel.access$000(r5, Bundle.CREATOR));
            r6.writeNoException();
            r6.writeInt(r8);
            return true;
        L13:
            return super.onTransact(r4, r5, r6, r7);
        }
    }

    public static class _Parcel {
        public _Parcel() {
        }

        static /* synthetic */ Object access$000(Parcel r3, Parcelable.Creator r4) {
            return readTypedObject(r3, r4);
        }

        static /* synthetic */ void access$100(Parcel r3, Parcelable r4, int r5) {
            writeTypedObject(r3, r4, r5);
        }

        private static <T> T readTypedObject(Parcel r3, Parcelable.Creator<T> r4) {
            if (r3.readInt() != 0) goto L5;
            return null;
        L5:
            return r4.createFromParcel(r3);
        }

        private static <T extends Parcelable> void writeTypedObject(Parcel r3, T r4, int r5) {
            if (r4 == null) goto L5;
            r3.writeInt(1);
            r4.writeToParcel(r3, r5);
            return;
        L5:
            r3.writeInt(0);
        }
    }

    int sendEvents(Bundle r3) throws RemoteException;
}
