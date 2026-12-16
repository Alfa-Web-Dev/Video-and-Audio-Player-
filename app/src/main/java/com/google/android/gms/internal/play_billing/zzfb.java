package com.google.android.gms.internal.play_billing;

import java.util.AbstractList;
import java.util.Collection;
import java.util.List;
import java.util.RandomAccess;

/* JADX INFO: loaded from: classes3.dex */
abstract class zzfb extends AbstractList implements zzgu {
    private boolean zza;

    zzfb(boolean r3) {
        this.zza = r3;
    }

    private void zze() {
        throw new UnsupportedOperationException();
    }

    @Override // java.util.AbstractList, java.util.List
    public void add(int r3, Object r4) {
        zza();
        super.add(r3, r4);
    }

    @Override // java.util.AbstractList, java.util.List
    public final boolean addAll(int r3, Collection r4) {
        zza();
        return super.addAll(r3, r4);
    }

    @Override // java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.util.List
    public final void clear() {
        zza();
        super.clear();
    }

    @Override // java.util.AbstractList, java.util.Collection, java.util.List
    public boolean equals(Object r7) {
        if (r7 != this) goto L6;
        return true;
    L6:
        if ((r7 instanceof List) == true) goto L9;
        return false;
    L9:
        if ((r7 instanceof RandomAccess) == false) goto L11;
        List r8 = (List) r7;
        int r3 = size();
        if (r3 != r8.size()) goto L21;
        int r4 = 0;
    L15:
        if (r4 >= r3) goto L20;
        if (get(r4).equals(r8.get(r4)) == false) goto L18;
        r4 = r4 + 1;
        goto L15
    L18:
        return false;
    L20:
        return true;
    L21:
        return false;
    L11:
        return super.equals(r7);
    }

    @Override // java.util.AbstractList, java.util.Collection, java.util.List
    public int hashCode() {
        int r3 = size();
        int r4 = 0;
        int r5 = 1;
    L3:
        if (r4 >= r3) goto L5;
        r5 = (r5 * 31) + get(r4).hashCode();
        r4 = r4 + 1;
        goto L3
    L5:
        return r5;
    }

    @Override // java.util.AbstractList, java.util.List
    public Object remove(int r3) {
        zza();
        return super.remove(r3);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean removeAll(Collection r3) {
        zza();
        return super.removeAll(r3);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean retainAll(Collection r3) {
        zza();
        return super.retainAll(r3);
    }

    @Override // java.util.AbstractList, java.util.List
    public Object set(int r3, Object r4) {
        zza();
        return super.set(r3, r4);
    }

    protected final void zza() {
        if (this.zza == true) goto L6;
        zze();
        return;
    }

    @Override // com.google.android.gms.internal.play_billing.zzgu
    public final void zzb() {
        if (this.zza == false) goto L6;
        this.zza = false;
        return;
    }

    @Override // com.google.android.gms.internal.play_billing.zzgu
    public final boolean zzc() {
        return this.zza;
    }

    @Override // java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.util.List
    public boolean add(Object r3) {
        zza();
        return super.add(r3);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public boolean addAll(Collection r3) {
        zza();
        return super.addAll(r3);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean remove(Object r3) {
        zza();
        int r4 = indexOf(r3);
        if (r4 != (-1)) goto L6;
        return false;
    L6:
        remove(r4);
        return true;
    }
}
