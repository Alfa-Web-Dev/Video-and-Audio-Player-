package android.support.customtabs;

import android.net.Uri;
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
public interface ICustomTabsCallback extends IInterface {
    public static final String DESCRIPTOR = null;

    public static class Default implements ICustomTabsCallback {
        public Default() {
        }

        @Override // android.os.IInterface
        public IBinder asBinder() {
            return null;
        }

        @Override // android.support.customtabs.ICustomTabsCallback
        public void extraCallback(String r3, Bundle r4) throws RemoteException {
        }

        @Override // android.support.customtabs.ICustomTabsCallback
        public Bundle extraCallbackWithResult(String r3, Bundle r4) throws RemoteException {
            return null;
        }

        @Override // android.support.customtabs.ICustomTabsCallback
        public void onActivityLayout(int r3, int r4, int r5, int r6, int r7, Bundle r8) throws RemoteException {
        }

        @Override // android.support.customtabs.ICustomTabsCallback
        public void onActivityResized(int r3, int r4, Bundle r5) throws RemoteException {
        }

        @Override // android.support.customtabs.ICustomTabsCallback
        public void onMessageChannelReady(Bundle r3) throws RemoteException {
        }

        @Override // android.support.customtabs.ICustomTabsCallback
        public void onMinimized(Bundle r3) throws RemoteException {
        }

        @Override // android.support.customtabs.ICustomTabsCallback
        public void onNavigationEvent(int r3, Bundle r4) throws RemoteException {
        }

        @Override // android.support.customtabs.ICustomTabsCallback
        public void onPostMessage(String r3, Bundle r4) throws RemoteException {
        }

        @Override // android.support.customtabs.ICustomTabsCallback
        public void onRelationshipValidationResult(int r3, Uri r4, boolean r5, Bundle r6) throws RemoteException {
        }

        @Override // android.support.customtabs.ICustomTabsCallback
        public void onUnminimized(Bundle r3) throws RemoteException {
        }

        @Override // android.support.customtabs.ICustomTabsCallback
        public void onWarmupCompleted(Bundle r3) throws RemoteException {
        }
    }

    public static abstract class Stub extends Binder implements ICustomTabsCallback {
        static final int TRANSACTION_extraCallback = 3;
        static final int TRANSACTION_extraCallbackWithResult = 7;
        static final int TRANSACTION_onActivityLayout = 10;
        static final int TRANSACTION_onActivityResized = 8;
        static final int TRANSACTION_onMessageChannelReady = 4;
        static final int TRANSACTION_onMinimized = 11;
        static final int TRANSACTION_onNavigationEvent = 2;
        static final int TRANSACTION_onPostMessage = 5;
        static final int TRANSACTION_onRelationshipValidationResult = 6;
        static final int TRANSACTION_onUnminimized = 12;
        static final int TRANSACTION_onWarmupCompleted = 9;

        private static class Proxy implements ICustomTabsCallback {
            private IBinder mRemote;

            Proxy(IBinder r3) {
                this.mRemote = r3;
            }

            @Override // android.os.IInterface
            public IBinder asBinder() {
                return this.mRemote;
            }

            @Override // android.support.customtabs.ICustomTabsCallback
            public void extraCallback(String r4, Bundle r5) throws RemoteException {
                Parcel r3 = Parcel.obtain();
                r3.writeInterfaceToken(ICustomTabsCallback.DESCRIPTOR);     // Catch: Throwable -> L6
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

            @Override // android.support.customtabs.ICustomTabsCallback
            public Bundle extraCallbackWithResult(String r4, Bundle r5) throws RemoteException {
                Parcel r3 = Parcel.obtain();
                Parcel r6 = Parcel.obtain();
                r3.writeInterfaceToken(ICustomTabsCallback.DESCRIPTOR);     // Catch: Throwable -> L6
                r3.writeString(r4);     // Catch: Throwable -> L6
                _Parcel.access$100(r3, r5, 0);     // Catch: Throwable -> L6
                this.mRemote.transact(7, r3, r6, 0);     // Catch: Throwable -> L6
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

            public String getInterfaceDescriptor() {
                return ICustomTabsCallback.DESCRIPTOR;
            }

            @Override // android.support.customtabs.ICustomTabsCallback
            public void onActivityLayout(int r3, int r4, int r5, int r6, int r7, Bundle r8) throws RemoteException {
                Parcel r9 = Parcel.obtain();
                r9.writeInterfaceToken(ICustomTabsCallback.DESCRIPTOR);     // Catch: Throwable -> L6
                r9.writeInt(r3);     // Catch: Throwable -> L6
                r9.writeInt(r4);     // Catch: Throwable -> L6
                r9.writeInt(r5);     // Catch: Throwable -> L6
                r9.writeInt(r6);     // Catch: Throwable -> L6
                r9.writeInt(r7);     // Catch: Throwable -> L6
                _Parcel.access$100(r9, r8, 0);     // Catch: Throwable -> L6
                this.mRemote.transact(10, r9, null, 1);     // Catch: Throwable -> L6
                r9.recycle();
                return;
            L6:
                th = move-exception;
                r9.recycle();
                throw th;
            }

            @Override // android.support.customtabs.ICustomTabsCallback
            public void onActivityResized(int r3, int r4, Bundle r5) throws RemoteException {
                Parcel r6 = Parcel.obtain();
                r6.writeInterfaceToken(ICustomTabsCallback.DESCRIPTOR);     // Catch: Throwable -> L6
                r6.writeInt(r3);     // Catch: Throwable -> L6
                r6.writeInt(r4);     // Catch: Throwable -> L6
                _Parcel.access$100(r6, r5, 0);     // Catch: Throwable -> L6
                this.mRemote.transact(8, r6, null, 1);     // Catch: Throwable -> L6
                r6.recycle();
                return;
            L6:
                th = move-exception;
                r6.recycle();
                throw th;
            }

            @Override // android.support.customtabs.ICustomTabsCallback
            public void onMessageChannelReady(Bundle r5) throws RemoteException {
                Parcel r3 = Parcel.obtain();
                Parcel r4 = Parcel.obtain();
                r3.writeInterfaceToken(ICustomTabsCallback.DESCRIPTOR);     // Catch: Throwable -> L6
                _Parcel.access$100(r3, r5, 0);     // Catch: Throwable -> L6
                this.mRemote.transact(4, r3, r4, 0);     // Catch: Throwable -> L6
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

            @Override // android.support.customtabs.ICustomTabsCallback
            public void onMinimized(Bundle r5) throws RemoteException {
                Parcel r3 = Parcel.obtain();
                r3.writeInterfaceToken(ICustomTabsCallback.DESCRIPTOR);     // Catch: Throwable -> L6
                _Parcel.access$100(r3, r5, 0);     // Catch: Throwable -> L6
                this.mRemote.transact(11, r3, null, 1);     // Catch: Throwable -> L6
                r3.recycle();
                return;
            L6:
                th = move-exception;
                r3.recycle();
                throw th;
            }

            @Override // android.support.customtabs.ICustomTabsCallback
            public void onNavigationEvent(int r4, Bundle r5) throws RemoteException {
                Parcel r3 = Parcel.obtain();
                r3.writeInterfaceToken(ICustomTabsCallback.DESCRIPTOR);     // Catch: Throwable -> L6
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

            @Override // android.support.customtabs.ICustomTabsCallback
            public void onPostMessage(String r4, Bundle r5) throws RemoteException {
                Parcel r3 = Parcel.obtain();
                Parcel r6 = Parcel.obtain();
                r3.writeInterfaceToken(ICustomTabsCallback.DESCRIPTOR);     // Catch: Throwable -> L6
                r3.writeString(r4);     // Catch: Throwable -> L6
                _Parcel.access$100(r3, r5, 0);     // Catch: Throwable -> L6
                this.mRemote.transact(5, r3, r6, 0);     // Catch: Throwable -> L6
                r6.readException();     // Catch: Throwable -> L6
                r6.recycle();
                r3.recycle();
                return;
            L6:
                th = move-exception;
                r6.recycle();
                r3.recycle();
                throw th;
            }

            @Override // android.support.customtabs.ICustomTabsCallback
            public void onRelationshipValidationResult(int r3, Uri r4, boolean r5, Bundle r6) throws RemoteException {
                Parcel r7 = Parcel.obtain();
                r7.writeInterfaceToken(ICustomTabsCallback.DESCRIPTOR);     // Catch: Throwable -> L6
                r7.writeInt(r3);     // Catch: Throwable -> L6
                _Parcel.access$100(r7, r4, 0);     // Catch: Throwable -> L6
                r7.writeInt(r5 ? 1 : 0);     // Catch: Throwable -> L6
                _Parcel.access$100(r7, r6, 0);     // Catch: Throwable -> L6
                this.mRemote.transact(6, r7, null, 1);     // Catch: Throwable -> L6
                r7.recycle();
                return;
            L6:
                th = move-exception;
                r7.recycle();
                throw th;
            }

            @Override // android.support.customtabs.ICustomTabsCallback
            public void onUnminimized(Bundle r5) throws RemoteException {
                Parcel r3 = Parcel.obtain();
                r3.writeInterfaceToken(ICustomTabsCallback.DESCRIPTOR);     // Catch: Throwable -> L6
                _Parcel.access$100(r3, r5, 0);     // Catch: Throwable -> L6
                this.mRemote.transact(12, r3, null, 1);     // Catch: Throwable -> L6
                r3.recycle();
                return;
            L6:
                th = move-exception;
                r3.recycle();
                throw th;
            }

            @Override // android.support.customtabs.ICustomTabsCallback
            public void onWarmupCompleted(Bundle r5) throws RemoteException {
                Parcel r3 = Parcel.obtain();
                r3.writeInterfaceToken(ICustomTabsCallback.DESCRIPTOR);     // Catch: Throwable -> L6
                _Parcel.access$100(r3, r5, 0);     // Catch: Throwable -> L6
                this.mRemote.transact(9, r3, null, 1);     // Catch: Throwable -> L6
                r3.recycle();
                return;
            L6:
                th = move-exception;
                r3.recycle();
                throw th;
            }
        }

        public Stub() {
            attachInterface(this, ICustomTabsCallback.DESCRIPTOR);
        }

        public static ICustomTabsCallback asInterface(IBinder r3) {
            if (r3 != null) goto L5;
            return null;
        L5:
            IInterface r4 = r3.queryLocalInterface(ICustomTabsCallback.DESCRIPTOR);
            if (r4 == null) goto L12;
            if ((r4 instanceof ICustomTabsCallback) == false) goto L12;
            return (ICustomTabsCallback) r4;
        L12:
            return new Proxy(r3);
        }

        @Override // android.os.IInterface
        public IBinder asBinder() {
            return this;
        }

        @Override // android.os.Binder
        public boolean onTransact(int r10, Parcel r11, Parcel r12, int r13) throws RemoteException {
            String r3 = ICustomTabsCallback.DESCRIPTOR;
            if (r10 < 1) goto L8;
            if (r10 > 16777215) goto L8;
            r11.enforceInterface(r3);
        L8:
            if (r10 != 1598968902) goto L11;
            r12.writeString(r3);
            return true;
        L11:
            switch(r10) {
                case 2: goto L29;
                case 3: goto L28;
                case 4: goto L27;
                case 5: goto L26;
                case 6: goto L21;
                case 7: goto L20;
                case 8: goto L19;
                case 9: goto L18;
                case 10: goto L17;
                case 11: goto L16;
                case 12: goto L14;
                default: goto L13;
            };
        L14:
            onUnminimized((Bundle) _Parcel.access$000(r11, Bundle.CREATOR));
        L30:
            return true;
        L16:
            onMinimized((Bundle) _Parcel.access$000(r11, Bundle.CREATOR));
            goto L30
        L17:
            onActivityLayout(r11.readInt(), r11.readInt(), r11.readInt(), r11.readInt(), r11.readInt(), (Bundle) _Parcel.access$000(r11, Bundle.CREATOR));
            goto L30
        L18:
            onWarmupCompleted((Bundle) _Parcel.access$000(r11, Bundle.CREATOR));
            goto L30
        L19:
            onActivityResized(r11.readInt(), r11.readInt(), (Bundle) _Parcel.access$000(r11, Bundle.CREATOR));
            goto L30
        L20:
            Bundle r14 = extraCallbackWithResult(r11.readString(), (Bundle) _Parcel.access$000(r11, Bundle.CREATOR));
            r12.writeNoException();
            _Parcel.access$100(r12, r14, 1);
            goto L30
        L21:
            int r15 = r11.readInt();
            Uri r16 = (Uri) _Parcel.access$000(r11, Uri.CREATOR);
            if (r11.readInt() == 0) goto L24;
            boolean r17 = true;
        L25:
            onRelationshipValidationResult(r15, r16, r17, (Bundle) _Parcel.access$000(r11, Bundle.CREATOR));
            goto L30
        L24:
            r17 = false;
            goto L25
        L26:
            onPostMessage(r11.readString(), (Bundle) _Parcel.access$000(r11, Bundle.CREATOR));
            r12.writeNoException();
            goto L30
        L27:
            onMessageChannelReady((Bundle) _Parcel.access$000(r11, Bundle.CREATOR));
            r12.writeNoException();
            goto L30
        L28:
            extraCallback(r11.readString(), (Bundle) _Parcel.access$000(r11, Bundle.CREATOR));
            goto L30
        L29:
            onNavigationEvent(r11.readInt(), (Bundle) _Parcel.access$000(r11, Bundle.CREATOR));
            goto L30
        L13:
            return super.onTransact(r10, r11, r12, r13);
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
        DESCRIPTOR = "android$support$customtabs$ICustomTabsCallback".replace('$', '.');
    }

    void extraCallback(String r3, Bundle r4) throws RemoteException;

    Bundle extraCallbackWithResult(String r3, Bundle r4) throws RemoteException;

    void onActivityLayout(int r3, int r4, int r5, int r6, int r7, Bundle r8) throws RemoteException;

    void onActivityResized(int r3, int r4, Bundle r5) throws RemoteException;

    void onMessageChannelReady(Bundle r3) throws RemoteException;

    void onMinimized(Bundle r3) throws RemoteException;

    void onNavigationEvent(int r3, Bundle r4) throws RemoteException;

    void onPostMessage(String r3, Bundle r4) throws RemoteException;

    void onRelationshipValidationResult(int r3, Uri r4, boolean r5, Bundle r6) throws RemoteException;

    void onUnminimized(Bundle r3) throws RemoteException;

    void onWarmupCompleted(Bundle r3) throws RemoteException;
}
