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
public interface IJsSandboxIsolate extends IInterface {
    public static final String up = null;

    public static class Default implements IJsSandboxIsolate {
        @Override // org.chromium.android_webview.js_sandbox.common.IJsSandboxIsolate
        public void G(String r3, IJsSandboxIsolateCallback r4) {
        }

        @Override // org.chromium.android_webview.js_sandbox.common.IJsSandboxIsolate
        public boolean I(String r3, AssetFileDescriptor r4) {
            return false;
        }

        @Override // org.chromium.android_webview.js_sandbox.common.IJsSandboxIsolate
        public void L(IJsSandboxConsoleCallback r3) {
        }

        @Override // android.os.IInterface
        public IBinder asBinder() {
            return null;
        }

        @Override // org.chromium.android_webview.js_sandbox.common.IJsSandboxIsolate
        public void close() {
        }

        @Override // org.chromium.android_webview.js_sandbox.common.IJsSandboxIsolate
        public IMessagePort i(String r3, IMessagePort r4) {
            return null;
        }

        @Override // org.chromium.android_webview.js_sandbox.common.IJsSandboxIsolate
        public void r(AssetFileDescriptor r3, IJsSandboxIsolateSyncCallback r4) {
        }
    }

    public static abstract class Stub extends Binder implements IJsSandboxIsolate {

        private static class Proxy implements IJsSandboxIsolate {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            private IBinder f97568a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            private int f97569b;

            Proxy(IBinder r3) {
                this.f97569b = -1;
                this.f97568a = r3;
            }

            @Override // org.chromium.android_webview.js_sandbox.common.IJsSandboxIsolate
            public void G(String r4, IJsSandboxIsolateCallback r5) {
                Parcel r3 = Parcel.obtain();
                Parcel r6 = Parcel.obtain();
                r3.writeInterfaceToken(IJsSandboxIsolate.up);     // Catch: Throwable -> L8
                r3.writeString(r4);     // Catch: Throwable -> L8
                r3.writeStrongInterface(r5);     // Catch: Throwable -> L8
                if (this.f97568a.transact(1, r3, r6, 0) == false) goto L11;
                r6.readException();     // Catch: Throwable -> L8
                r6.recycle();
                r3.recycle();
                return;
            L11:
                throw new RemoteException("Method evaluateJavascript is unimplemented.");     // Catch: Throwable -> L8
            L8:
                th = move-exception;
                r6.recycle();
                r3.recycle();
                throw th;
            }

            @Override // org.chromium.android_webview.js_sandbox.common.IJsSandboxIsolate
            public boolean I(String r4, AssetFileDescriptor r5) {
                Parcel r3 = Parcel.obtain();
                Parcel r6 = Parcel.obtain();
                r3.writeInterfaceToken(IJsSandboxIsolate.up);     // Catch: Throwable -> L10
                r3.writeString(r4);     // Catch: Throwable -> L10
                boolean r7 = false;
                r3.writeTypedObject(r5, 0);     // Catch: Throwable -> L10
                if (this.f97568a.transact(3, r3, r6, 0) == false) goto L13;
                r6.readException();     // Catch: Throwable -> L10
                if (r6.readInt() == 0) goto L8;
                r7 = true;
            L8:
                r6.recycle();
                r3.recycle();
                return r7;
            L13:
                throw new RemoteException("Method provideNamedData is unimplemented.");     // Catch: Throwable -> L10
            L10:
                th = move-exception;
                r6.recycle();
                r3.recycle();
                throw th;
            }

            @Override // org.chromium.android_webview.js_sandbox.common.IJsSandboxIsolate
            public void L(IJsSandboxConsoleCallback r5) {
                Parcel r3 = Parcel.obtain();
                Parcel r4 = Parcel.obtain();
                r3.writeInterfaceToken(IJsSandboxIsolate.up);     // Catch: Throwable -> L8
                r3.writeStrongInterface(r5);     // Catch: Throwable -> L8
                if (this.f97568a.transact(5, r3, r4, 0) == false) goto L11;
                r4.readException();     // Catch: Throwable -> L8
                r4.recycle();
                r3.recycle();
                return;
            L11:
                throw new RemoteException("Method setConsoleCallback is unimplemented.");     // Catch: Throwable -> L8
            L8:
                th = move-exception;
                r4.recycle();
                r3.recycle();
                throw th;
            }

            @Override // android.os.IInterface
            public IBinder asBinder() {
                return this.f97568a;
            }

            @Override // org.chromium.android_webview.js_sandbox.common.IJsSandboxIsolate
            public void close() {
                Parcel r3 = Parcel.obtain();
                Parcel r4 = Parcel.obtain();
                r3.writeInterfaceToken(IJsSandboxIsolate.up);     // Catch: Throwable -> L8
                if (this.f97568a.transact(2, r3, r4, 0) == false) goto L11;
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

            @Override // org.chromium.android_webview.js_sandbox.common.IJsSandboxIsolate
            public IMessagePort i(String r4, IMessagePort r5) {
                Parcel r3 = Parcel.obtain();
                Parcel r6 = Parcel.obtain();
                r3.writeInterfaceToken(IJsSandboxIsolate.up);     // Catch: Throwable -> L8
                r3.writeString(r4);     // Catch: Throwable -> L8
                r3.writeStrongInterface(r5);     // Catch: Throwable -> L8
                if (this.f97568a.transact(6, r3, r6, 0) == false) goto L11;
                r6.readException();     // Catch: Throwable -> L8
                IMessagePort r7 = IMessagePort.Stub.asInterface(r6.readStrongBinder());     // Catch: Throwable -> L8
                r6.recycle();
                r3.recycle();
                return r7;
            L11:
                throw new RemoteException("Method provideMessagePort is unimplemented.");     // Catch: Throwable -> L8
            L8:
                th = move-exception;
                r6.recycle();
                r3.recycle();
                throw th;
            }

            @Override // org.chromium.android_webview.js_sandbox.common.IJsSandboxIsolate
            public void r(AssetFileDescriptor r4, IJsSandboxIsolateSyncCallback r5) {
                Parcel r3 = Parcel.obtain();
                Parcel r6 = Parcel.obtain();
                r3.writeInterfaceToken(IJsSandboxIsolate.up);     // Catch: Throwable -> L8
                r3.writeTypedObject(r4, 0);     // Catch: Throwable -> L8
                r3.writeStrongInterface(r5);     // Catch: Throwable -> L8
                if (this.f97568a.transact(4, r3, r6, 0) == false) goto L11;
                r6.readException();     // Catch: Throwable -> L8
                r6.recycle();
                r3.recycle();
                return;
            L11:
                throw new RemoteException("Method evaluateJavascriptWithFd is unimplemented.");     // Catch: Throwable -> L8
            L8:
                th = move-exception;
                r6.recycle();
                r3.recycle();
                throw th;
            }
        }

        public static IJsSandboxIsolate N(IBinder r3) {
            if (r3 != null) goto L5;
            return null;
        L5:
            IInterface r4 = r3.queryLocalInterface(IJsSandboxIsolate.up);
            if (r4 == null) goto L12;
            if ((r4 instanceof IJsSandboxIsolate) == false) goto L12;
            return (IJsSandboxIsolate) r4;
        L12:
            return new Proxy(r3);
        }

        @Override // android.os.IInterface
        public IBinder asBinder() {
            return this;
        }

        @Override // android.os.Binder
        public boolean onTransact(int r5, Parcel r6, Parcel r7, int r8) {
            String r3 = IJsSandboxIsolate.up;
            if (r5 < 1) goto L7;
            if (r5 > 16777215) goto L7;
            r6.enforceInterface(r3);
        L7:
            if (r5 != 1598968902) goto L10;
            r7.writeString(r3);
            return true;
        L10:
            if (r5 != 16777215) goto L13;
            r7.writeNoException();
            r7.writeInt(getInterfaceVersion());
            return true;
        L13:
            switch(r5) {
                case 1: goto L21;
                case 2: goto L20;
                case 3: goto L19;
                case 4: goto L18;
                case 5: goto L17;
                case 6: goto L16;
                default: goto L15;
            };
        L16:
            IMessagePort r9 = i(r6.readString(), IMessagePort.Stub.asInterface(r6.readStrongBinder()));
            r7.writeNoException();
            r7.writeStrongInterface(r9);
        L22:
            return true;
        L17:
            L(IJsSandboxConsoleCallback.Stub.asInterface(r6.readStrongBinder()));
            r7.writeNoException();
            goto L22
        L18:
            r((AssetFileDescriptor) r6.readTypedObject(AssetFileDescriptor.CREATOR), IJsSandboxIsolateSyncCallback.Stub.asInterface(r6.readStrongBinder()));
            r7.writeNoException();
            goto L22
        L19:
            boolean r10 = I(r6.readString(), (AssetFileDescriptor) r6.readTypedObject(AssetFileDescriptor.CREATOR));
            r7.writeNoException();
            r7.writeInt(r10 ? 1 : 0);
            goto L22
        L20:
            close();
            r7.writeNoException();
            goto L22
        L21:
            G(r6.readString(), IJsSandboxIsolateCallback.Stub.asInterface(r6.readStrongBinder()));
            r7.writeNoException();
            goto L22
        L15:
            return super.onTransact(r5, r6, r7, r8);
        }
    }

    static {
        up = "org$chromium$android_webview$js_sandbox$common$IJsSandboxIsolate".replace('$', '.');
    }

    void G(String r3, IJsSandboxIsolateCallback r4);

    boolean I(String r3, AssetFileDescriptor r4);

    void L(IJsSandboxConsoleCallback r3);

    void close();

    int getInterfaceVersion();

    IMessagePort i(String r3, IMessagePort r4);

    void r(AssetFileDescriptor r3, IJsSandboxIsolateSyncCallback r4);
}
