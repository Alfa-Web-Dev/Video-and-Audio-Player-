package com.google.android.gms.common.api.internal;

import android.app.Activity;
import android.app.ActivityManager;
import android.app.Application;
import android.content.ComponentCallbacks2;
import android.content.res.Configuration;
import android.os.Bundle;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.google.android.gms.common.annotation.KeepForSdk;
import com.google.android.gms.common.util.ProcessUtils;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: loaded from: classes3.dex */
@KeepForSdk
public final class BackgroundDetector implements Application.ActivityLifecycleCallbacks, ComponentCallbacks2 {
    private static final BackgroundDetector zza = null;
    private final AtomicBoolean zzb;
    private final AtomicBoolean zzc;
    private final ArrayList zzd;
    private boolean zze;

    @KeepForSdk
    public interface BackgroundStateChangeListener {
        @KeepForSdk
        void onBackgroundStateChanged(boolean r3);
    }

    static {
        zza = new BackgroundDetector();
    }

    @KeepForSdk
    private BackgroundDetector() {
        this.zzb = new AtomicBoolean();
        this.zzc = new AtomicBoolean();
        this.zzd = new ArrayList();
        this.zze = false;
    }

    @NonNull
    @KeepForSdk
    public static BackgroundDetector getInstance() {
        return zza;
    }

    @KeepForSdk
    public static void initialize(@NonNull Application r3) {
        BackgroundDetector r4 = zza;
        monitor-enter(r4);
    L7:
        th = move-exception;
        throw th;
    L5:
        if (r4.zze == true) goto L9;
        r3.registerActivityLifecycleCallbacks(r4);     // Catch: Throwable -> L7
        r3.registerComponentCallbacks(r4);     // Catch: Throwable -> L7
        r4.zze = true;     // Catch: Throwable -> L7
    L9:
        monitor-exit(r4);     // Catch: Throwable -> L7
    }

    private final void zza(boolean r4) {
        BackgroundDetector r3 = zza;
        monitor-enter(r3);
        Iterator r5 = this.zzd.iterator();     // Catch: Throwable -> L8
    L6:
        if (r5.hasNext() == false) goto L10;
        ((BackgroundStateChangeListener) r5.next()).onBackgroundStateChanged(r4);     // Catch: Throwable -> L8
        goto L6
    L10:
        monitor-exit(r3);     // Catch: Throwable -> L8
        return;
    L8:
        th = move-exception;
        throw th;
    }

    @KeepForSdk
    public void addListener(@NonNull BackgroundStateChangeListener r3) {
        BackgroundDetector r4 = zza;
        monitor-enter(r4);
        this.zzd.add(r3);     // Catch: Throwable -> L7
        monitor-exit(r4);     // Catch: Throwable -> L7
        return;
    L7:
        th = move-exception;
        throw th;
    }

    @KeepForSdk
    public boolean isInBackground() {
        return this.zzb.get();
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityCreated(@NonNull Activity r3, @Nullable Bundle r4) {
        AtomicBoolean r5 = this.zzc;
        boolean r6 = this.zzb.compareAndSet(true, false);
        r5.set(true);
        if (r6 == false) goto L6;
        zza(false);
        return;
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityDestroyed(@NonNull Activity r3) {
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityPaused(@NonNull Activity r3) {
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityResumed(@NonNull Activity r4) {
        AtomicBoolean r5 = this.zzc;
        boolean r3 = this.zzb.compareAndSet(true, false);
        r5.set(true);
        if (r3 == false) goto L6;
        zza(false);
        return;
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivitySaveInstanceState(@NonNull Activity r3, @NonNull Bundle r4) {
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityStarted(@NonNull Activity r3) {
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityStopped(@NonNull Activity r3) {
    }

    @Override // android.content.ComponentCallbacks
    public final void onConfigurationChanged(@NonNull Configuration r3) {
    }

    @Override // android.content.ComponentCallbacks
    public final void onLowMemory() {
    }

    @Override // android.content.ComponentCallbacks2
    public final void onTrimMemory(int r3) {
        if (r3 == 20) goto L5;
        return;
    L5:
        if (this.zzb.compareAndSet(false, true) == false) goto L9;
        this.zzc.set(true);
        zza(true);
        return;
    }

    @KeepForSdk
    public boolean readCurrentStateIfPossible(boolean r3) {
        AtomicBoolean r4 = this.zzc;
        if (r4.get() == true) goto L13;
        if (ProcessUtils.zza() == true) goto L11;
        ActivityManager.RunningAppProcessInfo r5 = new ActivityManager.RunningAppProcessInfo();
        ActivityManager.getMyMemoryState(r5);
        if (r4.getAndSet(true) == true) goto L13;
        if (r5.importance <= 100) goto L13;
        this.zzb.set(true);
        goto L13
    L11:
        return r3;
    L13:
        return isInBackground();
    }
}
