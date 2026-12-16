package com.google.android.gms.internal.measurement;

import com.google.common.base.Supplier;
import com.google.common.base.Suppliers;
import org.checkerframework.dataflow.qual.SideEffectFree;

/* JADX INFO: loaded from: classes3.dex */
public final class zzrk implements Supplier {
    private static final zzrk zza = null;
    private final Supplier zzb;

    static {
        zza = new zzrk();
    }

    public zzrk() {
        this.zzb = Suppliers.b(new zzrm());
    }

    @SideEffectFree
    public static boolean zza() {
        return zza.zzb().zza();
    }

    @Override // com.google.common.base.Supplier
    public final /* bridge */ /* synthetic */ Object get() {
        return zzb();
    }

    public final zzrl zzb() {
        return (zzrl) this.zzb.get();
    }
}
