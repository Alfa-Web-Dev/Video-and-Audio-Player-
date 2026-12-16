package com.google.android.play.core.hsdp.service;

import android.content.Context;
import android.content.Intent;
import android.content.ServiceConnection;
import android.os.Handler;
import android.os.IBinder;
import android.os.IInterface;
import android.os.RemoteException;
import android.util.Log;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.NoSuchElementException;
import java.util.concurrent.CopyOnWriteArrayList;

/* JADX INFO: loaded from: classes4.dex */
final class zzcf implements zzbs {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final com.google.android.gms.internal.playcore_hsdp.zzg f34496a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Context f34497b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final String f34498c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final List f34499d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final List f34500e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private boolean f34501f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private int f34502g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final Intent f34503h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private final zzbq f34504i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private final IBinder.DeathRecipient f34505j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private ServiceConnection f34506k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private IInterface f34507l;

    zzcf(Context r3, final String r4, Intent r5, zzbq r6) {
        this.f34499d = new ArrayList();
        this.f34500e = new CopyOnWriteArrayList();
        this.f34502g = 0;
        this.f34497b = r3;
        this.f34498c = r4;
        this.f34503h = r5;
        this.f34504i = r6;
        this.f34496a = com.google.android.gms.internal.playcore_hsdp.zzj.zza(new zzbx(r4));
        this.f34505j = new zzby(this);
    }

    private final void A() {
        Iterator r3 = this.f34500e.iterator();
    L4:
        if (r3.hasNext() == false) goto L6;
        ((zzbr) r3.next()).zzt();
        goto L4
    }

    private final void c() {
        Iterator r3 = this.f34500e.iterator();
    L4:
        if (r3.hasNext() == false) goto L6;
        ((zzbr) r3.next()).zzv();
        goto L4
    }

    private final void d(final Runnable r3) {
        zza().post(new zzbw(r3));
    }

    private final void e(boolean r5) {
        if (this.f34506k != null) goto L5;
        return;
    L5:
        Log.i("ServiceConnMgrImpl", "Unbind from service.");
        Context r3 = this.f34497b;     // Catch: IllegalArgumentException -> L9
        ServiceConnection r4 = this.f34506k;     // Catch: IllegalArgumentException -> L9
        if (r4 == null) goto L11;
        r3.unbindService(r4);     // Catch: IllegalArgumentException -> L9
    L13:
        this.f34501f = false;
        if (this.f34507l == null) goto L18;
        if (r5 == false) goto L17;
        f();
    L17:
        this.f34507l = null;
    L18:
        this.f34506k = null;
        List r6 = this.f34499d;
        monitor-enter(r6);
        r6.clear();     // Catch: Throwable -> L24
        monitor-exit(r6);     // Catch: Throwable -> L24
        Log.i("ServiceConnMgrImpl", "notifyOnDisconnected in unbindInternal()");
        c();
        return;
    L24:
        th = move-exception;
        throw th;
    L11:
        throw null;     // Catch: IllegalArgumentException -> L9
    L9:
        e = move-exception;
        Log.w("ServiceConnMgrImpl", "Failed to unbind service", e);
        goto L13
    }

    private final void f() {
        if (Log.isLoggable("ServiceConnMgrImpl", 4) == false) goto L15;
        Log.i("ServiceConnMgrImpl", "unlinkToDeath");
    L15:
        IInterface r3 = this.f34507l;     // Catch: NoSuchElementException -> L9
        if (r3 == null) goto L12;
        r3.asBinder().unlinkToDeath(this.f34505j, 0);     // Catch: NoSuchElementException -> L9
        return;
    L12:
        throw null;     // Catch: NoSuchElementException -> L9
    L9:
        e = move-exception;
        Log.w("ServiceConnMgrImpl", "Binder already died, failed to unlinkToDeath", e);
    }

    static /* bridge */ /* synthetic */ int g(zzcf r3) {
        return r3.f34502g;
    }

    static /* bridge */ /* synthetic */ IInterface h(zzcf r3) {
        return r3.f34507l;
    }

    static /* bridge */ /* synthetic */ zzbq i(zzcf r3) {
        return r3.f34504i;
    }

    static /* bridge */ /* synthetic */ List j(zzcf r3) {
        return r3.f34499d;
    }

    public static /* synthetic */ void k(zzcf r3) {
        r3.e(false);
    }

    public static /* synthetic */ void l(zzcf r3) {
        if (r3.f34507l == null) goto L6;
        r3.f34507l = null;
        Log.i("ServiceConnMgrImpl", "notifyOnDisconnected in reportBinderDeath()");
        r3.c();
        return;
    }

    public static /* synthetic */ void m(final zzcf r3) {
        if (Log.isLoggable("ServiceConnMgrImpl", 4) == false) goto L5;
        Log.i("ServiceConnMgrImpl", "Binder has died: ".concat(r3.f34498c));
    L5:
        List r4 = r3.f34499d;
        monitor-enter(r4);
        r4.clear();     // Catch: Throwable -> L11
        monitor-exit(r4);     // Catch: Throwable -> L11
        r3.d(new zzbu(r3));
        return;
    L11:
        th = move-exception;
        throw th;
    }

    public static /* synthetic */ void n(zzcf r3, Runnable r4) {
        r3.z(r4);
    }

    static /* bridge */ /* synthetic */ void o(zzcf r3, int r4) {
        r3.f34502g = 0;
    }

    static /* bridge */ /* synthetic */ void p(zzcf r3, boolean r4) {
        r3.f34501f = false;
    }

    static /* bridge */ /* synthetic */ void q(zzcf r3, IInterface r4) {
        r3.f34507l = r4;
    }

    static /* bridge */ /* synthetic */ void r(zzcf r3, Runnable r4) {
        r3.z(null);
    }

    static /* bridge */ /* synthetic */ void s(zzcf r3) {
        if (Log.isLoggable("ServiceConnMgrImpl", 4) == false) goto L15;
        Log.i("ServiceConnMgrImpl", "linkToDeath");
    L15:
        IInterface r4 = r3.f34507l;     // Catch: RemoteException -> L9
        if (r4 == null) goto L12;
        r4.asBinder().linkToDeath(r3.f34505j, 0);     // Catch: RemoteException -> L9
        return;
    L12:
        throw null;     // Catch: RemoteException -> L9
    L9:
        e = move-exception;
        Log.e("ServiceConnMgrImpl", "linkToDeath failed", e);
    }

    static /* bridge */ /* synthetic */ void t(zzcf r3) {
        r3.A();
    }

    static /* bridge */ /* synthetic */ void u(zzcf r3) {
        Iterator r4 = r3.f34500e.iterator();
    L4:
        if (r4.hasNext() == false) goto L6;
        ((zzbr) r4.next()).zzu();
        goto L4
    }

    static /* bridge */ /* synthetic */ void v(zzcf r3) {
        r3.c();
    }

    static /* bridge */ /* synthetic */ void w(zzcf r3, Runnable r4) {
        r3.d(r4);
    }

    static /* bridge */ /* synthetic */ void x(zzcf r3, boolean r4) {
        r3.e(true);
    }

    static /* bridge */ /* synthetic */ void y(zzcf r3) {
        r3.f();
    }

    private final void z(Runnable r5) {
        if (this.f34507l != null) goto L33;
        if (this.f34501f == true) goto L33;
        if (Log.isLoggable("ServiceConnMgrImpl", 4) == false) goto L9;
        Log.i("ServiceConnMgrImpl", "Initiate binding to the service.");
    L9:
        List r3 = this.f34499d;
        monitor-enter(r3);
        if (r5 != null) goto L54;
    L15:
        monitor-exit(r3);     // Catch: Throwable -> L13
        zzcd r6 = new zzcd(this, null);
        this.f34506k = r6;
        this.f34501f = true;
        this.f34502g++;
        if (this.f34497b.bindService(this.f34503h, r6, 65) == false) goto L19;
        return;
    L19:
        if (Log.isLoggable("ServiceConnMgrImpl", 4) == false) goto L21;
        Log.i("ServiceConnMgrImpl", "Failed to bind to the service.");
    L21:
        this.f34501f = false;
        List r7 = this.f34499d;
        monitor-enter(r7);
        r7.clear();     // Catch: Throwable -> L27
        monitor-exit(r7);     // Catch: Throwable -> L27
        c();
        A();
        return;
    L27:
        th = move-exception;
        throw th;
    L13:
        th = move-exception;
        throw th;
    L54:
        r3.add(r5);     // Catch: Throwable -> L13
    L33:
        if (this.f34501f == true) goto L35;
        if (r5 == null) goto L57;
        r5.run();
        return;
    L57:
        return;
    L35:
        if (Log.isLoggable("ServiceConnMgrImpl", 4) == false) goto L37;
        Log.i("ServiceConnMgrImpl", "Waiting to bind to the service.");
    L37:
        List r4 = this.f34499d;
        monitor-enter(r4);
        if (r5 != null) goto L52;
    L43:
        monitor-exit(r4);     // Catch: Throwable -> L41
        return;
    L41:
        th = move-exception;
        throw th;
    L52:
        r4.add(r5);     // Catch: Throwable -> L41
        goto L43
    }

    @Override // com.google.android.play.core.hsdp.service.zzbs
    public final void a(final Runnable r3) {
        d(new zzbv(this, r3));
    }

    @Override // com.google.android.play.core.hsdp.service.zzbs
    public final void b(zzbr r3) {
        this.f34500e.add(r3);
    }

    @Override // com.google.android.play.core.hsdp.service.zzbs
    public final Handler zza() {
        return (Handler) this.f34496a.zza();
    }

    @Override // com.google.android.play.core.hsdp.service.zzbs
    public final IInterface zzb() {
        return this.f34507l;
    }

    @Override // com.google.android.play.core.hsdp.service.zzbs
    public final void zze() {
        d(new zzbt(this));
    }
}
