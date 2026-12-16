package com.google.android.gms.internal.cast;

import com.google.android.gms.cast.framework.CastSession;
import com.google.android.gms.common.api.Result;
import com.google.android.gms.common.api.Status;
import com.google.android.gms.common.api.internal.BasePendingResult;

/* JADX INFO: loaded from: classes3.dex */
final class zzbp extends BasePendingResult {
    private final zzbq zza;

    zzbp(zzbq r3) {
        super(null);
        this.zza = r3;
    }

    @Override // com.google.android.gms.common.api.internal.BasePendingResult
    protected final Result createFailedResult(Status r3) {
        int r4 = CastSession.zza;
        return r3;
    }
}
