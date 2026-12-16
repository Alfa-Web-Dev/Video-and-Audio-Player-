package org.chromium.android_webview.js_sandbox.common;

import android.os.Binder;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.RemoteException;
import androidx.annotation.RestrictTo;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes7.dex */
@RestrictTo({RestrictTo.Scope.LIBRARY})
public interface IJsSandboxService extends IInterface {
    public static final String zp = null;

    public static class Default implements IJsSandboxService {
        @Override // android.os.IInterface
        public IBinder asBinder() {
            return null;
        }

        @Override // org.chromium.android_webview.js_sandbox.common.IJsSandboxService
        public IJsSandboxIsolate f(long r3) {
            return null;
        }

        @Override // org.chromium.android_webview.js_sandbox.common.IJsSandboxService
        public List getSupportedFeatures() {
            return null;
        }

        @Override // org.chromium.android_webview.js_sandbox.common.IJsSandboxService
        public IJsSandboxIsolate k() {
            return null;
        }

        @Override // org.chromium.android_webview.js_sandbox.common.IJsSandboxService
        public IJsSandboxIsolate o(long r3, IJsSandboxIsolateClient r4) {
            return null;
        }
    }

    public static abstract class Stub extends Binder implements IJsSandboxService {

        private static class Proxy implements IJsSandboxService {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            private IBinder f97576a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            private int f97577b;

            Proxy(IBinder r3) {
                this.f97577b = -1;
                this.f97576a = r3;
            }

            @Override // android.os.IInterface
            public IBinder asBinder() {
                return this.f97576a;
            }

            @Override // org.chromium.android_webview.js_sandbox.common.IJsSandboxService
            public IJsSandboxIsolate f(long r4) {
                Parcel r3 = Parcel.obtain();
                Parcel r5 = Parcel.obtain();
                r3.writeInterfaceToken(IJsSandboxService.zp);     // Catch: Throwable -> L8
                r3.writeLong(r4);     // Catch: Throwable -> L8
                if (this.f97576a.transact(3, r3, r5, 0) == false) goto L11;
                r5.readException();     // Catch: Throwable -> L8
                IJsSandboxIsolate r6 = IJsSandboxIsolate.Stub.N(r5.readStrongBinder());     // Catch: Throwable -> L8
                r5.recycle();
                r3.recycle();
                return r6;
            L11:
                throw new RemoteException("Method createIsolateWithMaxHeapSizeBytes is unimplemented.");     // Catch: Throwable -> L8
            L8:
                th = move-exception;
                r5.recycle();
                r3.recycle();
                throw th;
            }

            @Override // org.chromium.android_webview.js_sandbox.common.IJsSandboxService
            public List getSupportedFeatures() {
                Parcel r3 = Parcel.obtain();
                Parcel r4 = Parcel.obtain();
                r3.writeInterfaceToken(IJsSandboxService.zp);     // Catch: Throwable -> L8
                if (this.f97576a.transact(2, r3, r4, 0) == false) goto L11;
                r4.readException();     // Catch: Throwable -> L8
                ArrayList<String> r5 = r4.createStringArrayList();     // Catch: Throwable -> L8
                r4.recycle();
                r3.recycle();
                return r5;
            L11:
                throw new RemoteException("Method getSupportedFeatures is unimplemented.");     // Catch: Throwable -> L8
            L8:
                th = move-exception;
                r4.recycle();
                r3.recycle();
                throw th;
            }

            @Override // org.chromium.android_webview.js_sandbox.common.IJsSandboxService
            public IJsSandboxIsolate k() {
                Parcel r3 = Parcel.obtain();
                Parcel r4 = Parcel.obtain();
                r3.writeInterfaceToken(IJsSandboxService.zp);     // Catch: Throwable -> L8
                if (this.f97576a.transact(1, r3, r4, 0) == false) goto L11;
                r4.readException();     // Catch: Throwable -> L8
                IJsSandboxIsolate r5 = IJsSandboxIsolate.Stub.N(r4.readStrongBinder());     // Catch: Throwable -> L8
                r4.recycle();
                r3.recycle();
                return r5;
            L11:
                throw new RemoteException("Method createIsolate is unimplemented.");     // Catch: Throwable -> L8
            L8:
                th = move-exception;
                r4.recycle();
                r3.recycle();
                throw th;
            }

            @Override // org.chromium.android_webview.js_sandbox.common.IJsSandboxService
            public IJsSandboxIsolate o(long r4, IJsSandboxIsolateClient r6) {
                Parcel r3 = Parcel.obtain();
                Parcel r5 = Parcel.obtain();
                r3.writeInterfaceToken(IJsSandboxService.zp);     // Catch: Throwable -> L8
                r3.writeLong(r4);     // Catch: Throwable -> L8
                r3.writeStrongInterface(r6);     // Catch: Throwable -> L8
                if (this.f97576a.transact(4, r3, r5, 0) == false) goto L11;
                r5.readException();     // Catch: Throwable -> L8
                IJsSandboxIsolate r7 = IJsSandboxIsolate.Stub.N(r5.readStrongBinder());     // Catch: Throwable -> L8
                r5.recycle();
                r3.recycle();
                return r7;
            L11:
                throw new RemoteException("Method createIsolate2 is unimplemented.");     // Catch: Throwable -> L8
            L8:
                th = move-exception;
                r5.recycle();
                r3.recycle();
                throw th;
            }
        }

        public static IJsSandboxService N(IBinder r3) {
            if (r3 != null) goto L5;
            return null;
        L5:
            IInterface r4 = r3.queryLocalInterface(IJsSandboxService.zp);
            if (r4 == null) goto L12;
            if ((r4 instanceof IJsSandboxService) == false) goto L12;
            return (IJsSandboxService) r4;
        L12:
            return new Proxy(r3);
        }

        @Override // android.os.IInterface
        public IBinder asBinder() {
            return this;
        }

        @Override // android.os.Binder
        public boolean onTransact(int r5, Parcel r6, Parcel r7, int r8) {
            String r3 = IJsSandboxService.zp;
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
            if (r5 != 1) goto L15;
            IJsSandboxIsolate r9 = k();
            r7.writeNoException();
            r7.writeStrongInterface(r9);
        L26:
            return true;
        L15:
            if (r5 != 2) goto L17;
            List<String> r10 = getSupportedFeatures();
            r7.writeNoException();
            r7.writeStringList(r10);
            goto L26
        L17:
            if (r5 != 3) goto L19;
            IJsSandboxIsolate r11 = f(r6.readLong());
            r7.writeNoException();
            r7.writeStrongInterface(r11);
            goto L26
        L19:
            if (r5 != 4) goto L21;
            IJsSandboxIsolate r12 = o(r6.readLong(), IJsSandboxIsolateClient.Stub.asInterface(r6.readStrongBinder()));
            r7.writeNoException();
            r7.writeStrongInterface(r12);
            goto L26
        L21:
            return super.onTransact(r5, r6, r7, r8);
        }
    }

    static {
        zp = "org$chromium$android_webview$js_sandbox$common$IJsSandboxService".replace('$', '.');
    }

    IJsSandboxIsolate f(long r3);

    int getInterfaceVersion();

    List getSupportedFeatures();

    IJsSandboxIsolate k();

    IJsSandboxIsolate o(long r3, IJsSandboxIsolateClient r4);
}
