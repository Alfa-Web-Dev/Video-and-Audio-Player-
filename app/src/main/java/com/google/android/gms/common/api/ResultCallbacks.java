package com.google.android.gms.common.api;

import android.util.Log;
import androidx.annotation.NonNull;
import com.google.android.gms.common.annotation.KeepForSdk;
import com.google.android.gms.common.api.Result;

/* JADX INFO: loaded from: classes3.dex */
public abstract class ResultCallbacks<R extends Result> implements ResultCallback<R> {
    public ResultCallbacks() {
    }

    public abstract void onFailure(@NonNull Status r3);

    @Override // com.google.android.gms.common.api.ResultCallback
    @KeepForSdk
    public final void onResult(@NonNull R r4) {
        Status r3 = r4.getStatus();
        if (r3.isSuccess() == false) goto L6;
        onSuccess(r4);
        return;
    L6:
        onFailure(r3);
        if ((r4 instanceof Releasable) == false) goto L15;
        ((Releasable) r4).release();     // Catch: RuntimeException -> L10
        return;
    L10:
        e = move-exception;
        Log.w("ResultCallbacks", "Unable to release ".concat(String.valueOf(r4)), e);
        return;
    }

    public abstract void onSuccess(@NonNull R r3);
}
