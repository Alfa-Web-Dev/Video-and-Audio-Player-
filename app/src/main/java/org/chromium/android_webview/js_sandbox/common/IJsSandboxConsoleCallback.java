package org.chromium.android_webview.js_sandbox.common;

import android.os.Binder;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.RemoteException;
import androidx.annotation.RestrictTo;

/* JADX INFO: loaded from: classes7.dex */
@RestrictTo({RestrictTo.Scope.LIBRARY})
public interface IJsSandboxConsoleCallback extends IInterface {
    public static final String tp = null;

    public static class Default implements IJsSandboxConsoleCallback {
        @Override // android.os.IInterface
        public IBinder asBinder() {
            return null;
        }
    }

    public static abstract class Stub extends Binder implements IJsSandboxConsoleCallback {
        static final int TRANSACTION_consoleClear = 2;
        static final int TRANSACTION_consoleMessage = 1;
        static final int TRANSACTION_getInterfaceVersion = 16777215;

        private static class Proxy implements IJsSandboxConsoleCallback {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            private IBinder f97566a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            private int f97567b;

            Proxy(IBinder r3) {
                this.f97567b = -1;
                this.f97566a = r3;
            }

            @Override // android.os.IInterface
            public IBinder asBinder() {
                return this.f97566a;
            }
        }

        public Stub() {
            attachInterface(this, IJsSandboxConsoleCallback.tp);
        }

        public static IJsSandboxConsoleCallback asInterface(IBinder r3) {
            if (r3 != null) goto L5;
            return null;
        L5:
            IInterface r4 = r3.queryLocalInterface(IJsSandboxConsoleCallback.tp);
            if (r4 == null) goto L12;
            if ((r4 instanceof IJsSandboxConsoleCallback) == false) goto L12;
            return (IJsSandboxConsoleCallback) r4;
        L12:
            return new Proxy(r3);
        }

        @Override // android.os.IInterface
        public IBinder asBinder() {
            return this;
        }

        @Override // android.os.Binder
        public boolean onTransact(int r12, Parcel r13, Parcel r14, int r15) throws RemoteException {
            String r3 = IJsSandboxConsoleCallback.tp;
            if (r12 < 1) goto L7;
            if (r12 > 16777215) goto L7;
            r13.enforceInterface(r3);
        L7:
            if (r12 != 1598968902) goto L10;
            r14.writeString(r3);
            return true;
        L10:
            if (r12 != 16777215) goto L13;
            r14.writeNoException();
            r14.writeInt(getInterfaceVersion());
            return true;
        L13:
            if (r12 != 1) goto L15;
            consoleMessage(r13.readInt(), r13.readInt(), r13.readString(), r13.readString(), r13.readInt(), r13.readInt(), r13.readString());
            r14.writeNoException();
        L20:
            return true;
        L15:
            if (r12 != 2) goto L17;
            consoleClear(r13.readInt());
            r14.writeNoException();
            goto L20
        L17:
            return super.onTransact(r12, r13, r14, r15);
        }
    }

    static {
        tp = "org$chromium$android_webview$js_sandbox$common$IJsSandboxConsoleCallback".replace('$', '.');
    }

    void consoleClear(int r3);

    void consoleMessage(int r3, int r4, String r5, String r6, int r7, int r8, String r9);

    int getInterfaceVersion();
}
