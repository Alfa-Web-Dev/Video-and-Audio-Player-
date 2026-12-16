package com.google.android.gms.internal.measurement;

import com.google.common.base.Supplier;
import com.google.common.base.Suppliers;
import org.checkerframework.dataflow.qual.SideEffectFree;

/* JADX INFO: loaded from: classes3.dex */
public final class zzoz implements Supplier {
    private static final zzoz zza = null;
    private final Supplier zzb;

    static {
        zza = new zzoz();
    }

    public zzoz() {
        this.zzb = Suppliers.b(new zzpb());
    }

    @SideEffectFree
    public static boolean zza() {
        return zza.zzb().zza();
    }

    @Override // com.google.common.base.Supplier
    public final /* bridge */ /* synthetic */ Object get() {
        return zzb();
    }

    public final zzpa zzb() {
        return (zzpa) this.zzb.get();
    }
}
