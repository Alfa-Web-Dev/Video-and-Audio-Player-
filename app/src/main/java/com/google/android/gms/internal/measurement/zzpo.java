package com.google.android.gms.internal.measurement;

import com.google.common.base.Supplier;
import com.google.common.base.Suppliers;
import org.checkerframework.dataflow.qual.SideEffectFree;

/* JADX INFO: loaded from: classes3.dex */
public final class zzpo implements Supplier {
    private static final zzpo zza = null;
    private final Supplier zzb;

    static {
        zza = new zzpo();
    }

    public zzpo() {
        this.zzb = Suppliers.b(new zzpq());
    }

    @SideEffectFree
    public static boolean zza() {
        zza.zzc().zza();
        return true;
    }

    @SideEffectFree
    public static boolean zzb() {
        return zza.zzc().zzb();
    }

    @Override // com.google.common.base.Supplier
    public final /* bridge */ /* synthetic */ Object get() {
        return zzc();
    }

    public final zzpp zzc() {
        return (zzpp) this.zzb.get();
    }
}
