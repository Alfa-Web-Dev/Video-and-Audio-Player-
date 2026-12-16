package com.google.android.finsky.externalreferrer;

import android.os.Bundle;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import com.google.android.a.a;
import com.google.android.a.b;
import com.google.android.a.c;

/* JADX INFO: loaded from: classes3.dex */
public interface IGetInstallReferrerService extends IInterface {

    public static abstract class Stub extends b implements IGetInstallReferrerService {

        public static class Proxy extends a implements IGetInstallReferrerService {
            Proxy(IBinder r3) {
                super(r3);
            }

            @Override // com.google.android.finsky.externalreferrer.IGetInstallReferrerService
            public final Bundle d(Bundle r3) {
                Parcel r4 = N();
                c.b(r4, r3);
                Parcel r5 = O(r4);
                Bundle r6 = (Bundle) c.a(r5, Bundle.CREATOR);
                r5.recycle();
                return r6;
            }
        }

        public static IGetInstallReferrerService O(IBinder r3) {
            if (r3 != null) goto L5;
            return null;
        L5:
            IInterface r4 = r3.queryLocalInterface("com.google.android.finsky.externalreferrer.IGetInstallReferrerService");
            if ((r4 instanceof IGetInstallReferrerService) == false) goto L10;
            return (IGetInstallReferrerService) r4;
        L10:
            return new Proxy(r3);
        }

        @Override // com.google.android.a.b
        protected final boolean N(int r3, Parcel r4, Parcel r5) {
            if (r3 != 1) goto L6;
            Bundle r6 = d((Bundle) c.a(r4, Bundle.CREATOR));
            r5.writeNoException();
            c.c(r5, r6);
            return true;
        L6:
            return false;
        }
    }

    Bundle d(Bundle r3);
}
