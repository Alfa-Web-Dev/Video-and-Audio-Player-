package com.google.android.gms.internal.measurement;

import android.content.Context;
import android.database.ContentObserver;
import android.util.Log;
import androidx.annotation.GuardedBy;
import androidx.core.content.PermissionChecker;
import com.google.common.base.Preconditions;

/* JADX INFO: loaded from: classes3.dex */
final class zzjy implements zzjv {

    @GuardedBy("GservicesLoader.class")
    private static zzjy zza;
    private final Context zzb;
    private final ContentObserver zzc;

    @GuardedBy("GservicesLoader.class")
    private boolean zzd;

    private zzjy() {
        this.zzd = false;
        this.zzb = null;
        this.zzc = null;
    }

    static zzjy zza(Context r4) {
        monitor-enter(zzjy.class);
    L9:
        th = move-exception;
        throw th;
    L5:
        if (zza == null) goto L7;
    L13:
        zzjy r3 = zza;     // Catch: Throwable -> L9
        if (r3 != null) goto L16;
    L23:
        zzjy r5 = (zzjy) Preconditions.t(zza);     // Catch: Throwable -> L9
        monitor-exit(zzjy.class);     // Catch: Throwable -> L9
        return r5;
    L16:
        if (r3.zzc == null) goto L23;
        if (r3.zzd == true) goto L23;
        r4.getContentResolver().registerContentObserver(zzjg.zza, true, zza.zzc);     // Catch: Throwable -> L9 SecurityException -> L21
        ((zzjy) Preconditions.t(zza)).zzd = true;     // Catch: Throwable -> L9 SecurityException -> L21
    L21:
        e = move-exception;
        Log.e("GservicesLoader", "Unable to register Gservices content observer", e);     // Catch: Throwable -> L9
        goto L23
    L7:
        if (PermissionChecker.checkSelfPermission(r4, "com.google.android.providers.gsf.permission.READ_GSERVICES") != 0) goto L11;
        zzjy r6 = new zzjy(r4);     // Catch: Throwable -> L9
    L12:
        zza = r6;     // Catch: Throwable -> L9
        goto L13
    L11:
        r6 = new zzjy();     // Catch: Throwable -> L9
        goto L12
    }

    static synchronized void zzc() {
        monitor-enter(zzjy.class);
        zzjy r3 = zza;     // Catch: Throwable -> L13
        if (r3 == null) goto L15;
        Context r4 = r3.zzb;     // Catch: Throwable -> L13
        if (r4 == null) goto L15;
        if (r3.zzc == null) goto L15;
        if (r3.zzd == false) goto L15;
        r4.getContentResolver().unregisterContentObserver(zza.zzc);     // Catch: Throwable -> L13
    L15:
        zza = null;     // Catch: Throwable -> L13
        monitor-exit(zzjy.class);
        return;
    L13:
        th = move-exception;
        throw th;
    }

    public final String zzb(final String r4) {
        Context r3 = this.zzb;
        if (r3 != null) goto L5;
    L15:
        return null;
    L5:
        if (zzjm.zzb(r3) == true) goto L15;
        return (String) zzjv.zzh(new zzjx(this, r4));
    L9:
        e = move-exception;
        Log.e("GservicesLoader", "Unable to read GServices for: ".concat(r4), e);
        goto L15
    }

    final /* synthetic */ String zzd(String r3) {
        return zzjf.zza(((Context) Preconditions.t(this.zzb)).getContentResolver(), r3, null);
    }

    @Override // com.google.android.gms.internal.measurement.zzjv
    public final /* bridge */ /* synthetic */ Object zze(String r3) {
        return zzb(r3);
    }

    private zzjy(Context r3) {
        this.zzd = false;
        this.zzb = r3;
        this.zzc = new zzjw(this, null);
    }
}
