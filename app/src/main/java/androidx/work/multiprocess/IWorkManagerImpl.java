package androidx.work.multiprocess;

import android.os.Binder;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.RemoteException;
import androidx.annotation.RestrictTo;

/* JADX INFO: loaded from: classes2.dex */
@RestrictTo({RestrictTo.Scope.LIBRARY})
public interface IWorkManagerImpl extends IInterface {
    public static final String DESCRIPTOR = null;

    public static class Default implements IWorkManagerImpl {
        public Default() {
        }

        @Override // android.os.IInterface
        public IBinder asBinder() {
            return null;
        }

        @Override // androidx.work.multiprocess.IWorkManagerImpl
        public void cancelAllWork(IWorkManagerImplCallback r3) throws RemoteException {
        }

        @Override // androidx.work.multiprocess.IWorkManagerImpl
        public void cancelAllWorkByTag(String r3, IWorkManagerImplCallback r4) throws RemoteException {
        }

        @Override // androidx.work.multiprocess.IWorkManagerImpl
        public void cancelUniqueWork(String r3, IWorkManagerImplCallback r4) throws RemoteException {
        }

        @Override // androidx.work.multiprocess.IWorkManagerImpl
        public void cancelWorkById(String r3, IWorkManagerImplCallback r4) throws RemoteException {
        }

        @Override // androidx.work.multiprocess.IWorkManagerImpl
        public void enqueueContinuation(byte[] r3, IWorkManagerImplCallback r4) throws RemoteException {
        }

        @Override // androidx.work.multiprocess.IWorkManagerImpl
        public void enqueueWorkRequests(byte[] r3, IWorkManagerImplCallback r4) throws RemoteException {
        }

        @Override // androidx.work.multiprocess.IWorkManagerImpl
        public void queryWorkInfo(byte[] r3, IWorkManagerImplCallback r4) throws RemoteException {
        }

        @Override // androidx.work.multiprocess.IWorkManagerImpl
        public void setForegroundAsync(byte[] r3, IWorkManagerImplCallback r4) throws RemoteException {
        }

        @Override // androidx.work.multiprocess.IWorkManagerImpl
        public void setProgress(byte[] r3, IWorkManagerImplCallback r4) throws RemoteException {
        }

        @Override // androidx.work.multiprocess.IWorkManagerImpl
        public void updateUniquePeriodicWorkRequest(String r3, byte[] r4, IWorkManagerImplCallback r5) throws RemoteException {
        }
    }

    public static abstract class Stub extends Binder implements IWorkManagerImpl {
        static final int TRANSACTION_cancelAllWork = 7;
        static final int TRANSACTION_cancelAllWorkByTag = 5;
        static final int TRANSACTION_cancelUniqueWork = 6;
        static final int TRANSACTION_cancelWorkById = 4;
        static final int TRANSACTION_enqueueContinuation = 3;
        static final int TRANSACTION_enqueueWorkRequests = 1;
        static final int TRANSACTION_queryWorkInfo = 8;
        static final int TRANSACTION_setForegroundAsync = 10;
        static final int TRANSACTION_setProgress = 9;
        static final int TRANSACTION_updateUniquePeriodicWorkRequest = 2;

        private static class Proxy implements IWorkManagerImpl {
            private IBinder mRemote;

            Proxy(IBinder r3) {
                this.mRemote = r3;
            }

            @Override // android.os.IInterface
            public IBinder asBinder() {
                return this.mRemote;
            }

            @Override // androidx.work.multiprocess.IWorkManagerImpl
            public void cancelAllWork(IWorkManagerImplCallback r5) throws RemoteException {
                Parcel r3 = Parcel.obtain();
                r3.writeInterfaceToken(IWorkManagerImpl.DESCRIPTOR);     // Catch: Throwable -> L6
                r3.writeStrongInterface(r5);     // Catch: Throwable -> L6
                this.mRemote.transact(7, r3, null, 1);     // Catch: Throwable -> L6
                r3.recycle();
                return;
            L6:
                th = move-exception;
                r3.recycle();
                throw th;
            }

            @Override // androidx.work.multiprocess.IWorkManagerImpl
            public void cancelAllWorkByTag(String r4, IWorkManagerImplCallback r5) throws RemoteException {
                Parcel r3 = Parcel.obtain();
                r3.writeInterfaceToken(IWorkManagerImpl.DESCRIPTOR);     // Catch: Throwable -> L6
                r3.writeString(r4);     // Catch: Throwable -> L6
                r3.writeStrongInterface(r5);     // Catch: Throwable -> L6
                this.mRemote.transact(5, r3, null, 1);     // Catch: Throwable -> L6
                r3.recycle();
                return;
            L6:
                th = move-exception;
                r3.recycle();
                throw th;
            }

            @Override // androidx.work.multiprocess.IWorkManagerImpl
            public void cancelUniqueWork(String r4, IWorkManagerImplCallback r5) throws RemoteException {
                Parcel r3 = Parcel.obtain();
                r3.writeInterfaceToken(IWorkManagerImpl.DESCRIPTOR);     // Catch: Throwable -> L6
                r3.writeString(r4);     // Catch: Throwable -> L6
                r3.writeStrongInterface(r5);     // Catch: Throwable -> L6
                this.mRemote.transact(6, r3, null, 1);     // Catch: Throwable -> L6
                r3.recycle();
                return;
            L6:
                th = move-exception;
                r3.recycle();
                throw th;
            }

            @Override // androidx.work.multiprocess.IWorkManagerImpl
            public void cancelWorkById(String r4, IWorkManagerImplCallback r5) throws RemoteException {
                Parcel r3 = Parcel.obtain();
                r3.writeInterfaceToken(IWorkManagerImpl.DESCRIPTOR);     // Catch: Throwable -> L6
                r3.writeString(r4);     // Catch: Throwable -> L6
                r3.writeStrongInterface(r5);     // Catch: Throwable -> L6
                this.mRemote.transact(4, r3, null, 1);     // Catch: Throwable -> L6
                r3.recycle();
                return;
            L6:
                th = move-exception;
                r3.recycle();
                throw th;
            }

            @Override // androidx.work.multiprocess.IWorkManagerImpl
            public void enqueueContinuation(byte[] r4, IWorkManagerImplCallback r5) throws RemoteException {
                Parcel r3 = Parcel.obtain();
                r3.writeInterfaceToken(IWorkManagerImpl.DESCRIPTOR);     // Catch: Throwable -> L6
                r3.writeByteArray(r4);     // Catch: Throwable -> L6
                r3.writeStrongInterface(r5);     // Catch: Throwable -> L6
                this.mRemote.transact(3, r3, null, 1);     // Catch: Throwable -> L6
                r3.recycle();
                return;
            L6:
                th = move-exception;
                r3.recycle();
                throw th;
            }

            @Override // androidx.work.multiprocess.IWorkManagerImpl
            public void enqueueWorkRequests(byte[] r3, IWorkManagerImplCallback r4) throws RemoteException {
                Parcel r5 = Parcel.obtain();
                r5.writeInterfaceToken(IWorkManagerImpl.DESCRIPTOR);     // Catch: Throwable -> L6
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

            public String getInterfaceDescriptor() {
                return IWorkManagerImpl.DESCRIPTOR;
            }

            @Override // androidx.work.multiprocess.IWorkManagerImpl
            public void queryWorkInfo(byte[] r4, IWorkManagerImplCallback r5) throws RemoteException {
                Parcel r3 = Parcel.obtain();
                r3.writeInterfaceToken(IWorkManagerImpl.DESCRIPTOR);     // Catch: Throwable -> L6
                r3.writeByteArray(r4);     // Catch: Throwable -> L6
                r3.writeStrongInterface(r5);     // Catch: Throwable -> L6
                this.mRemote.transact(8, r3, null, 1);     // Catch: Throwable -> L6
                r3.recycle();
                return;
            L6:
                th = move-exception;
                r3.recycle();
                throw th;
            }

            @Override // androidx.work.multiprocess.IWorkManagerImpl
            public void setForegroundAsync(byte[] r4, IWorkManagerImplCallback r5) throws RemoteException {
                Parcel r3 = Parcel.obtain();
                r3.writeInterfaceToken(IWorkManagerImpl.DESCRIPTOR);     // Catch: Throwable -> L6
                r3.writeByteArray(r4);     // Catch: Throwable -> L6
                r3.writeStrongInterface(r5);     // Catch: Throwable -> L6
                this.mRemote.transact(10, r3, null, 1);     // Catch: Throwable -> L6
                r3.recycle();
                return;
            L6:
                th = move-exception;
                r3.recycle();
                throw th;
            }

            @Override // androidx.work.multiprocess.IWorkManagerImpl
            public void setProgress(byte[] r4, IWorkManagerImplCallback r5) throws RemoteException {
                Parcel r3 = Parcel.obtain();
                r3.writeInterfaceToken(IWorkManagerImpl.DESCRIPTOR);     // Catch: Throwable -> L6
                r3.writeByteArray(r4);     // Catch: Throwable -> L6
                r3.writeStrongInterface(r5);     // Catch: Throwable -> L6
                this.mRemote.transact(9, r3, null, 1);     // Catch: Throwable -> L6
                r3.recycle();
                return;
            L6:
                th = move-exception;
                r3.recycle();
                throw th;
            }

            @Override // androidx.work.multiprocess.IWorkManagerImpl
            public void updateUniquePeriodicWorkRequest(String r3, byte[] r4, IWorkManagerImplCallback r5) throws RemoteException {
                Parcel r6 = Parcel.obtain();
                r6.writeInterfaceToken(IWorkManagerImpl.DESCRIPTOR);     // Catch: Throwable -> L6
                r6.writeString(r3);     // Catch: Throwable -> L6
                r6.writeByteArray(r4);     // Catch: Throwable -> L6
                r6.writeStrongInterface(r5);     // Catch: Throwable -> L6
                this.mRemote.transact(2, r6, null, 1);     // Catch: Throwable -> L6
                r6.recycle();
                return;
            L6:
                th = move-exception;
                r6.recycle();
                throw th;
            }
        }

        public Stub() {
            attachInterface(this, IWorkManagerImpl.DESCRIPTOR);
        }

        public static IWorkManagerImpl asInterface(IBinder r3) {
            if (r3 != null) goto L5;
            return null;
        L5:
            IInterface r4 = r3.queryLocalInterface(IWorkManagerImpl.DESCRIPTOR);
            if (r4 == null) goto L12;
            if ((r4 instanceof IWorkManagerImpl) == false) goto L12;
            return (IWorkManagerImpl) r4;
        L12:
            return new Proxy(r3);
        }

        @Override // android.os.IInterface
        public IBinder asBinder() {
            return this;
        }

        @Override // android.os.Binder
        public boolean onTransact(int r4, Parcel r5, Parcel r6, int r7) throws RemoteException {
            String r3 = IWorkManagerImpl.DESCRIPTOR;
            if (r4 < 1) goto L8;
            if (r4 > 16777215) goto L8;
            r5.enforceInterface(r3);
        L8:
            if (r4 != 1598968902) goto L11;
            r6.writeString(r3);
            return true;
        L11:
            switch(r4) {
                case 1: goto L23;
                case 2: goto L22;
                case 3: goto L21;
                case 4: goto L20;
                case 5: goto L19;
                case 6: goto L18;
                case 7: goto L17;
                case 8: goto L16;
                case 9: goto L15;
                case 10: goto L14;
                default: goto L13;
            };
        L14:
            setForegroundAsync(r5.createByteArray(), IWorkManagerImplCallback.Stub.asInterface(r5.readStrongBinder()));
        L24:
            return true;
        L15:
            setProgress(r5.createByteArray(), IWorkManagerImplCallback.Stub.asInterface(r5.readStrongBinder()));
            goto L24
        L16:
            queryWorkInfo(r5.createByteArray(), IWorkManagerImplCallback.Stub.asInterface(r5.readStrongBinder()));
            goto L24
        L17:
            cancelAllWork(IWorkManagerImplCallback.Stub.asInterface(r5.readStrongBinder()));
            goto L24
        L18:
            cancelUniqueWork(r5.readString(), IWorkManagerImplCallback.Stub.asInterface(r5.readStrongBinder()));
            goto L24
        L19:
            cancelAllWorkByTag(r5.readString(), IWorkManagerImplCallback.Stub.asInterface(r5.readStrongBinder()));
            goto L24
        L20:
            cancelWorkById(r5.readString(), IWorkManagerImplCallback.Stub.asInterface(r5.readStrongBinder()));
            goto L24
        L21:
            enqueueContinuation(r5.createByteArray(), IWorkManagerImplCallback.Stub.asInterface(r5.readStrongBinder()));
            goto L24
        L22:
            updateUniquePeriodicWorkRequest(r5.readString(), r5.createByteArray(), IWorkManagerImplCallback.Stub.asInterface(r5.readStrongBinder()));
            goto L24
        L23:
            enqueueWorkRequests(r5.createByteArray(), IWorkManagerImplCallback.Stub.asInterface(r5.readStrongBinder()));
            goto L24
        L13:
            return super.onTransact(r4, r5, r6, r7);
        }
    }

    static {
        DESCRIPTOR = "androidx$work$multiprocess$IWorkManagerImpl".replace('$', '.');
    }

    void cancelAllWork(IWorkManagerImplCallback r3) throws RemoteException;

    void cancelAllWorkByTag(String r3, IWorkManagerImplCallback r4) throws RemoteException;

    void cancelUniqueWork(String r3, IWorkManagerImplCallback r4) throws RemoteException;

    void cancelWorkById(String r3, IWorkManagerImplCallback r4) throws RemoteException;

    void enqueueContinuation(byte[] r3, IWorkManagerImplCallback r4) throws RemoteException;

    void enqueueWorkRequests(byte[] r3, IWorkManagerImplCallback r4) throws RemoteException;

    void queryWorkInfo(byte[] r3, IWorkManagerImplCallback r4) throws RemoteException;

    void setForegroundAsync(byte[] r3, IWorkManagerImplCallback r4) throws RemoteException;

    void setProgress(byte[] r3, IWorkManagerImplCallback r4) throws RemoteException;

    void updateUniquePeriodicWorkRequest(String r3, byte[] r4, IWorkManagerImplCallback r5) throws RemoteException;
}
