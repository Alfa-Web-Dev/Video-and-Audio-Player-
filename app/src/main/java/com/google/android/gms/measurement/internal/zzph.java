package com.google.android.gms.measurement.internal;

import android.content.Context;
import androidx.annotation.VisibleForTesting;
import com.google.android.gms.common.internal.Preconditions;

/* JADX INFO: loaded from: classes4.dex */
@VisibleForTesting
public final class zzph {
    final Context zza;

    @VisibleForTesting
    public zzph(Context r3) {
        Preconditions.checkNotNull(r3);
        Context r4 = r3.getApplicationContext();
        Preconditions.checkNotNull(r4);
        this.zza = r4;
    }
}
