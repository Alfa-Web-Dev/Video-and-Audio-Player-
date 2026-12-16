package com.google.android.gms.tasks;

import android.app.Activity;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import java.util.concurrent.Executor;

/* JADX INFO: loaded from: classes4.dex */
public abstract class Task<TResult> {
    public Task() {
    }

    @NonNull
    public Task<TResult> addOnCanceledListener(@NonNull Activity r3, @NonNull OnCanceledListener r4) {
        throw new UnsupportedOperationException("addOnCanceledListener is not implemented.");
    }

    @NonNull
    public Task<TResult> addOnCompleteListener(@NonNull Activity r3, @NonNull OnCompleteListener<TResult> r4) {
        throw new UnsupportedOperationException("addOnCompleteListener is not implemented");
    }

    @NonNull
    public abstract Task<TResult> addOnFailureListener(@NonNull Activity r3, @NonNull OnFailureListener r4);

    @NonNull
    public abstract Task<TResult> addOnFailureListener(@NonNull OnFailureListener r3);

    @NonNull
    public abstract Task<TResult> addOnFailureListener(@NonNull Executor r3, @NonNull OnFailureListener r4);

    @NonNull
    public abstract Task<TResult> addOnSuccessListener(@NonNull Activity r3, @NonNull OnSuccessListener<? super TResult> r4);

    @NonNull
    public abstract Task<TResult> addOnSuccessListener(@NonNull OnSuccessListener<? super TResult> r3);

    @NonNull
    public abstract Task<TResult> addOnSuccessListener(@NonNull Executor r3, @NonNull OnSuccessListener<? super TResult> r4);

    @NonNull
    public <TContinuationResult> Task<TContinuationResult> continueWith(@NonNull Continuation<TResult, TContinuationResult> r3) {
        throw new UnsupportedOperationException("continueWith is not implemented");
    }

    @NonNull
    public <TContinuationResult> Task<TContinuationResult> continueWithTask(@NonNull Continuation<TResult, Task<TContinuationResult>> r3) {
        throw new UnsupportedOperationException("continueWithTask is not implemented");
    }

    @Nullable
    public abstract Exception getException();

    public abstract TResult getResult();

    public abstract <X extends Throwable> TResult getResult(@NonNull Class<X> r3) throws Throwable;

    public abstract boolean isCanceled();

    public abstract boolean isComplete();

    public abstract boolean isSuccessful();

    @NonNull
    public <TContinuationResult> Task<TContinuationResult> onSuccessTask(@NonNull SuccessContinuation<TResult, TContinuationResult> r3) {
        throw new UnsupportedOperationException("onSuccessTask is not implemented");
    }

    @NonNull
    public Task<TResult> addOnCanceledListener(@NonNull OnCanceledListener r3) {
        throw new UnsupportedOperationException("addOnCanceledListener is not implemented.");
    }

    @NonNull
    public Task<TResult> addOnCompleteListener(@NonNull OnCompleteListener<TResult> r3) {
        throw new UnsupportedOperationException("addOnCompleteListener is not implemented");
    }

    @NonNull
    public <TContinuationResult> Task<TContinuationResult> continueWith(@NonNull Executor r3, @NonNull Continuation<TResult, TContinuationResult> r4) {
        throw new UnsupportedOperationException("continueWith is not implemented");
    }

    @NonNull
    public <TContinuationResult> Task<TContinuationResult> continueWithTask(@NonNull Executor r3, @NonNull Continuation<TResult, Task<TContinuationResult>> r4) {
        throw new UnsupportedOperationException("continueWithTask is not implemented");
    }

    @NonNull
    public <TContinuationResult> Task<TContinuationResult> onSuccessTask(@NonNull Executor r3, @NonNull SuccessContinuation<TResult, TContinuationResult> r4) {
        throw new UnsupportedOperationException("onSuccessTask is not implemented");
    }

    @NonNull
    public Task<TResult> addOnCanceledListener(@NonNull Executor r3, @NonNull OnCanceledListener r4) {
        throw new UnsupportedOperationException("addOnCanceledListener is not implemented");
    }

    @NonNull
    public Task<TResult> addOnCompleteListener(@NonNull Executor r3, @NonNull OnCompleteListener<TResult> r4) {
        throw new UnsupportedOperationException("addOnCompleteListener is not implemented");
    }
}
