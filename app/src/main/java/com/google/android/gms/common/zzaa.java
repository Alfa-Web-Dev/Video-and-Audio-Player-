package com.google.android.gms.common;

import androidx.annotation.Nullable;
import com.google.android.gms.common.internal.Preconditions;
import com.google.android.gms.internal.common.zzah;
import java.util.List;

/* JADX INFO: loaded from: classes3.dex */
final class zzaa {

    @Nullable
    private String zza;
    private long zzb;
    private zzah zzc;
    private zzah zzd;

    zzaa() {
        this.zza = null;
        this.zzb = -1;
        this.zzc = zzah.zzj();
        this.zzd = zzah.zzj();
    }

    final zzaa zza(String r3) {
        this.zza = r3;
        return this;
    }

    final zzaa zzb(long r3) {
        this.zzb = r3;
        return this;
    }

    final zzaa zzc(List r3) {
        Preconditions.checkNotNull(r3);
        this.zzc = zzah.zzp(r3);
        return this;
    }

    final zzaa zzd(List r3) {
        Preconditions.checkNotNull(r3);
        this.zzd = zzah.zzp(r3);
        return this;
    }

    final zzab zze() {
        if (this.zza == null) goto L18;
        if (this.zzb < 0) goto L16;
        if (this.zzc.isEmpty() == false) goto L14;
        if (this.zzd.isEmpty() == false) goto L14;
        throw new IllegalStateException("Either orderedTestCerts or orderedProdCerts must have at least one cert");
    L14:
        return new zzab(this.zza, this.zzb, this.zzc, this.zzd, null);
    L16:
        throw new IllegalStateException("minimumStampedVersionNumber must be greater than or equal to 0");
    L18:
        throw new IllegalStateException("packageName must be defined");
    }
}
