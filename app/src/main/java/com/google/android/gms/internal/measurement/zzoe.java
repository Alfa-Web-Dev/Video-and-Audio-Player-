package com.google.android.gms.internal.measurement;

import java.util.AbstractMap;
import java.util.Collections;
import java.util.Iterator;
import java.util.Map;
import java.util.Set;
import java.util.SortedMap;
import java.util.TreeMap;

/* JADX INFO: loaded from: classes3.dex */
class zzoe extends AbstractMap {
    private Object[] zza;
    private int zzb;
    private Map zzc;
    private boolean zzd;
    private volatile zzod zze;
    private Map zzf;

    private zzoe() {
        Map r3 = Collections.EMPTY_MAP;
        this.zzc = r3;
        this.zzf = r3;
    }

    private final Object zzl(int r7) {
        zzn();
        Object r3 = ((zzob) this.zza[r7]).getValue();
        Object[] r4 = this.zza;
        System.arraycopy(r4, r7 + 1, r4, r7, (this.zzb - r7) - 1);
        this.zzb--;
        if (this.zzc.isEmpty() == true) goto L5;
        Iterator r8 = zzo().entrySet().iterator();
        Object[] r5 = this.zza;
        int r6 = this.zzb;
        Map.Entry r9 = (Map.Entry) r8.next();
        r5[r6] = new zzob(this, (Comparable) r9.getKey(), r9.getValue());
        this.zzb++;
        r8.remove();
    L5:
        return r3;
    }

    private final int zzm(Comparable r5) {
        int r3 = this.zzb;
        int r4 = r3 - 1;
        int r6 = 0;
        if (r4 < 0) goto L11;
        int r7 = r5.compareTo(((zzob) this.zza[r4]).zza());
        if (r7 > 0) goto L7;
        if (r7 != 0) goto L11;
        return r4;
    L7:
        return -(r3 + 1);
    L11:
        if (r6 > r4) goto L19;
        int r8 = (r6 + r4) / 2;
        int r9 = r5.compareTo(((zzob) this.zza[r8]).zza());
        if (r9 < 0) goto L14;
        if (r9 <= 0) goto L17;
        r6 = r8 + 1;
        goto L11
    L17:
        return r8;
    L14:
        r4 = r8 - 1;
        goto L11
    L19:
        return -(r6 + 1);
    }

    private final void zzn() {
        if (this.zzd == true) goto L6;
        return;
    L6:
        throw new UnsupportedOperationException();
    }

    private final SortedMap zzo() {
        zzn();
        if (this.zzc.isEmpty() == false) goto L8;
        if ((this.zzc instanceof TreeMap) == true) goto L8;
        TreeMap r3 = new TreeMap();
        this.zzc = r3;
        this.zzf = r3.descendingMap();
    L8:
        return (SortedMap) this.zzc;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final void clear() {
        zzn();
        if (this.zzb == 0) goto L6;
        this.zza = null;
        this.zzb = 0;
    L6:
        if (this.zzc.isEmpty() == true) goto L9;
        this.zzc.clear();
        return;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final boolean containsKey(Object r3) {
        Comparable r4 = (Comparable) r3;
        if (zzm(r4) < 0) goto L5;
        return true;
    L5:
        if (this.zzc.containsKey(r4) == true) goto L11;
        return false;
    L11:
        return true;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final Set entrySet() {
        if (this.zze != null) goto L6;
        this.zze = new zzod(this, null);
    L6:
        return this.zze;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final boolean equals(Object r8) {
        if (this != r8) goto L6;
        return true;
    L6:
        if ((r8 instanceof zzoe) == false) goto L8;
        zzoe r9 = (zzoe) r8;
        int r3 = size();
        if (r3 != r9.size()) goto L25;
        int r4 = this.zzb;
        if (r4 != r9.zzb) goto L24;
        int r5 = 0;
    L14:
        if (r5 >= r4) goto L19;
        if (zzd(r5).equals(r9.zzd(r5)) == false) goto L17;
        r5 = r5 + 1;
        goto L14
    L17:
        return false;
    L19:
        if (r4 != r3) goto L21;
        return true;
    L21:
        return this.zzc.equals(r9.zzc);
    L24:
        return entrySet().equals(r9.entrySet());
    L25:
        return false;
    L8:
        return super.equals(r8);
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final Object get(Object r3) {
        Comparable r4 = (Comparable) r3;
        int r5 = zzm(r4);
        if (r5 < 0) goto L7;
        return ((zzob) this.zza[r5]).getValue();
    L7:
        return this.zzc.get(r4);
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final int hashCode() {
        int r3 = this.zzb;
        int r4 = 0;
        int r5 = 0;
    L3:
        if (r4 >= r3) goto L6;
        r5 = r5 + this.zza[r4].hashCode();
        r4 = r4 + 1;
        goto L3
    L6:
        if (this.zzc.size() > 0) goto L8;
        return r5;
    L8:
        return r5 + this.zzc.hashCode();
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final /* bridge */ /* synthetic */ Object put(Object r3, Object r4) {
        return zzf((Comparable) r3, r4);
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final Object remove(Object r3) {
        zzn();
        Comparable r4 = (Comparable) r3;
        int r5 = zzm(r4);
        if (r5 < 0) goto L7;
        return zzl(r5);
    L7:
        if (this.zzc.isEmpty() == false) goto L11;
        return null;
    L11:
        return this.zzc.remove(r4);
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final int size() {
        return this.zzb + this.zzc.size();
    }

    public void zza() {
        if (this.zzd == false) goto L5;
        return;
    L5:
        if (this.zzc.isEmpty() == false) goto L7;
        Map r3 = Collections.EMPTY_MAP;
    L8:
        this.zzc = r3;
        if (this.zzf.isEmpty() == false) goto L11;
        Map r4 = Collections.EMPTY_MAP;
    L12:
        this.zzf = r4;
        this.zzd = true;
        return;
    L11:
        r4 = Collections.unmodifiableMap(this.zzf);
        goto L12
    L7:
        r3 = Collections.unmodifiableMap(this.zzc);
        goto L8
    }

    public final boolean zzb() {
        return this.zzd;
    }

    public final int zzc() {
        return this.zzb;
    }

    public final Map.Entry zzd(int r3) {
        if (r3 >= this.zzb) goto L7;
        return (zzob) this.zza[r3];
    L7:
        throw new ArrayIndexOutOfBoundsException(r3);
    }

    public final Iterable zze() {
        if (this.zzc.isEmpty() == false) goto L7;
        return Collections.EMPTY_SET;
    L7:
        return this.zzc.entrySet();
    }

    public final Object zzf(Comparable r5, Object r6) {
        zzn();
        int r3 = zzm(r5);
        if (r3 >= 0) goto L5;
        zzn();
        if (this.zza != null) goto L9;
        this.zza = new Object[16];
    L9:
        int r4 = -(r3 + 1);
        if (r4 < 16) goto L14;
        return zzo().put(r5, r6);
    L14:
        if (this.zzb != 16) goto L16;
        zzob r7 = (zzob) this.zza[15];
        this.zzb = 15;
        zzo().put(r7.zza(), r7.getValue());
    L16:
        Object[] r8 = this.zza;
        int r9 = r8.length;
        System.arraycopy(r8, r4, r8, r4 + 1, 15 - r4);
        this.zza[r4] = new zzob(this, r5, r6);
        this.zzb++;
        return null;
    L5:
        return ((zzob) this.zza[r3]).setValue(r6);
    }

    final /* synthetic */ Object zzg(int r3) {
        return zzl(r3);
    }

    final /* synthetic */ void zzh() {
        zzn();
    }

    final /* synthetic */ Object[] zzi() {
        return this.zza;
    }

    final /* synthetic */ int zzj() {
        return this.zzb;
    }

    final /* synthetic */ Map zzk() {
        return this.zzc;
    }

    /* synthetic */ zzoe(byte[] r3) {
        Map r4 = Collections.EMPTY_MAP;
        this.zzc = r4;
        this.zzf = r4;
    }
}
