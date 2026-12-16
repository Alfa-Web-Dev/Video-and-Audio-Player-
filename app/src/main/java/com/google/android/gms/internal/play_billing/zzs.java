package com.google.android.gms.internal.play_billing;

import java.util.Objects;

/* JADX INFO: loaded from: classes3.dex */
final class zzs extends zzo {
    final /* synthetic */ zzt zzg;

    zzs(zzt r3) {
        Objects.requireNonNull(r3);
        this.zzg = r3;
    }

    @Override // com.google.android.gms.internal.play_billing.zzo
    protected final String zza() {
        zzp r3 = (zzp) this.zzg.zza.get();
        if (r3 != null) goto L7;
        return "Completer object has been garbage collected, future will fail soon";
    L7:
        return "tag=[" + String.valueOf(r3.zza) + "]";
    }
}
