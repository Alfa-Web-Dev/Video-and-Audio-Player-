package com.google.android.gms.auth.account;

import com.google.android.gms.common.api.Result;
import com.google.android.gms.common.internal.PendingResultUtil;

/* JADX INFO: loaded from: classes3.dex */
final class zzg implements PendingResultUtil.ResultConverter {
    zzg(WorkAccountClient r3) {
    }

    @Override // com.google.android.gms.common.internal.PendingResultUtil.ResultConverter
    public final /* synthetic */ Object convert(Result r3) {
        return ((WorkAccountApi.AddAccountResult) r3).getAccount();
    }
}
