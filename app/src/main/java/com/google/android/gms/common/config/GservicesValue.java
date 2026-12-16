package com.google.android.gms.common.config;

import android.os.Binder;
import android.os.StrictMode;
import android.util.Log;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.VisibleForTesting;
import com.google.android.gms.common.annotation.KeepForSdk;

/* JADX INFO: loaded from: classes3.dex */
@KeepForSdk
public abstract class GservicesValue<T> {
    private static final Object zzc = null;

    @NonNull
    protected final String zza;

    @NonNull
    protected final Object zzb;

    @Nullable
    private Object zzd;

    static {
        zzc = new Object();
    }

    protected GservicesValue(@NonNull String r3, @NonNull Object r4) {
        this.zzd = null;
        this.zza = r3;
        this.zzb = r4;
    }

    @KeepForSdk
    public static boolean isInitialized() {
        Object r3 = zzc;
        monitor-enter(r3);
        monitor-exit(r3);     // Catch: Throwable -> L7
        return false;
    L7:
        th = move-exception;
        throw th;
    }

    @NonNull
    @KeepForSdk
    public static GservicesValue<Float> value(@NonNull String r3, @NonNull Float r4) {
        return new zzd(r3, r4);
    }

    @NonNull
    @KeepForSdk
    public final T get() {
        T r3 = (T) this.zzd;
        if (r3 == null) goto L5;
        return r3;
    L5:
        StrictMode.ThreadPolicy r4 = StrictMode.allowThreadDiskReads();
        Object r5 = zzc;
        monitor-enter(r5);
        monitor-exit(r5);     // Catch: Throwable -> L28
        monitor-enter(r5);
        monitor-exit(r5);     // Catch: Throwable -> L25
        T r6 = (T) zza(this.zza);
    L18:
        StrictMode.setThreadPolicy(r4);
        return r6;
    L14:
        long r7 = Binder.clearCallingIdentity();     // Catch: Throwable -> L12
        Object r8 = zza(this.zza);     // Catch: Throwable -> L20
        Binder.restoreCallingIdentity(r7);     // Catch: Throwable -> L12
        r6 = (T) r8;
        goto L18
    L20:
        th = move-exception;
        Binder.restoreCallingIdentity(r7);     // Catch: Throwable -> L12
        throw th;     // Catch: Throwable -> L12
    L25:
        th = move-exception;
        throw th;
    L12:
        th = move-exception;
        StrictMode.setThreadPolicy(r4);
        throw th;
    L28:
        th = move-exception;
        throw th;
    }

    @NonNull
    @KeepForSdk
    @Deprecated
    public final T getBinderSafe() {
        return get();
    }

    @KeepForSdk
    @VisibleForTesting
    public void override(@NonNull T r3) {
        Log.w("GservicesValue", "GservicesValue.override(): test should probably call initForTests() first");
        this.zzd = r3;
        Object r4 = zzc;
        monitor-enter(r4);
        monitor-enter(r4);     // Catch: Throwable -> L8
        monitor-exit(r4);     // Catch: Throwable -> L10
        monitor-exit(r4);     // Catch: Throwable -> L8
        return;
    L10:
        th = move-exception;
        throw th;     // Catch: Throwable -> L8
    L8:
        th = move-exception;
        throw th;
    }

    @KeepForSdk
    @VisibleForTesting
    public void resetOverride() {
        this.zzd = null;
    }

    @NonNull
    protected abstract Object zza(@NonNull String r3);

    @NonNull
    @KeepForSdk
    public static GservicesValue<Integer> value(@NonNull String r3, @NonNull Integer r4) {
        return new zzc(r3, r4);
    }

    @NonNull
    @KeepForSdk
    public static GservicesValue<Long> value(@NonNull String r3, @NonNull Long r4) {
        return new zzb(r3, r4);
    }

    @NonNull
    @KeepForSdk
    public static GservicesValue<String> value(@NonNull String r3, @NonNull String r4) {
        return new zze(r3, r4);
    }

    @NonNull
    @KeepForSdk
    public static GservicesValue<Boolean> value(@NonNull String r3, boolean r4) {
        return new zza(r3, Boolean.valueOf(r4));
    }
}
