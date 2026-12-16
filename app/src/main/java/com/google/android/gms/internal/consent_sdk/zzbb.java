package com.google.android.gms.internal.consent_sdk;

import android.app.Activity;
import android.app.Application;
import android.os.Bundle;
import androidx.annotation.Nullable;
import java.util.Objects;

/* JADX INFO: loaded from: classes3.dex */
final class zzbb implements Application.ActivityLifecycleCallbacks {
    final /* synthetic */ zzbe zza;
    private final Activity zzb;

    public zzbb(zzbe r3, Activity r4) {
        Objects.requireNonNull(r3);
        this.zza = r3;
        this.zzb = r4;
    }

    static /* bridge */ /* synthetic */ void zza(zzbb r3) {
        r3.zzb();
    }

    private final void zzb() {
        zzbe.zza(this.zza).unregisterActivityLifecycleCallbacks(this);
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityCreated(Activity r3, @Nullable Bundle r4) {
        zzbe r5 = this.zza;
        if (zzbe.zzb(r5) != null) goto L5;
        return;
    L5:
        if (r5.zza == false) goto L17;
        zzbe.zzb(r5).setOwnerActivity(r3);
        if (zzbe.zzd(r5) == null) goto L9;
        zzbe.zzd(r5).zza(r3);
    L9:
        zzbb r6 = (zzbb) zzbe.zze(r5).getAndSet(null);
        if (r6 == null) goto L13;
        r6.zzb();
        zzbb r7 = new zzbb(r5, r3);
        zzbe.zza(r5).registerActivityLifecycleCallbacks(r7);
        zzbe.zze(r5).set(r7);
    L13:
        if (zzbe.zzb(r5) == null) goto L18;
        zzbe.zzb(r5).show();
        return;
    L18:
        return;
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityDestroyed(Activity r4) {
        if (r4 == this.zzb) goto L6;
        return;
    L6:
        if (r4.isChangingConfigurations() == false) goto L13;
        zzbe r5 = this.zza;
        if (r5.zza == false) goto L13;
        if (zzbe.zzb(r5) == null) goto L13;
        zzbe.zzb(r5).dismiss();
        return;
    L13:
        this.zza.zzh(new zzg(3, "Activity is destroyed."));
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityPaused(Activity r3) {
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityResumed(Activity r3) {
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivitySaveInstanceState(Activity r3, Bundle r4) {
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityStarted(Activity r3) {
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityStopped(Activity r3) {
    }
}
