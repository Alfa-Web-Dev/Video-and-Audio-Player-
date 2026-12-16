package com.google.android.gms.internal.measurement;

import com.google.common.base.Supplier;
import com.google.common.base.Suppliers;
import org.checkerframework.dataflow.qual.SideEffectFree;

/* JADX INFO: loaded from: classes3.dex */
public final class zzqm implements Supplier {
    private static final zzqm zza = null;
    private final Supplier zzb;

    static {
        zza = new zzqm();
    }

    public zzqm() {
        this.zzb = Suppliers.b(new zzqo());
    }

    @SideEffectFree
    public static boolean zza() {
        return zza.zzg().zza();
    }

    @SideEffectFree
    public static long zzb() {
        return zza.zzg().zzb();
    }

    @SideEffectFree
    public static double zzc() {
        return zza.zzg().zzc();
    }

    @SideEffectFree
    public static long zzd() {
        return zza.zzg().zzd();
    }

    @SideEffectFree
    public static long zze() {
        return zza.zzg().zze();
    }

    @SideEffectFree
    public static String zzf() {
        return zza.zzg().zzf();
    }

    @Override // com.google.common.base.Supplier
    public final /* bridge */ /* synthetic */ Object get() {
        return zzg();
    }

    public final zzqn zzg() {
        return (zzqn) this.zzb.get();
    }
}
