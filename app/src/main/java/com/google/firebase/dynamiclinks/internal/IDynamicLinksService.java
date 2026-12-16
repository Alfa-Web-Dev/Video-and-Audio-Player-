package com.google.firebase.dynamiclinks.internal;

import android.os.Binder;
import android.os.Bundle;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;

/* JADX INFO: loaded from: classes4.dex */
public interface IDynamicLinksService extends IInterface {

    public static abstract class Stub extends Binder implements IDynamicLinksService {

        private static class Proxy implements IDynamicLinksService {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            private IBinder f43794a;

            Proxy(IBinder r3) {
                this.f43794a = r3;
            }

            @Override // com.google.firebase.dynamiclinks.internal.IDynamicLinksService
            public void B(IDynamicLinksCallbacks r4, String r5) {
                Parcel r3 = Parcel.obtain();
                Parcel r6 = Parcel.obtain();
                r3.writeInterfaceToken("com.google.firebase.dynamiclinks.internal.IDynamicLinksService");     // Catch: Throwable -> L6
                if (r4 == null) goto L8;
                IBinder r7 = r4.asBinder();     // Catch: Throwable -> L6
            L9:
                r3.writeStrongBinder(r7);     // Catch: Throwable -> L6
                r3.writeString(r5);     // Catch: Throwable -> L6
                this.f43794a.transact(1, r3, r6, 0);     // Catch: Throwable -> L6
                r6.readException();     // Catch: Throwable -> L6
                r6.recycle();
                r3.recycle();
                return;
            L8:
                r7 = null;
            L6:
                th = move-exception;
                r6.recycle();
                r3.recycle();
                throw th;
            }

            @Override // android.os.IInterface
            public IBinder asBinder() {
                return this.f43794a;
            }

            @Override // com.google.firebase.dynamiclinks.internal.IDynamicLinksService
            public void q(IDynamicLinksCallbacks r4, Bundle r5) {
                Parcel r3 = Parcel.obtain();
                Parcel r6 = Parcel.obtain();
                r3.writeInterfaceToken("com.google.firebase.dynamiclinks.internal.IDynamicLinksService");     // Catch: Throwable -> L6
                if (r4 == null) goto L8;
                IBinder r7 = r4.asBinder();     // Catch: Throwable -> L6
            L9:
                r3.writeStrongBinder(r7);     // Catch: Throwable -> L6
                if (r5 == null) goto L12;
                r3.writeInt(1);     // Catch: Throwable -> L6
                r5.writeToParcel(r3, 0);     // Catch: Throwable -> L6
            L13:
                this.f43794a.transact(2, r3, r6, 0);     // Catch: Throwable -> L6
                r6.readException();     // Catch: Throwable -> L6
                r6.recycle();
                r3.recycle();
                return;
            L12:
                r3.writeInt(0);     // Catch: Throwable -> L6
                goto L13
            L8:
                r7 = null;
            L6:
                th = move-exception;
                r6.recycle();
                r3.recycle();
                throw th;
            }
        }

        public static IDynamicLinksService N(IBinder r3) {
            if (r3 != null) goto L5;
            return null;
        L5:
            IInterface r4 = r3.queryLocalInterface("com.google.firebase.dynamiclinks.internal.IDynamicLinksService");
            if (r4 == null) goto L12;
            if ((r4 instanceof IDynamicLinksService) == false) goto L12;
            return (IDynamicLinksService) r4;
        L12:
            return new Proxy(r3);
        }

        @Override // android.os.IInterface
        public IBinder asBinder() {
            return this;
        }

        @Override // android.os.Binder
        public boolean onTransact(int r4, Parcel r5, Parcel r6, int r7) {
            if (r4 != 1) goto L5;
            r5.enforceInterface("com.google.firebase.dynamiclinks.internal.IDynamicLinksService");
            B(IDynamicLinksCallbacks.Stub.N(r5.readStrongBinder()), r5.readString());
            r6.writeNoException();
            return true;
        L5:
            if (r4 != 2) goto L7;
            r5.enforceInterface("com.google.firebase.dynamiclinks.internal.IDynamicLinksService");
            IDynamicLinksCallbacks r8 = IDynamicLinksCallbacks.Stub.N(r5.readStrongBinder());
            if (r5.readInt() == 0) goto L15;
            Bundle r9 = (Bundle) Bundle.CREATOR.createFromParcel(r5);
        L16:
            q(r8, r9);
            r6.writeNoException();
            return true;
        L15:
            r9 = null;
            goto L16
        L7:
            if (r4 != 1598968902) goto L9;
            r6.writeString("com.google.firebase.dynamiclinks.internal.IDynamicLinksService");
            return true;
        L9:
            return super.onTransact(r4, r5, r6, r7);
        }
    }

    void B(IDynamicLinksCallbacks r3, String r4);

    void q(IDynamicLinksCallbacks r3, Bundle r4);
}
