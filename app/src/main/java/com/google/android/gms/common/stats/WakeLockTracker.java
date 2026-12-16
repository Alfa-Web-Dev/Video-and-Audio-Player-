package com.google.android.gms.common.stats;

import android.content.Context;
import android.content.Intent;
import androidx.annotation.NonNull;
import com.google.android.gms.common.annotation.KeepForSdk;
import java.util.List;

/* JADX INFO: loaded from: classes3.dex */
@KeepForSdk
@Deprecated
public class WakeLockTracker {
    private static final WakeLockTracker zza = null;

    static {
        zza = new WakeLockTracker();
    }

    public WakeLockTracker() {
    }

    @NonNull
    @KeepForSdk
    public static WakeLockTracker getInstance() {
        return zza;
    }

    @KeepForSdk
    public void registerAcquireEvent(@NonNull Context r3, @NonNull Intent r4, @NonNull String r5, @NonNull String r6, @NonNull String r7, int r8, @NonNull String r9) {
    }

    @KeepForSdk
    public void registerDeadlineEvent(@NonNull Context r3, @NonNull String r4, @NonNull String r5, @NonNull String r6, int r7, @NonNull List<String> r8, boolean r9, long r10) {
    }

    @KeepForSdk
    public void registerEvent(@NonNull Context r3, @NonNull String r4, int r5, @NonNull String r6, @NonNull String r7, @NonNull String r8, int r9, @NonNull List<String> r10) {
    }

    @KeepForSdk
    public void registerReleaseEvent(@NonNull Context r3, @NonNull Intent r4) {
    }

    @KeepForSdk
    public void registerEvent(@NonNull Context r3, @NonNull String r4, int r5, @NonNull String r6, @NonNull String r7, @NonNull String r8, int r9, @NonNull List<String> r10, long r11) {
    }
}
