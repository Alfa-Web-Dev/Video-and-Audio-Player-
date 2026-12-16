package com.google.android.gms.internal.auth;

import android.content.Context;
import android.database.ContentObserver;
import android.util.Log;
import androidx.annotation.GuardedBy;
import androidx.core.content.PermissionChecker;
import javax.annotation.Nullable;

/* JADX INFO: loaded from: classes3.dex */
final class zzco implements zzcl {

    @GuardedBy("GservicesLoader.class")
    private static zzco zza;

    @Nullable
    private final Context zzb;

    @Nullable
    private final ContentObserver zzc;

    private zzco() {
        this.zzb = null;
        this.zzc = null;
    }

    static zzco zza(Context r3) {
        monitor-enter(zzco.class);
    L9:
        th = move-exception;
        throw th;
    L5:
        if (zza == null) goto L7;
    L13:
        zzco r4 = zza;     // Catch: Throwable -> L9
        monitor-exit(zzco.class);     // Catch: Throwable -> L9
        return r4;
    L7:
        if (PermissionChecker.checkSelfPermission(r3, "com.google.android.providers.gsf.permission.READ_GSERVICES") != 0) goto L11;
        zzco r5 = new zzco(r3);     // Catch: Throwable -> L9
    L12:
        zza = r5;     // Catch: Throwable -> L9
        goto L13
    L11:
        r5 = new zzco();     // Catch: Throwable -> L9
        goto L12
    }

    static synchronized void zze() {
        monitor-enter(zzco.class);
        zzco r3 = zza;     // Catch: Throwable -> L11
        if (r3 == null) goto L13;
        Context r4 = r3.zzb;     // Catch: Throwable -> L11
        if (r4 == null) goto L13;
        if (r3.zzc == null) goto L13;
        r4.getContentResolver().unregisterContentObserver(zza.zzc);     // Catch: Throwable -> L11
    L13:
        zza = null;     // Catch: Throwable -> L11
        monitor-exit(zzco.class);
        return;
    L11:
        th = move-exception;
        throw th;
    }

    @Override // com.google.android.gms.internal.auth.zzcl
    @Nullable
    public final /* bridge */ /* synthetic */ Object zzb(String r3) {
        return zzc(r3);
    }

    @Nullable
    public final String zzc(final String r5) {
        Context r3 = this.zzb;
        if (r3 != null) goto L5;
    L15:
        return null;
    L5:
        if (zzcc.zza(r3) == true) goto L15;
        return (String) zzcj.zza(new zzcm(this, r5));
    L9:
        e = move-exception;
        Log.e("GservicesLoader", "Unable to read GServices for: ".concat(String.valueOf(r5)), e);
        goto L15
    }

    final /* synthetic */ String zzd(String r3) {
        return zzcb.zza(this.zzb.getContentResolver(), r3, null);
    }

    private zzco(Context r4) {
        this.zzb = r4;
        zzcn r3 = new zzcn(this, null);
        this.zzc = r3;
        r4.getContentResolver().registerContentObserver(zzcb.zza, true, r3);
    }
}
