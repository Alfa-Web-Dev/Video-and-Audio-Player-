package ads_mobile_sdk;

import android.os.IBinder;
import android.os.IInterface;
import android.os.RemoteException;
import android.util.Log;
import java.util.Iterator;

/* JADX INFO: loaded from: classes.dex */
public final class mk3 extends ef3 {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ IBinder f10360b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ ok3 f10361c;

    public mk3(ok3 r3, IBinder r4) {
        this.f10361c = r3;
        this.f10360b = r4;
    }

    @Override // ads_mobile_sdk.ef3
    public final void a() {
        pk3 r3 = this.f10361c.f11739a;
        r3.f12443n = (IInterface) r3.f12438i.a(this.f10360b);
        pk3 r4 = this.f10361c.f11739a;
        r4.f12431b.a("linkToDeath", new Object[0]);
        r4.f12443n.asBinder().linkToDeath(r4.f12440k, 0);     // Catch: RemoteException -> L5
    L9:
        pk3 r5 = this.f10361c.f11739a;
        r5.f12436g = false;
        Iterator r6 = r5.f12433d.iterator();
    L11:
        if (r6.hasNext() == false) goto L13;
        ((Runnable) r6.next()).run();
        goto L11
    L13:
        this.f10361c.f11739a.f12433d.clear();
        return;
    L5:
        e = move-exception;
        bx1 r7 = r4.f12431b;
        Object[] r8 = new Object[0];
        r7.getClass();
        if (Log.isLoggable("PlayCore", 6) == false) goto L9;
        Log.e("PlayCore", bx1.a(r7.f1580a, "linkToDeath failed", r8), e);
        goto L9
    }
}
