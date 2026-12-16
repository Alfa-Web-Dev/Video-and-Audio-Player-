package com.google.android.gms.internal.cast;

import java.util.NoSuchElementException;

/* JADX INFO: loaded from: classes3.dex */
final class zzrd extends zzrf {
    final /* synthetic */ zzrm zza;
    private int zzb;
    private final int zzc;

    zzrd(zzrm r3) {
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

    @Override // com.google.android.gms.internal.cast.zzrh
    public final byte zza() {
        int r3 = this.zzb;
        if (r3 >= this.zzc) goto L7;
        this.zzb = r3 + 1;
        return this.zza.zzb(r3);
    L7:
        throw new NoSuchElementException();
    }
}
