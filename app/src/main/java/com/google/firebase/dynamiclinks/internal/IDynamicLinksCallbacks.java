package com.google.firebase.dynamiclinks.internal;

import android.os.Binder;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import com.google.android.gms.common.api.Status;

/* JADX INFO: loaded from: classes4.dex */
public interface IDynamicLinksCallbacks extends IInterface {

    public static abstract class Stub extends Binder implements IDynamicLinksCallbacks {

        private static class Proxy implements IDynamicLinksCallbacks {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            private IBinder f43793a;

            Proxy(IBinder r3) {
                this.f43793a = r3;
            }

            @Override // android.os.IInterface
            public IBinder asBinder() {
                return this.f43793a;
            }
        }

        public Stub() {
            attachInterface(this, "com.google.firebase.dynamiclinks.internal.IDynamicLinksCallbacks");
        }

        public static IDynamicLinksCallbacks N(IBinder r3) {
            if (r3 != null) goto L5;
            return null;
        L5:
            IInterface r4 = r3.queryLocalInterface("com.google.firebase.dynamiclinks.internal.IDynamicLinksCallbacks");
            if (r4 == null) goto L12;
            if ((r4 instanceof IDynamicLinksCallbacks) == false) goto L12;
            return (IDynamicLinksCallbacks) r4;
        L12:
            return new Proxy(r3);
        }

        @Override // android.os.IInterface
        public IBinder asBinder() {
            return this;
        }

        @Override // android.os.Binder
        public boolean onTransact(int r5, Parcel r6, Parcel r7, int r8) {
            DynamicLinkData r3 = null;
            ShortDynamicLinkImpl r4 = null;
            if (r5 != 1) goto L5;
            r6.enforceInterface("com.google.firebase.dynamiclinks.internal.IDynamicLinksCallbacks");
            if (r6.readInt() == 0) goto L24;
            Status r9 = Status.CREATOR.createFromParcel(r6);
        L26:
            if (r6.readInt() == 0) goto L28;
            r3 = DynamicLinkData.CREATOR.createFromParcel(r6);
        L28:
            A(r9, r3);
            return true;
        L24:
            r9 = null;
            goto L26
        L5:
            if (r5 != 2) goto L7;
            r6.enforceInterface("com.google.firebase.dynamiclinks.internal.IDynamicLinksCallbacks");
            if (r6.readInt() == 0) goto L15;
            Status r10 = Status.CREATOR.createFromParcel(r6);
        L17:
            if (r6.readInt() == 0) goto L19;
            r4 = ShortDynamicLinkImpl.CREATOR.createFromParcel(r6);
        L19:
            F(r10, r4);
            return true;
        L15:
            r10 = null;
            goto L17
        L7:
            if (r5 != 1598968902) goto L9;
            r7.writeString("com.google.firebase.dynamiclinks.internal.IDynamicLinksCallbacks");
            return true;
        L9:
            return super.onTransact(r5, r6, r7, r8);
        }
    }

    void A(Status r3, DynamicLinkData r4);

    void F(Status r3, ShortDynamicLinkImpl r4);
}
