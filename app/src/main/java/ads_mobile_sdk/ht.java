package ads_mobile_sdk;

import android.os.Binder;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;

/* JADX INFO: loaded from: classes.dex */
public abstract class ht extends Binder implements IInterface {
    public ht(String r3) {
        attachInterface(this, r3);
    }

    public abstract boolean a(int r3, Parcel r4, Parcel r5);

    @Override // android.os.IInterface
    public final IBinder asBinder() {
        return this;
    }

    @Override // android.os.Binder
    public final boolean onTransact(int r3, Parcel r4, Parcel r5, int r6) {
        if (r3 > 16777215) goto L5;
        r4.enforceInterface(getInterfaceDescriptor());
    L10:
        return a(r3, r4, r5);
    L5:
        if (super.onTransact(r3, r4, r5, r6) == false) goto L10;
        return true;
    }
}
