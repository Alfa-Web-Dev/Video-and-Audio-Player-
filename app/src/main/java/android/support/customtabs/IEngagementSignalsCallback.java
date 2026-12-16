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
public interface IEngagementSignalsCallback extends IInterface {
    public static final String DESCRIPTOR = null;

    public static class Default implements IEngagementSignalsCallback {
        public Default() {
        }

        @Override // android.os.IInterface
        public IBinder asBinder() {
            return null;
        }

        @Override // android.support.customtabs.IEngagementSignalsCallback
        public void onGreatestScrollPercentageIncreased(int r3, Bundle r4) throws RemoteException {
        }

        @Override // android.support.customtabs.IEngagementSignalsCallback
        public void onSessionEnded(boolean r3, Bundle r4) throws RemoteException {
        }

        @Override // android.support.customtabs.IEngagementSignalsCallback
        public void onVerticalScrollEvent(boolean r3, Bundle r4) throws RemoteException {
        }
    }

    public static abstract class Stub extends Binder implements IEngagementSignalsCallback {
        static final int TRANSACTION_onGreatestScrollPercentageIncreased = 3;
        static final int TRANSACTION_onSessionEnded = 4;
        static final int TRANSACTION_onVerticalScrollEvent = 2;

        private static class Proxy implements IEngagementSignalsCallback {
            private IBinder mRemote;

            Proxy(IBinder r3) {
                this.mRemote = r3;
            }

            @Override // android.os.IInterface
            public IBinder asBinder() {
                return this.mRemote;
            }

            public String getInterfaceDescriptor() {
                return IEngagementSignalsCallback.DESCRIPTOR;
            }

            @Override // android.support.customtabs.IEngagementSignalsCallback
            public void onGreatestScrollPercentageIncreased(int r4, Bundle r5) throws RemoteException {
                Parcel r3 = Parcel.obtain();
                r3.writeInterfaceToken(IEngagementSignalsCallback.DESCRIPTOR);     // Catch: Throwable -> L6
                r3.writeInt(r4);     // Catch: Throwable -> L6
                _Parcel.access$100(r3, r5, 0);     // Catch: Throwable -> L6
                this.mRemote.transact(3, r3, null, 1);     // Catch: Throwable -> L6
                r3.recycle();
                return;
            L6:
                th = move-exception;
                r3.recycle();
                throw th;
            }

            @Override // android.support.customtabs.IEngagementSignalsCallback
            public void onSessionEnded(boolean r4, Bundle r5) throws RemoteException {
                Parcel r3 = Parcel.obtain();
                r3.writeInterfaceToken(IEngagementSignalsCallback.DESCRIPTOR);     // Catch: Throwable -> L6
                r3.writeInt(r4 ? 1 : 0);     // Catch: Throwable -> L6
                _Parcel.access$100(r3, r5, 0);     // Catch: Throwable -> L6
                this.mRemote.transact(4, r3, null, 1);     // Catch: Throwable -> L6
                r3.recycle();
                return;
            L6:
                th = move-exception;
                r3.recycle();
                throw th;
            }

            @Override // android.support.customtabs.IEngagementSignalsCallback
            public void onVerticalScrollEvent(boolean r4, Bundle r5) throws RemoteException {
                Parcel r3 = Parcel.obtain();
                r3.writeInterfaceToken(IEngagementSignalsCallback.DESCRIPTOR);     // Catch: Throwable -> L6
                r3.writeInt(r4 ? 1 : 0);     // Catch: Throwable -> L6
                _Parcel.access$100(r3, r5, 0);     // Catch: Throwable -> L6
                this.mRemote.transact(2, r3, null, 1);     // Catch: Throwable -> L6
                r3.recycle();
                return;
            L6:
                th = move-exception;
                r3.recycle();
                throw th;
            }
        }

        public Stub() {
            attachInterface(this, IEngagementSignalsCallback.DESCRIPTOR);
        }

        public static IEngagementSignalsCallback asInterface(IBinder r3) {
            if (r3 != null) goto L5;
            return null;
        L5:
            IInterface r4 = r3.queryLocalInterface(IEngagementSignalsCallback.DESCRIPTOR);
            if (r4 == null) goto L12;
            if ((r4 instanceof IEngagementSignalsCallback) == false) goto L12;
            return (IEngagementSignalsCallback) r4;
        L12:
            return new Proxy(r3);
        }

        @Override // android.os.IInterface
        public IBinder asBinder() {
            return this;
        }

        @Override // android.os.Binder
        public boolean onTransact(int r4, Parcel r5, Parcel r6, int r7) throws RemoteException {
            String r3 = IEngagementSignalsCallback.DESCRIPTOR;
            if (r4 < 1) goto L8;
            if (r4 > 16777215) goto L8;
            r5.enforceInterface(r3);
        L8:
            if (r4 != 1598968902) goto L11;
            r6.writeString(r3);
            return true;
        L11:
            boolean r8 = false;
            if (r4 == 2) goto L25;
            if (r4 != 3) goto L16;
            onGreatestScrollPercentageIncreased(r5.readInt(), (Bundle) _Parcel.access$000(r5, Bundle.CREATOR));
        L28:
            return true;
        L16:
            if (r4 == 4) goto L20;
            return super.onTransact(r4, r5, r6, r7);
        L20:
            if (r5.readInt() == 0) goto L22;
            r8 = true;
        L22:
            onSessionEnded(r8, (Bundle) _Parcel.access$000(r5, Bundle.CREATOR));
            goto L28
        L25:
            if (r5.readInt() == 0) goto L27;
            r8 = true;
        L27:
            onVerticalScrollEvent(r8, (Bundle) _Parcel.access$000(r5, Bundle.CREATOR));
            goto L28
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
        DESCRIPTOR = "android$support$customtabs$IEngagementSignalsCallback".replace('$', '.');
    }

    void onGreatestScrollPercentageIncreased(int r3, Bundle r4) throws RemoteException;

    void onSessionEnded(boolean r3, Bundle r4) throws RemoteException;

    void onVerticalScrollEvent(boolean r3, Bundle r4) throws RemoteException;
}
