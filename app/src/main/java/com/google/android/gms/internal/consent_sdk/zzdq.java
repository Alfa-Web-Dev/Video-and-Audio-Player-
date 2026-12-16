package com.google.android.gms.internal.consent_sdk;

import com.tiktok.appevents.edp.TTEDPEventConstants;
import java.util.NoSuchElementException;

/* JADX INFO: loaded from: classes3.dex */
abstract class zzdq extends zzec {
    private final int zza;
    private int zzb;

    protected zzdq(int r3, int r4) {
        zzdj.zzb(r4, r3, TTEDPEventConstants.EDP_EVENT_PROPERTY_INDEX);
        this.zza = r3;
        this.zzb = r4;
    }

    @Override // java.util.Iterator, java.util.ListIterator
    public final boolean hasNext() {
        if (this.zzb >= this.zza) goto L6;
        return true;
    L6:
        return false;
    }

    @Override // java.util.ListIterator
    public final boolean hasPrevious() {
        if (this.zzb <= 0) goto L6;
        return true;
    L6:
        return false;
    }

    @Override // java.util.Iterator, java.util.ListIterator
    public final Object next() {
        if (hasNext() == false) goto L7;
        int r3 = this.zzb;
        this.zzb = r3 + 1;
        return zza(r3);
    L7:
        throw new NoSuchElementException();
    }

    @Override // java.util.ListIterator
    public final int nextIndex() {
        return this.zzb;
    }

    @Override // java.util.ListIterator
    public final Object previous() {
        if (hasPrevious() == false) goto L7;
        int r3 = this.zzb - 1;
        this.zzb = r3;
        return zza(r3);
    L7:
        throw new NoSuchElementException();
    }

    @Override // java.util.ListIterator
    public final int previousIndex() {
        return this.zzb - 1;
    }

    protected abstract Object zza(int r3);
}
