package com.google.android.gms.internal.measurement;

import com.google.common.base.Supplier;
import com.google.common.base.Suppliers;
import org.checkerframework.dataflow.qual.SideEffectFree;

/* JADX INFO: loaded from: classes3.dex */
public final class zzrq implements Supplier {
    private static final zzrq zza = null;
    private final Supplier zzb;

    static {
        zza = new zzrq();
    }

    public zzrq() {
        this.zzb = Suppliers.b(new zzrs());
    }

    @SideEffectFree
    public static boolean zza() {
        return zza.zzb().zza();
    }

    @Override // com.google.common.base.Supplier
    public final /* bridge */ /* synthetic */ Object get() {
        return zzb();
    }

    public final zzrr zzb() {
        return (zzrr) this.zzb.get();
    }
}
