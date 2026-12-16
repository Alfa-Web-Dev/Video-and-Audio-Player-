package com.google.android.gms.internal.measurement;

import java.util.Map;

/* JADX INFO: loaded from: classes3.dex */
final class zzmt implements Map.Entry {
    private final Map.Entry zza;

    /* synthetic */ zzmt(Map.Entry r3, byte[] r4) {
        this.zza = r3;
    }

    @Override // java.util.Map.Entry
    public final Object getKey() {
        return this.zza.getKey();
    }

    @Override // java.util.Map.Entry
    public final Object getValue() {
        if (((zzmv) this.zza.getValue()) != null) goto L5;
        return null;
    L5:
        throw null;
    }

    @Override // java.util.Map.Entry
    public final Object setValue(Object r3) {
        if ((r3 instanceof zznm) == false) goto L7;
        return ((zzmv) this.zza.getValue()).zza((zznm) r3);
    L7:
        throw new IllegalArgumentException("LazyField now only used for MessageSet, and the value of MessageSet must be an instance of MessageLite");
    }

    public final zzmv zza() {
        return (zzmv) this.zza.getValue();
    }
}
