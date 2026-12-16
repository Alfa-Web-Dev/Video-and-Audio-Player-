package org.chromium.android_webview.js_sandbox.common;

import android.os.Binder;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.RemoteException;
import androidx.annotation.RestrictTo;

/* JADX INFO: loaded from: classes7.dex */
@RestrictTo({RestrictTo.Scope.LIBRARY})
public interface IJsSandboxIsolateClient extends IInterface {
    public static final String wp = null;

    public static class Default implements IJsSandboxIsolateClient {
        @Override // android.os.IInterface
        public IBinder asBinder() {
            return null;
        }
    }

    public static abstract class Stub extends Binder implements IJsSandboxIsolateClient {
        static final int TRANSACTION_getInterfaceVersion = 16777215;
        static final int TRANSACTION_onTerminated = 2;

        private static class Proxy implements IJsSandboxIsolateClient {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            private IBinder f97572a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            private int f97573b;

            Proxy(IBinder r3) {
                this.f97573b = -1;
                this.f97572a = r3;
            }

            @Override // android.os.IInterface
            public IBinder asBinder() {
                return this.f97572a;
            }
        }

        public Stub() {
            attachInterface(this, IJsSandboxIsolateClient.wp);
        }

        public static IJsSandboxIsolateClient asInterface(IBinder r3) {
            if (r3 != null) goto L5;
            return null;
        L5:
            IInterface r4 = r3.queryLocalInterface(IJsSandboxIsolateClient.wp);
            if (r4 == null) goto L12;
            if ((r4 instanceof IJsSandboxIsolateClient) == false) goto L12;
            return (IJsSandboxIsolateClient) r4;
        L12:
            return new Proxy(r3);
        }

        @Override // android.os.IInterface
        public IBinder asBinder() {
            return this;
        }

        @Override // android.os.Binder
        public boolean onTransact(int r5, Parcel r6, Parcel r7, int r8) throws RemoteException {
            String r3 = IJsSandboxIsolateClient.wp;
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
            onTerminated(r6.readInt(), r6.readString());
            r7.writeNoException();
            return true;
        L16:
            return super.onTransact(r5, r6, r7, r8);
        }
    }

    static {
        wp = "org$chromium$android_webview$js_sandbox$common$IJsSandboxIsolateClient".replace('$', '.');
    }

    int getInterfaceVersion();

    void onTerminated(int r3, String r4);
}
