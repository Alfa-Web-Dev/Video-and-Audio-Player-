package com.google.android.gms.internal.measurement;

import android.database.ContentObserver;
import android.os.Handler;
import java.util.Objects;

/* JADX INFO: loaded from: classes3.dex */
final class zzjw extends ContentObserver {
    zzjw(zzjy r3, Handler r4) {
        Objects.requireNonNull(r3);
        super(null);
    }

    @Override // android.database.ContentObserver
    public final void onChange(boolean r3) {
        zzkm.zzc();
    }
}
