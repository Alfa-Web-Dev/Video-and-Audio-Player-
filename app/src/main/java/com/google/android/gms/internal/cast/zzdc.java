package com.google.android.gms.internal.cast;

import android.annotation.TargetApi;
import android.content.Context;
import android.net.ConnectivityManager;
import android.net.LinkProperties;
import android.net.Network;
import android.net.NetworkInfo;
import android.net.NetworkRequest;
import androidx.annotation.Nullable;
import com.google.android.gms.cast.internal.Logger;
import com.google.android.gms.common.internal.Preconditions;
import com.google.android.gms.common.util.VisibleForTesting;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;

/* JADX INFO: loaded from: classes3.dex */
public final class zzdc implements zzcz {
    private static final Logger zzb = null;

    @VisibleForTesting
    public final Set zza;
    private final zzqp zzc;
    private final ConnectivityManager.NetworkCallback zzd;

    @Nullable
    private final ConnectivityManager zze;
    private final Map zzf;
    private final List zzg;
    private boolean zzh;
    private final Context zzi;
    private final Object zzj;

    static {
        zzb = new Logger("ConnectivityMonitor");
    }

    @TargetApi(23)
    public zzdc(Context r3, zzqp r4) {
        this.zzj = new Object();
        this.zza = Collections.synchronizedSet(new HashSet());
        this.zzc = r4;
        this.zzi = r3;
        this.zze = (ConnectivityManager) r3.getSystemService("connectivity");
        this.zzf = Collections.synchronizedMap(new HashMap());
        this.zzg = Collections.synchronizedList(new ArrayList());
        this.zzd = new zzdb(this);
    }

    static /* bridge */ /* synthetic */ void zzc(zzdc r3, Network r4, LinkProperties r5) {
        r3.zzg(r4, r5);
    }

    static /* bridge */ /* synthetic */ void zzd(zzdc r4) {
        Object r3 = Preconditions.checkNotNull(r4.zzj);
        monitor-enter(r3);
    L13:
        th = move-exception;
        throw th;
    L5:
        if (r4.zzf != null) goto L7;
    L15:
        monitor-exit(r3);     // Catch: Throwable -> L13
        return;
    L7:
        if (r4.zzg == null) goto L15;
        zzb.d("all networks are unavailable.", new Object[0]);     // Catch: Throwable -> L13
        r4.zzf.clear();     // Catch: Throwable -> L13
        r4.zzg.clear();     // Catch: Throwable -> L13
        monitor-exit(r3);     // Catch: Throwable -> L13
        r4.zzh();
    }

    static /* bridge */ /* synthetic */ void zze(zzdc r4, Network r5) {
        Object r3 = Preconditions.checkNotNull(r4.zzj);
        monitor-enter(r3);
    L12:
        th = move-exception;
        throw th;
    L5:
        if (r4.zzf != null) goto L7;
    L17:
        monitor-exit(r3);     // Catch: Throwable -> L12
        return;
    L7:
        if (r4.zzg == null) goto L17;
        zzb.d("the network is lost", new Object[0]);     // Catch: Throwable -> L12
        if (r4.zzg.remove(r5) == false) goto L14;
        r4.zzf.remove(r5);     // Catch: Throwable -> L12
    L14:
        monitor-exit(r3);     // Catch: Throwable -> L12
        r4.zzh();
    }

    private final void zzg(Network r5, LinkProperties r6) {
        Object r3 = Preconditions.checkNotNull(this.zzj);
        monitor-enter(r3);
    L12:
        th = move-exception;
        throw th;
    L5:
        if (this.zzf != null) goto L7;
    L18:
        monitor-exit(r3);     // Catch: Throwable -> L12
        return;
    L7:
        if (this.zzg == null) goto L18;
        zzb.d("a new network is available", new Object[0]);     // Catch: Throwable -> L12
        if (this.zzf.containsKey(r5) == false) goto L14;
        this.zzg.remove(r5);     // Catch: Throwable -> L12
    L14:
        this.zzf.put(r5, r6);     // Catch: Throwable -> L12
        this.zzg.add(r5);     // Catch: Throwable -> L12
        monitor-exit(r3);     // Catch: Throwable -> L12
        zzh();
    }

    private final void zzh() {
        if (this.zzc != null) goto L5;
        return;
    L5:
        Set r3 = this.zza;
        monitor-enter(r3);
        Iterator r4 = this.zza.iterator();     // Catch: Throwable -> L13
    L9:
        if (r4.hasNext() == false) goto L15;
        final zzcy r5 = (zzcy) r4.next();     // Catch: Throwable -> L13
        if (this.zzc.isShutdown() == true) goto L9;
        this.zzc.execute(new zzda(this, r5));     // Catch: Throwable -> L13
        goto L9
    L15:
        monitor-exit(r3);     // Catch: Throwable -> L13
        return;
    L13:
        th = move-exception;
        throw th;
    }

    @Override // com.google.android.gms.internal.cast.zzcz
    @TargetApi(23)
    public final void zza() {
        zzb.d("Start monitoring connectivity changes", new Object[0]);
        if (this.zzh == false) goto L6;
        return;
    L6:
        if (this.zze != null) goto L8;
        return;
    L8:
        if (com.google.android.gms.cast.internal.zzas.zza(this.zzi) == false) goto L17;
        Network r3 = this.zze.getActiveNetwork();
        if (r3 == null) goto L14;
        LinkProperties r4 = this.zze.getLinkProperties(r3);
        if (r4 == null) goto L14;
        zzg(r3, r4);
    L14:
        this.zze.registerNetworkCallback(new NetworkRequest.Builder().addTransportType(1).build(), this.zzd);
        this.zzh = true;
        return;
    }

    @Override // com.google.android.gms.internal.cast.zzcz
    public final boolean zzb() {
        if (this.zze != null) goto L5;
    L12:
        return false;
    L5:
        if (com.google.android.gms.cast.internal.zzas.zza(this.zzi) == false) goto L12;
        NetworkInfo r3 = this.zze.getActiveNetworkInfo();
        if (r3 == null) goto L12;
        if (r3.isConnected() == false) goto L12;
        return true;
    }

    public final boolean zzf() {
        List r3 = this.zzg;
        if (r3 != null) goto L5;
        return false;
    L5:
        if (r3.isEmpty() == true) goto L10;
        return true;
    L10:
        return false;
    }
}
