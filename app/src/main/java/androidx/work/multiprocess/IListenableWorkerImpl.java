package androidx.work.multiprocess;

import android.os.Binder;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.RemoteException;
import androidx.annotation.RestrictTo;

/* JADX INFO: loaded from: classes2.dex */
@RestrictTo({RestrictTo.Scope.LIBRARY})
public interface IListenableWorkerImpl extends IInterface {
    public static final String DESCRIPTOR = null;

    public static class Default implements IListenableWorkerImpl {
        public Default() {
        }

        @Override // android.os.IInterface
        public IBinder asBinder() {
            return null;
        }

        @Override // androidx.work.multiprocess.IListenableWorkerImpl
        public void interrupt(byte[] r3, IWorkManagerImplCallback r4) throws RemoteException {
        }

        @Override // androidx.work.multiprocess.IListenableWorkerImpl
        public void startWork(byte[] r3, IWorkManagerImplCallback r4) throws RemoteException {
        }
    }

    public static abstract class Stub extends Binder implements IListenableWorkerImpl {
        static final int TRANSACTION_interrupt = 2;
        static final int TRANSACTION_startWork = 1;

        private static class Proxy implements IListenableWorkerImpl {
            private IBinder mRemote;

            Proxy(IBinder r3) {
                this.mRemote = r3;
            }

            @Override // android.os.IInterface
            public IBinder asBinder() {
                return this.mRemote;
            }

            public String getInterfaceDescriptor() {
                return IListenableWorkerImpl.DESCRIPTOR;
            }

            @Override // androidx.work.multiprocess.IListenableWorkerImpl
            public void interrupt(byte[] r4, IWorkManagerImplCallback r5) throws RemoteException {
                Parcel r3 = Parcel.obtain();
                r3.writeInterfaceToken(IListenableWorkerImpl.DESCRIPTOR);     // Catch: Throwable -> L6
                r3.writeByteArray(r4);     // Catch: Throwable -> L6
                r3.writeStrongInterface(r5);     // Catch: Throwable -> L6
                this.mRemote.transact(2, r3, null, 1);     // Catch: Throwable -> L6
                r3.recycle();
                return;
            L6:
                th = move-exception;
                r3.recycle();
                throw th;
            }

            @Override // androidx.work.multiprocess.IListenableWorkerImpl
            public void startWork(byte[] r3, IWorkManagerImplCallback r4) throws RemoteException {
                Parcel r5 = Parcel.obtain();
                r5.writeInterfaceToken(IListenableWorkerImpl.DESCRIPTOR);     // Catch: Throwable -> L6
                r5.writeByteArray(r3);     // Catch: Throwable -> L6
                r5.writeStrongInterface(r4);     // Catch: Throwable -> L6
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
            attachInterface(this, IListenableWorkerImpl.DESCRIPTOR);
        }

        public static IListenableWorkerImpl asInterface(IBinder r3) {
            if (r3 != null) goto L5;
            return null;
        L5:
            IInterface r4 = r3.queryLocalInterface(IListenableWorkerImpl.DESCRIPTOR);
            if (r4 == null) goto L12;
            if ((r4 instanceof IListenableWorkerImpl) == false) goto L12;
            return (IListenableWorkerImpl) r4;
        L12:
            return new Proxy(r3);
        }

        @Override // android.os.IInterface
        public IBinder asBinder() {
            return this;
        }

        @Override // android.os.Binder
        public boolean onTransact(int r4, Parcel r5, Parcel r6, int r7) throws RemoteException {
            String r3 = IListenableWorkerImpl.DESCRIPTOR;
            if (r4 < 1) goto L8;
            if (r4 > 16777215) goto L8;
            r5.enforceInterface(r3);
        L8:
            if (r4 != 1598968902) goto L11;
            r6.writeString(r3);
            return true;
        L11:
            if (r4 != 1) goto L13;
            startWork(r5.createByteArray(), IWorkManagerImplCallback.Stub.asInterface(r5.readStrongBinder()));
        L18:
            return true;
        L13:
            if (r4 != 2) goto L15;
            interrupt(r5.createByteArray(), IWorkManagerImplCallback.Stub.asInterface(r5.readStrongBinder()));
            goto L18
        L15:
            return super.onTransact(r4, r5, r6, r7);
        }
    }

    static {
        DESCRIPTOR = "androidx$work$multiprocess$IListenableWorkerImpl".replace('$', '.');
    }

    void interrupt(byte[] r3, IWorkManagerImplCallback r4) throws RemoteException;

    void startWork(byte[] r3, IWorkManagerImplCallback r4) throws RemoteException;
}
