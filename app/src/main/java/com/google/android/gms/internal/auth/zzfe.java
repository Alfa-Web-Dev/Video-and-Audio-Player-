package com.google.android.gms.internal.auth;

import java.util.AbstractList;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.List;
import java.util.RandomAccess;

/* JADX INFO: loaded from: classes3.dex */
public final class zzfe extends zzdr implements RandomAccess, zzff {

    @Deprecated
    public static final zzff zza = null;
    private static final zzfe zzb = null;
    private final List zzc;

    static {
        zzfe r3 = new zzfe(false);
        zzb = r3;
        zza = r3;
    }

    public zzfe() {
        this(10);
    }

    private static String zzh(Object r3) {
        if ((r3 instanceof String) == false) goto L7;
        return (String) r3;
    L7:
        if ((r3 instanceof zzef) == false) goto L11;
        return ((zzef) r3).zzl(zzfa.zzb);
    L11:
        return zzfa.zzd((byte[]) r3);
    }

    @Override // com.google.android.gms.internal.auth.zzdr, java.util.AbstractList, java.util.List
    public final /* bridge */ /* synthetic */ void add(int r3, Object r4) {
        zza();
        this.zzc.add(r3, (String) r4);
        ((AbstractList) this).modCount++;
    }

    @Override // com.google.android.gms.internal.auth.zzdr, java.util.AbstractList, java.util.List
    public final boolean addAll(int r3, Collection r4) {
        zza();
        if ((r4 instanceof zzff) == false) goto L5;
        r4 = ((zzff) r4).zzg();
    L5:
        boolean r5 = this.zzc.addAll(r3, r4);
        ((AbstractList) this).modCount++;
        return r5;
    }

    @Override // com.google.android.gms.internal.auth.zzdr, java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.util.List
    public final void clear() {
        zza();
        this.zzc.clear();
        ((AbstractList) this).modCount++;
    }

    @Override // java.util.AbstractList, java.util.List
    public final /* bridge */ /* synthetic */ Object get(int r3) {
        return zzf(r3);
    }

    @Override // com.google.android.gms.internal.auth.zzdr, java.util.AbstractList, java.util.List
    public final /* bridge */ /* synthetic */ Object remove(int r3) {
        zza();
        Object r4 = this.zzc.remove(r3);
        ((AbstractList) this).modCount++;
        return zzh(r4);
    }

    @Override // com.google.android.gms.internal.auth.zzdr, java.util.AbstractList, java.util.List
    public final /* bridge */ /* synthetic */ Object set(int r3, Object r4) {
        zza();
        List r5 = this.zzc;
        return zzh(r5.set(r3, (String) r4));
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final int size() {
        return this.zzc.size();
    }

    @Override // com.google.android.gms.internal.auth.zzez
    public final /* bridge */ /* synthetic */ zzez zzd(int r3) {
        if (r3 < size()) goto L7;
        ArrayList r4 = new ArrayList(r3);
        r4.addAll(this.zzc);
        return new zzfe(r4);
    L7:
        throw new IllegalArgumentException();
    }

    @Override // com.google.android.gms.internal.auth.zzff
    public final zzff zze() {
        if (zzc() == true) goto L5;
        return this;
    L5:
        return new zzhe(this);
    }

    public final String zzf(int r3) {
        Object r4 = this.zzc.get(r3);
        if ((r4 instanceof String) == false) goto L7;
        return (String) r4;
    L7:
        if ((r4 instanceof zzef) == false) goto L12;
        zzef r5 = (zzef) r4;
        String r6 = r5.zzl(zzfa.zzb);
        if (r5.zzh() == false) goto L11;
        this.zzc.set(r3, r6);
    L11:
        return r6;
    L12:
        byte[] r7 = (byte[]) r4;
        String r8 = zzfa.zzd(r7);
        if (zzhn.zzb(r7) == false) goto L15;
        this.zzc.set(r3, r8);
    L15:
        return r8;
    }

    @Override // com.google.android.gms.internal.auth.zzff
    public final List zzg() {
        return Collections.unmodifiableList(this.zzc);
    }

    public zzfe(int r3) {
        ArrayList r4 = new ArrayList(r3);
        super(true);
        this.zzc = r4;
    }

    private zzfe(ArrayList r3) {
        super(true);
        this.zzc = r3;
    }

    private zzfe(boolean r3) {
        super(false);
        this.zzc = Collections.EMPTY_LIST;
    }

    @Override // com.google.android.gms.internal.auth.zzdr, java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean addAll(Collection r3) {
        return addAll(size(), r3);
    }
}
