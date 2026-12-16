package com.google.android.gms.internal.auth;

import java.io.Serializable;
import java.util.Arrays;
import javax.annotation.CheckForNull;

/* JADX INFO: loaded from: classes3.dex */
final class zzdn implements Serializable, zzdj {
    final Object zza;

    zzdn(Object r3) {
        this.zza = r3;
    }

    public final boolean equals(@CheckForNull Object r3) {
        if ((r3 instanceof zzdn) == false) goto L12;
        Object r4 = this.zza;
        Object r5 = ((zzdn) r3).zza;
        if (r4 != r5) goto L7;
        return true;
    L7:
        if (r4.equals(r5) == true) goto L13;
        return false;
    L13:
        return true;
    L12:
        return false;
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{this.zza});
    }

    public final String toString() {
        return "Suppliers.ofInstance(" + this.zza.toString() + ")";
    }

    @Override // com.google.android.gms.internal.auth.zzdj
    public final Object zza() {
        return this.zza;
    }
}
