package android.support.v4.app;

import android.app.Notification;
import android.os.Binder;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.Parcelable;
import android.os.RemoteException;
import androidx.annotation.RestrictTo;

/* JADX INFO: loaded from: classes.dex */
@RestrictTo({RestrictTo.Scope.LIBRARY})
public interface INotificationSideChannel extends IInterface {
    public static final String DESCRIPTOR = null;

    public static class Default implements INotificationSideChannel {
        public Default() {
        }

        @Override // android.os.IInterface
        public IBinder asBinder() {
            return null;
        }

        @Override // android.support.v4.app.INotificationSideChannel
        public void cancel(String r3, int r4, String r5) throws RemoteException {
        }

        @Override // android.support.v4.app.INotificationSideChannel
        public void cancelAll(String r3) throws RemoteException {
        }

        @Override // android.support.v4.app.INotificationSideChannel
        public void notify(String r3, int r4, String r5, Notification r6) throws RemoteException {
        }
    }

    public static abstract class Stub extends Binder implements INotificationSideChannel {
        static final int TRANSACTION_cancel = 2;
        static final int TRANSACTION_cancelAll = 3;
        static final int TRANSACTION_notify = 1;

        private static class Proxy implements INotificationSideChannel {
            private IBinder mRemote;

            Proxy(IBinder r3) {
                this.mRemote = r3;
            }

            @Override // android.os.IInterface
            public IBinder asBinder() {
                return this.mRemote;
            }

            @Override // android.support.v4.app.INotificationSideChannel
            public void cancel(String r3, int r4, String r5) throws RemoteException {
                Parcel r6 = Parcel.obtain();
                r6.writeInterfaceToken(INotificationSideChannel.DESCRIPTOR);     // Catch: Throwable -> L6
                r6.writeString(r3);     // Catch: Throwable -> L6
                r6.writeInt(r4);     // Catch: Throwable -> L6
                r6.writeString(r5);     // Catch: Throwable -> L6
                this.mRemote.transact(2, r6, null, 1);     // Catch: Throwable -> L6
                r6.recycle();
                return;
            L6:
                th = move-exception;
                r6.recycle();
                throw th;
            }

            @Override // android.support.v4.app.INotificationSideChannel
            public void cancelAll(String r5) throws RemoteException {
                Parcel r3 = Parcel.obtain();
                r3.writeInterfaceToken(INotificationSideChannel.DESCRIPTOR);     // Catch: Throwable -> L6
                r3.writeString(r5);     // Catch: Throwable -> L6
                this.mRemote.transact(3, r3, null, 1);     // Catch: Throwable -> L6
                r3.recycle();
                return;
            L6:
                th = move-exception;
                r3.recycle();
                throw th;
            }

            public String getInterfaceDescriptor() {
                return INotificationSideChannel.DESCRIPTOR;
            }

            @Override // android.support.v4.app.INotificationSideChannel
            public void notify(String r3, int r4, String r5, Notification r6) throws RemoteException {
                Parcel r7 = Parcel.obtain();
                r7.writeInterfaceToken(INotificationSideChannel.DESCRIPTOR);     // Catch: Throwable -> L6
                r7.writeString(r3);     // Catch: Throwable -> L6
                r7.writeInt(r4);     // Catch: Throwable -> L6
                r7.writeString(r5);     // Catch: Throwable -> L6
                _Parcel.access$100(r7, r6, 0);     // Catch: Throwable -> L6
                this.mRemote.transact(1, r7, null, 1);     // Catch: Throwable -> L6
                r7.recycle();
                return;
            L6:
                th = move-exception;
                r7.recycle();
                throw th;
            }
        }

        public Stub() {
            attachInterface(this, INotificationSideChannel.DESCRIPTOR);
        }

        public static INotificationSideChannel asInterface(IBinder r3) {
            if (r3 != null) goto L5;
            return null;
        L5:
            IInterface r4 = r3.queryLocalInterface(INotificationSideChannel.DESCRIPTOR);
            if (r4 == null) goto L12;
            if ((r4 instanceof INotificationSideChannel) == false) goto L12;
            return (INotificationSideChannel) r4;
        L12:
            return new Proxy(r3);
        }

        @Override // android.os.IInterface
        public IBinder asBinder() {
            return this;
        }

        @Override // android.os.Binder
        public boolean onTransact(int r4, Parcel r5, Parcel r6, int r7) throws RemoteException {
            String r3 = INotificationSideChannel.DESCRIPTOR;
            if (r4 < 1) goto L8;
            if (r4 > 16777215) goto L8;
            r5.enforceInterface(r3);
        L8:
            if (r4 != 1598968902) goto L11;
            r6.writeString(r3);
            return true;
        L11:
            if (r4 != 1) goto L13;
            notify(r5.readString(), r5.readInt(), r5.readString(), (Notification) _Parcel.access$000(r5, Notification.CREATOR));
        L21:
            return true;
        L13:
            if (r4 != 2) goto L15;
            cancel(r5.readString(), r5.readInt(), r5.readString());
            goto L21
        L15:
            if (r4 != 3) goto L17;
            cancelAll(r5.readString());
            goto L21
        L17:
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
        DESCRIPTOR = "android$support$v4$app$INotificationSideChannel".replace('$', '.');
    }

    void cancel(String r3, int r4, String r5) throws RemoteException;

    void cancelAll(String r3) throws RemoteException;

    void notify(String r3, int r4, String r5, Notification r6) throws RemoteException;
}
