package com.google.android.gms.internal.play_billing;

import java.util.Map;

/* JADX INFO: loaded from: classes3.dex */
final class zzgw implements Map.Entry {
    private final Map.Entry zza;

    /* synthetic */ zzgw(Map.Entry r3, zzgy r4) {
        this.zza = r3;
    }

    @Override // java.util.Map.Entry
    public final Object getKey() {
        return this.zza.getKey();
    }

    @Override // java.util.Map.Entry
    public final Object getValue() {
        zzgz r3 = (zzgz) this.zza.getValue();
        if (r3 != null) goto L7;
        return null;
    L7:
        return r3.zzc();
    }

    @Override // java.util.Map.Entry
    public final Object setValue(Object r4) {
        if ((r4 instanceof zzhr) == false) goto L7;
        Map.Entry r3 = this.zza;
        zzhr r5 = ((zzgz) r3.getValue()).zza;
        r3.setValue(new zzgz((zzhr) r4));
        return r5;
    L7:
        throw new IllegalArgumentException("Lazy field only supports MessageLite values.");
    }

    public final zzgz zza() {
        return (zzgz) this.zza.getValue();
    }
}
