package com.google.android.gms.internal.measurement;

import com.google.common.base.Supplier;
import com.google.common.base.Suppliers;
import org.checkerframework.dataflow.qual.SideEffectFree;

/* JADX INFO: loaded from: classes3.dex */
public final class zzqg implements Supplier {
    private static final zzqg zza = null;
    private final Supplier zzb;

    static {
        zza = new zzqg();
    }

    public zzqg() {
        this.zzb = Suppliers.b(new zzqi());
    }

    @SideEffectFree
    public static boolean zza() {
        return zza.zzb().zza();
    }

    @Override // com.google.common.base.Supplier
    public final /* bridge */ /* synthetic */ Object get() {
        return zzb();
    }

    public final zzqh zzb() {
        return (zzqh) this.zzb.get();
    }
}
