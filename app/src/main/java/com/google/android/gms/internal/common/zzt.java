package com.google.android.gms.internal.common;

import java.io.IOException;
import java.util.Iterator;
import java.util.Objects;

/* JADX INFO: loaded from: classes3.dex */
final class zzt implements Iterable {
    final /* synthetic */ CharSequence zza;
    final /* synthetic */ zzw zzb;

    zzt(zzw r3, CharSequence r4) {
        this.zza = r4;
        Objects.requireNonNull(r3);
        this.zzb = r3;
    }

    @Override // java.lang.Iterable
    public final Iterator iterator() {
        return this.zzb.zze(this.zza);
    }

    public final String toString() {
        StringBuilder r3 = new StringBuilder();
        r3.append('[');
        Iterator r4 = iterator();
    L10:
        e = move-exception;
        throw new AssertionError(e);
    L4:
        if (r4.hasNext() == false) goto L12;
        r3.append(zzq.zza(r4.next(), ", "));     // Catch: IOException -> L10
    L7:
        if (r4.hasNext() == false) goto L12;
        r3.append(", ");     // Catch: IOException -> L10
        r3.append(zzq.zza(r4.next(), ", "));     // Catch: IOException -> L10
    L12:
        r3.append(']');
        return r3.toString();
    }
}
