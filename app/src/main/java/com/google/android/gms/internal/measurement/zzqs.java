package com.google.android.gms.internal.measurement;

import com.google.common.base.Supplier;
import com.google.common.base.Suppliers;
import org.checkerframework.dataflow.qual.SideEffectFree;

/* JADX INFO: loaded from: classes3.dex */
public final class zzqs implements Supplier {
    private static final zzqs zza = null;
    private final Supplier zzb;

    static {
        zza = new zzqs();
    }

    public zzqs() {
        this.zzb = Suppliers.b(new zzqu());
    }

    @SideEffectFree
    public static boolean zza() {
        return zza.zzb().zza();
    }

    @Override // com.google.common.base.Supplier
    public final /* bridge */ /* synthetic */ Object get() {
        return zzb();
    }

    public final zzqt zzb() {
        return (zzqt) this.zzb.get();
    }
}
