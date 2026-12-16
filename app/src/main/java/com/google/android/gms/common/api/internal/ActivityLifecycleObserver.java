package com.google.android.gms.common.api.internal;

import android.app.Activity;
import androidx.annotation.NonNull;
import com.google.android.gms.common.annotation.KeepForSdk;

/* JADX INFO: loaded from: classes3.dex */
@KeepForSdk
public abstract class ActivityLifecycleObserver {
    public ActivityLifecycleObserver() {
    }

    @NonNull
    @KeepForSdk
    public static final ActivityLifecycleObserver of(@NonNull Activity r3) {
        return new zab(zaa.zaa(r3));
    }

    @NonNull
    @KeepForSdk
    public abstract ActivityLifecycleObserver onStopCallOnce(@NonNull Runnable r3);
}
