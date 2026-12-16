package com.google.android.gms.internal.measurement;

import com.google.common.base.Supplier;
import com.google.common.base.Suppliers;
import org.checkerframework.dataflow.qual.SideEffectFree;

/* JADX INFO: loaded from: classes3.dex */
public final class zzqa implements Supplier {
    private static final zzqa zza = null;
    private final Supplier zzb;

    static {
        zza = new zzqa();
    }

    public zzqa() {
        this.zzb = Suppliers.b(new zzqc());
    }

    @SideEffectFree
    public static boolean zza() {
        return zza.zzb().zza();
    }

    @Override // com.google.common.base.Supplier
    public final /* bridge */ /* synthetic */ Object get() {
        return zzb();
    }

    public final zzqb zzb() {
        return (zzqb) this.zzb.get();
    }
}
