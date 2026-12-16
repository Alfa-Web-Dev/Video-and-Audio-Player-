package com.google.android.gms.cloudmessaging;

import android.os.Bundle;

/* JADX INFO: loaded from: classes3.dex */
final class zzr extends zzs {
    zzr(int r3, int r4, Bundle r5) {
        super(r3, r4, r5);
    }

    @Override // com.google.android.gms.cloudmessaging.zzs
    final void zza(Bundle r4) {
        if (r4.getBoolean("ack", false) == false) goto L6;
        zzd(null);
        return;
    L6:
        zzc(new zzt(4, "Invalid response to one way request", null));
    }

    @Override // com.google.android.gms.cloudmessaging.zzs
    final boolean zzb() {
        return true;
    }
}
