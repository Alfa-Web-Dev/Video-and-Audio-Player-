package com.google.android.gms.internal.measurement;

import com.facebook.appevents.iap.InAppPurchaseConstants;
import com.google.common.annotations.VisibleForTesting;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.SortedMap;
import java.util.TreeMap;
import org.checkerframework.checker.nullness.qual.RequiresNonNull;

/* JADX INFO: loaded from: classes3.dex */
public final class zzae implements Iterable, zzao, zzak {

    @VisibleForTesting
    final SortedMap zza;

    @VisibleForTesting
    final Map zzb;

    public zzae() {
        this.zza = new TreeMap();
        this.zzb = new TreeMap();
    }

    public final boolean equals(Object r7) {
        if (r7 != this) goto L6;
        return true;
    L6:
        if ((r7 instanceof zzae) == true) goto L8;
        return false;
    L8:
        zzae r8 = (zzae) r7;
        if (zzh() == r8.zzh()) goto L11;
        return false;
    L11:
        SortedMap r3 = this.zza;
        if (r3.isEmpty() == true) goto L14;
        int r4 = ((Integer) r3.firstKey()).intValue();
    L17:
        if (r4 > ((Integer) r3.lastKey()).intValue()) goto L22;
        if (zzl(r4).equals(r8.zzl(r4)) == false) goto L20;
        r4 = r4 + 1;
        goto L17
    L20:
        return false;
    L22:
        return true;
    L14:
        return r8.zza.isEmpty();
    }

    public final int hashCode() {
        return this.zza.hashCode() * 31;
    }

    @Override // java.lang.Iterable
    public final Iterator iterator() {
        return new zzad(this);
    }

    public final String toString() {
        return zzs(",");
    }

    public final List zzb() {
        ArrayList r3 = new ArrayList(zzh());
        int r4 = 0;
    L4:
        if (r4 >= zzh()) goto L6;
        r3.add(zzl(r4));
        r4 = r4 + 1;
        goto L4
    L6:
        return r3;
    }

    @Override // com.google.android.gms.internal.measurement.zzao
    public final String zzc() {
        return zzs(",");
    }

    @Override // com.google.android.gms.internal.measurement.zzao
    public final zzao zzcA(String r3, zzg r4, List r5) {
        if ("concat".equals(r3) == true) goto L46;
        if ("every".equals(r3) == true) goto L46;
        if ("filter".equals(r3) == true) goto L46;
        if ("forEach".equals(r3) == true) goto L46;
        if ("indexOf".equals(r3) == true) goto L46;
        if ("join".equals(r3) == true) goto L46;
        if ("lastIndexOf".equals(r3) == true) goto L46;
        if ("map".equals(r3) == true) goto L46;
        if ("pop".equals(r3) == true) goto L46;
        if ("push".equals(r3) == true) goto L46;
        if ("reduce".equals(r3) == true) goto L46;
        if ("reduceRight".equals(r3) == true) goto L46;
        if ("reverse".equals(r3) == true) goto L46;
        if ("shift".equals(r3) == true) goto L46;
        if ("slice".equals(r3) == true) goto L46;
        if ("some".equals(r3) == true) goto L46;
        if ("sort".equals(r3) == true) goto L46;
        if ("splice".equals(r3) == true) goto L46;
        if (InAppPurchaseConstants.METHOD_TO_STRING.equals(r3) == true) goto L46;
        if ("unshift".equals(r3) == true) goto L46;
        return zzak.zzu(this, new zzas(r3), r4, r5);
    L46:
        return zzba.zza(r3, this, r4, r5);
    }

    @Override // com.google.android.gms.internal.measurement.zzao
    public final Double zzd() {
        SortedMap r3 = this.zza;
        if (r3.size() != 1) goto L7;
        return zzl(0).zzd();
    L7:
        if (r3.size() > 0) goto L11;
        return Double.valueOf(0.0d);
    L11:
        return Double.valueOf(Double.NaN);
    }

    @Override // com.google.android.gms.internal.measurement.zzao
    public final Boolean zze() {
        return Boolean.TRUE;
    }

    @Override // com.google.android.gms.internal.measurement.zzao
    public final Iterator zzf() {
        return new zzac(this, this.zza.keySet().iterator(), this.zzb.keySet().iterator());
    }

    public final Iterator zzg() {
        return this.zza.keySet().iterator();
    }

    public final int zzh() {
        SortedMap r3 = this.zza;
        if (r3.isEmpty() == false) goto L7;
        return 0;
    L7:
        return ((Integer) r3.lastKey()).intValue() + 1;
    }

    public final int zzi() {
        return this.zza.size();
    }

    @Override // com.google.android.gms.internal.measurement.zzak
    public final boolean zzj(String r3) {
        if ("length".equals(r3) == false) goto L5;
        return true;
    L5:
        if (this.zzb.containsKey(r3) == true) goto L11;
        return false;
    L11:
        return true;
    }

    @Override // com.google.android.gms.internal.measurement.zzak
    public final zzao zzk(String r3) {
        if ("length".equals(r3) == false) goto L7;
        return new zzah(Double.valueOf(zzh()));
    L7:
        if (zzj(r3) == false) goto L12;
        zzao r4 = (zzao) this.zzb.get(r3);
        if (r4 == null) goto L12;
        return r4;
    L12:
        return zzao.zzf;
    }

    public final zzao zzl(int r3) {
        if (r3 >= zzh()) goto L12;
        if (zzo(r3) == false) goto L10;
        zzao r4 = (zzao) this.zza.get(Integer.valueOf(r3));
        if (r4 == null) goto L10;
        return r4;
    L10:
        return zzao.zzf;
    L12:
        throw new IndexOutOfBoundsException("Attempting to get element outside of current array");
    }

    @Override // com.google.android.gms.internal.measurement.zzak
    public final void zzm(String r3, zzao r4) {
        if (r4 != null) goto L5;
        this.zzb.remove(r3);
        return;
    L5:
        this.zzb.put(r3, r4);
    }

    @RequiresNonNull
    public final void zzn(int r3, zzao r4) {
        if (r3 > 32468) goto L13;
        if (r3 < 0) goto L10;
        if (r4 != null) goto L8;
        this.zza.remove(Integer.valueOf(r3));
        return;
    L8:
        this.zza.put(Integer.valueOf(r3), r4);
        return;
    L10:
        StringBuilder r5 = new StringBuilder(String.valueOf(r3).length() + 21);
        r5.append("Out of bounds index: ");
        r5.append(r3);
        throw new IndexOutOfBoundsException(r5.toString());
    L13:
        throw new IllegalStateException("Array too large");
    }

    public final boolean zzo(int r4) {
        if (r4 < 0) goto L7;
        SortedMap r3 = this.zza;
        if (r4 > ((Integer) r3.lastKey()).intValue()) goto L7;
        return r3.containsKey(Integer.valueOf(r4));
    L7:
        StringBuilder r5 = new StringBuilder(String.valueOf(r4).length() + 21);
        r5.append("Out of bounds index: ");
        r5.append(r4);
        throw new IndexOutOfBoundsException(r5.toString());
    }

    public final void zzp() {
        this.zza.clear();
    }

    public final void zzq(int r6, zzao r7) {
        if (r6 >= 0) goto L4;
        StringBuilder r3 = new StringBuilder(String.valueOf(r6).length() + 21);
        r3.append("Invalid value index: ");
        r3.append(r6);
        throw new IllegalArgumentException(r3.toString());
    L4:
        if (r6 < zzh()) goto L7;
        zzn(r6, r7);
        return;
    L7:
        SortedMap r4 = this.zza;
        int r5 = ((Integer) r4.lastKey()).intValue();
    L8:
        if (r5 < r6) goto L13;
        Integer r8 = Integer.valueOf(r5);
        zzao r9 = (zzao) r4.get(r8);
        if (r9 == null) goto L12;
        zzn(r5 + 1, r9);
        r4.remove(r8);
    L12:
        r5 = r5 - 1;
        goto L8
    L13:
        zzn(r6, r7);
    }

    public final void zzr(int r5) {
        SortedMap r3 = this.zza;
        int r4 = ((Integer) r3.lastKey()).intValue();
        if (r5 > r4) goto L18;
        if (r5 < 0) goto L26;
        r3.remove(Integer.valueOf(r5));
        if (r5 != r4) goto L13;
        int r6 = r5 - 1;
        Integer r7 = Integer.valueOf(r6);
        if (r3.containsKey(r7) == true) goto L24;
        if (r6 < 0) goto L25;
        r3.put(r7, zzao.zzf);
        return;
    L25:
        return;
    L24:
        return;
    L13:
        r5 = r5 + 1;
        if (r5 > ((Integer) r3.lastKey()).intValue()) goto L27;
        Integer r8 = Integer.valueOf(r5);
        zzao r9 = (zzao) r3.get(r8);
        if (r9 == null) goto L13;
        r3.put(Integer.valueOf(r5 - 1), r9);
        r3.remove(r8);
        goto L13
    L27:
        return;
    L26:
        return;
    }

    public final String zzs(String r6) {
        StringBuilder r3 = new StringBuilder();
        if (this.zza.isEmpty() == true) goto L18;
        int r4 = 0;
    L5:
        if (r6 != null) goto L7;
        String r5 = "";
    L9:
        if (r4 >= zzh()) goto L16;
        zzao r7 = zzl(r4);
        r3.append(r5);
        if ((r7 instanceof zzat) == true) goto L15;
        if ((r7 instanceof zzam) == true) goto L15;
        r3.append(r7.zzc());
    L15:
        r4 = r4 + 1;
        goto L5
    L16:
        r3.delete(0, r5.length());
        goto L18
    L7:
        r5 = r6;
    L18:
        return r3.toString();
    }

    @Override // com.google.android.gms.internal.measurement.zzao
    public final zzao zzt() {
        zzae r3 = new zzae();
        Iterator r4 = this.zza.entrySet().iterator();
    L4:
        if (r4.hasNext() == false) goto L9;
        Map.Entry r5 = (Map.Entry) r4.next();
        if ((r5.getValue() instanceof zzak) == true) goto L7;
        r3.zza.put((Integer) r5.getKey(), ((zzao) r5.getValue()).zzt());
        goto L4
    L7:
        r3.zza.put((Integer) r5.getKey(), (zzao) r5.getValue());
        goto L4
    L9:
        return r3;
    }

    public zzae(List r3) {
        this();
        if (r3 == null) goto L8;
        int r4 = 0;
    L6:
        if (r4 >= r3.size()) goto L10;
        zzn(r4, (zzao) r3.get(r4));
        r4 = r4 + 1;
        goto L6
    L10:
        return;
    }
}
