package com.google.android.gms.internal.cast;

import java.util.AbstractList;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.List;
import java.util.RandomAccess;

/* JADX INFO: loaded from: classes3.dex */
public final class zzsw extends zzra implements RandomAccess, zzsx {

    @Deprecated
    public static final zzsx zza = null;
    private static final zzsw zzb = null;
    private final List zzc;

    static {
        zzsw r3 = new zzsw(false);
        zzb = r3;
        zza = r3;
    }

    public zzsw() {
        this(10);
    }

    private static String zzi(Object r3) {
        if ((r3 instanceof String) == false) goto L7;
        return (String) r3;
    L7:
        if ((r3 instanceof zzrm) == false) goto L11;
        return ((zzrm) r3).zzl(zzsq.zzb);
    L11:
        return zzsq.zzd((byte[]) r3);
    }

    @Override // com.google.android.gms.internal.cast.zzra, java.util.AbstractList, java.util.List
    public final /* bridge */ /* synthetic */ void add(int r3, Object r4) {
        zza();
        this.zzc.add(r3, (String) r4);
        ((AbstractList) this).modCount++;
    }

    @Override // com.google.android.gms.internal.cast.zzra, java.util.AbstractList, java.util.List
    public final boolean addAll(int r3, Collection r4) {
        zza();
        if ((r4 instanceof zzsx) == false) goto L5;
        r4 = ((zzsx) r4).zzh();
    L5:
        boolean r5 = this.zzc.addAll(r3, r4);
        ((AbstractList) this).modCount++;
        return r5;
    }

    @Override // com.google.android.gms.internal.cast.zzra, java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.util.List
    public final void clear() {
        zza();
        this.zzc.clear();
        ((AbstractList) this).modCount++;
    }

    @Override // java.util.AbstractList, java.util.List
    public final /* bridge */ /* synthetic */ Object get(int r3) {
        return zzf(r3);
    }

    @Override // com.google.android.gms.internal.cast.zzra, java.util.AbstractList, java.util.List
    public final /* bridge */ /* synthetic */ Object remove(int r3) {
        zza();
        Object r4 = this.zzc.remove(r3);
        ((AbstractList) this).modCount++;
        return zzi(r4);
    }

    @Override // com.google.android.gms.internal.cast.zzra, java.util.AbstractList, java.util.List
    public final /* bridge */ /* synthetic */ Object set(int r3, Object r4) {
        zza();
        List r5 = this.zzc;
        return zzi(r5.set(r3, (String) r4));
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final int size() {
        return this.zzc.size();
    }

    @Override // com.google.android.gms.internal.cast.zzsx
    public final zzsx zzd() {
        if (zzc() == true) goto L5;
        return this;
    L5:
        return new zzuw(this);
    }

    @Override // com.google.android.gms.internal.cast.zzsx
    public final Object zze(int r3) {
        return this.zzc.get(r3);
    }

    public final String zzf(int r3) {
        Object r4 = this.zzc.get(r3);
        if ((r4 instanceof String) == false) goto L7;
        return (String) r4;
    L7:
        if ((r4 instanceof zzrm) == false) goto L12;
        zzrm r5 = (zzrm) r4;
        String r6 = r5.zzl(zzsq.zzb);
        if (r5.zzi() == false) goto L11;
        this.zzc.set(r3, r6);
    L11:
        return r6;
    L12:
        byte[] r7 = (byte[]) r4;
        String r8 = zzsq.zzd(r7);
        if (zzvf.zzd(r7) == false) goto L15;
        this.zzc.set(r3, r8);
    L15:
        return r8;
    }

    @Override // com.google.android.gms.internal.cast.zzsp
    public final /* bridge */ /* synthetic */ zzsp zzg(int r3) {
        if (r3 < size()) goto L7;
        ArrayList r4 = new ArrayList(r3);
        r4.addAll(this.zzc);
        return new zzsw(r4);
    L7:
        throw new IllegalArgumentException();
    }

    @Override // com.google.android.gms.internal.cast.zzsx
    public final List zzh() {
        return Collections.unmodifiableList(this.zzc);
    }

    public zzsw(int r3) {
        ArrayList r4 = new ArrayList(r3);
        super(true);
        this.zzc = r4;
    }

    private zzsw(ArrayList r3) {
        super(true);
        this.zzc = r3;
    }

    private zzsw(boolean r3) {
        super(false);
        this.zzc = Collections.EMPTY_LIST;
    }

    @Override // com.google.android.gms.internal.cast.zzra, java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean addAll(Collection r3) {
        return addAll(size(), r3);
    }
}
