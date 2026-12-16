package com.google.android.gms.common.api;

import androidx.annotation.NonNull;
import com.google.android.gms.common.annotation.KeepForSdk;
import com.google.android.gms.common.api.Result;
import java.util.concurrent.TimeUnit;

/* JADX INFO: loaded from: classes3.dex */
public abstract class PendingResult<R extends Result> {

    @KeepForSdk
    public interface StatusListener {
        @KeepForSdk
        void onComplete(@NonNull Status r3);
    }

    public PendingResult() {
    }

    @KeepForSdk
    public void addStatusListener(@NonNull StatusListener r3) {
        throw new UnsupportedOperationException();
    }

    @NonNull
    public abstract R await();

    @NonNull
    public abstract R await(long r3, @NonNull TimeUnit r4);

    public abstract void cancel();

    public abstract boolean isCanceled();

    public abstract void setResultCallback(@NonNull ResultCallback<? super R> r3);

    public abstract void setResultCallback(@NonNull ResultCallback<? super R> r3, long r4, @NonNull TimeUnit r5);

    @NonNull
    public <S extends Result> TransformedResult<S> then(@NonNull ResultTransform<? super R, ? extends S> r3) {
        throw new UnsupportedOperationException();
    }
}
