package com.google.android.gms.internal.cast;

import java.util.ListIterator;

/* JADX INFO: loaded from: classes3.dex */
final class zzuu implements ListIterator {
    final ListIterator zza;
    final /* synthetic */ int zzb;
    final /* synthetic */ zzuw zzc;

    zzuu(zzuw r3, int r4) {
        this.zzc = r3;
        this.zzb = r4;
        this.zza = zzuw.zza(r3).listIterator(r4);
    }

    @Override // java.util.ListIterator
    public final /* synthetic */ void add(Object r3) {
        String r4 = (String) r3;
        throw new UnsupportedOperationException();
    }

    @Override // java.util.ListIterator, java.util.Iterator
    public final boolean hasNext() {
        return this.zza.hasNext();
    }

    @Override // java.util.ListIterator
    public final boolean hasPrevious() {
        return this.zza.hasPrevious();
    }

    @Override // java.util.ListIterator, java.util.Iterator
    public final /* bridge */ /* synthetic */ Object next() {
        return (String) this.zza.next();
    }

    @Override // java.util.ListIterator
    public final int nextIndex() {
        return this.zza.nextIndex();
    }

    @Override // java.util.ListIterator
    public final /* bridge */ /* synthetic */ Object previous() {
        return (String) this.zza.previous();
    }

    @Override // java.util.ListIterator
    public final int previousIndex() {
        return this.zza.previousIndex();
    }

    @Override // java.util.ListIterator, java.util.Iterator
    public final void remove() {
        throw new UnsupportedOperationException();
    }

    @Override // java.util.ListIterator
    public final /* synthetic */ void set(Object r3) {
        String r4 = (String) r3;
        throw new UnsupportedOperationException();
    }
}
