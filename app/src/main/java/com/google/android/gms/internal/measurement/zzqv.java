package com.google.android.gms.internal.measurement;

import com.google.common.base.Supplier;
import com.google.common.base.Suppliers;
import org.checkerframework.dataflow.qual.SideEffectFree;

/* JADX INFO: loaded from: classes3.dex */
public final class zzqv implements Supplier {
    private static final zzqv zza = null;
    private final Supplier zzb;

    static {
        zza = new zzqv();
    }

    public zzqv() {
        this.zzb = Suppliers.b(new zzqx());
    }

    @SideEffectFree
    public static boolean zza() {
        return zza.zzb().zza();
    }

    @Override // com.google.common.base.Supplier
    public final /* bridge */ /* synthetic */ Object get() {
        return zzb();
    }

    public final zzqw zzb() {
        return (zzqw) this.zzb.get();
    }
}
