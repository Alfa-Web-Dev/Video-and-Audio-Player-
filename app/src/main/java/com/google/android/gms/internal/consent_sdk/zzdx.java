package com.google.android.gms.internal.consent_sdk;

import java.util.NoSuchElementException;

/* JADX INFO: loaded from: classes3.dex */
final class zzdx extends zzeb {
    private final Object zza;
    private boolean zzb;

    zzdx(Object r3) {
        this.zza = r3;
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        if (this.zzb == true) goto L6;
        return true;
    L6:
        return false;
    }

    @Override // java.util.Iterator
    public final Object next() {
        if (this.zzb == true) goto L7;
        this.zzb = true;
        return this.zza;
    L7:
        throw new NoSuchElementException();
    }
}
