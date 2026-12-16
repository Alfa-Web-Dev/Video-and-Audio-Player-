package com.google.android.gms.internal.fido;

/* JADX INFO: loaded from: classes3.dex */
final class zzar extends zzao {
    private final zzat zza;

    zzar(zzat r3, int r4) {
        super(r3.size(), r4);
        this.zza = r3;
    }

    @Override // com.google.android.gms.internal.fido.zzao
    protected final Object zza(int r3) {
        return this.zza.get(r3);
    }
}
