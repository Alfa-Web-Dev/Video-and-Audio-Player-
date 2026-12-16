package com.google.android.gms.common.internal;

import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.ServiceConnection;
import android.os.IBinder;
import android.os.Message;
import android.os.StrictMode;
import androidx.annotation.Nullable;
import com.google.android.gms.common.ConnectionResult;
import com.google.android.gms.common.stats.ConnectionTracker;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import java.util.concurrent.Executor;

/* JADX INFO: loaded from: classes3.dex */
final class zzo implements ServiceConnection, zzr {
    final /* synthetic */ zzq zza;
    private final Map zzb;
    private int zzc;
    private boolean zzd;

    @Nullable
    private IBinder zze;
    private final zzn zzf;
    private ComponentName zzg;

    public zzo(zzq r3, zzn r4) {
        java.util.Objects.requireNonNull(r3);
        this.zza = r3;
        this.zzf = r4;
        this.zzb = new HashMap();
        this.zzc = 2;
    }

    @Override // android.content.ServiceConnection
    public final void onBindingDied(ComponentName r3) {
        onServiceDisconnected(r3);
    }

    @Override // android.content.ServiceConnection
    public final void onServiceConnected(ComponentName r5, IBinder r6) {
        zzq r3 = this.zza;
        HashMap r4 = r3.zzf();
        monitor-enter(r4);
        r3.zzh().removeMessages(1, this.zzf);     // Catch: Throwable -> L8
        this.zze = r6;     // Catch: Throwable -> L8
        this.zzg = r5;     // Catch: Throwable -> L8
        Iterator r7 = this.zzb.values().iterator();     // Catch: Throwable -> L8
    L6:
        if (r7.hasNext() == false) goto L10;
        ((ServiceConnection) r7.next()).onServiceConnected(r5, r6);     // Catch: Throwable -> L8
        goto L6
    L10:
        this.zzc = 1;     // Catch: Throwable -> L8
        monitor-exit(r4);     // Catch: Throwable -> L8
        return;
    L8:
        th = move-exception;
        throw th;
    }

    @Override // android.content.ServiceConnection
    public final void onServiceDisconnected(ComponentName r5) {
        zzq r3 = this.zza;
        HashMap r4 = r3.zzf();
        monitor-enter(r4);
        r3.zzh().removeMessages(1, this.zzf);     // Catch: Throwable -> L8
        this.zze = null;     // Catch: Throwable -> L8
        this.zzg = r5;     // Catch: Throwable -> L8
        Iterator r6 = this.zzb.values().iterator();     // Catch: Throwable -> L8
    L6:
        if (r6.hasNext() == false) goto L10;
        ((ServiceConnection) r6.next()).onServiceDisconnected(r5);     // Catch: Throwable -> L8
        goto L6
    L10:
        this.zzc = 2;     // Catch: Throwable -> L8
        monitor-exit(r4);     // Catch: Throwable -> L8
        return;
    L8:
        th = move-exception;
        throw th;
    }

    public final void zza(String r4) {
        zzn r5 = this.zzf;
        zzq r3 = this.zza;
        r3.zzh().removeMessages(1, r5);
        r3.zzi().unbindService(r3.zzg(), this);
        this.zzd = false;
        this.zzc = 2;
    }

    public final void zzb(ServiceConnection r3, ServiceConnection r4, String r5) {
        this.zzb.put(r3, r4);
    }

    public final void zzc(ServiceConnection r3, String r4) {
        this.zzb.remove(r3);
    }

    public final boolean zzd() {
        return this.zzd;
    }

    public final int zze() {
        return this.zzc;
    }

    public final boolean zzf(ServiceConnection r3) {
        return this.zzb.containsKey(r3);
    }

    public final boolean zzg() {
        return this.zzb.isEmpty();
    }

    @Nullable
    public final IBinder zzh() {
        return this.zze;
    }

    public final ComponentName zzi() {
        return this.zzg;
    }

    final /* synthetic */ ConnectionResult zzj(String r11, Executor r12) {
        Intent r5 = zzah.zza(this.zza.zzg(), this.zzf);     // Catch: zzaf -> L22
        this.zzc = 3;
        StrictMode.VmPolicy r3 = com.google.android.gms.common.util.zzd.zza();
        zzq r4 = this.zza;     // Catch: Throwable -> L18
        ConnectionTracker r6 = r4.zzi();     // Catch: Throwable -> L18
        Context r7 = r4.zzg();     // Catch: Throwable -> L18
        zzn r9 = this.zzf;     // Catch: Throwable -> L18
        boolean r13 = r6.zza(r7, r11, r5, this, 4225, r12);     // Catch: Throwable -> L11
        this.zzd = r13;     // Catch: Throwable -> L11
        if (r13 == false) goto L14;
        Message r14 = r4.zzh().obtainMessage(1, r9);     // Catch: Throwable -> L11
        r4.zzh().sendMessageDelayed(r14, r4.zzj());     // Catch: Throwable -> L11
        ConnectionResult r15 = ConnectionResult.RESULT_SUCCESS;     // Catch: Throwable -> L11
        StrictMode.setVmPolicy(r3);
        return r15;
    L14:
        this.zzc = 2;     // Catch: Throwable -> L11
        r4.zzi().unbindService(r4.zzg(), this);     // Catch: Throwable -> L11 IllegalArgumentException -> L25
    L16:
        ConnectionResult r16 = new ConnectionResult(16);     // Catch: Throwable -> L11
        StrictMode.setVmPolicy(r3);
        return r16;
    L11:
        th = th;
    L12:
        Throwable r17 = th;
        StrictMode.setVmPolicy(r3);
        throw r17;
    L18:
        th = th;
    L22:
        e = move-exception;
        return e.zza;
    }
}
