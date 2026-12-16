package ads_mobile_sdk;

import android.os.Binder;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.Process;
import android.os.StrictMode;

/* JADX INFO: loaded from: classes.dex */
public abstract class ft implements IInterface {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final IBinder f5012a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final String f5013b;

    public ft(IBinder r3, String r4) {
        this.f5012a = r3;
        this.f5013b = r4;
    }

    public final void a(int r3, Parcel r4, Parcel r5) {
        this.f5012a.transact(r3, r4, r5, 0);
        if ((this.f5012a instanceof Binder) == true) goto L5;
    L14:
        r5.readException();
        return;
    L5:
        if (Binder.getCallingPid() != Process.myPid()) goto L14;
        StrictMode.ThreadPolicy r6 = StrictMode.getThreadPolicy();
        StrictMode.setThreadPolicy(StrictMode.ThreadPolicy.LAX);     // Catch: Throwable -> L11
        r5.readException();     // Catch: Throwable -> L11
        StrictMode.setThreadPolicy(r6);
        return;
    L11:
        th = move-exception;
        StrictMode.setThreadPolicy(r6);
        throw th;
    }

    @Override // android.os.IInterface
    public final IBinder asBinder() {
        return this.f5012a;
    }

    public final Parcel a(Parcel r3, int r4) {
        Parcel r5 = Parcel.obtain();
        a(r4, r3, r5);     // Catch: Throwable -> L6 RuntimeException -> L8
        r3.recycle();
        return r5;
    L8:
        e = move-exception;
        r5.recycle();     // Catch: Throwable -> L6
        throw e;     // Catch: Throwable -> L6
    L6:
        th = move-exception;
        r3.recycle();
        throw th;
    }
}
