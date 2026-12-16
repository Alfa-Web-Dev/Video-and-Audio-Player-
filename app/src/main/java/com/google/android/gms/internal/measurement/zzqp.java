package com.google.android.gms.internal.measurement;

import com.google.common.base.Supplier;
import com.google.common.base.Suppliers;
import org.checkerframework.dataflow.qual.SideEffectFree;

/* JADX INFO: loaded from: classes3.dex */
public final class zzqp implements Supplier {
    private static final zzqp zza = null;
    private final Supplier zzb;

    static {
        zza = new zzqp();
    }

    public zzqp() {
        this.zzb = Suppliers.b(new zzqr());
    }

    @SideEffectFree
    public static boolean zza() {
        zza.zzj().zza();
        return true;
    }

    @SideEffectFree
    public static boolean zzb() {
        return zza.zzj().zzb();
    }

    @SideEffectFree
    public static boolean zzc() {
        return zza.zzj().zzc();
    }

    @SideEffectFree
    public static boolean zzd() {
        return zza.zzj().zzd();
    }

    @SideEffectFree
    public static boolean zze() {
        return zza.zzj().zze();
    }

    @SideEffectFree
    public static boolean zzf() {
        return zza.zzj().zzf();
    }

    @SideEffectFree
    public static boolean zzg() {
        return zza.zzj().zzg();
    }

    @SideEffectFree
    public static boolean zzh() {
        return zza.zzj().zzh();
    }

    @SideEffectFree
    public static boolean zzi() {
        return zza.zzj().zzi();
    }

    @Override // com.google.common.base.Supplier
    public final /* bridge */ /* synthetic */ Object get() {
        return zzj();
    }

    public final zzqq zzj() {
        return (zzqq) this.zzb.get();
    }
}
