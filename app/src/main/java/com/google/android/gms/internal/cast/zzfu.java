package com.google.android.gms.internal.cast;

import java.util.Iterator;
import javax.annotation.CheckForNull;

/* JADX INFO: loaded from: classes3.dex */
final class zzfu extends zzfl {
    static final zzfu zza = null;
    private static final Object[] zzd = null;
    final transient Object[] zzb;
    final transient Object[] zzc;
    private final transient int zze;
    private final transient int zzf;
    private final transient int zzg;

    static {
        Object[] r3 = new Object[0];
        zzd = r3;
        zza = new zzfu(r3, 0, r3, 0, 0);
    }

    zzfu(Object[] r3, int r4, Object[] r5, int r6, int r7) {
        this.zzb = r3;
        this.zze = r4;
        this.zzc = r5;
        this.zzf = r6;
        this.zzg = r7;
    }

    @Override // com.google.android.gms.internal.cast.zzfd, java.util.AbstractCollection, java.util.Collection
    public final boolean contains(@CheckForNull Object r5) {
        Object[] r3 = this.zzc;
        if (r5 != null) goto L5;
    L16:
        return false;
    L5:
        if (r3.length == 0) goto L16;
        int r4 = zzfa.zza(r5.hashCode());
    L8:
        int r6 = r4 & this.zzf;
        Object r7 = r3[r6];
        if (r7 == null) goto L10;
        if (r7.equals(r5) == true) goto L13;
        r4 = r6 + 1;
        goto L8
    L13:
        return true;
    L10:
        return false;
    }

    @Override // com.google.android.gms.internal.cast.zzfl, java.util.Collection, java.util.Set
    public final int hashCode() {
        return this.zze;
    }

    @Override // com.google.android.gms.internal.cast.zzfl, com.google.android.gms.internal.cast.zzfd, java.util.AbstractCollection, java.util.Collection, java.lang.Iterable
    public final /* synthetic */ Iterator iterator() {
        return zzd().zzl(0);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final int size() {
        return this.zzg;
    }

    @Override // com.google.android.gms.internal.cast.zzfd
    final int zza(Object[] r3, int r4) {
        System.arraycopy(this.zzb, 0, r3, 0, this.zzg);
        return this.zzg;
    }

    @Override // com.google.android.gms.internal.cast.zzfd
    final int zzb() {
        return this.zzg;
    }

    @Override // com.google.android.gms.internal.cast.zzfd
    final int zzc() {
        return 0;
    }

    @Override // com.google.android.gms.internal.cast.zzfl, com.google.android.gms.internal.cast.zzfd
    public final zzfx zze() {
        return zzd().zzl(0);
    }

    @Override // com.google.android.gms.internal.cast.zzfd
    final boolean zzf() {
        throw null;
    }

    @Override // com.google.android.gms.internal.cast.zzfd
    final Object[] zzg() {
        return this.zzb;
    }

    @Override // com.google.android.gms.internal.cast.zzfl
    final zzfh zzi() {
        return zzfh.zzi(this.zzb, this.zzg);
    }

    @Override // com.google.android.gms.internal.cast.zzfl
    final boolean zzl() {
        return true;
    }
}
