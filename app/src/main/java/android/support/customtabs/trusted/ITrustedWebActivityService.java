package android.support.customtabs.trusted;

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
public interface ITrustedWebActivityService extends IInterface {
    public static final String DESCRIPTOR = null;

    public static class Default implements ITrustedWebActivityService {
        public Default() {
        }

        @Override // android.support.customtabs.trusted.ITrustedWebActivityService
        public Bundle areNotificationsEnabled(Bundle r3) throws RemoteException {
            return null;
        }

        @Override // android.os.IInterface
        public IBinder asBinder() {
            return null;
        }

        @Override // android.support.customtabs.trusted.ITrustedWebActivityService
        public void cancelNotification(Bundle r3) throws RemoteException {
        }

        @Override // android.support.customtabs.trusted.ITrustedWebActivityService
        public Bundle extraCommand(String r3, Bundle r4, IBinder r5) throws RemoteException {
            return null;
        }

        @Override // android.support.customtabs.trusted.ITrustedWebActivityService
        public Bundle getActiveNotifications() throws RemoteException {
            return null;
        }

        @Override // android.support.customtabs.trusted.ITrustedWebActivityService
        public Bundle getSmallIconBitmap() throws RemoteException {
            return null;
        }

        @Override // android.support.customtabs.trusted.ITrustedWebActivityService
        public int getSmallIconId() throws RemoteException {
            return 0;
        }

        @Override // android.support.customtabs.trusted.ITrustedWebActivityService
        public Bundle notifyNotificationWithChannel(Bundle r3) throws RemoteException {
            return null;
        }
    }

    public static abstract class Stub extends Binder implements ITrustedWebActivityService {
        static final int TRANSACTION_areNotificationsEnabled = 6;
        static final int TRANSACTION_cancelNotification = 3;
        static final int TRANSACTION_extraCommand = 9;
        static final int TRANSACTION_getActiveNotifications = 5;
        static final int TRANSACTION_getSmallIconBitmap = 7;
        static final int TRANSACTION_getSmallIconId = 4;
        static final int TRANSACTION_notifyNotificationWithChannel = 2;

        private static class Proxy implements ITrustedWebActivityService {
            private IBinder mRemote;

            Proxy(IBinder r3) {
                this.mRemote = r3;
            }

            @Override // android.support.customtabs.trusted.ITrustedWebActivityService
            public Bundle areNotificationsEnabled(Bundle r5) throws RemoteException {
                Parcel r3 = Parcel.obtain();
                Parcel r4 = Parcel.obtain();
                r3.writeInterfaceToken(ITrustedWebActivityService.DESCRIPTOR);     // Catch: Throwable -> L6
                _Parcel.access$100(r3, r5, 0);     // Catch: Throwable -> L6
                this.mRemote.transact(6, r3, r4, 0);     // Catch: Throwable -> L6
                r4.readException();     // Catch: Throwable -> L6
                Bundle r6 = (Bundle) _Parcel.access$000(r4, Bundle.CREATOR);     // Catch: Throwable -> L6
                r4.recycle();
                r3.recycle();
                return r6;
            L6:
                th = move-exception;
                r4.recycle();
                r3.recycle();
                throw th;
            }

            @Override // android.os.IInterface
            public IBinder asBinder() {
                return this.mRemote;
            }

            @Override // android.support.customtabs.trusted.ITrustedWebActivityService
            public void cancelNotification(Bundle r5) throws RemoteException {
                Parcel r3 = Parcel.obtain();
                Parcel r4 = Parcel.obtain();
                r3.writeInterfaceToken(ITrustedWebActivityService.DESCRIPTOR);     // Catch: Throwable -> L6
                _Parcel.access$100(r3, r5, 0);     // Catch: Throwable -> L6
                this.mRemote.transact(3, r3, r4, 0);     // Catch: Throwable -> L6
                r4.readException();     // Catch: Throwable -> L6
                r4.recycle();
                r3.recycle();
                return;
            L6:
                th = move-exception;
                r4.recycle();
                r3.recycle();
                throw th;
            }

            @Override // android.support.customtabs.trusted.ITrustedWebActivityService
            public Bundle extraCommand(String r4, Bundle r5, IBinder r6) throws RemoteException {
                Parcel r3 = Parcel.obtain();
                Parcel r7 = Parcel.obtain();
                r3.writeInterfaceToken(ITrustedWebActivityService.DESCRIPTOR);     // Catch: Throwable -> L6
                r3.writeString(r4);     // Catch: Throwable -> L6
                _Parcel.access$100(r3, r5, 0);     // Catch: Throwable -> L6
                r3.writeStrongBinder(r6);     // Catch: Throwable -> L6
                this.mRemote.transact(9, r3, r7, 0);     // Catch: Throwable -> L6
                r7.readException();     // Catch: Throwable -> L6
                Bundle r8 = (Bundle) _Parcel.access$000(r7, Bundle.CREATOR);     // Catch: Throwable -> L6
                r7.recycle();
                r3.recycle();
                return r8;
            L6:
                th = move-exception;
                r7.recycle();
                r3.recycle();
                throw th;
            }

            @Override // android.support.customtabs.trusted.ITrustedWebActivityService
            public Bundle getActiveNotifications() throws RemoteException {
                Parcel r3 = Parcel.obtain();
                Parcel r4 = Parcel.obtain();
                r3.writeInterfaceToken(ITrustedWebActivityService.DESCRIPTOR);     // Catch: Throwable -> L6
                this.mRemote.transact(5, r3, r4, 0);     // Catch: Throwable -> L6
                r4.readException();     // Catch: Throwable -> L6
                Bundle r5 = (Bundle) _Parcel.access$000(r4, Bundle.CREATOR);     // Catch: Throwable -> L6
                r4.recycle();
                r3.recycle();
                return r5;
            L6:
                th = move-exception;
                r4.recycle();
                r3.recycle();
                throw th;
            }

            public String getInterfaceDescriptor() {
                return ITrustedWebActivityService.DESCRIPTOR;
            }

            @Override // android.support.customtabs.trusted.ITrustedWebActivityService
            public Bundle getSmallIconBitmap() throws RemoteException {
                Parcel r3 = Parcel.obtain();
                Parcel r4 = Parcel.obtain();
                r3.writeInterfaceToken(ITrustedWebActivityService.DESCRIPTOR);     // Catch: Throwable -> L6
                this.mRemote.transact(7, r3, r4, 0);     // Catch: Throwable -> L6
                r4.readException();     // Catch: Throwable -> L6
                Bundle r5 = (Bundle) _Parcel.access$000(r4, Bundle.CREATOR);     // Catch: Throwable -> L6
                r4.recycle();
                r3.recycle();
                return r5;
            L6:
                th = move-exception;
                r4.recycle();
                r3.recycle();
                throw th;
            }

            @Override // android.support.customtabs.trusted.ITrustedWebActivityService
            public int getSmallIconId() throws RemoteException {
                Parcel r3 = Parcel.obtain();
                Parcel r4 = Parcel.obtain();
                r3.writeInterfaceToken(ITrustedWebActivityService.DESCRIPTOR);     // Catch: Throwable -> L6
                this.mRemote.transact(4, r3, r4, 0);     // Catch: Throwable -> L6
                r4.readException();     // Catch: Throwable -> L6
                int r5 = r4.readInt();     // Catch: Throwable -> L6
                r4.recycle();
                r3.recycle();
                return r5;
            L6:
                th = move-exception;
                r4.recycle();
                r3.recycle();
                throw th;
            }

            @Override // android.support.customtabs.trusted.ITrustedWebActivityService
            public Bundle notifyNotificationWithChannel(Bundle r5) throws RemoteException {
                Parcel r3 = Parcel.obtain();
                Parcel r4 = Parcel.obtain();
                r3.writeInterfaceToken(ITrustedWebActivityService.DESCRIPTOR);     // Catch: Throwable -> L6
                _Parcel.access$100(r3, r5, 0);     // Catch: Throwable -> L6
                this.mRemote.transact(2, r3, r4, 0);     // Catch: Throwable -> L6
                r4.readException();     // Catch: Throwable -> L6
                Bundle r6 = (Bundle) _Parcel.access$000(r4, Bundle.CREATOR);     // Catch: Throwable -> L6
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
            attachInterface(this, ITrustedWebActivityService.DESCRIPTOR);
        }

        public static ITrustedWebActivityService asInterface(IBinder r3) {
            if (r3 != null) goto L5;
            return null;
        L5:
            IInterface r4 = r3.queryLocalInterface(ITrustedWebActivityService.DESCRIPTOR);
            if (r4 == null) goto L12;
            if ((r4 instanceof ITrustedWebActivityService) == false) goto L12;
            return (ITrustedWebActivityService) r4;
        L12:
            return new Proxy(r3);
        }

        @Override // android.os.IInterface
        public IBinder asBinder() {
            return this;
        }

        @Override // android.os.Binder
        public boolean onTransact(int r4, Parcel r5, Parcel r6, int r7) throws RemoteException {
            String r3 = ITrustedWebActivityService.DESCRIPTOR;
            if (r4 < 1) goto L8;
            if (r4 > 16777215) goto L8;
            r5.enforceInterface(r3);
        L8:
            if (r4 != 1598968902) goto L11;
            r6.writeString(r3);
            return true;
        L11:
            switch(r4) {
                case 2: goto L20;
                case 3: goto L19;
                case 4: goto L18;
                case 5: goto L17;
                case 6: goto L16;
                case 7: goto L15;
                case 8: goto L13;
                case 9: goto L14;
                default: goto L13;
            };
        L14:
            Bundle r8 = extraCommand(r5.readString(), (Bundle) _Parcel.access$000(r5, Bundle.CREATOR), r5.readStrongBinder());
            r6.writeNoException();
            _Parcel.access$100(r6, r8, 1);
        L21:
            return true;
        L15:
            Bundle r9 = getSmallIconBitmap();
            r6.writeNoException();
            _Parcel.access$100(r6, r9, 1);
            goto L21
        L16:
            Bundle r10 = areNotificationsEnabled((Bundle) _Parcel.access$000(r5, Bundle.CREATOR));
            r6.writeNoException();
            _Parcel.access$100(r6, r10, 1);
            goto L21
        L17:
            Bundle r11 = getActiveNotifications();
            r6.writeNoException();
            _Parcel.access$100(r6, r11, 1);
            goto L21
        L18:
            int r12 = getSmallIconId();
            r6.writeNoException();
            r6.writeInt(r12);
            goto L21
        L19:
            cancelNotification((Bundle) _Parcel.access$000(r5, Bundle.CREATOR));
            r6.writeNoException();
            goto L21
        L20:
            Bundle r13 = notifyNotificationWithChannel((Bundle) _Parcel.access$000(r5, Bundle.CREATOR));
            r6.writeNoException();
            _Parcel.access$100(r6, r13, 1);
            goto L21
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
        DESCRIPTOR = "android$support$customtabs$trusted$ITrustedWebActivityService".replace('$', '.');
    }

    Bundle areNotificationsEnabled(Bundle r3) throws RemoteException;

    void cancelNotification(Bundle r3) throws RemoteException;

    Bundle extraCommand(String r3, Bundle r4, IBinder r5) throws RemoteException;

    Bundle getActiveNotifications() throws RemoteException;

    Bundle getSmallIconBitmap() throws RemoteException;

    int getSmallIconId() throws RemoteException;

    Bundle notifyNotificationWithChannel(Bundle r3) throws RemoteException;
}
