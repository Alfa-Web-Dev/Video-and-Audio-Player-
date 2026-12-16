package com.google.firebase;

import com.google.android.gms.common.annotation.KeepForSdk;
import com.google.android.gms.common.api.Status;
import com.google.android.gms.common.api.internal.StatusExceptionMapper;

/* JADX INFO: loaded from: classes4.dex */
@KeepForSdk
public class FirebaseExceptionMapper implements StatusExceptionMapper {
    @Override // com.google.android.gms.common.api.internal.StatusExceptionMapper
    public final Exception getException(Status r3) {
        if (r3.getStatusCode() != 8) goto L7;
        return new FirebaseException(r3.zza());
    L7:
        return new FirebaseApiNotAvailableException(r3.zza());
    }
}
