package com.google.android.play.core.hsdp.service;

import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.os.DeadObjectException;
import android.os.Handler;
import android.os.IBinder;
import android.os.RemoteException;
import android.os.SystemClock;
import android.util.Log;
import com.google.android.play.core.hsdp.protocol.PrewarmRequest;
import com.google.android.play.core.hsdp.protocol.ReportRequest;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ConcurrentMap;

/* JADX INFO: loaded from: classes4.dex */
final class zzan implements zzr, zzbr {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Context f34380a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final zzbs f34381b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final ConcurrentMap f34382c;

    public zzan(Intent r4, Context r5) {
        this.f34382c = new ConcurrentHashMap();
        this.f34380a = r5;
        if (com.google.android.gms.internal.playcore_hsdp.zzf.zzb(r5) == false) goto L7;
        this.f34381b = new zzcf(r5.getApplicationContext(), "HsdpService", r4, new zzz());
        return;
    L7:
        throw new IllegalStateException("HSDP service is not available.");
    }

    private final /* synthetic */ void c(List r14) {
        com.google.android.play.core.hsdp.protocol.zzh r3 = (com.google.android.play.core.hsdp.protocol.zzh) this.f34381b.zzb();     // Catch: RemoteException -> L10 DeadObjectException -> L12
        if (r3 != null) goto L6;
        return;
    L6:
        Context r4 = this.f34380a;     // Catch: RemoteException -> L10 DeadObjectException -> L12
        String r5 = r4.getPackageName();     // Catch: RemoteException -> L10 DeadObjectException -> L12
        ArrayList r6 = new ArrayList();     // Catch: RemoteException -> L10 DeadObjectException -> L12
        long r10 = System.currentTimeMillis();     // Catch: RemoteException -> L10 DeadObjectException -> L12
        Iterator r12 = r14.iterator();     // Catch: RemoteException -> L10 DeadObjectException -> L12
    L8:
        if (r12.hasNext() == false) goto L14;
        HsdpReportRequest r7 = (HsdpReportRequest) r12.next();     // Catch: RemoteException -> L10 DeadObjectException -> L12
        r6.add(new ReportRequest(r7.c(), r7.a(), r7.b(), "2.2.0", r10));     // Catch: RemoteException -> L10 DeadObjectException -> L12
        goto L8
    L14:
        r3.w(r5, r6);     // Catch: RemoteException -> L10 DeadObjectException -> L12
        zzbo.c(r4, r14);     // Catch: RemoteException -> L10 DeadObjectException -> L12
        return;
    L12:
        e = move-exception;
        Log.e("HsdpClientImpl", "hsdpService is dead", e);
        return;
    L10:
        e = move-exception;
        Log.e("HsdpClientImpl", "Failed to call hsdpService.report", e);
    }

    private final /* synthetic */ void d(String r9, String r10, Bundle r11, zzak r12) {
        com.google.android.play.core.hsdp.protocol.zzh r3 = (com.google.android.play.core.hsdp.protocol.zzh) this.f34381b.zzb();     // Catch: RemoteException -> L8 DeadObjectException -> L10
        if (r3 != null) goto L6;
        return;
    L6:
        r3.K(this.f34380a.getPackageName(), r9, r10, r11, r12);     // Catch: RemoteException -> L8 DeadObjectException -> L10
        return;
    L10:
        e = move-exception;
        Log.e("HsdpClientImpl", "hsdpService is dead", e);
        return;
    L8:
        e = move-exception;
        Log.e("HsdpClientImpl", "Failed to call hsdpService.show", e);
    }

    static /* bridge */ /* synthetic */ Context f(zzan r3) {
        return r3.f34380a;
    }

    static /* bridge */ /* synthetic */ Handler g(zzan r3) {
        return r3.r();
    }

    static /* bridge */ /* synthetic */ ConcurrentMap h(zzan r3) {
        return r3.f34382c;
    }

    public static /* synthetic */ void i(zzan r3) {
        Iterator r4 = r3.f34382c.values().iterator();
    L4:
        if (r4.hasNext() == false) goto L6;
        ((zzbn) r4.next()).e(4);
        r4.remove();
        goto L4
    L6:
        Log.d("HsdpClientImpl", "HSDP overlays: empty");
    }

    public static /* synthetic */ void j(zzan r3, String r4, String r5, Bundle r6, zzak r7) {
        r3.d(r4, r5, r6, r7);
    }

    public static /* synthetic */ void k(final zzan r4) {
        final List r3 = zzbo.a(r4.f34380a);
        if (r3.isEmpty() == true) goto L6;
        Log.i("HsdpClientImpl", "Reporting " + r3.size() + " cached binding failures.");
        r4.f34381b.a(new zzw(r4, r3));
        return;
    }

    public static /* synthetic */ void l(zzan r3, List r4) {
        r3.c(r4);
    }

    public static /* synthetic */ void m(zzan r3, List r4, HsdpDeepLinkService.HsdpPrewarmListener r5) {
        r3.u(r4, r5);
    }

    public static /* synthetic */ void n(zzan r3, String r4, Bundle r5, com.google.android.play.core.hsdp.protocol.zzj r6) {
        r3.s(r4, r5, r6);
    }

    public static /* synthetic */ void o(zzan r3, Bundle r4, com.google.android.play.core.hsdp.protocol.zzj r5) {
        r3.t(r4, r5);
    }

    public static /* synthetic */ void p(zzan r5) {
        Iterator r3 = r5.f34382c.keySet().iterator();
    L4:
        if (r3.hasNext() == false) goto L6;
        String r4 = (String) r3.next();
        zzbo.b(r5.f34380a, r4, 4, 5);
        goto L4
    }

    static /* bridge */ /* synthetic */ void q(zzan r3, final zzbn r4, final int r5, final Runnable r6) {
        r3.r().post(new zzx(r4, r5, r6));
    }

    private final Handler r() {
        return this.f34381b.zza();
    }

    private final /* synthetic */ void s(String r4, Bundle r5, com.google.android.play.core.hsdp.protocol.zzj r6) {
        com.google.android.play.core.hsdp.protocol.zzh r3 = (com.google.android.play.core.hsdp.protocol.zzh) this.f34381b.zzb();     // Catch: RemoteException -> L8 DeadObjectException -> L10
        if (r3 != null) goto L6;
        return;
    L6:
        r3.c(this.f34380a.getPackageName(), r4, r5, r6);     // Catch: RemoteException -> L8 DeadObjectException -> L10
        return;
    L10:
        e = move-exception;
        Log.e("HsdpClientImpl", "hsdpService is dead", e);
        return;
    L8:
        e = move-exception;
        Log.e("HsdpClientImpl", "Failed to call hsdpService.dismiss", e);
    }

    private final /* synthetic */ void t(Bundle r3, com.google.android.play.core.hsdp.protocol.zzj r4) {
        com.google.android.play.core.hsdp.protocol.zzh r5 = (com.google.android.play.core.hsdp.protocol.zzh) this.f34381b.zzb();     // Catch: RemoteException -> L8 DeadObjectException -> L10
        if (r5 != null) goto L6;
        return;
    L6:
        r5.l(r3, r4);     // Catch: RemoteException -> L8 DeadObjectException -> L10
        return;
    L10:
        e = move-exception;
        Log.e("HsdpClientImpl", "hsdpService is dead", e);
        return;
    L8:
        e = move-exception;
        Log.e("HsdpClientImpl", "Failed to call hsdpService.endSession", e);
    }

    private final /* synthetic */ void u(List r11, HsdpDeepLinkService.HsdpPrewarmListener r12) {
        com.google.android.play.core.hsdp.protocol.zzh r3 = (com.google.android.play.core.hsdp.protocol.zzh) this.f34381b.zzb();     // Catch: RemoteException -> L10 DeadObjectException -> L12
        if (r3 != null) goto L6;
        return;
    L6:
        String r4 = this.f34380a.getPackageName();     // Catch: RemoteException -> L10 DeadObjectException -> L12
        ArrayList r5 = new ArrayList();     // Catch: RemoteException -> L10 DeadObjectException -> L12
        Iterator r13 = r11.iterator();     // Catch: RemoteException -> L10 DeadObjectException -> L12
    L8:
        if (r13.hasNext() == false) goto L14;
        HsdpPrewarmRequest r6 = (HsdpPrewarmRequest) r13.next();     // Catch: RemoteException -> L10 DeadObjectException -> L12
        r5.add(new PrewarmRequest(r6.d(), zzq.c(r6.d(), r6.c(), r6.b()).toString(), r6.e(), null));     // Catch: RemoteException -> L10 DeadObjectException -> L12
        goto L8
    L14:
        r3.u(r4, r5, new zzaf(this, r12));     // Catch: RemoteException -> L10 DeadObjectException -> L12
        return;
    L12:
        e = move-exception;
        Log.e("HsdpClientImpl", "hsdpService is dead", e);
        return;
    L10:
        e = move-exception;
        Log.e("HsdpClientImpl", "Failed to call hsdpService.prewarm", e);
    }

    @Override // com.google.android.play.core.hsdp.service.zzr
    public final void a(final List r3, final HsdpDeepLinkService.HsdpPrewarmListener r4) {
        Runnable r5 = new zzu(this, r3, r4);
        this.f34381b.a(r5);
    }

    @Override // com.google.android.play.core.hsdp.service.zzr
    public final void b(final String r3, final String r4, IBinder r5, int r6, int r7, boolean r8, boolean r9, long r10, HsdpDeepLinkService.HsdpDeepLinkServiceListener r12, byte[] r13) {
        zzbn r11 = new zzbn(r3, r12);
        final zzaj r14 = new zzaj(this, r11);
        r11.c(r14);
        this.f34382c.put(r3, r11);
        final Bundle r15 = new Bundle();
        r15.putBinder("windowToken", r5);
        r15.putInt("clientWindowWidthPx", r6);
        r15.putInt("clientWindowHeightPx", r7);
        r15.putString("sdkVersion", "2.2.0");
        r15.putLong("requestTimestampMs", r10);
        r15.putBoolean("autoTrigger", r8);
        r15.putBoolean("isConfigChange", r9);
        if (r13 == null) goto L5;
        r15.putByteArray("configProtoBytes", r13);
    L5:
        this.f34381b.a(new zzy(this, r3, r4, r15, r14));
    }

    public final void e() {
        this.f34381b.zze();
    }

    @Override // com.google.android.play.core.hsdp.service.zzr
    public final void zzc(String r7) {
        zzbn r3 = (zzbn) this.f34382c.get(r7);
        if (r3 != null) goto L6;
        Log.w("HsdpClientImpl", "No active overlay for target package: " + r7 + ". Please call show() first.");
        return;
    L6:
        final Bundle r4 = new Bundle();
        r4.putString("callingPackage", this.f34380a.getPackageName());
        r4.putString("targetPackage", r7);
        r4.putString("sdkVersion", "2.2.0");
        r4.putLong("requestTimestampMs", SystemClock.elapsedRealtime());
        final com.google.android.play.core.hsdp.protocol.zzj r5 = r3.a();
        if (r5 != null) goto L10;
        Log.w("HsdpClientImpl", "No service listener for overlay: ".concat(String.valueOf(r7)));
        return;
    L10:
        this.f34381b.a(new zzac(this, r4, r5));
    }

    @Override // com.google.android.play.core.hsdp.service.zzr
    public final boolean zzf() {
        com.google.android.play.core.hsdp.protocol.zzh r3 = (com.google.android.play.core.hsdp.protocol.zzh) this.f34381b.zzb();
        if (r3 != null) goto L5;
        return false;
    L5:
        if (r3.asBinder().isBinderAlive() == false) goto L10;
        return true;
    L10:
        return false;
    }

    @Override // com.google.android.play.core.hsdp.service.zzr
    public final boolean zzg(String r3) {
        zzbn r4 = (zzbn) this.f34382c.get(r3);
        if (r4 != null) goto L5;
        return false;
    L5:
        if (r4.d() == false) goto L10;
        return true;
    L10:
        return false;
    }

    @Override // com.google.android.play.core.hsdp.service.zzbr
    public final void zzt() {
        Log.w("HsdpClientImpl", "HSDP service binding failed permanently.");
        r().post(new zzaa(this));
    }

    @Override // com.google.android.play.core.hsdp.service.zzbr
    public final void zzu() {
        Log.i("HsdpClientImpl", "HSDP bound service connected");
        r().post(new zzab(this));
    }

    @Override // com.google.android.play.core.hsdp.service.zzbr
    public final void zzv() {
        Log.i("HsdpClientImpl", "HSDP bound service disconnected");
        r().post(new zzv(this));
    }
}
