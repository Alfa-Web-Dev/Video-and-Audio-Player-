package com.google.android.gms.internal.common;

/* JADX INFO: loaded from: classes3.dex */
final class zzae extends zzz {
    private final zzah zza;

    zzae(zzah r3, int r4) {
        super(r3.size(), r4);
        this.zza = r3;
    }

    @Override // com.google.android.gms.internal.common.zzz
    protected final Object zza(int r3) {
        return this.zza.get(r3);
    }
}
