package com.google.android.gms.common.api.internal;

import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.RemoteException;
import androidx.annotation.NonNull;
import com.google.android.gms.common.api.Status;

/* JADX INFO: loaded from: classes3.dex */
public interface IStatusCallback extends IInterface {

    public static abstract class Stub extends com.google.android.gms.internal.base.zab implements IStatusCallback {
        public Stub() {
            super("com.google.android.gms.common.api.internal.IStatusCallback");
        }

        @NonNull
        public static IStatusCallback asInterface(@NonNull IBinder r3) {
            if (r3 != null) goto L5;
            return null;
        L5:
            IInterface r4 = r3.queryLocalInterface("com.google.android.gms.common.api.internal.IStatusCallback");
            if ((r4 instanceof IStatusCallback) == false) goto L10;
            return (IStatusCallback) r4;
        L10:
            return new zabt(r3);
        }

        @Override // com.google.android.gms.internal.base.zab
        protected final boolean zaa(int r3, @NonNull Parcel r4, @NonNull Parcel r5, int r6) throws RemoteException {
            if (r3 != 1) goto L6;
            Status r7 = (Status) com.google.android.gms.internal.base.zac.zaa(r4, Status.CREATOR);
            com.google.android.gms.internal.base.zac.zad(r4);
            onResult(r7);
            return true;
        L6:
            return false;
        }
    }

    void onResult(@NonNull Status r3) throws RemoteException;
}
