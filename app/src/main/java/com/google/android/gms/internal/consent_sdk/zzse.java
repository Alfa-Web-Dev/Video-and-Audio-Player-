package com.google.android.gms.internal.consent_sdk;

import java.util.Map;
import java.util.Objects;

/* JADX INFO: loaded from: classes3.dex */
final class zzse implements Map.Entry, Comparable {
    final /* synthetic */ zzsi zza;
    private final Comparable zzb;
    private Object zzc;

    zzse(zzsi r3, Comparable r4, Object r5) {
        Objects.requireNonNull(r3);
        this.zza = r3;
        this.zzb = r4;
        this.zzc = r5;
    }

    private static final boolean zzb(Object r3, Object r4) {
        if (r3 != null) goto L9;
        if (r4 == null) goto L6;
        return false;
    L6:
        return true;
    L9:
        return r3.equals(r4);
    }

    @Override // java.lang.Comparable
    public final /* bridge */ /* synthetic */ int compareTo(Object r3) {
        Comparable r4 = ((zzse) r3).zzb;
        return this.zzb.compareTo(r4);
    }

    @Override // java.util.Map.Entry
    public final boolean equals(Object r5) {
        if (r5 != this) goto L6;
        return true;
    L6:
        if ((r5 instanceof Map.Entry) == true) goto L8;
        return false;
    L8:
        Map.Entry r6 = (Map.Entry) r5;
        if (zzb(this.zzb, r6.getKey()) == true) goto L11;
    L13:
        return false;
    L11:
        if (zzb(this.zzc, r6.getValue()) == false) goto L13;
        return true;
    }

    @Override // java.util.Map.Entry
    public final /* synthetic */ Object getKey() {
        return this.zzb;
    }

    @Override // java.util.Map.Entry
    public final Object getValue() {
        return this.zzc;
    }

    @Override // java.util.Map.Entry
    public final int hashCode() {
        Comparable r3 = this.zzb;
        int r4 = 0;
        if (r3 != null) goto L5;
        int r5 = 0;
    L6:
        Object r6 = this.zzc;
        if (r6 == null) goto L11;
        r4 = r6.hashCode();
    L11:
        return r5 ^ r4;
    L5:
        r5 = r3.hashCode();
        goto L6
    }

    @Override // java.util.Map.Entry
    public final Object setValue(Object r3) {
        zzsi.zzi(this.zza);
        Object r4 = this.zzc;
        this.zzc = r3;
        return r4;
    }

    public final String toString() {
        return String.valueOf(this.zzb) + "=" + String.valueOf(this.zzc);
    }

    public final Comparable zza() {
        return this.zzb;
    }
}
