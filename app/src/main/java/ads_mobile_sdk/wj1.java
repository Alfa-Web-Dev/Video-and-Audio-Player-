package ads_mobile_sdk;

import android.content.Context;
import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
import android.os.RemoteException;
import androidx.core.os.BuildCompat;

/* JADX INFO: loaded from: classes.dex */
public final class wj1 extends uj1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f17720a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Context f17721b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final String f17722c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public jb1 f17723d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public vj1 f17724e;

    public wj1(Context r3) {
        this.f17720a = 0;
        this.f17721b = r3.getApplicationContext();
        this.f17722c = a(r3);
    }

    public final c73 a() {
        if (this.f17720a != 2) goto L19;
        if (this.f17723d == null) goto L19;
        if (this.f17724e == null) goto L19;
        Bundle r3 = new Bundle();
        r3.putString("package_name", this.f17722c);
        hb1 r4 = (hb1) this.f17723d;     // Catch: RemoteException -> L15
        r4.getClass();     // Catch: RemoteException -> L15
        Parcel r5 = Parcel.obtain();     // Catch: RemoteException -> L15
        r5.writeInterfaceToken(r4.f5013b);     // Catch: RemoteException -> L15
        int r6 = b00.f818a;     // Catch: RemoteException -> L15
        r5.writeInt(1);     // Catch: RemoteException -> L15
        r3.writeToParcel(r5, 0);     // Catch: RemoteException -> L15
        Parcel r7 = r4.a(r5, 1);     // Catch: RemoteException -> L15
        Parcelable.Creator r8 = Bundle.CREATOR;     // Catch: RemoteException -> L15
        if (r7.readInt() != 0) goto L12;
        Parcelable r9 = null;
    L13:
        r7.recycle();     // Catch: RemoteException -> L15
        return new c73((Bundle) r9);
    L12:
        r9 = (Parcelable) r8.createFromParcel(r7);     // Catch: RemoteException -> L15
    L15:
        e = move-exception;
        zj1.b("RemoteException getting install referrer information");
        this.f17720a = 0;
        throw e;
    L19:
        throw new IllegalStateException("Service not connected. Please start a connection before using the service.");
    }

    public static String a(Context r3) {
        if (BuildCompat.isAtLeastU() == false) goto L13;
        if (in4.a(34) < 8) goto L13;
        if (qn4.a() == false) goto L11;
        return tn4.a(sn4.a(r3.getSystemService(rn4.a())));
    L11:
        return r3.getPackageName();
    L13:
        return r3.getPackageName();
    }
}
