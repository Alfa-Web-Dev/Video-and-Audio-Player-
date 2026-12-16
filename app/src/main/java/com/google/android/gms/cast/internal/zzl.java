package com.google.android.gms.cast.internal;

import android.os.Bundle;
import com.google.android.gms.tasks.TaskCompletionSource;

/* JADX INFO: loaded from: classes3.dex */
final class zzl extends zzae {
    final /* synthetic */ TaskCompletionSource zza;

    zzl(zzn r3, TaskCompletionSource r4) {
        this.zza = r4;
    }

    @Override // com.google.android.gms.cast.internal.zzaf
    public final void zzb(Bundle r3) {
        this.zza.setResult(r3);
    }
}
