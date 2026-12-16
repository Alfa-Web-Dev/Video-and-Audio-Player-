package ads_mobile_sdk;

import android.os.Bundle;
import android.os.Parcel;
import android.os.RemoteException;
import android.util.Log;
import com.google.android.gms.tasks.TaskCompletionSource;
import java.util.ArrayList;

/* JADX INFO: loaded from: classes.dex */
public final class qy2 extends ef3 {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ qu2 f13412b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ TaskCompletionSource f13413c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ sy2 f13414d;

    public qy2(sy2 r3, TaskCompletionSource r4, qu2 r5, TaskCompletionSource r6) {
        this.f13414d = r3;
        this.f13412b = r5;
        this.f13413c = r6;
        super(r4);
    }

    @Override // ads_mobile_sdk.ef3
    public final void a() {
        sy2 r3 = this.f13414d;     // Catch: RemoteException -> L6
        mb1 r4 = (mb1) r3.f14952a.f12443n;     // Catch: RemoteException -> L6
        String r5 = r3.f14953b;     // Catch: RemoteException -> L6
        ArrayList r6 = sy2.a(this.f13412b);     // Catch: RemoteException -> L6
        Bundle r7 = new Bundle();     // Catch: RemoteException -> L6
        ry2 r8 = new ry2(this.f13414d);     // Catch: RemoteException -> L6
        kb1 r9 = (kb1) r4;     // Catch: RemoteException -> L6
        r9.getClass();     // Catch: RemoteException -> L6
        Parcel r10 = Parcel.obtain();     // Catch: RemoteException -> L6
        r10.writeInterfaceToken(r9.f5013b);     // Catch: RemoteException -> L6
        r10.writeString(r5);     // Catch: RemoteException -> L6
        r10.writeTypedList(r6);     // Catch: RemoteException -> L6
        int r11 = b00.f818a;     // Catch: RemoteException -> L6
        r10.writeInt(1);     // Catch: RemoteException -> L6
        r7.writeToParcel(r10, 0);     // Catch: RemoteException -> L6
        r10.writeStrongBinder(r8);     // Catch: RemoteException -> L6
        r9.f5012a.transact(1, r10, null, 1);     // Catch: Throwable -> L8
        r10.recycle();     // Catch: RemoteException -> L6
        return;
    L8:
        th = move-exception;
        r10.recycle();     // Catch: RemoteException -> L6
        throw th;     // Catch: RemoteException -> L6
    L6:
        e = move-exception;
        bx1 r12 = sy2.f14950c;
        Object[] r13 = {this.f13414d.f14953b};
        r12.getClass();
        if (Log.isLoggable("PlayCore", 6) == false) goto L14;
        Log.e("PlayCore", bx1.a(r12.f1580a, "prewarm(%s)", r13), e);
    L14:
        this.f13413c.trySetException(new RuntimeException(e));
    }
}
