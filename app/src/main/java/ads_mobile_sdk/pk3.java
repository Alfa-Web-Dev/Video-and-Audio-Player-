package ads_mobile_sdk;

import android.content.Context;
import android.content.Intent;
import android.os.Handler;
import android.os.HandlerThread;
import android.os.IBinder;
import android.os.IInterface;
import android.os.RemoteException;
import com.google.android.gms.tasks.Task;
import com.google.android.gms.tasks.TaskCompletionSource;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.concurrent.atomic.AtomicInteger;

/* JADX INFO: loaded from: classes.dex */
public final class pk3 {

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public static final HashMap f12429o = null;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Context f12430a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final bx1 f12431b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final String f12432c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final ArrayList f12433d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final HashSet f12434e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final Object f12435f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public boolean f12436g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final Intent f12437h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final lk3 f12438i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final WeakReference f12439j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final IBinder.DeathRecipient f12440k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final AtomicInteger f12441l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public ok3 f12442m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public IInterface f12443n;

    static {
        f12429o = new HashMap();
    }

    public pk3(Context r7, bx1 r8, Intent r9, lk3 r10) {
        this(r7, r8, r9, r10, 0);
    }

    public final void a(final TaskCompletionSource r3) {
        this.f12434e.add(r3);
        r3.getTask().addOnCompleteListener(new sk4(this, r3));
    }

    public final void b(ef3 r5) {
        HashMap r3 = f12429o;
        monitor-enter(r3);
    L7:
        th = move-exception;
        throw th;
    L5:
        if (r3.containsKey(this.f12432c) == true) goto L9;
        HandlerThread r4 = new HandlerThread(this.f12432c, 10);     // Catch: Throwable -> L7
        r4.start();     // Catch: Throwable -> L7
        r3.put(this.f12432c, new Handler(r4.getLooper()));     // Catch: Throwable -> L7
    L9:
        Handler r6 = (Handler) r3.get(this.f12432c);     // Catch: Throwable -> L7
        monitor-exit(r3);     // Catch: Throwable -> L7
        r6.post(r5);
    }

    public pk3(Context r3, bx1 r4, Intent r5, lk3 r6, int r7) {
        this.f12433d = new ArrayList();
        this.f12434e = new HashSet();
        this.f12435f = new Object();
        this.f12440k = new tk4(this);
        this.f12441l = new AtomicInteger(0);
        this.f12430a = r3;
        this.f12431b = r4;
        this.f12432c = "PrewarmService";
        this.f12437h = r5;
        this.f12438i = r6;
        this.f12439j = new WeakReference(null);
    }

    public final void a(ef3 r5) {
        if (this.f12443n != null) goto L17;
        if (this.f12436g == true) goto L17;
        this.f12431b.a("Initiate binding to the service.", new Object[0]);
        this.f12433d.add(r5);
        ok3 r6 = new ok3(this);
        this.f12442m = r6;
        this.f12436g = true;
        if (this.f12430a.bindService(this.f12437h, r6, 1) == true) goto L27;
        this.f12431b.a("Failed to bind to the service.", new Object[0]);
        this.f12436g = false;
        Iterator r7 = this.f12433d.iterator();
    L10:
        if (r7.hasNext() == false) goto L14;
        ef3 r3 = (ef3) r7.next();
        qk3 r4 = new qk3();
        TaskCompletionSource r8 = r3.f3681a;
        if (r8 == null) goto L10;
        r8.trySetException(r4);
        goto L10
    L14:
        this.f12433d.clear();
        return;
    L27:
        return;
    L17:
        if (this.f12436g == false) goto L20;
        this.f12431b.a("Waiting to bind to the service.", new Object[0]);
        this.f12433d.add(r5);
        return;
    L20:
        r5.run();
    }

    public final /* synthetic */ void a(TaskCompletionSource r3, Task r4) {
        Object r5 = this.f12435f;
        monitor-enter(r5);
        this.f12434e.remove(r3);     // Catch: Throwable -> L7
        monitor-exit(r5);     // Catch: Throwable -> L7
        return;
    L7:
        th = move-exception;
        throw th;
    }

    public final void a() {
        this.f12431b.a("reportBinderDeath", new Object[0]);
        if (this.f12439j.get() != null) goto L24;
        this.f12431b.a("%s : Binder has died.", new Object[]{this.f12432c});
        Iterator r3 = this.f12433d.iterator();
    L6:
        if (r3.hasNext() == false) goto L10;
        ef3 r4 = (ef3) r3.next();
        RemoteException r5 = new RemoteException(this.f12432c + " : Binder has died.");
        TaskCompletionSource r6 = r4.f3681a;
        if (r6 == null) goto L6;
        r6.trySetException(r5);
        goto L6
    L10:
        this.f12433d.clear();
        Object r7 = this.f12435f;
        monitor-enter(r7);
        Iterator r8 = this.f12434e.iterator();     // Catch: Throwable -> L16
    L14:
        if (r8.hasNext() == false) goto L18;
        ((TaskCompletionSource) r8.next()).trySetException(new RemoteException(this.f12432c + " : Binder has died."));     // Catch: Throwable -> L16
        goto L14
    L18:
        this.f12434e.clear();     // Catch: Throwable -> L16
        monitor-exit(r7);     // Catch: Throwable -> L16
        return;
    L16:
        th = move-exception;
        throw th;
    L24:
        throw new ClassCastException();
    }
}
