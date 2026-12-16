package com.google.android.gms.internal.auth;

import java.util.AbstractMap;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.SortedMap;
import java.util.TreeMap;

/* JADX INFO: loaded from: classes3.dex */
class zzgv extends AbstractMap {
    private final int zza;
    private List zzb;
    private Map zzc;
    private boolean zzd;
    private volatile zzgt zze;
    private Map zzf;

    /* synthetic */ zzgv(int r3, zzgu r4) {
        this.zza = r3;
        this.zzb = Collections.EMPTY_LIST;
        Map r5 = Collections.EMPTY_MAP;
        this.zzc = r5;
        this.zzf = r5;
    }

    static /* bridge */ /* synthetic */ Object zzd(zzgv r3, int r4) {
        return r3.zzl(r4);
    }

    static /* bridge */ /* synthetic */ List zzf(zzgv r3) {
        return r3.zzb;
    }

    static /* bridge */ /* synthetic */ Map zzh(zzgv r3) {
        return r3.zzc;
    }

    static /* bridge */ /* synthetic */ void zzi(zzgv r3) {
        r3.zzn();
    }

    private final int zzk(Comparable r5) {
        int r3 = this.zzb.size();
        int r4 = r3 - 1;
        int r6 = 0;
        if (r4 < 0) goto L11;
        int r7 = r5.compareTo(((zzgp) this.zzb.get(r4)).zza());
        if (r7 > 0) goto L7;
        if (r7 != 0) goto L11;
        return r4;
    L7:
        return -(r3 + 1);
    L11:
        if (r6 > r4) goto L19;
        int r8 = (r6 + r4) / 2;
        int r9 = r5.compareTo(((zzgp) this.zzb.get(r8)).zza());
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

    private final Object zzl(int r6) {
        zzn();
        Object r7 = ((zzgp) this.zzb.remove(r6)).getValue();
        if (this.zzc.isEmpty() == true) goto L5;
        Iterator r3 = zzm().entrySet().iterator();
        List r4 = this.zzb;
        Map.Entry r5 = (Map.Entry) r3.next();
        r4.add(new zzgp(this, (Comparable) r5.getKey(), r5.getValue()));
        r3.remove();
    L5:
        return r7;
    }

    private final SortedMap zzm() {
        zzn();
        if (this.zzc.isEmpty() == false) goto L8;
        if ((this.zzc instanceof TreeMap) == true) goto L8;
        TreeMap r3 = new TreeMap();
        this.zzc = r3;
        this.zzf = r3.descendingMap();
    L8:
        return (SortedMap) this.zzc;
    }

    private final void zzn() {
        if (this.zzd == true) goto L6;
        return;
    L6:
        throw new UnsupportedOperationException();
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final void clear() {
        zzn();
        if (this.zzb.isEmpty() == true) goto L6;
        this.zzb.clear();
    L6:
        if (this.zzc.isEmpty() == true) goto L9;
        this.zzc.clear();
        return;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final boolean containsKey(Object r3) {
        Comparable r4 = (Comparable) r3;
        if (zzk(r4) < 0) goto L5;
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
        this.zze = new zzgt(this, null);
    L6:
        return this.zze;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final boolean equals(Object r8) {
        if (this != r8) goto L6;
        return true;
    L6:
        if ((r8 instanceof zzgv) == false) goto L8;
        zzgv r9 = (zzgv) r8;
        int r3 = size();
        if (r3 == r9.size()) goto L12;
        return false;
    L12:
        int r4 = zzb();
        if (r4 != r9.zzb()) goto L25;
        int r5 = 0;
    L15:
        if (r5 >= r4) goto L20;
        if (zzg(r5).equals(r9.zzg(r5)) == false) goto L18;
        r5 = r5 + 1;
        goto L15
    L18:
        return false;
    L20:
        if (r4 != r3) goto L22;
        return true;
    L22:
        return this.zzc.equals(r9.zzc);
    L25:
        return entrySet().equals(r9.entrySet());
    L8:
        return super.equals(r8);
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final Object get(Object r3) {
        Comparable r4 = (Comparable) r3;
        int r5 = zzk(r4);
        if (r5 < 0) goto L7;
        return ((zzgp) this.zzb.get(r5)).getValue();
    L7:
        return this.zzc.get(r4);
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final int hashCode() {
        int r3 = zzb();
        int r4 = 0;
        int r5 = 0;
    L3:
        if (r4 >= r3) goto L6;
        r5 = r5 + ((zzgp) this.zzb.get(r4)).hashCode();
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
        return zze((Comparable) r3, r4);
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final Object remove(Object r3) {
        zzn();
        Comparable r4 = (Comparable) r3;
        int r5 = zzk(r4);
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
        return this.zzb.size() + this.zzc.size();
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

    public final int zzb() {
        return this.zzb.size();
    }

    public final Iterable zzc() {
        if (this.zzc.isEmpty() == false) goto L7;
        return zzgo.zza();
    L7:
        return this.zzc.entrySet();
    }

    public final Object zze(Comparable r5, Object r6) {
        zzn();
        int r3 = zzk(r5);
        if (r3 >= 0) goto L5;
        zzn();
        if (this.zzb.isEmpty() == true) goto L9;
    L11:
        int r4 = -(r3 + 1);
        if (r4 >= this.zza) goto L14;
        int r7 = this.zzb.size();
        int r8 = this.zza;
        if (r7 != r8) goto L18;
        zzgp r9 = (zzgp) this.zzb.remove(r8 - 1);
        zzm().put(r9.zza(), r9.getValue());
    L18:
        this.zzb.add(r4, new zzgp(this, r5, r6));
        return null;
    L14:
        return zzm().put(r5, r6);
    L9:
        if ((this.zzb instanceof ArrayList) == true) goto L11;
        this.zzb = new ArrayList(this.zza);
        goto L11
    L5:
        return ((zzgp) this.zzb.get(r3)).setValue(r6);
    }

    public final Map.Entry zzg(int r3) {
        return (Map.Entry) this.zzb.get(r3);
    }

    public final boolean zzj() {
        return this.zzd;
    }
}
