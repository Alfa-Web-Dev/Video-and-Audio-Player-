package com.google.android.gms.internal.cast;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import androidx.annotation.Nullable;
import androidx.core.content.ContextCompat;
import androidx.media3.common.util.r;

/* JADX INFO: loaded from: classes3.dex */
public final class zzdw extends ContextCompat {
    @Nullable
    @Deprecated
    public static Intent zza(Context r3, @Nullable BroadcastReceiver r4, IntentFilter r5) {
        if (zzdv.zza() == false) goto L11;
        if (true == zzdv.zza()) goto L7;
        int r6 = 0;
    L9:
        return r.a(r3, r4, r5, r6);
    L7:
        r6 = 2;
        goto L9
    L11:
        return r3.registerReceiver(r4, r5);
    }
}
