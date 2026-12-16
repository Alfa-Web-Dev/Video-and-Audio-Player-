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
public interface IJsSandboxIsolateSyncCallback extends IInterface {
    public static final String yp = null;

    public static class Default implements IJsSandboxIsolateSyncCallback {
        @Override // android.os.IInterface
        public IBinder asBinder() {
            return null;
        }
    }

    public static abstract class Stub extends Binder implements IJsSandboxIsolateSyncCallback {
        static final int TRANSACTION_getInterfaceVersion = 16777215;
        static final int TRANSACTION_reportErrorWithFd = 4;
        static final int TRANSACTION_reportResultWithFd = 3;

        private static class Proxy implements IJsSandboxIsolateSyncCallback {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            private IBinder f97574a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            private int f97575b;

            Proxy(IBinder r3) {
                this.f97575b = -1;
                this.f97574a = r3;
            }

            @Override // android.os.IInterface
            public IBinder asBinder() {
                return this.f97574a;
            }
        }

        public Stub() {
            attachInterface(this, IJsSandboxIsolateSyncCallback.yp);
        }

        public static IJsSandboxIsolateSyncCallback asInterface(IBinder r3) {
            if (r3 != null) goto L5;
            return null;
        L5:
            IInterface r4 = r3.queryLocalInterface(IJsSandboxIsolateSyncCallback.yp);
            if (r4 == null) goto L12;
            if ((r4 instanceof IJsSandboxIsolateSyncCallback) == false) goto L12;
            return (IJsSandboxIsolateSyncCallback) r4;
        L12:
            return new Proxy(r3);
        }

        @Override // android.os.IInterface
        public IBinder asBinder() {
            return this;
        }

        @Override // android.os.Binder
        public boolean onTransact(int r5, Parcel r6, Parcel r7, int r8) throws RemoteException {
            String r3 = IJsSandboxIsolateSyncCallback.yp;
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
            if (r5 != 3) goto L16;
            reportResultWithFd((AssetFileDescriptor) r6.readTypedObject(AssetFileDescriptor.CREATOR));
            r7.writeNoException();
        L21:
            return true;
        L16:
            if (r5 != 4) goto L18;
            reportErrorWithFd(r6.readInt(), (AssetFileDescriptor) r6.readTypedObject(AssetFileDescriptor.CREATOR));
            r7.writeNoException();
            goto L21
        L18:
            return super.onTransact(r5, r6, r7, r8);
        }
    }

    static {
        yp = "org$chromium$android_webview$js_sandbox$common$IJsSandboxIsolateSyncCallback".replace('$', '.');
    }

    int getInterfaceVersion();

    void reportErrorWithFd(int r3, AssetFileDescriptor r4);

    void reportResultWithFd(AssetFileDescriptor r3);
}
