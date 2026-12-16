package com.google.android.play.core.review.internal;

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
public final class zzt {

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private static final Map f34610o = null;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Context f34611a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final zzi f34612b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final String f34613c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final List f34614d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final Set f34615e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final Object f34616f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private boolean f34617g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final Intent f34618h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private final WeakReference f34619i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private final IBinder.DeathRecipient f34620j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private final AtomicInteger f34621k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private ServiceConnection f34622l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private IInterface f34623m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private final com.google.android.play.core.review.zze f34624n;

    static {
        f34610o = new HashMap();
    }

    public zzt(Context r3, zzi r4, String r5, Intent r6, com.google.android.play.core.review.zze r7, zzo r8, byte[] r9) {
        this.f34614d = new ArrayList();
        this.f34615e = new HashSet();
        this.f34616f = new Object();
        this.f34620j = new zzl(this);
        this.f34621k = new AtomicInteger(0);
        this.f34611a = r3;
        this.f34612b = r4;
        this.f34613c = "com.google.android.finsky.inappreviewservice.InAppReviewService";
        this.f34618h = r6;
        this.f34624n = r7;
        this.f34619i = new WeakReference(null);
    }

    static /* bridge */ /* synthetic */ Context a(zzt r3) {
        return r3.f34611a;
    }

    static /* bridge */ /* synthetic */ ServiceConnection b(zzt r3) {
        return r3.f34622l;
    }

    static /* bridge */ /* synthetic */ IInterface d(zzt r3) {
        return r3.f34623m;
    }

    static /* bridge */ /* synthetic */ zzi f(zzt r3) {
        return r3.f34612b;
    }

    static /* bridge */ /* synthetic */ List g(zzt r3) {
        return r3.f34614d;
    }

    public static /* synthetic */ void h(zzt r4) {
        r4.f34612b.d("reportBinderDeath", new Object[0]);
        zzo r3 = (zzo) r4.f34619i.get();
        if (r3 == null) goto L5;
        r4.f34612b.d("calling onBinderDied", new Object[0]);
        r3.zza();
    L10:
        r4.t();
        return;
    L5:
        r4.f34612b.d("%s : Binder has died.", new Object[]{r4.f34613c});
        Iterator r5 = r4.f34614d.iterator();
    L7:
        if (r5.hasNext() == false) goto L9;
        ((zzj) r5.next()).c(r4.s());
        goto L7
    L9:
        r4.f34614d.clear();
        goto L10
    }

    static /* bridge */ /* synthetic */ void i(zzt r3, ServiceConnection r4) {
        r3.f34622l = null;
    }

    static /* bridge */ /* synthetic */ void j(zzt r3, boolean r4) {
        r3.f34617g = false;
    }

    static /* bridge */ /* synthetic */ void k(zzt r3, IInterface r4) {
        r3.f34623m = r4;
    }

    static /* bridge */ /* synthetic */ void l(zzt r3) {
        r3.t();
    }

    static /* bridge */ /* synthetic */ void m(zzt r4, zzj r5) {
        if (r4.f34623m != null) goto L15;
        if (r4.f34617g == true) goto L15;
        r4.f34612b.d("Initiate binding to the service.", new Object[0]);
        r4.f34614d.add(r5);
        zzs r6 = new zzs(r4, null);
        r4.f34622l = r6;
        r4.f34617g = true;
        if (r4.f34611a.bindService(r4.f34618h, r6, 1) == true) goto L21;
        r4.f34612b.d("Failed to bind to the service.", new Object[0]);
        r4.f34617g = false;
        Iterator r7 = r4.f34614d.iterator();
    L10:
        if (r7.hasNext() == false) goto L12;
        ((zzj) r7.next()).c(new zzu());
        goto L10
    L12:
        r4.f34614d.clear();
        return;
    L21:
        return;
    L15:
        if (r4.f34617g == false) goto L18;
        r4.f34612b.d("Waiting to bind to the service.", new Object[0]);
        r4.f34614d.add(r5);
        return;
    L18:
        r5.run();
    }

    static /* bridge */ /* synthetic */ void n(zzt r4) {
        r4.f34612b.d("linkToDeath", new Object[0]);
        r4.f34623m.asBinder().linkToDeath(r4.f34620j, 0);     // Catch: RemoteException -> L5
        return;
    L5:
        e = move-exception;
        r4.f34612b.c(e, "linkToDeath failed", new Object[0]);
    }

    static /* bridge */ /* synthetic */ void o(zzt r4) {
        r4.f34612b.d("unlinkToDeath", new Object[0]);
        r4.f34623m.asBinder().unlinkToDeath(r4.f34620j, 0);
    }

    private final RemoteException s() {
        return new RemoteException(String.valueOf(this.f34613c).concat(" : Binder has died."));
    }

    private final void t() {
        Object r3 = this.f34616f;
        monitor-enter(r3);
        Iterator r4 = this.f34615e.iterator();     // Catch: Throwable -> L8
    L6:
        if (r4.hasNext() == false) goto L10;
        ((TaskCompletionSource) r4.next()).trySetException(s());     // Catch: Throwable -> L8
        goto L6
    L10:
        this.f34615e.clear();     // Catch: Throwable -> L8
        monitor-exit(r3);     // Catch: Throwable -> L8
        return;
    L8:
        th = move-exception;
        throw th;
    }

    public final Handler c() {
        Map r3 = f34610o;
        monitor-enter(r3);
    L7:
        th = move-exception;
        throw th;
    L5:
        if (r3.containsKey(this.f34613c) == true) goto L9;
        HandlerThread r4 = new HandlerThread(this.f34613c, 10);     // Catch: Throwable -> L7
        r4.start();     // Catch: Throwable -> L7
        r3.put(this.f34613c, new Handler(r4.getLooper()));     // Catch: Throwable -> L7
    L9:
        Handler r5 = (Handler) r3.get(this.f34613c);     // Catch: Throwable -> L7
        monitor-exit(r3);     // Catch: Throwable -> L7
        return r5;
    }

    public final IInterface e() {
        return this.f34623m;
    }

    public final void p(zzj r4, final TaskCompletionSource r5) {
        Object r3 = this.f34616f;
        monitor-enter(r3);
        this.f34615e.add(r5);     // Catch: Throwable -> L18
        r5.getTask().addOnCompleteListener(new zzk(this, r5));     // Catch: Throwable -> L18
        monitor-exit(r3);     // Catch: Throwable -> L18
        Object r6 = this.f34616f;
        monitor-enter(r6);
    L11:
        th = move-exception;
        throw th;
    L9:
        if (this.f34621k.getAndIncrement() <= 0) goto L13;
        this.f34612b.a("Already connected to the service.", new Object[0]);     // Catch: Throwable -> L11
    L13:
        monitor-exit(r6);     // Catch: Throwable -> L11
        zzm r7 = new zzm(this, r4.b(), r4);
        c().post(r7);
        return;
    L18:
        th = move-exception;
        throw th;
    }

    final /* synthetic */ void q(TaskCompletionSource r3, Task r4) {
        Object r5 = this.f34616f;
        monitor-enter(r5);
        this.f34615e.remove(r3);     // Catch: Throwable -> L7
        monitor-exit(r5);     // Catch: Throwable -> L7
        return;
    L7:
        th = move-exception;
        throw th;
    }

    public final void r(TaskCompletionSource r4) {
        Object r3 = this.f34616f;
        monitor-enter(r3);
        this.f34615e.remove(r4);     // Catch: Throwable -> L22
        monitor-exit(r3);     // Catch: Throwable -> L22
        Object r5 = this.f34616f;
        monitor-enter(r5);
    L15:
        th = move-exception;
        throw th;
    L9:
        if (this.f34621k.get() > 0) goto L11;
    L17:
        monitor-exit(r5);     // Catch: Throwable -> L15
        zzn r6 = new zzn(this);
        c().post(r6);
        return;
    L11:
        if (this.f34621k.decrementAndGet() <= 0) goto L17;
        this.f34612b.d("Leaving the connection open for other ongoing calls.", new Object[0]);     // Catch: Throwable -> L15
        monitor-exit(r5);     // Catch: Throwable -> L15
        return;
    L22:
        th = move-exception;
        throw th;
    }
}
