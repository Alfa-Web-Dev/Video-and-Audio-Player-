package com.google.android.play.core.appupdate.internal;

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
public final class zzx {

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private static final Map f34228o = null;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Context f34229a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final zzm f34230b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final String f34231c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final List f34232d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final Set f34233e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final Object f34234f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private boolean f34235g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final Intent f34236h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private final WeakReference f34237i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private final IBinder.DeathRecipient f34238j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private final AtomicInteger f34239k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private ServiceConnection f34240l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private IInterface f34241m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private final com.google.android.play.core.appupdate.zzl f34242n;

    static {
        f34228o = new HashMap();
    }

    public zzx(Context r3, zzm r4, String r5, Intent r6, com.google.android.play.core.appupdate.zzl r7, zzs r8) {
        this.f34232d = new ArrayList();
        this.f34233e = new HashSet();
        this.f34234f = new Object();
        this.f34238j = new zzp(this);
        this.f34239k = new AtomicInteger(0);
        this.f34229a = r3;
        this.f34230b = r4;
        this.f34231c = "AppUpdateService";
        this.f34236h = r6;
        this.f34242n = r7;
        this.f34237i = new WeakReference(null);
    }

    static /* bridge */ /* synthetic */ Context a(zzx r3) {
        return r3.f34229a;
    }

    static /* bridge */ /* synthetic */ ServiceConnection b(zzx r3) {
        return r3.f34240l;
    }

    static /* bridge */ /* synthetic */ IInterface d(zzx r3) {
        return r3.f34241m;
    }

    static /* bridge */ /* synthetic */ zzm f(zzx r3) {
        return r3.f34230b;
    }

    static /* bridge */ /* synthetic */ Object g(zzx r3) {
        return r3.f34234f;
    }

    static /* bridge */ /* synthetic */ List h(zzx r3) {
        return r3.f34232d;
    }

    static /* bridge */ /* synthetic */ AtomicInteger i(zzx r3) {
        return r3.f34239k;
    }

    public static /* synthetic */ void j(zzx r4) {
        r4.f34230b.d("reportBinderDeath", new Object[0]);
        zzs r3 = (zzs) r4.f34237i.get();
        if (r3 == null) goto L5;
        r4.f34230b.d("calling onBinderDied", new Object[0]);
        r3.zza();
    L10:
        Object r5 = r4.f34234f;
        monitor-enter(r5);
        r4.w();     // Catch: Throwable -> L15
        monitor-exit(r5);     // Catch: Throwable -> L15
        return;
    L15:
        th = move-exception;
        throw th;
    L5:
        r4.f34230b.d("%s : Binder has died.", new Object[]{r4.f34231c});
        Iterator r6 = r4.f34232d.iterator();
    L7:
        if (r6.hasNext() == false) goto L9;
        ((zzn) r6.next()).c(r4.v());
        goto L7
    L9:
        r4.f34232d.clear();
        goto L10
    }

    static /* bridge */ /* synthetic */ void k(zzx r3, ServiceConnection r4) {
        r3.f34240l = null;
    }

    static /* bridge */ /* synthetic */ void l(zzx r3, boolean r4) {
        r3.f34235g = false;
    }

    static /* bridge */ /* synthetic */ void m(zzx r3, IInterface r4) {
        r3.f34241m = r4;
    }

    static /* bridge */ /* synthetic */ void n(final zzx r3, final TaskCompletionSource r4) {
        r3.f34233e.add(r4);
        r4.getTask().addOnCompleteListener(new zzo(r3, r4));
    }

    static /* bridge */ /* synthetic */ void o(zzx r3) {
        r3.w();
    }

    static /* bridge */ /* synthetic */ void p(zzx r4, zzn r5) {
        if (r4.f34241m != null) goto L15;
        if (r4.f34235g == true) goto L15;
        r4.f34230b.d("Initiate binding to the service.", new Object[0]);
        r4.f34232d.add(r5);
        zzw r6 = new zzw(r4, null);
        r4.f34240l = r6;
        r4.f34235g = true;
        if (r4.f34229a.bindService(r4.f34236h, r6, 1) == true) goto L21;
        r4.f34230b.d("Failed to bind to the service.", new Object[0]);
        r4.f34235g = false;
        Iterator r7 = r4.f34232d.iterator();
    L10:
        if (r7.hasNext() == false) goto L12;
        ((zzn) r7.next()).c(new zzy());
        goto L10
    L12:
        r4.f34232d.clear();
        return;
    L21:
        return;
    L15:
        if (r4.f34235g == false) goto L18;
        r4.f34230b.d("Waiting to bind to the service.", new Object[0]);
        r4.f34232d.add(r5);
        return;
    L18:
        r5.run();
    }

    static /* bridge */ /* synthetic */ void q(zzx r4) {
        r4.f34230b.d("linkToDeath", new Object[0]);
        r4.f34241m.asBinder().linkToDeath(r4.f34238j, 0);     // Catch: RemoteException -> L5
        return;
    L5:
        e = move-exception;
        r4.f34230b.c(e, "linkToDeath failed", new Object[0]);
    }

    static /* bridge */ /* synthetic */ void r(zzx r4) {
        r4.f34230b.d("unlinkToDeath", new Object[0]);
        r4.f34241m.asBinder().unlinkToDeath(r4.f34238j, 0);
    }

    private final RemoteException v() {
        return new RemoteException(String.valueOf(this.f34231c).concat(" : Binder has died."));
    }

    private final void w() {
        Iterator r3 = this.f34233e.iterator();
    L4:
        if (r3.hasNext() == false) goto L6;
        ((TaskCompletionSource) r3.next()).trySetException(v());
        goto L4
    L6:
        this.f34233e.clear();
    }

    public final Handler c() {
        Map r3 = f34228o;
        monitor-enter(r3);
    L7:
        th = move-exception;
        throw th;
    L5:
        if (r3.containsKey(this.f34231c) == true) goto L9;
        HandlerThread r4 = new HandlerThread(this.f34231c, 10);     // Catch: Throwable -> L7
        r4.start();     // Catch: Throwable -> L7
        r3.put(this.f34231c, new Handler(r4.getLooper()));     // Catch: Throwable -> L7
    L9:
        Handler r5 = (Handler) r3.get(this.f34231c);     // Catch: Throwable -> L7
        monitor-exit(r3);     // Catch: Throwable -> L7
        return r5;
    }

    public final IInterface e() {
        return this.f34241m;
    }

    public final void s(zzn r3, TaskCompletionSource r4) {
        zzq r5 = new zzq(this, r3.b(), r4, r3);
        c().post(r5);
    }

    final /* synthetic */ void t(TaskCompletionSource r3, Task r4) {
        Object r5 = this.f34234f;
        monitor-enter(r5);
        this.f34233e.remove(r3);     // Catch: Throwable -> L7
        monitor-exit(r5);     // Catch: Throwable -> L7
        return;
    L7:
        th = move-exception;
        throw th;
    }

    public final void u(TaskCompletionSource r3) {
        Object r4 = this.f34234f;
        monitor-enter(r4);
        this.f34233e.remove(r3);     // Catch: Throwable -> L8
        monitor-exit(r4);     // Catch: Throwable -> L8
        zzr r5 = new zzr(this);
        c().post(r5);
        return;
    L8:
        th = move-exception;
        throw th;
    }
}
