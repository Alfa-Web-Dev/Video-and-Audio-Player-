package org.chromium.android_webview.js_sandbox.common;

import android.content.res.AssetFileDescriptor;
import android.os.Binder;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.RemoteException;
import androidx.annotation.RestrictTo;

/* JADX INFO: loaded from: classes7.dex */
@RestrictTo({RestrictTo.Scope.LIBRARY})
public interface IMessagePort extends IInterface {
    public static final String Ap = null;

    public static class Default implements IMessagePort {
        @Override // android.os.IInterface
        public IBinder asBinder() {
            return null;
        }

        @Override // org.chromium.android_webview.js_sandbox.common.IMessagePort
        public void close() {
        }

        @Override // org.chromium.android_webview.js_sandbox.common.IMessagePort
        public void sendArrayBuffer(byte[] r3) {
        }

        @Override // org.chromium.android_webview.js_sandbox.common.IMessagePort
        public void sendArrayBufferOverFd(AssetFileDescriptor r3) {
        }

        @Override // org.chromium.android_webview.js_sandbox.common.IMessagePort
        public void sendString(String r3) {
        }

        @Override // org.chromium.android_webview.js_sandbox.common.IMessagePort
        public void sendStringOverFd(AssetFileDescriptor r3) {
        }
    }

    public static abstract class Stub extends Binder implements IMessagePort {
        static final int TRANSACTION_close = 6;
        static final int TRANSACTION_getInterfaceVersion = 16777215;
        static final int TRANSACTION_sendArrayBuffer = 4;
        static final int TRANSACTION_sendArrayBufferOverFd = 5;
        static final int TRANSACTION_sendString = 2;
        static final int TRANSACTION_sendStringOverFd = 3;

        private static class Proxy implements IMessagePort {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            private IBinder f97578a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            private int f97579b;

            Proxy(IBinder r3) {
                this.f97579b = -1;
                this.f97578a = r3;
            }

            @Override // android.os.IInterface
            public IBinder asBinder() {
                return this.f97578a;
            }

            @Override // org.chromium.android_webview.js_sandbox.common.IMessagePort
            public void close() {
                Parcel r3 = Parcel.obtain();
                Parcel r4 = Parcel.obtain();
                r3.writeInterfaceToken(IMessagePort.Ap);     // Catch: Throwable -> L8
                if (this.f97578a.transact(6, r3, r4, 0) == false) goto L11;
                r4.readException();     // Catch: Throwable -> L8
                r4.recycle();
                r3.recycle();
                return;
            L11:
                throw new RemoteException("Method close is unimplemented.");     // Catch: Throwable -> L8
            L8:
                th = move-exception;
                r4.recycle();
                r3.recycle();
                throw th;
            }

            @Override // org.chromium.android_webview.js_sandbox.common.IMessagePort
            public void sendArrayBuffer(byte[] r5) {
                Parcel r3 = Parcel.obtain();
                Parcel r4 = Parcel.obtain();
                r3.writeInterfaceToken(IMessagePort.Ap);     // Catch: Throwable -> L8
                r3.writeByteArray(r5);     // Catch: Throwable -> L8
                if (this.f97578a.transact(4, r3, r4, 0) == false) goto L11;
                r4.readException();     // Catch: Throwable -> L8
                r4.recycle();
                r3.recycle();
                return;
            L11:
                throw new RemoteException("Method sendArrayBuffer is unimplemented.");     // Catch: Throwable -> L8
            L8:
                th = move-exception;
                r4.recycle();
                r3.recycle();
                throw th;
            }

            @Override // org.chromium.android_webview.js_sandbox.common.IMessagePort
            public void sendArrayBufferOverFd(AssetFileDescriptor r5) {
                Parcel r3 = Parcel.obtain();
                Parcel r4 = Parcel.obtain();
                r3.writeInterfaceToken(IMessagePort.Ap);     // Catch: Throwable -> L8
                r3.writeTypedObject(r5, 0);     // Catch: Throwable -> L8
                if (this.f97578a.transact(5, r3, r4, 0) == false) goto L11;
                r4.readException();     // Catch: Throwable -> L8
                r4.recycle();
                r3.recycle();
                return;
            L11:
                throw new RemoteException("Method sendArrayBufferOverFd is unimplemented.");     // Catch: Throwable -> L8
            L8:
                th = move-exception;
                r4.recycle();
                r3.recycle();
                throw th;
            }

            @Override // org.chromium.android_webview.js_sandbox.common.IMessagePort
            public void sendString(String r5) {
                Parcel r3 = Parcel.obtain();
                Parcel r4 = Parcel.obtain();
                r3.writeInterfaceToken(IMessagePort.Ap);     // Catch: Throwable -> L8
                r3.writeString(r5);     // Catch: Throwable -> L8
                if (this.f97578a.transact(2, r3, r4, 0) == false) goto L11;
                r4.readException();     // Catch: Throwable -> L8
                r4.recycle();
                r3.recycle();
                return;
            L11:
                throw new RemoteException("Method sendString is unimplemented.");     // Catch: Throwable -> L8
            L8:
                th = move-exception;
                r4.recycle();
                r3.recycle();
                throw th;
            }

            @Override // org.chromium.android_webview.js_sandbox.common.IMessagePort
            public void sendStringOverFd(AssetFileDescriptor r5) {
                Parcel r3 = Parcel.obtain();
                Parcel r4 = Parcel.obtain();
                r3.writeInterfaceToken(IMessagePort.Ap);     // Catch: Throwable -> L8
                r3.writeTypedObject(r5, 0);     // Catch: Throwable -> L8
                if (this.f97578a.transact(3, r3, r4, 0) == false) goto L11;
                r4.readException();     // Catch: Throwable -> L8
                r4.recycle();
                r3.recycle();
                return;
            L11:
                throw new RemoteException("Method sendStringOverFd is unimplemented.");     // Catch: Throwable -> L8
            L8:
                th = move-exception;
                r4.recycle();
                r3.recycle();
                throw th;
            }
        }

        public Stub() {
            attachInterface(this, IMessagePort.Ap);
        }

        public static IMessagePort asInterface(IBinder r3) {
            if (r3 != null) goto L5;
            return null;
        L5:
            IInterface r4 = r3.queryLocalInterface(IMessagePort.Ap);
            if (r4 == null) goto L12;
            if ((r4 instanceof IMessagePort) == false) goto L12;
            return (IMessagePort) r4;
        L12:
            return new Proxy(r3);
        }

        @Override // android.os.IInterface
        public IBinder asBinder() {
            return this;
        }

        @Override // android.os.Binder
        public boolean onTransact(int r5, Parcel r6, Parcel r7, int r8) throws RemoteException {
            String r3 = IMessagePort.Ap;
            if (r5 < 1) goto L7;
            if (r5 > 16777215) goto L7;
            r6.enforceInterface(r3);
        L7:
            if (r5 != 1598968902) goto L10;
            r7.writeString(r3);
            return true;
        L10:
            if (r5 != 16777215) goto L14;
            r7.writeNoException();
            r7.writeInt(getInterfaceVersion());
            return true;
        L14:
            if (r5 != 2) goto L16;
            sendString(r6.readString());
            r7.writeNoException();
        L30:
            return true;
        L16:
            if (r5 != 3) goto L18;
            sendStringOverFd((AssetFileDescriptor) r6.readTypedObject(AssetFileDescriptor.CREATOR));
            r7.writeNoException();
            goto L30
        L18:
            if (r5 != 4) goto L20;
            sendArrayBuffer(r6.createByteArray());
            r7.writeNoException();
            goto L30
        L20:
            if (r5 != 5) goto L22;
            sendArrayBufferOverFd((AssetFileDescriptor) r6.readTypedObject(AssetFileDescriptor.CREATOR));
            r7.writeNoException();
            goto L30
        L22:
            if (r5 != 6) goto L24;
            close();
            r7.writeNoException();
            goto L30
        L24:
            return super.onTransact(r5, r6, r7, r8);
        }
    }

    static {
        Ap = "org$chromium$android_webview$js_sandbox$common$IMessagePort".replace('$', '.');
    }

    void close();

    int getInterfaceVersion();

    void sendArrayBuffer(byte[] r3);

    void sendArrayBufferOverFd(AssetFileDescriptor r3);

    void sendString(String r3);

    void sendStringOverFd(AssetFileDescriptor r3);
}
