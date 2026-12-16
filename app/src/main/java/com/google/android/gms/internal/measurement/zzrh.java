package com.google.android.gms.internal.measurement;

import com.google.common.base.Supplier;
import com.google.common.base.Suppliers;
import org.checkerframework.dataflow.qual.SideEffectFree;

/* JADX INFO: loaded from: classes3.dex */
public final class zzrh implements Supplier {
    private static final zzrh zza = null;
    private final Supplier zzb;

    static {
        zza = new zzrh();
    }

    public zzrh() {
        this.zzb = Suppliers.b(new zzrj());
    }

    @SideEffectFree
    public static boolean zza() {
        return zza.zzb().zza();
    }

    @Override // com.google.common.base.Supplier
    public final /* bridge */ /* synthetic */ Object get() {
        return zzb();
    }

    public final zzri zzb() {
        return (zzri) this.zzb.get();
    }
}
