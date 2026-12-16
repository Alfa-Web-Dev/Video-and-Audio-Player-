package com.google.android.gms.internal.cast;

import java.io.Serializable;
import java.util.Collection;
import java.util.Iterator;
import java.util.Map;
import java.util.Set;
import javax.annotation.CheckForNull;
import tv.danmaku.ijk.media.player.IjkMediaMeta;

/* JADX INFO: loaded from: classes3.dex */
public abstract class zzfk implements Map, Serializable {

    @CheckForNull
    private transient zzfl zza;

    @CheckForNull
    private transient zzfl zzb;

    @CheckForNull
    private transient zzfd zzc;

    zzfk() {
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static zzfk zzc(Iterable r3) {
        if ((r3 instanceof Collection) == false) goto L5;
        int r4 = r3.size();
    L6:
        zzfj r5 = new zzfj(r4);
        r5.zza(r3);
        zzfi r6 = r5.zzc;
        if (r6 != null) goto L14;
        zzft r7 = zzft.zzh(r5.zzb, r5.zza, r5);
        zzfi r8 = r5.zzc;
        if (r8 != null) goto L12;
        return r7;
    L12:
        throw r8.zza();
    L14:
        throw r6.zza();
    L5:
        r4 = 4;
        goto L6
    }

    public static zzfk zzd() {
        return zzft.zza;
    }

    @Override // java.util.Map
    @Deprecated
    public final void clear() {
        throw new UnsupportedOperationException();
    }

    @Override // java.util.Map
    public final boolean containsKey(@CheckForNull Object r3) {
        if (get(r3) == null) goto L6;
        return true;
    L6:
        return false;
    }

    @Override // java.util.Map
    public final boolean containsValue(@CheckForNull Object r3) {
        return zzb().contains(r3);
    }

    @Override // java.util.Map
    public final /* bridge */ /* synthetic */ Set entrySet() {
        return zzg();
    }

    @Override // java.util.Map
    public final boolean equals(@CheckForNull Object r3) {
        if (this != r3) goto L6;
        return true;
    L6:
        if ((r3 instanceof Map) == true) goto L10;
        return false;
    L10:
        return entrySet().equals(((Map) r3).entrySet());
    }

    @Override // java.util.Map
    @CheckForNull
    public abstract Object get(@CheckForNull Object r3);

    @Override // java.util.Map
    @CheckForNull
    public final Object getOrDefault(@CheckForNull Object r3, @CheckForNull Object r4) {
        Object r5 = get(r3);
        if (r5 == null) goto L5;
        return r5;
    L5:
        return r4;
    }

    @Override // java.util.Map
    public final int hashCode() {
        return zzfv.zza(zzg());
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
        zzfl r3 = this.zzb;
        if (r3 != null) goto L6;
        zzfl r4 = zzf();
        this.zzb = r4;
        return r4;
    L6:
        return r3;
    }

    @Override // java.util.Map
    @CheckForNull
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
    @CheckForNull
    @Deprecated
    public final Object remove(@CheckForNull Object r3) {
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

    abstract zzfd zza();

    public final zzfd zzb() {
        zzfd r3 = this.zzc;
        if (r3 != null) goto L6;
        zzfd r4 = zza();
        this.zzc = r4;
        return r4;
    L6:
        return r3;
    }

    abstract zzfl zze();

    abstract zzfl zzf();

    public final zzfl zzg() {
        zzfl r3 = this.zza;
        if (r3 != null) goto L6;
        zzfl r4 = zze();
        this.zza = r4;
        return r4;
    L6:
        return r3;
    }
}
