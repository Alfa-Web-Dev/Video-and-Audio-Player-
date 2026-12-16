package com.google.android.gms.common.internal;

import com.google.android.gms.common.api.Response;
import com.google.android.gms.common.api.Result;

/* JADX INFO: loaded from: classes3.dex */
final class zat implements PendingResultUtil.ResultConverter {
    final /* synthetic */ Response zaa;

    zat(Response r3) {
        this.zaa = r3;
    }

    @Override // com.google.android.gms.common.internal.PendingResultUtil.ResultConverter
    public final /* bridge */ /* synthetic */ Object convert(Result r3) {
        Response r4 = this.zaa;
        r4.setResult(r3);
        return r4;
    }
}
