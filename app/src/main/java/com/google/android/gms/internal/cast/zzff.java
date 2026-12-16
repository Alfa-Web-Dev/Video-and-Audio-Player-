package com.google.android.gms.internal.cast;

/* JADX INFO: loaded from: classes3.dex */
final class zzff extends zzex {
    private final zzfh zza;

    zzff(zzfh r3, int r4) {
        super(r3.size(), r4);
        this.zza = r3;
    }

    @Override // com.google.android.gms.internal.cast.zzex
    protected final Object zza(int r3) {
        return this.zza.get(r3);
    }
}
