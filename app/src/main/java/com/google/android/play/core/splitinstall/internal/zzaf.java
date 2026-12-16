package com.google.android.play.core.splitinstall.internal;

import android.content.Context;
import android.content.Intent;
import android.content.ServiceConnection;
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
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.atomic.AtomicInteger;

/* JADX INFO: loaded from: classes4.dex */
public final class zzaf {

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private static final Map f34691o = null;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Context f34692a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final zzu f34693b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final String f34694c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final List f34695d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final Set f34696e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final Object f34697f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private boolean f34698g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final Intent f34699h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private final WeakReference f34700i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private final IBinder.DeathRecipient f34701j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private final AtomicInteger f34702k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private ServiceConnection f34703l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private IInterface f34704m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private final com.google.android.play.core.splitinstall.zzak f34705n;

    static {
        f34691o = new HashMap();
    }

    public zzaf(Context r3, zzu r4, String r5, Intent r6, com.google.android.play.core.splitinstall.zzak r7, zzaa r8) {
        this.f34695d = new ArrayList();
        this.f34696e = new HashSet();
        this.f34697f = new Object();
        this.f34701j = new zzx(this);
        this.f34702k = new AtomicInteger(0);
        this.f34692a = r3;
        this.f34693b = r4;
        this.f34694c = "SplitInstallService";
        this.f34699h = r6;
        this.f34705n = r7;
        this.f34700i = new WeakReference(null);
    }

    static /* bridge */ /* synthetic */ Context a(zzaf r3) {
        return r3.f34692a;
    }

    static /* bridge */ /* synthetic */ ServiceConnection b(zzaf r3) {
        return r3.f34703l;
    }

    static /* bridge */ /* synthetic */ IInterface d(zzaf r3) {
        return r3.f34704m;
    }

    static /* bridge */ /* synthetic */ zzu f(zzaf r3) {
        return r3.f34693b;
    }

    static /* bridge */ /* synthetic */ Object g(zzaf r3) {
        return r3.f34697f;
    }

    static /* bridge */ /* synthetic */ List h(zzaf r3) {
        return r3.f34695d;
    }

    static /* bridge */ /* synthetic */ AtomicInteger i(zzaf r3) {
        return r3.f34702k;
    }

    public static /* synthetic */ void j(zzaf r4) {
        r4.f34693b.d("reportBinderDeath", new Object[0]);
        zzaa r3 = (zzaa) r4.f34700i.get();
        if (r3 == null) goto L5;
        r4.f34693b.d("calling onBinderDied", new Object[0]);
        r3.zza();
    L10:
        Object r5 = r4.f34697f;
        monitor-enter(r5);
        r4.w();     // Catch: Throwable -> L15
        monitor-exit(r5);     // Catch: Throwable -> L15
        return;
    L15:
        th = move-exception;
        throw th;
    L5:
        r4.f34693b.d("%s : Binder has died.", new Object[]{r4.f34694c});
        Iterator r6 = r4.f34695d.iterator();
    L7:
        if (r6.hasNext() == false) goto L9;
        ((zzv) r6.next()).b(r4.v());
        goto L7
    L9:
        r4.f34695d.clear();
        goto L10
    }

    static /* bridge */ /* synthetic */ void k(zzaf r3, ServiceConnection r4) {
        r3.f34703l = null;
    }

    static /* bridge */ /* synthetic */ void l(zzaf r3, boolean r4) {
        r3.f34698g = false;
    }

    static /* bridge */ /* synthetic */ void m(zzaf r3, IInterface r4) {
        r3.f34704m = r4;
    }

    static /* bridge */ /* synthetic */ void n(final zzaf r3, final TaskCompletionSource r4) {
        r3.f34696e.add(r4);
        r4.getTask().addOnCompleteListener(new zzw(r3, r4));
    }

    static /* bridge */ /* synthetic */ void o(zzaf r3) {
        r3.w();
    }

    static /* bridge */ /* synthetic */ void p(zzaf r4, zzv r5) {
        if (r4.f34704m != null) goto L15;
        if (r4.f34698g == true) goto L15;
        r4.f34693b.d("Initiate binding to the service.", new Object[0]);
        r4.f34695d.add(r5);
        zzae r6 = new zzae(r4, null);
        r4.f34703l = r6;
        r4.f34698g = true;
        if (r4.f34692a.bindService(r4.f34699h, r6, 1) == true) goto L21;
        r4.f34693b.d("Failed to bind to the service.", new Object[0]);
        r4.f34698g = false;
        Iterator r7 = r4.f34695d.iterator();
    L10:
        if (r7.hasNext() == false) goto L12;
        ((zzv) r7.next()).b(new zzag());
        goto L10
    L12:
        r4.f34695d.clear();
        return;
    L21:
        return;
    L15:
        if (r4.f34698g == false) goto L18;
        r4.f34693b.d("Waiting to bind to the service.", new Object[0]);
        r4.f34695d.add(r5);
        return;
    L18:
        r5.run();
    }

    static /* bridge */ /* synthetic */ void q(zzaf r4) {
        r4.f34693b.d("linkToDeath", new Object[0]);
        r4.f34704m.asBinder().linkToDeath(r4.f34701j, 0);     // Catch: RemoteException -> L5
        return;
    L5:
        e = move-exception;
        r4.f34693b.c(e, "linkToDeath failed", new Object[0]);
    }

    static /* bridge */ /* synthetic */ void r(zzaf r4) {
        r4.f34693b.d("unlinkToDeath", new Object[0]);
        r4.f34704m.asBinder().unlinkToDeath(r4.f34701j, 0);
    }

    private final RemoteException v() {
        return new RemoteException(String.valueOf(this.f34694c).concat(" : Binder has died."));
    }

    private final void w() {
        Iterator r3 = this.f34696e.iterator();
    L4:
        if (r3.hasNext() == false) goto L6;
        ((TaskCompletionSource) r3.next()).trySetException(v());
        goto L4
    L6:
        this.f34696e.clear();
    }

    public final Handler c() {
        Map r3 = f34691o;
        monitor-enter(r3);
    L7:
        th = move-exception;
        throw th;
    L5:
        if (r3.containsKey(this.f34694c) == true) goto L9;
        HandlerThread r4 = new HandlerThread(this.f34694c, 10);     // Catch: Throwable -> L7
        r4.start();     // Catch: Throwable -> L7
        r3.put(this.f34694c, new Handler(r4.getLooper()));     // Catch: Throwable -> L7
    L9:
        Handler r5 = (Handler) r3.get(this.f34694c);     // Catch: Throwable -> L7
        monitor-exit(r3);     // Catch: Throwable -> L7
        return r5;
    }

    public final IInterface e() {
        return this.f34704m;
    }

    public final void s(zzv r3, TaskCompletionSource r4) {
        zzy r5 = new zzy(this, r3.a(), r4, r3);
        c().post(r5);
    }

    final /* synthetic */ void t(TaskCompletionSource r3, Task r4) {
        Object r5 = this.f34697f;
        monitor-enter(r5);
        this.f34696e.remove(r3);     // Catch: Throwable -> L7
        monitor-exit(r5);     // Catch: Throwable -> L7
        return;
    L7:
        th = move-exception;
        throw th;
    }

    public final void u(TaskCompletionSource r3) {
        Object r4 = this.f34697f;
        monitor-enter(r4);
        this.f34696e.remove(r3);     // Catch: Throwable -> L8
        monitor-exit(r4);     // Catch: Throwable -> L8
        zzz r5 = new zzz(this);
        c().post(r5);
        return;
    L8:
        th = move-exception;
        throw th;
    }
}
