package com.google.android.gms.stats;

import android.content.Context;
import android.content.Intent;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.legacy.content.WakefulBroadcastReceiver;
import com.google.android.gms.common.annotation.KeepForSdk;
import com.google.android.gms.common.internal.ShowFirstParty;

/* JADX INFO: loaded from: classes4.dex */
@ShowFirstParty
@KeepForSdk
public abstract class GCoreWakefulBroadcastReceiver extends WakefulBroadcastReceiver {
    public GCoreWakefulBroadcastReceiver() {
    }

    @KeepForSdk
    public static boolean completeWakefulIntent(@NonNull Context r3, @Nullable Intent r4) {
        if (r4 != null) goto L6;
        return false;
    L6:
        return WakefulBroadcastReceiver.completeWakefulIntent(r4);
    }
}
