package com.google.android.gms.flags;

import android.content.Context;
import android.util.Log;
import com.google.android.gms.dynamic.ObjectWrapper;
import com.google.android.gms.dynamite.DynamiteModule;
import com.google.android.gms.dynamite.descriptors.com.google.android.gms.flags.ModuleDescriptor;

/* JADX INFO: loaded from: classes3.dex */
public final class zzb {
    private boolean zza;
    private zze zzb;

    public zzb() {
        this.zza = false;
        this.zzb = null;
    }

    public final <T> T zza(Flag<T> r3) {
        monitor-enter(this);
    L8:
        th = move-exception;
        throw th;
    L4:
        if (this.zza == true) goto L10;
        T r4 = r3.zzc();     // Catch: Throwable -> L8
        monitor-exit(this);     // Catch: Throwable -> L8
        return r4;
    L10:
        monitor-exit(this);     // Catch: Throwable -> L8
        return r3.zza(this.zzb);
    }

    public final void zzb(Context r3) {
        monitor-enter(this);
    L7:
        th = move-exception;
        throw th;
    L4:
        if (this.zza == false) goto L20;
        monitor-exit(this);     // Catch: Throwable -> L7
        return;
    L20:
        zze r4 = zzd.asInterface(DynamiteModule.load(r3, DynamiteModule.PREFER_HIGHEST_OR_LOCAL_VERSION_NO_FORCE_STAGING, ModuleDescriptor.MODULE_ID).instantiate("com.google.android.gms.flags.impl.FlagProviderImpl"));     // Catch: Throwable -> L7 Throwable -> L11 DynamiteModule.LoadingException -> L13
        this.zzb = r4;     // Catch: Throwable -> L7 Throwable -> L11 DynamiteModule.LoadingException -> L13
        r4.init(ObjectWrapper.wrap(r3));     // Catch: Throwable -> L7 Throwable -> L11 DynamiteModule.LoadingException -> L13
        this.zza = true;     // Catch: Throwable -> L7 Throwable -> L11 DynamiteModule.LoadingException -> L13
    L15:
        monitor-exit(this);     // Catch: Throwable -> L7
        return;
    L11:
        e = move-exception;
        Log.w("FlagValueProvider", "Failed to initialize flags module.", e);     // Catch: Throwable -> L7
        goto L15
    }
}
