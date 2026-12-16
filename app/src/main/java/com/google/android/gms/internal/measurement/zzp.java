package com.google.android.gms.internal.measurement;

import androidx.core.app.NotificationCompat;
import java.util.List;
import java.util.Objects;

/* JADX INFO: loaded from: classes3.dex */
final class zzp extends zzai {
    zzp(zzt r3, String r4) {
        Objects.requireNonNull(r3);
        super(NotificationCompat.GROUP_KEY_SILENT);
    }

    @Override // com.google.android.gms.internal.measurement.zzai
    public final zzao zza(zzg r3, List r4) {
        return this;
    }
}
