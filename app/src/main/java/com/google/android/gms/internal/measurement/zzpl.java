package com.google.android.gms.internal.measurement;

import com.google.common.base.Supplier;
import com.google.common.base.Suppliers;
import org.checkerframework.dataflow.qual.SideEffectFree;

/* JADX INFO: loaded from: classes3.dex */
public final class zzpl implements Supplier {
    private static final zzpl zza = null;
    private final Supplier zzb;

    static {
        zza = new zzpl();
    }

    public zzpl() {
        this.zzb = Suppliers.b(new zzpn());
    }

    @SideEffectFree
    public static boolean zza() {
        return zza.zzc().zza();
    }

    @SideEffectFree
    public static boolean zzb() {
        return zza.zzc().zzb();
    }

    @Override // com.google.common.base.Supplier
    public final /* bridge */ /* synthetic */ Object get() {
        return zzc();
    }

    public final zzpm zzc() {
        return (zzpm) this.zzb.get();
    }
}
