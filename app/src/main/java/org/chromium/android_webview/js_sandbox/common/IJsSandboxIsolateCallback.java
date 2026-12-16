package org.chromium.android_webview.js_sandbox.common;

import android.os.Binder;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.RemoteException;
import androidx.annotation.RestrictTo;

/* JADX INFO: loaded from: classes7.dex */
@RestrictTo({RestrictTo.Scope.LIBRARY})
public interface IJsSandboxIsolateCallback extends IInterface {
    public static final String vp = null;

    public static class Default implements IJsSandboxIsolateCallback {
        @Override // android.os.IInterface
        public IBinder asBinder() {
            return null;
        }
    }

    public static abstract class Stub extends Binder implements IJsSandboxIsolateCallback {
        static final int TRANSACTION_getInterfaceVersion = 16777215;
        static final int TRANSACTION_reportError = 2;
        static final int TRANSACTION_reportResult = 1;

        private static class Proxy implements IJsSandboxIsolateCallback {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            private IBinder f97570a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            private int f97571b;

            Proxy(IBinder r3) {
                this.f97571b = -1;
                this.f97570a = r3;
            }

            @Override // android.os.IInterface
            public IBinder asBinder() {
                return this.f97570a;
            }
        }

        public Stub() {
            attachInterface(this, IJsSandboxIsolateCallback.vp);
        }

        public static IJsSandboxIsolateCallback asInterface(IBinder r3) {
            if (r3 != null) goto L5;
            return null;
        L5:
            IInterface r4 = r3.queryLocalInterface(IJsSandboxIsolateCallback.vp);
            if (r4 == null) goto L12;
            if ((r4 instanceof IJsSandboxIsolateCallback) == false) goto L12;
            return (IJsSandboxIsolateCallback) r4;
        L12:
            return new Proxy(r3);
        }

        @Override // android.os.IInterface
        public IBinder asBinder() {
            return this;
        }

        @Override // android.os.Binder
        public boolean onTransact(int r5, Parcel r6, Parcel r7, int r8) throws RemoteException {
            String r3 = IJsSandboxIsolateCallback.vp;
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
            reportResult(r6.readString());
        L20:
            return true;
        L15:
            if (r5 != 2) goto L17;
            reportError(r6.readInt(), r6.readString());
            goto L20
        L17:
            return super.onTransact(r5, r6, r7, r8);
        }
    }

    static {
        vp = "org$chromium$android_webview$js_sandbox$common$IJsSandboxIsolateCallback".replace('$', '.');
    }

    int getInterfaceVersion();

    void reportError(int r3, String r4);

    void reportResult(String r3);
}
