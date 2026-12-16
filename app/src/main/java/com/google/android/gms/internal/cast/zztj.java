package com.google.android.gms.internal.cast;

import java.util.Arrays;
import java.util.Collections;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Set;

/* JADX INFO: loaded from: classes3.dex */
public final class zztj extends LinkedHashMap {
    private static final zztj zza = null;
    private boolean zzb;

    static {
        zztj r3 = new zztj();
        zza = r3;
        r3.zzb = false;
    }

    private zztj() {
        this.zzb = true;
    }

    private static int zze(Object r3) {
        if ((r3 instanceof byte[]) == false) goto L9;
        byte[] r4 = (byte[]) r3;
        int r5 = r4.length;
        int r6 = zzsq.zzb(r5, r4, 0, r5);
        if (r6 != 0) goto L14;
        return 1;
    L14:
        return r6;
    L9:
        if ((r3 instanceof zzsj) == true) goto L13;
        return r3.hashCode();
    L13:
        throw new UnsupportedOperationException();
    }

    private final void zzf() {
        if (this.zzb == false) goto L6;
        return;
    L6:
        throw new UnsupportedOperationException();
    }

    @Override // java.util.LinkedHashMap, java.util.HashMap, java.util.AbstractMap, java.util.Map
    public final void clear() {
        zzf();
        super.clear();
    }

    @Override // java.util.LinkedHashMap, java.util.HashMap, java.util.AbstractMap, java.util.Map
    public final Set entrySet() {
        if (isEmpty() == false) goto L7;
        return Collections.EMPTY_SET;
    L7:
        return super.entrySet();
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final boolean equals(Object r5) {
        if ((r5 instanceof Map) == false) goto L25;
        Map r6 = (Map) r5;
        if (this != r6) goto L8;
        return true;
    L8:
        if (size() != r6.size()) goto L34;
        Iterator r3 = entrySet().iterator();
    L12:
        if (r3.hasNext() == false) goto L33;
        Map.Entry r4 = (Map.Entry) r3.next();
        if (r6.containsKey(r4.getKey()) == false) goto L36;
        Object r7 = r4.getValue();
        Object r8 = r6.get(r4.getKey());
        if ((r7 instanceof byte[]) == true) goto L18;
    L20:
        boolean r9 = r7.equals(r8);
    L21:
        if (r9 == true) goto L12;
        return false;
    L18:
        if ((r8 instanceof byte[]) == false) goto L20;
        r9 = Arrays.equals((byte[]) r7, (byte[]) r8);
        goto L21
    L36:
        return false;
    L33:
        return true;
    L34:
        return false;
    L25:
        return false;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final int hashCode() {
        Iterator r3 = entrySet().iterator();
        int r4 = 0;
    L4:
        if (r3.hasNext() == false) goto L6;
        Map.Entry r5 = (Map.Entry) r3.next();
        int r6 = zze(r5.getKey());
        r4 = r4 + (zze(r5.getValue()) ^ r6);
        goto L4
    L6:
        return r4;
    }

    @Override // java.util.HashMap, java.util.AbstractMap, java.util.Map
    public final Object put(Object r3, Object r4) {
        zzf();
        byte[] r5 = zzsq.zzd;
        r3.getClass();
        r4.getClass();
        return super.put(r3, r4);
    }

    @Override // java.util.HashMap, java.util.AbstractMap, java.util.Map
    public final void putAll(Map r4) {
        zzf();
        Iterator r3 = r4.keySet().iterator();
    L4:
        if (r3.hasNext() == false) goto L6;
        Object r5 = r3.next();
        byte[] r6 = zzsq.zzd;
        r5.getClass();
        r4.get(r5).getClass();
        goto L4
    L6:
        super.putAll(r4);
    }

    @Override // java.util.HashMap, java.util.AbstractMap, java.util.Map
    public final Object remove(Object r3) {
        zzf();
        return super.remove(r3);
    }

    public final zztj zza() {
        if (isEmpty() == false) goto L7;
        return new zztj();
    L7:
        return new zztj(this);
    }

    public final void zzb() {
        this.zzb = false;
    }

    public final void zzc(zztj r3) {
        zzf();
        if (r3.isEmpty() == true) goto L6;
        putAll(r3);
        return;
    }

    public final boolean zzd() {
        return this.zzb;
    }

    private zztj(Map r3) {
        super(r3);
        this.zzb = true;
    }
}
