package com.google.android.gms.common.api.internal;

import android.app.Activity;
import android.content.ContextWrapper;
import android.content.Intent;
import android.os.Bundle;
import androidx.annotation.MainThread;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.google.android.gms.common.annotation.KeepForSdk;
import com.google.android.gms.common.internal.Preconditions;
import java.io.FileDescriptor;
import java.io.PrintWriter;

/* JADX INFO: loaded from: classes3.dex */
@KeepForSdk
public class LifecycleCallback {

    @NonNull
    @KeepForSdk
    protected final LifecycleFragment mLifecycleFragment;

    @KeepForSdk
    protected LifecycleCallback(@NonNull LifecycleFragment r3) {
        this.mLifecycleFragment = r3;
    }

    @NonNull
    @KeepForSdk
    public static LifecycleFragment getFragment(@NonNull Activity r3) {
        return getFragment(new LifecycleActivity(r3));
    }

    @KeepForSdk
    @MainThread
    public void dump(@NonNull String r3, @Nullable FileDescriptor r4, @NonNull PrintWriter r5, @Nullable String[] r6) {
    }

    @NonNull
    @KeepForSdk
    public Activity getActivity() {
        Activity r3 = this.mLifecycleFragment.getLifecycleActivity();
        Preconditions.checkNotNull(r3);
        return r3;
    }

    @KeepForSdk
    @MainThread
    public void onActivityResult(int r3, int r4, @Nullable Intent r5) {
    }

    @KeepForSdk
    @MainThread
    public void onCreate(@Nullable Bundle r3) {
    }

    @KeepForSdk
    @MainThread
    public void onDestroy() {
    }

    @KeepForSdk
    @MainThread
    public void onResume() {
    }

    @KeepForSdk
    @MainThread
    public void onSaveInstanceState(@NonNull Bundle r3) {
    }

    @KeepForSdk
    @MainThread
    public void onStart() {
    }

    @KeepForSdk
    @MainThread
    public void onStop() {
    }

    @NonNull
    @KeepForSdk
    public static LifecycleFragment getFragment(@NonNull ContextWrapper r3) {
        throw new UnsupportedOperationException();
    }

    @NonNull
    @KeepForSdk
    protected static LifecycleFragment getFragment(@NonNull LifecycleActivity r3) {
        if (r3.zza() == false) goto L7;
        return zzd.zza(r3.zzd());
    L7:
        if (r3.zzb() == false) goto L11;
        return zza.zza(r3.zzc());
    L11:
        throw new IllegalArgumentException("Can't get fragment for unexpected activity.");
    }
}
