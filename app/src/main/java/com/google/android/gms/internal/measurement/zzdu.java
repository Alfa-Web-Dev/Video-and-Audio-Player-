package com.google.android.gms.internal.measurement;

import androidx.annotation.BinderThread;
import java.util.Objects;

/* JADX INFO: loaded from: classes3.dex */
final class zzdu extends zzcw {
    final /* synthetic */ Runnable zza;

    zzdu(zzdv r3, Runnable r4) {
        this.zza = r4;
        Objects.requireNonNull(r3);
    }

    @Override // com.google.android.gms.internal.measurement.zzcx
    @BinderThread
    public final void zze() {
        this.zza.run();
    }
}
