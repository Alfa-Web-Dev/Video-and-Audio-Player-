package com.google.android.gms.common.api;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.WorkerThread;
import com.google.android.gms.common.api.Result;
import com.google.android.gms.common.api.internal.zaci;

/* JADX INFO: loaded from: classes3.dex */
public abstract class ResultTransform<R extends Result, S extends Result> {
    public ResultTransform() {
    }

    @NonNull
    public final PendingResult<S> createFailedResult(@NonNull Status r3) {
        return new zaci(r3);
    }

    @NonNull
    public Status onFailure(@NonNull Status r3) {
        return r3;
    }

    @Nullable
    @WorkerThread
    public abstract PendingResult<S> onSuccess(@NonNull R r3);
}
