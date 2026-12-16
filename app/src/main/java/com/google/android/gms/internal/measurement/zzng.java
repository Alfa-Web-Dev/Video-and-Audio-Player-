package com.google.android.gms.internal.measurement;

import java.util.Arrays;
import java.util.Collections;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Set;

/* JADX INFO: loaded from: classes3.dex */
public final class zzng extends LinkedHashMap {
    private static final zzng zzb = null;
    private boolean zza;

    static {
        zzng r3 = new zzng();
        zzb = r3;
        r3.zza = false;
    }

    private zzng() {
        this.zza = true;
    }

    public static zzng zza() {
        return zzb;
    }

    private static int zzf(Object r3) {
        if ((r3 instanceof byte[]) == false) goto L9;
        byte[] r4 = (byte[]) r3;
        int r5 = r4.length;
        int r6 = zzmp.zzc(r5, r4, 0, r5);
        if (r6 != 0) goto L14;
        return 1;
    L14:
        return r6;
    L9:
        if ((r3 instanceof zzmj) == true) goto L13;
        return r3.hashCode();
    L13:
        throw new UnsupportedOperationException();
    }

    private final void zzg() {
        if (this.zza == false) goto L6;
        return;
    L6:
        throw new UnsupportedOperationException();
    }

    @Override // java.util.LinkedHashMap, java.util.HashMap, java.util.AbstractMap, java.util.Map
    public final void clear() {
        zzg();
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
        int r6 = zzf(r5.getKey());
        r4 = r4 + (zzf(r5.getValue()) ^ r6);
        goto L4
    L6:
        return r4;
    }

    @Override // java.util.HashMap, java.util.AbstractMap, java.util.Map
    public final Object put(Object r3, Object r4) {
        zzg();
        byte[] r5 = zzmp.zzb;
        r3.getClass();
        r4.getClass();
        return super.put(r3, r4);
    }

    @Override // java.util.HashMap, java.util.AbstractMap, java.util.Map
    public final void putAll(Map r4) {
        zzg();
        Iterator r3 = r4.keySet().iterator();
    L4:
        if (r3.hasNext() == false) goto L6;
        Object r5 = r3.next();
        byte[] r6 = zzmp.zzb;
        r5.getClass();
        r4.get(r5).getClass();
        goto L4
    L6:
        super.putAll(r4);
    }

    @Override // java.util.HashMap, java.util.AbstractMap, java.util.Map
    public final Object remove(Object r3) {
        zzg();
        return super.remove(r3);
    }

    public final void zzb(zzng r3) {
        zzg();
        if (r3.isEmpty() == true) goto L6;
        putAll(r3);
        return;
    }

    public final zzng zzc() {
        if (isEmpty() == false) goto L7;
        return new zzng();
    L7:
        return new zzng(this);
    }

    public final void zzd() {
        this.zza = false;
    }

    public final boolean zze() {
        return this.zza;
    }

    private zzng(Map r3) {
        super(r3);
        this.zza = true;
    }
}
