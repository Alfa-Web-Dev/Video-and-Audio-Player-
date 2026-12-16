package com.google.android.gms.internal.measurement;

import com.google.common.base.Supplier;
import com.google.common.base.Suppliers;
import org.checkerframework.dataflow.qual.SideEffectFree;

/* JADX INFO: loaded from: classes3.dex */
public final class zzrb implements Supplier {
    private static final zzrb zza = null;
    private final Supplier zzb;

    static {
        zza = new zzrb();
    }

    public zzrb() {
        this.zzb = Suppliers.b(new zzrd());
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

    public final zzrc zzc() {
        return (zzrc) this.zzb.get();
    }
}
