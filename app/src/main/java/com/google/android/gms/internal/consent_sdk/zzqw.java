package com.google.android.gms.internal.consent_sdk;

import java.util.Map;

/* JADX INFO: loaded from: classes3.dex */
final class zzqw implements Map.Entry {
    private final Map.Entry zza;

    /* synthetic */ zzqw(Map.Entry r3, zzqy r4) {
        this.zza = r3;
    }

    @Override // java.util.Map.Entry
    public final Object getKey() {
        return this.zza.getKey();
    }

    @Override // java.util.Map.Entry
    public final Object getValue() {
        if (((zzqz) this.zza.getValue()) != null) goto L5;
        return null;
    L5:
        throw null;
    }

    @Override // java.util.Map.Entry
    public final Object setValue(Object r3) {
        if ((r3 instanceof zzrq) == false) goto L7;
        return ((zzqz) this.zza.getValue()).zzc((zzrq) r3);
    L7:
        throw new IllegalArgumentException("LazyField now only used for MessageSet, and the value of MessageSet must be an instance of MessageLite");
    }

    public final zzqz zza() {
        return (zzqz) this.zza.getValue();
    }
}
