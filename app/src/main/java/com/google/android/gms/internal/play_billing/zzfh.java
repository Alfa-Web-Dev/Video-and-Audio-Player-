package com.google.android.gms.internal.play_billing;

import java.util.NoSuchElementException;
import java.util.Objects;

/* JADX INFO: loaded from: classes3.dex */
final class zzfh extends zzfi {
    final /* synthetic */ zzfp zza;
    private int zzb;
    private final int zzc;

    zzfh(zzfp r3) {
        Objects.requireNonNull(r3);
        this.zza = r3;
        this.zzb = 0;
        this.zzc = r3.zzd();
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        if (this.zzb >= this.zzc) goto L6;
        return true;
    L6:
        return false;
    }

    @Override // com.google.android.gms.internal.play_billing.zzfk
    public final byte zza() {
        int r3 = this.zzb;
        if (r3 >= this.zzc) goto L7;
        this.zzb = r3 + 1;
        return this.zza.zza(r3);
    L7:
        throw new NoSuchElementException();
    }
}
