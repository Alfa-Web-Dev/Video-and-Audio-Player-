package com.google.android.gms.internal.play_billing;

import java.io.Serializable;
import java.util.Collection;
import java.util.Iterator;
import java.util.Map;
import java.util.Set;
import tv.danmaku.ijk.media.player.IjkMediaMeta;

/* JADX INFO: loaded from: classes3.dex */
public abstract class zzcd implements Map, Serializable {
    private transient zzcf zza;
    private transient zzcf zzb;
    private transient zzbx zzc;

    zzcd() {
    }

    public static zzcd zzc(Object r3, Object r4, Object r5, Object r6, Object r7, Object r8) {
        zzbt.zza("com.android.vending.billing.PURCHASES_UPDATED", r4);
        zzbt.zza("com.android.vending.billing.LOCAL_BROADCAST_PURCHASES_UPDATED", r6);
        zzbt.zza("com.android.vending.billing.ALTERNATIVE_BILLING", r8);
        return zzco.zzg(3, new Object[]{"com.android.vending.billing.PURCHASES_UPDATED", r4, "com.android.vending.billing.LOCAL_BROADCAST_PURCHASES_UPDATED", r6, "com.android.vending.billing.ALTERNATIVE_BILLING", r8}, null);
    }

    @Override // java.util.Map
    @Deprecated
    public final void clear() {
        throw new UnsupportedOperationException();
    }

    @Override // java.util.Map
    public final boolean containsKey(Object r3) {
        if (get(r3) == null) goto L6;
        return true;
    L6:
        return false;
    }

    @Override // java.util.Map
    public final boolean containsValue(Object r3) {
        return zzb().contains(r3);
    }

    @Override // java.util.Map
    public final /* bridge */ /* synthetic */ Set entrySet() {
        return zzf();
    }

    @Override // java.util.Map
    public final boolean equals(Object r3) {
        if (this != r3) goto L6;
        return true;
    L6:
        if ((r3 instanceof Map) == true) goto L10;
        return false;
    L10:
        return entrySet().equals(((Map) r3).entrySet());
    }

    @Override // java.util.Map
    public abstract Object get(Object r3);

    @Override // java.util.Map
    public final Object getOrDefault(Object r3, Object r4) {
        Object r5 = get(r3);
        if (r5 == null) goto L5;
        return r5;
    L5:
        return r4;
    }

    @Override // java.util.Map
    public final int hashCode() {
        return zzcq.zza(zzf());
    }

    @Override // java.util.Map
    public final boolean isEmpty() {
        if (size() != 0) goto L6;
        return true;
    L6:
        return false;
    }

    @Override // java.util.Map
    public final /* bridge */ /* synthetic */ Set keySet() {
        zzcf r3 = this.zzb;
        if (r3 != null) goto L6;
        zzcf r4 = zze();
        this.zzb = r4;
        return r4;
    L6:
        return r3;
    }

    @Override // java.util.Map
    @Deprecated
    public final Object put(Object r3, Object r4) {
        throw new UnsupportedOperationException();
    }

    @Override // java.util.Map
    @Deprecated
    public final void putAll(Map r3) {
        throw new UnsupportedOperationException();
    }

    @Override // java.util.Map
    @Deprecated
    public final Object remove(Object r3) {
        throw new UnsupportedOperationException();
    }

    public final String toString() {
        int r3 = size();
        if (r3 < 0) goto L14;
        StringBuilder r4 = new StringBuilder((int) Math.min(((long) r3) * 8, IjkMediaMeta.AV_CH_STEREO_RIGHT));
        r4.append('{');
        Iterator r5 = entrySet().iterator();
        boolean r6 = true;
    L6:
        if (r5.hasNext() == false) goto L11;
        Map.Entry r7 = (Map.Entry) r5.next();
        if (r6 == true) goto L10;
        r4.append(", ");
    L10:
        r4.append(r7.getKey());
        r4.append('=');
        r4.append(r7.getValue());
        r6 = false;
        goto L6
    L11:
        r4.append('}');
        return r4.toString();
    L14:
        throw new IllegalArgumentException("size cannot be negative but was: " + r3);
    }

    @Override // java.util.Map
    public final /* bridge */ /* synthetic */ Collection values() {
        return zzb();
    }

    abstract zzbx zza();

    public final zzbx zzb() {
        zzbx r3 = this.zzc;
        if (r3 != null) goto L6;
        zzbx r4 = zza();
        this.zzc = r4;
        return r4;
    L6:
        return r3;
    }

    abstract zzcf zzd();

    abstract zzcf zze();

    public final zzcf zzf() {
        zzcf r3 = this.zza;
        if (r3 != null) goto L6;
        zzcf r4 = zzd();
        this.zza = r4;
        return r4;
    L6:
        return r3;
    }
}
