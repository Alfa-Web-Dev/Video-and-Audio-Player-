package android.support.v4.os;

import android.os.Binder;
import android.os.Bundle;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.Parcelable;
import android.os.RemoteException;
import androidx.annotation.RestrictTo;

/* JADX INFO: loaded from: classes.dex */
@RestrictTo({RestrictTo.Scope.LIBRARY})
public interface IResultReceiver2 extends IInterface {
    public static final String DESCRIPTOR = null;

    public static class Default implements IResultReceiver2 {
        public Default() {
        }

        @Override // android.os.IInterface
        public IBinder asBinder() {
            return null;
        }

        @Override // android.support.v4.os.IResultReceiver2
        public void send(int r3, Bundle r4) throws RemoteException {
        }
    }

    public static abstract class Stub extends Binder implements IResultReceiver2 {
        static final int TRANSACTION_send = 1;

        private static class Proxy implements IResultReceiver2 {
            private IBinder mRemote;

            Proxy(IBinder r3) {
                this.mRemote = r3;
            }

            @Override // android.os.IInterface
            public IBinder asBinder() {
                return this.mRemote;
            }

            public String getInterfaceDescriptor() {
                return IResultReceiver2.DESCRIPTOR;
            }

            @Override // android.support.v4.os.IResultReceiver2
            public void send(int r3, Bundle r4) throws RemoteException {
                Parcel r5 = Parcel.obtain();
                r5.writeInterfaceToken(IResultReceiver2.DESCRIPTOR);     // Catch: Throwable -> L6
                r5.writeInt(r3);     // Catch: Throwable -> L6
                _Parcel.access$100(r5, r4, 0);     // Catch: Throwable -> L6
                this.mRemote.transact(1, r5, null, 1);     // Catch: Throwable -> L6
                r5.recycle();
                return;
            L6:
                th = move-exception;
                r5.recycle();
                throw th;
            }
        }

        public Stub() {
            attachInterface(this, IResultReceiver2.DESCRIPTOR);
        }

        public static IResultReceiver2 asInterface(IBinder r3) {
            if (r3 != null) goto L5;
            return null;
        L5:
            IInterface r4 = r3.queryLocalInterface(IResultReceiver2.DESCRIPTOR);
            if (r4 == null) goto L12;
            if ((r4 instanceof IResultReceiver2) == false) goto L12;
            return (IResultReceiver2) r4;
        L12:
            return new Proxy(r3);
        }

        @Override // android.os.IInterface
        public IBinder asBinder() {
            return this;
        }

        @Override // android.os.Binder
        public boolean onTransact(int r4, Parcel r5, Parcel r6, int r7) throws RemoteException {
            String r3 = IResultReceiver2.DESCRIPTOR;
            if (r4 < 1) goto L8;
            if (r4 > 16777215) goto L8;
            r5.enforceInterface(r3);
        L8:
            if (r4 != 1598968902) goto L11;
            r6.writeString(r3);
            return true;
        L11:
            if (r4 != 1) goto L13;
            send(r5.readInt(), (Bundle) _Parcel.access$000(r5, Bundle.CREATOR));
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

    static {
        DESCRIPTOR = "android$support$v4$os$IResultReceiver2".replace('$', '.');
    }

    void send(int r3, Bundle r4) throws RemoteException;
}
