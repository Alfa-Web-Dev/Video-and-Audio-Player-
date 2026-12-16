package com.google.android.gms.internal.measurement;

import com.google.common.base.Supplier;
import com.google.common.base.Suppliers;
import org.checkerframework.dataflow.qual.SideEffectFree;

/* JADX INFO: loaded from: classes3.dex */
public final class zzpf implements Supplier {
    private static final zzpf zza = null;
    private final Supplier zzb;

    static {
        zza = new zzpf();
    }

    public zzpf() {
        this.zzb = Suppliers.b(new zzph());
    }

    @SideEffectFree
    public static long zza() {
        return zza.zzb().zza();
    }

    @Override // com.google.common.base.Supplier
    public final /* bridge */ /* synthetic */ Object get() {
        return zzb();
    }

    public final zzpg zzb() {
        return (zzpg) this.zzb.get();
    }
}
