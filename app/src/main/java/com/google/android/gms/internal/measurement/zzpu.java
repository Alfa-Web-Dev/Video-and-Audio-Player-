package com.google.android.gms.internal.measurement;

import com.google.common.base.Supplier;
import com.google.common.base.Suppliers;
import org.checkerframework.dataflow.qual.SideEffectFree;

/* JADX INFO: loaded from: classes3.dex */
public final class zzpu implements Supplier {
    private static final zzpu zza = null;
    private final Supplier zzb;

    static {
        zza = new zzpu();
    }

    public zzpu() {
        this.zzb = Suppliers.b(new zzpw());
    }

    @SideEffectFree
    public static boolean zza() {
        zza.zze().zza();
        return true;
    }

    @SideEffectFree
    public static boolean zzb() {
        return zza.zze().zzb();
    }

    @SideEffectFree
    public static boolean zzc() {
        return zza.zze().zzc();
    }

    @SideEffectFree
    public static boolean zzd() {
        return zza.zze().zzd();
    }

    @Override // com.google.common.base.Supplier
    public final /* bridge */ /* synthetic */ Object get() {
        return zze();
    }

    public final zzpv zze() {
        return (zzpv) this.zzb.get();
    }
}
