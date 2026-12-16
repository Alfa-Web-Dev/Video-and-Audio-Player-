package com.google.android.gms.internal.measurement;

import android.database.ContentObserver;
import android.os.Handler;
import java.util.Objects;

/* JADX INFO: loaded from: classes3.dex */
final class zzjj extends ContentObserver {
    final /* synthetic */ zzjl zza;

    zzjj(zzjl r3, Handler r4) {
        Objects.requireNonNull(r3);
        this.zza = r3;
        super(null);
    }

    @Override // android.database.ContentObserver
    public final void onChange(boolean r3) {
        this.zza.zzb().set(true);
    }
}
