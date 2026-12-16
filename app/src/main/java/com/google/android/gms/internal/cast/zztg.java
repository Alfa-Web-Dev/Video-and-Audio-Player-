package com.google.android.gms.internal.cast;

/* JADX INFO: loaded from: classes3.dex */
final class zztg implements zztn {
    private final zztn[] zza;

    zztg(zztn... r3) {
        this.zza = r3;
    }

    @Override // com.google.android.gms.internal.cast.zztn
    public final zztm zzb(Class r5) {
        zztn[] r3 = this.zza;
        int r4 = 0;
    L4:
        if (r4 >= 2) goto L11;
        zztn r6 = r3[r4];
        if (r6.zzc(r5) == true) goto L8;
        r4 = r4 + 1;
        goto L4
    L8:
        return r6.zzb(r5);
    L11:
        throw new UnsupportedOperationException("No factory is available for message type: ".concat(r5.getName()));
    }

    @Override // com.google.android.gms.internal.cast.zztn
    public final boolean zzc(Class r5) {
        zztn[] r3 = this.zza;
        int r4 = 0;
    L4:
        if (r4 >= 2) goto L10;
        if (r3[r4].zzc(r5) == true) goto L7;
        r4 = r4 + 1;
        goto L4
    L7:
        return true;
    L10:
        return false;
    }
}
