package com.google.android.gms.location;

import com.google.android.gms.common.internal.Preconditions;
import com.google.android.gms.common.internal.ShowFirstParty;

/* JADX INFO: loaded from: classes4.dex */
@ShowFirstParty
public final class zza {
    private long zza;

    public zza() {
        this.zza = Long.MIN_VALUE;
    }

    public final zza zza(long r3) {
        if (r3 < 0) goto L5;
        boolean r4 = true;
    L6:
        Preconditions.checkArgument(r4, "intervalMillis can't be negative.");
        this.zza = r3;
        return this;
    L5:
        r4 = false;
        goto L6
    }

    public final zzb zzb() {
        if (this.zza == Long.MIN_VALUE) goto L5;
        boolean r3 = true;
    L6:
        Preconditions.checkState(r3, "Must set intervalMillis.");
        return new zzb(this.zza, true, null, null, null, false, null, 0, null);
    L5:
        r3 = false;
        goto L6
    }
}
