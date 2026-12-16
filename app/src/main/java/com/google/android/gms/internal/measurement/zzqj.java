package com.google.android.gms.internal.measurement;

import com.google.common.base.Supplier;
import com.google.common.base.Suppliers;
import org.checkerframework.dataflow.qual.SideEffectFree;

/* JADX INFO: loaded from: classes3.dex */
public final class zzqj implements Supplier {
    private static final zzqj zza = null;
    private final Supplier zzb;

    static {
        zza = new zzqj();
    }

    public zzqj() {
        this.zzb = Suppliers.b(new zzql());
    }

    @SideEffectFree
    public static boolean zza() {
        return zza.zzb().zza();
    }

    @Override // com.google.common.base.Supplier
    public final /* bridge */ /* synthetic */ Object get() {
        return zzb();
    }

    public final zzqk zzb() {
        return (zzqk) this.zzb.get();
    }
}
