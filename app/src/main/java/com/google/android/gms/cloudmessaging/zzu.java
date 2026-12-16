package com.google.android.gms.cloudmessaging;

import android.os.Bundle;

/* JADX INFO: loaded from: classes3.dex */
final class zzu extends zzs {
    zzu(int r3, int r4, Bundle r5) {
        super(r3, r4, r5);
    }

    @Override // com.google.android.gms.cloudmessaging.zzs
    final void zza(Bundle r3) {
        Bundle r4 = r3.getBundle("data");
        if (r4 != null) goto L5;
        r4 = Bundle.EMPTY;
    L5:
        zzd(r4);
    }

    @Override // com.google.android.gms.cloudmessaging.zzs
    final boolean zzb() {
        return false;
    }
}
