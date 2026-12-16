package com.google.android.gms.internal.cast;

import com.google.common.util.concurrent.ListenableFuture;
import java.util.concurrent.Future;

/* JADX INFO: loaded from: classes3.dex */
public class zzqh extends zzqi {
    private final ListenableFuture zza;

    protected zzqh(ListenableFuture r3) {
        this.zza = r3;
    }

    @Override // com.google.android.gms.internal.cast.zzqg, com.google.android.gms.internal.cast.zzez
    protected final /* synthetic */ Object zza() {
        return this.zza;
    }

    @Override // com.google.android.gms.internal.cast.zzqi, com.google.android.gms.internal.cast.zzqg
    protected final /* synthetic */ Future zzb() {
        return this.zza;
    }

    @Override // com.google.android.gms.internal.cast.zzqi
    protected final ListenableFuture zzc() {
        return this.zza;
    }
}
