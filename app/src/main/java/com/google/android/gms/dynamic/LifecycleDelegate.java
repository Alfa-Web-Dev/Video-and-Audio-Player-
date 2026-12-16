package com.google.android.gms.dynamic;

import android.app.Activity;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.google.android.gms.common.annotation.KeepForSdk;

/* JADX INFO: loaded from: classes3.dex */
@KeepForSdk
public interface LifecycleDelegate {
    @KeepForSdk
    void onCreate(@Nullable Bundle r3);

    @NonNull
    @KeepForSdk
    View onCreateView(@NonNull LayoutInflater r3, @Nullable ViewGroup r4, @Nullable Bundle r5);

    @KeepForSdk
    void onDestroy();

    @KeepForSdk
    void onDestroyView();

    @KeepForSdk
    void onInflate(@NonNull Activity r3, @NonNull Bundle r4, @Nullable Bundle r5);

    @KeepForSdk
    void onLowMemory();

    @KeepForSdk
    void onPause();

    @KeepForSdk
    void onResume();

    @KeepForSdk
    void onSaveInstanceState(@NonNull Bundle r3);

    @KeepForSdk
    void onStart();

    @KeepForSdk
    void onStop();
}
