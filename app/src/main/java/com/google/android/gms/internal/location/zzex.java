package com.google.android.gms.internal.location;

import com.tiktok.appevents.edp.TTEDPEventConstants;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.ListIterator;
import java.util.RandomAccess;
import javax.annotation.CheckForNull;

/* JADX INFO: loaded from: classes3.dex */
public abstract class zzex extends zzeu implements List, RandomAccess {
    private static final zzfa zza = null;

    static {
        zza = new zzev(zzey.zza, 0);
    }

    zzex() {
    }

    public static zzex zzi() {
        return zzey.zza;
    }

    public static zzex zzj(Collection r3) {
        if ((r3 instanceof zzeu) == false) goto L8;
        zzex r4 = ((zzeu) r3).zze();
        if (r4.zzf() == false) goto L19;
        Object[] r5 = r4.toArray();
        return zzk(r5, r5.length);
    L19:
        return r4;
    L8:
        Object[] r6 = r3.toArray();
        int r7 = r6.length;
        int r8 = 0;
    L9:
        if (r8 >= r7) goto L16;
        if (r6[r8] == null) goto L13;
        r8 = r8 + 1;
        goto L9
    L13:
        StringBuilder r9 = new StringBuilder(String.valueOf(r8).length() + 9);
        r9.append("at index ");
        r9.append(r8);
        throw new NullPointerException(r9.toString());
    L16:
        return zzk(r6, r7);
    }

    static zzex zzk(Object[] r3, int r4) {
        if (r4 != 0) goto L6;
        return zzey.zza;
    L6:
        return new zzey(r3, r4);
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
    public final boolean contains(@CheckForNull Object r3) {
        if (indexOf(r3) < 0) goto L6;
        return true;
    L6:
        return false;
    }

    @Override // java.util.Collection, java.util.List
    public final boolean equals(@CheckForNull Object r7) {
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
        if (zzeq.zza(get(r4), r8.get(r4)) == false) goto L17;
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
        if (zzeq.zza(r5.next(), r9.next()) == true) goto L22;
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

    @Override // java.util.List
    public final int indexOf(@CheckForNull Object r5) {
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

    @Override // com.google.android.gms.internal.location.zzeu, java.util.AbstractCollection, java.util.Collection, java.lang.Iterable
    public final /* synthetic */ Iterator iterator() {
        return zzl(0);
    }

    @Override // java.util.List
    public final int lastIndexOf(@CheckForNull Object r4) {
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
        return zzl(0);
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
        return zzh(r3, r4);
    }

    @Override // com.google.android.gms.internal.location.zzeu
    public final zzez zza() {
        return zzl(0);
    }

    @Override // com.google.android.gms.internal.location.zzeu
    @Deprecated
    public final zzex zze() {
        return this;
    }

    @Override // com.google.android.gms.internal.location.zzeu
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

    public zzex zzh(int r3, int r4) {
        zzer.zze(r3, r4, size());
        int r5 = r4 - r3;
        if (r5 != size()) goto L5;
        return this;
    L5:
        if (r5 != 0) goto L9;
        return zzey.zza;
    L9:
        return new zzew(this, r3, r5);
    }

    public final zzfa zzl(int r3) {
        zzer.zzd(r3, size(), TTEDPEventConstants.EDP_EVENT_PROPERTY_INDEX);
        if (isEmpty() == false) goto L7;
        return zza;
    L7:
        return new zzev(this, r3);
    }

    @Override // java.util.List
    public final /* bridge */ /* synthetic */ ListIterator listIterator(int r3) {
        return zzl(r3);
    }
}
