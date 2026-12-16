package ads_mobile_sdk;

import android.os.RemoteException;
import com.google.android.gms.tasks.TaskCompletionSource;
import java.util.Iterator;

/* JADX INFO: loaded from: classes.dex */
public final class kk3 extends ef3 {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ pk3 f8706b;

    public kk3(pk3 r3) {
        this.f8706b = r3;
    }

    @Override // ads_mobile_sdk.ef3
    public final void a() {
        Object r3 = this.f8706b.f12435f;
        monitor-enter(r3);
    L11:
        th = move-exception;
        throw th;
    L5:
        if (this.f8706b.f12441l.get() > 0) goto L7;
    L13:
        pk3 r4 = this.f8706b;     // Catch: Throwable -> L11
        if (r4.f12443n == null) goto L16;
        r4.f12431b.a("Unbind from service.", new Object[0]);     // Catch: Throwable -> L11
        pk3 r5 = this.f8706b;     // Catch: Throwable -> L11
        r5.f12430a.unbindService(r5.f12442m);     // Catch: Throwable -> L11
        pk3 r6 = this.f8706b;     // Catch: Throwable -> L11
        r6.f12436g = false;     // Catch: Throwable -> L11
        r6.f12443n = null;     // Catch: Throwable -> L11
        r6.f12442m = null;     // Catch: Throwable -> L11
    L16:
        pk3 r7 = this.f8706b;     // Catch: Throwable -> L11
        Iterator r8 = r7.f12434e.iterator();     // Catch: Throwable -> L11
    L18:
        if (r8.hasNext() == false) goto L20;
        ((TaskCompletionSource) r8.next()).trySetException(new RemoteException(r7.f12432c + " : Binder has died."));     // Catch: Throwable -> L11
        goto L18
    L20:
        r7.f12434e.clear();     // Catch: Throwable -> L11
        monitor-exit(r3);     // Catch: Throwable -> L11
        return;
    L7:
        if (this.f8706b.f12441l.decrementAndGet() <= 0) goto L13;
        this.f8706b.f12431b.a("Leaving the connection open for other ongoing calls.", new Object[0]);     // Catch: Throwable -> L11
        monitor-exit(r3);     // Catch: Throwable -> L11
    }
}
