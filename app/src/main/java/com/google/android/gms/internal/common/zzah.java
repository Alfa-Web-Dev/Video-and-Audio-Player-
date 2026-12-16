package com.google.android.gms.internal.common;

import com.tiktok.appevents.edp.TTEDPEventConstants;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.ListIterator;
import java.util.Objects;
import java.util.RandomAccess;

/* JADX INFO: loaded from: classes3.dex */
public abstract class zzah extends zzac implements List, RandomAccess {
    private static final zzal zza = null;
    public static final /* synthetic */ int zzd = 0;

    static {
        zza = new zzae(zzaj.zza, 0);
    }

    zzah() {
    }

    public static zzah zzj() {
        return zzaj.zza;
    }

    public static zzah zzk(Object r3) {
        Object[] r4 = {r3};
        zzai.zza(r4, 1);
        return zzq(r4, 1);
    }

    public static zzah zzl(Object r3, Object r4) {
        Object[] r5 = {r3, r4};
        zzai.zza(r5, 2);
        return zzq(r5, 2);
    }

    public static zzah zzm(Object r3, Object r4, Object r5) {
        Object[] r6 = {r3, r4, r5};
        zzai.zza(r6, 3);
        return zzq(r6, 3);
    }

    public static zzah zzn(Object r3, Object r4, Object r5, Object r6, Object r7, Object r8) {
        Object[] r9 = {r3, r4, r5, r6, r7, r8};
        zzai.zza(r9, 6);
        return zzq(r9, 6);
    }

    public static zzah zzo(Iterable r3) {
        r3.getClass();
        if ((r3 instanceof Collection) == true) goto L5;
        Iterator r4 = r3.iterator();
        if (r4.hasNext() == false) goto L9;
        Object r5 = r4.next();
        if (r4.hasNext() == false) goto L13;
        zzad r6 = new zzad(4);
        r6.zzb(r5);
        r6.zzc(r4);
        return r6.zzd();
    L13:
        return zzk(r5);
    L9:
        return zzaj.zza;
    L5:
        return zzp((Collection) r3);
    }

    public static zzah zzp(Collection r3) {
        if ((r3 instanceof zzac) == false) goto L8;
        zzah r4 = ((zzac) r3).zze();
        if (r4.zzf() == false) goto L10;
        Object[] r5 = r4.toArray();
        return zzq(r5, r5.length);
    L10:
        return r4;
    L8:
        Object[] r6 = r3.toArray();
        int r7 = r6.length;
        zzai.zza(r6, r7);
        return zzq(r6, r7);
    }

    static zzah zzq(Object[] r3, int r4) {
        if (r4 != 0) goto L6;
        return zzaj.zza;
    L6:
        return new zzaj(r3, r4);
    }

    @Override // java.util.List
    @Deprecated
    public final void add(int r3, Object r4) {
        throw new UnsupportedOperationException();
    }

    @Override // java.util.List
    @Deprecated
    public final boolean addAll(int r3, Collection r4) {
        throw new UnsupportedOperationException();
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public boolean contains(Object r3) {
        if (indexOf(r3) < 0) goto L6;
        return true;
    L6:
        return false;
    }

    @Override // java.util.Collection, java.util.List
    public final boolean equals(Object r7) {
        if (r7 != this) goto L6;
        return true;
    L6:
        if ((r7 instanceof List) == true) goto L8;
        return false;
    L8:
        List r8 = (List) r7;
        int r3 = size();
        if (r3 == r8.size()) goto L12;
        return false;
    L12:
        if ((r8 instanceof RandomAccess) == false) goto L20;
        int r4 = 0;
    L14:
        if (r4 >= r3) goto L19;
        if (Objects.equals(get(r4), r8.get(r4)) == false) goto L17;
        r4 = r4 + 1;
        goto L14
    L17:
        return false;
    L19:
        return true;
    L20:
        Iterator r5 = iterator();
        Iterator r9 = r8.iterator();
    L22:
        if (r5.hasNext() == false) goto L30;
        if (r9.hasNext() == false) goto L25;
        if (Objects.equals(r5.next(), r9.next()) == true) goto L22;
        return false;
    L25:
        return false;
    L30:
        if (r9.hasNext() == true) goto L32;
        return true;
    L32:
        return false;
    }

    @Override // java.util.Collection, java.util.List
    public final int hashCode() {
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

    public int indexOf(Object r5) {
        if (r5 != null) goto L5;
        return -1;
    L5:
        int r3 = size();
        int r4 = 0;
    L6:
        if (r4 >= r3) goto L11;
        if (r5.equals(get(r4)) == true) goto L9;
        r4 = r4 + 1;
        goto L6
    L9:
        return r4;
    L11:
        return -1;
    }

    @Override // com.google.android.gms.internal.common.zzac, java.util.AbstractCollection, java.util.Collection, java.lang.Iterable
    public final /* synthetic */ Iterator iterator() {
        return zzr(0);
    }

    public int lastIndexOf(Object r4) {
        if (r4 != null) goto L5;
        return -1;
    L5:
        int r3 = size() - 1;
    L6:
        if (r3 < 0) goto L11;
        if (r4.equals(get(r3)) == true) goto L9;
        r3 = r3 - 1;
        goto L6
    L9:
        return r3;
    L11:
        return -1;
    }

    @Override // java.util.List
    public final /* synthetic */ ListIterator listIterator() {
        return zzr(0);
    }

    @Override // java.util.List
    @Deprecated
    public final Object remove(int r3) {
        throw new UnsupportedOperationException();
    }

    @Override // java.util.List
    @Deprecated
    public final Object set(int r3, Object r4) {
        throw new UnsupportedOperationException();
    }

    public /* bridge */ /* synthetic */ List subList(int r3, int r4) {
        return zzi(r3, r4);
    }

    @Override // com.google.android.gms.internal.common.zzac
    public final zzak zza() {
        return zzr(0);
    }

    @Override // com.google.android.gms.internal.common.zzac
    @Deprecated
    public final zzah zze() {
        return this;
    }

    @Override // com.google.android.gms.internal.common.zzac
    int zzg(Object[] r3, int r4) {
        int r5 = size();
        int r6 = 0;
    L3:
        if (r6 >= r5) goto L5;
        r3[r6] = get(r6);
        r6 = r6 + 1;
        goto L3
    L5:
        return r5;
    }

    public zzah zzh() {
        if (size() > 1) goto L6;
        return this;
    L6:
        return new zzaf(this);
    }

    public zzah zzi(int r3, int r4) {
        zzr.zzd(r3, r4, size());
        int r5 = r4 - r3;
        if (r5 != size()) goto L5;
        return this;
    L5:
        if (r5 != 0) goto L9;
        return zzaj.zza;
    L9:
        return new zzag(this, r3, r5);
    }

    public final zzal zzr(int r3) {
        zzr.zzc(r3, size(), TTEDPEventConstants.EDP_EVENT_PROPERTY_INDEX);
        if (isEmpty() == false) goto L7;
        return zza;
    L7:
        return new zzae(this, r3);
    }

    @Override // java.util.List
    public final /* bridge */ /* synthetic */ ListIterator listIterator(int r3) {
        return zzr(r3);
    }
}
