package com.google.android.gms.internal.cast;

import com.google.android.gms.cast.framework.media.MediaIntentReceiver;
import com.tiktok.appevents.edp.TTEDPEventConstants;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.ListIterator;
import java.util.RandomAccess;
import javax.annotation.CheckForNull;

/* JADX INFO: loaded from: classes3.dex */
public abstract class zzfh extends zzfd implements List, RandomAccess {
    private static final zzfy zza = null;
    public static final /* synthetic */ int zzd = 0;

    static {
        zza = new zzff(zzfo.zza, 0);
    }

    zzfh() {
    }

    static zzfh zzi(Object[] r3, int r4) {
        if (r4 != 0) goto L6;
        return zzfo.zza;
    L6:
        return new zzfo(r3, r4);
    }

    public static zzfh zzj(Collection r3) {
        if ((r3 instanceof zzfd) == false) goto L8;
        zzfh r4 = ((zzfd) r3).zzd();
        if (r4.zzf() == false) goto L10;
        Object[] r5 = r4.toArray();
        return zzi(r5, r5.length);
    L10:
        return r4;
    L8:
        Object[] r6 = r3.toArray();
        int r7 = r6.length;
        zzfn.zzb(r6, r7);
        return zzi(r6, r7);
    }

    public static zzfh zzk(Object r3, Object r4) {
        Object[] r5 = {MediaIntentReceiver.ACTION_TOGGLE_PLAYBACK, MediaIntentReceiver.ACTION_STOP_CASTING};
        zzfn.zzb(r5, 2);
        return zzi(r5, 2);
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

    @Override // com.google.android.gms.internal.cast.zzfd, java.util.AbstractCollection, java.util.Collection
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
        if (zzep.zza(get(r4), r8.get(r4)) == false) goto L17;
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
        if (zzep.zza(r5.next(), r9.next()) == true) goto L22;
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

    @Override // com.google.android.gms.internal.cast.zzfd, java.util.AbstractCollection, java.util.Collection, java.lang.Iterable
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

    @Override // com.google.android.gms.internal.cast.zzfd
    int zza(Object[] r3, int r4) {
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

    @Override // com.google.android.gms.internal.cast.zzfd
    @Deprecated
    public final zzfh zzd() {
        return this;
    }

    @Override // com.google.android.gms.internal.cast.zzfd
    public final zzfx zze() {
        return zzl(0);
    }

    public zzfh zzh(int r3, int r4) {
        zzeu.zzd(r3, r4, size());
        int r5 = r4 - r3;
        if (r5 != size()) goto L5;
        return this;
    L5:
        if (r5 != 0) goto L9;
        return zzfo.zza;
    L9:
        return new zzfg(this, r3, r5);
    }

    public final zzfy zzl(int r3) {
        zzeu.zzb(r3, size(), TTEDPEventConstants.EDP_EVENT_PROPERTY_INDEX);
        if (isEmpty() == false) goto L7;
        return zza;
    L7:
        return new zzff(this, r3);
    }

    @Override // java.util.List
    public final /* bridge */ /* synthetic */ ListIterator listIterator(int r3) {
        return zzl(r3);
    }
}
