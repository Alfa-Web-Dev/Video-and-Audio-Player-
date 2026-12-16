package com.google.android.gms.internal.location;

/* JADX INFO: loaded from: classes3.dex */
final class zzev extends zzet {
    private final zzex zza;

    zzev(zzex r3, int r4) {
        super(r3.size(), r4);
        this.zza = r3;
    }

    @Override // com.google.android.gms.internal.location.zzet
    protected final Object zza(int r3) {
        return this.zza.get(r3);
    }
}
