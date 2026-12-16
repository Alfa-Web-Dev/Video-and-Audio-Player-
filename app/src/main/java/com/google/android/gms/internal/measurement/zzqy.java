package com.google.android.gms.internal.measurement;

import com.google.common.base.Supplier;
import com.google.common.base.Suppliers;
import org.checkerframework.dataflow.qual.SideEffectFree;

/* JADX INFO: loaded from: classes3.dex */
public final class zzqy implements Supplier {
    private static final zzqy zza = null;
    private final Supplier zzb;

    static {
        zza = new zzqy();
    }

    public zzqy() {
        this.zzb = Suppliers.b(new zzra());
    }

    @SideEffectFree
    public static boolean zza() {
        return zza.zzb().zza();
    }

    @Override // com.google.common.base.Supplier
    public final /* bridge */ /* synthetic */ Object get() {
        return zzb();
    }

    public final zzqz zzb() {
        return (zzqz) this.zzb.get();
    }
}
