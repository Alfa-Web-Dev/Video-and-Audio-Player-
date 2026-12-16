package android.support.customtabs;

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
public interface IAuthTabCallback extends IInterface {
    public static final String DESCRIPTOR = null;

    public static class Default implements IAuthTabCallback {
        public Default() {
        }

        @Override // android.os.IInterface
        public IBinder asBinder() {
            return null;
        }

        @Override // android.support.customtabs.IAuthTabCallback
        public void onExtraCallback(String r3, Bundle r4) throws RemoteException {
        }

        @Override // android.support.customtabs.IAuthTabCallback
        public Bundle onExtraCallbackWithResult(String r3, Bundle r4) throws RemoteException {
            return null;
        }

        @Override // android.support.customtabs.IAuthTabCallback
        public void onNavigationEvent(int r3, Bundle r4) throws RemoteException {
        }

        @Override // android.support.customtabs.IAuthTabCallback
        public void onWarmupCompleted(Bundle r3) throws RemoteException {
        }
    }

    public static abstract class Stub extends Binder implements IAuthTabCallback {
        static final int TRANSACTION_onExtraCallback = 3;
        static final int TRANSACTION_onExtraCallbackWithResult = 4;
        static final int TRANSACTION_onNavigationEvent = 2;
        static final int TRANSACTION_onWarmupCompleted = 5;

        private static class Proxy implements IAuthTabCallback {
            private IBinder mRemote;

            Proxy(IBinder r3) {
                this.mRemote = r3;
            }

            @Override // android.os.IInterface
            public IBinder asBinder() {
                return this.mRemote;
            }

            public String getInterfaceDescriptor() {
                return IAuthTabCallback.DESCRIPTOR;
            }

            @Override // android.support.customtabs.IAuthTabCallback
            public void onExtraCallback(String r4, Bundle r5) throws RemoteException {
                Parcel r3 = Parcel.obtain();
                r3.writeInterfaceToken(IAuthTabCallback.DESCRIPTOR);     // Catch: Throwable -> L6
                r3.writeString(r4);     // Catch: Throwable -> L6
                _Parcel.access$100(r3, r5, 0);     // Catch: Throwable -> L6
                this.mRemote.transact(3, r3, null, 1);     // Catch: Throwable -> L6
                r3.recycle();
                return;
            L6:
                th = move-exception;
                r3.recycle();
                throw th;
            }

            @Override // android.support.customtabs.IAuthTabCallback
            public Bundle onExtraCallbackWithResult(String r4, Bundle r5) throws RemoteException {
                Parcel r3 = Parcel.obtain();
                Parcel r6 = Parcel.obtain();
                r3.writeInterfaceToken(IAuthTabCallback.DESCRIPTOR);     // Catch: Throwable -> L6
                r3.writeString(r4);     // Catch: Throwable -> L6
                _Parcel.access$100(r3, r5, 0);     // Catch: Throwable -> L6
                this.mRemote.transact(4, r3, r6, 0);     // Catch: Throwable -> L6
                r6.readException();     // Catch: Throwable -> L6
                Bundle r7 = (Bundle) _Parcel.access$000(r6, Bundle.CREATOR);     // Catch: Throwable -> L6
                r6.recycle();
                r3.recycle();
                return r7;
            L6:
                th = move-exception;
                r6.recycle();
                r3.recycle();
                throw th;
            }

            @Override // android.support.customtabs.IAuthTabCallback
            public void onNavigationEvent(int r4, Bundle r5) throws RemoteException {
                Parcel r3 = Parcel.obtain();
                r3.writeInterfaceToken(IAuthTabCallback.DESCRIPTOR);     // Catch: Throwable -> L6
                r3.writeInt(r4);     // Catch: Throwable -> L6
                _Parcel.access$100(r3, r5, 0);     // Catch: Throwable -> L6
                this.mRemote.transact(2, r3, null, 1);     // Catch: Throwable -> L6
                r3.recycle();
                return;
            L6:
                th = move-exception;
                r3.recycle();
                throw th;
            }

            @Override // android.support.customtabs.IAuthTabCallback
            public void onWarmupCompleted(Bundle r5) throws RemoteException {
                Parcel r3 = Parcel.obtain();
                r3.writeInterfaceToken(IAuthTabCallback.DESCRIPTOR);     // Catch: Throwable -> L6
                _Parcel.access$100(r3, r5, 0);     // Catch: Throwable -> L6
                this.mRemote.transact(5, r3, null, 1);     // Catch: Throwable -> L6
                r3.recycle();
                return;
            L6:
                th = move-exception;
                r3.recycle();
                throw th;
            }
        }

        public Stub() {
            attachInterface(this, IAuthTabCallback.DESCRIPTOR);
        }

        public static IAuthTabCallback asInterface(IBinder r3) {
            if (r3 != null) goto L5;
            return null;
        L5:
            IInterface r4 = r3.queryLocalInterface(IAuthTabCallback.DESCRIPTOR);
            if (r4 == null) goto L12;
            if ((r4 instanceof IAuthTabCallback) == false) goto L12;
            return (IAuthTabCallback) r4;
        L12:
            return new Proxy(r3);
        }

        @Override // android.os.IInterface
        public IBinder asBinder() {
            return this;
        }

        @Override // android.os.Binder
        public boolean onTransact(int r4, Parcel r5, Parcel r6, int r7) throws RemoteException {
            String r3 = IAuthTabCallback.DESCRIPTOR;
            if (r4 < 1) goto L8;
            if (r4 > 16777215) goto L8;
            r5.enforceInterface(r3);
        L8:
            if (r4 != 1598968902) goto L12;
            r6.writeString(r3);
            return true;
        L12:
            if (r4 != 2) goto L14;
            onNavigationEvent(r5.readInt(), (Bundle) _Parcel.access$000(r5, Bundle.CREATOR));
        L25:
            return true;
        L14:
            if (r4 != 3) goto L16;
            onExtraCallback(r5.readString(), (Bundle) _Parcel.access$000(r5, Bundle.CREATOR));
            goto L25
        L16:
            if (r4 != 4) goto L18;
            Bundle r8 = onExtraCallbackWithResult(r5.readString(), (Bundle) _Parcel.access$000(r5, Bundle.CREATOR));
            r6.writeNoException();
            _Parcel.access$100(r6, r8, 1);
            goto L25
        L18:
            if (r4 != 5) goto L20;
            onWarmupCompleted((Bundle) _Parcel.access$000(r5, Bundle.CREATOR));
            goto L25
        L20:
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
        DESCRIPTOR = "android$support$customtabs$IAuthTabCallback".replace('$', '.');
    }

    void onExtraCallback(String r3, Bundle r4) throws RemoteException;

    Bundle onExtraCallbackWithResult(String r3, Bundle r4) throws RemoteException;

    void onNavigationEvent(int r3, Bundle r4) throws RemoteException;

    void onWarmupCompleted(Bundle r3) throws RemoteException;
}
