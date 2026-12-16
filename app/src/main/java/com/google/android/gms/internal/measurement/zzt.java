package com.google.android.gms.internal.measurement;

import androidx.core.app.NotificationCompat;
import java.util.List;

/* JADX INFO: loaded from: classes3.dex */
public final class zzt extends zzai {
    private final zzr zza;

    public zzt(zzr r6) {
        super("internal.logger");
        this.zza = r6;
        this.zze.put("log", new zzs(this, false, true));
        this.zze.put(NotificationCompat.GROUP_KEY_SILENT, new zzp(this, NotificationCompat.GROUP_KEY_SILENT));
        ((zzai) this.zze.get(NotificationCompat.GROUP_KEY_SILENT)).zzm("log", new zzs(this, true, true));
        this.zze.put("unmonitored", new zzq(this, "unmonitored"));
        ((zzai) this.zze.get("unmonitored")).zzm("log", new zzs(this, false, false));
    }

    @Override // com.google.android.gms.internal.measurement.zzai
    public final zzao zza(zzg r3, List r4) {
        return zzao.zzf;
    }

    final /* synthetic */ zzr zzb() {
        return this.zza;
    }
}
