package com.google.android.gms.internal.measurement;

import com.google.common.base.Supplier;
import com.google.common.base.Suppliers;
import org.checkerframework.dataflow.qual.SideEffectFree;

/* JADX INFO: loaded from: classes3.dex */
public final class zzpx implements Supplier {
    private static final zzpx zza = null;
    private final Supplier zzb;

    static {
        zza = new zzpx();
    }

    public zzpx() {
        this.zzb = Suppliers.b(new zzpz());
    }

    @SideEffectFree
    public static boolean zza() {
        return zza.zzb().zza();
    }

    @Override // com.google.common.base.Supplier
    public final /* bridge */ /* synthetic */ Object get() {
        return zzb();
    }

    public final zzpy zzb() {
        return (zzpy) this.zzb.get();
    }
}
