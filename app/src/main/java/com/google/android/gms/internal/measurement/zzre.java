package com.google.android.gms.internal.measurement;

import com.google.common.base.Supplier;
import com.google.common.base.Suppliers;
import org.checkerframework.dataflow.qual.SideEffectFree;

/* JADX INFO: loaded from: classes3.dex */
public final class zzre implements Supplier {
    private static final zzre zza = null;
    private final Supplier zzb;

    static {
        zza = new zzre();
    }

    public zzre() {
        this.zzb = Suppliers.b(new zzrg());
    }

    @SideEffectFree
    public static boolean zza() {
        return zza.zzb().zza();
    }

    @Override // com.google.common.base.Supplier
    public final /* bridge */ /* synthetic */ Object get() {
        return zzb();
    }

    public final zzrf zzb() {
        return (zzrf) this.zzb.get();
    }
}
