package com.google.android.gms.tasks;

import android.os.Looper;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.google.android.gms.common.internal.Preconditions;
import java.util.Arrays;
import java.util.Collection;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.Callable;
import java.util.concurrent.CancellationException;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.Executor;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.TimeoutException;

/* JADX INFO: loaded from: classes4.dex */
public final class Tasks {
    private Tasks() {
    }

    public static <TResult> TResult await(@NonNull Task<TResult> r3) throws ExecutionException, InterruptedException {
        Preconditions.checkNotMainThread();
        Preconditions.checkNotGoogleApiHandlerThread();
        Preconditions.checkNotNull(r3, "Task must not be null");
        if (r3.isComplete() == true) goto L5;
        zzaa r4 = new zzaa(null);
        zzb(r3, r4);
        r4.zza();
        return (TResult) zza(r3);
    L5:
        return (TResult) zza(r3);
    }

    @NonNull
    @Deprecated
    public static <TResult> Task<TResult> call(@NonNull Callable<TResult> r3) {
        return call(TaskExecutors.MAIN_THREAD, r3);
    }

    @NonNull
    public static <TResult> Task<TResult> forCanceled() {
        zzw r3 = new zzw();
        r3.zze();
        return r3;
    }

    @NonNull
    public static <TResult> Task<TResult> forException(@NonNull Exception r3) {
        zzw r4 = new zzw();
        r4.zzc(r3);
        return r4;
    }

    @NonNull
    public static <TResult> Task<TResult> forResult(TResult r3) {
        zzw r4 = new zzw();
        r4.zza(r3);
        return r4;
    }

    @NonNull
    public static Task<Void> whenAll(@Nullable Collection<? extends Task<?>> r3) {
        if (r3 == null) goto L20;
        if (r3.isEmpty() == true) goto L20;
        Iterator<? extends Task<?>> r4 = r3.iterator();
    L8:
        if (r4.hasNext() == false) goto L14;
        if (r4.next() != null) goto L8;
        throw new NullPointerException("null tasks are not accepted");
    L14:
        zzw r5 = new zzw();
        zzae r6 = new zzae(r3.size(), r5);
        Iterator<? extends Task<?>> r7 = r3.iterator();
    L16:
        if (r7.hasNext() == false) goto L18;
        zzb(r7.next(), r6);
        goto L16
    L18:
        return r5;
    L20:
        return forResult(null);
    }

    @NonNull
    public static Task<List<Task<?>>> whenAllComplete(@Nullable Collection<? extends Task<?>> r3) {
        return whenAllComplete(TaskExecutors.MAIN_THREAD, r3);
    }

    @NonNull
    public static <TResult> Task<List<TResult>> whenAllSuccess(@Nullable Collection<? extends Task> r3) {
        return whenAllSuccess(TaskExecutors.MAIN_THREAD, r3);
    }

    @NonNull
    public static <T> Task<T> withTimeout(@NonNull Task<T> r4, long r5, @NonNull TimeUnit r7) {
        Preconditions.checkNotNull(r4, "Task must not be null");
        if (r5 <= 0) goto L5;
        boolean r3 = true;
    L6:
        Preconditions.checkArgument(r3, "Timeout must be positive");
        Preconditions.checkNotNull(r7, "TimeUnit must not be null");
        final zzb r6 = new zzb();
        final TaskCompletionSource r8 = new TaskCompletionSource(r6);
        final com.google.android.gms.internal.tasks.zza r9 = new com.google.android.gms.internal.tasks.zza(Looper.getMainLooper());
        r9.postDelayed(new zzad(r8), r7.toMillis(r5));
        r4.addOnCompleteListener(new zzac(r9, r8, r6));
        return r8.getTask();
    L5:
        r3 = false;
        goto L6
    }

    private static Object zza(@NonNull Task r3) throws ExecutionException {
        if (r3.isSuccessful() == false) goto L7;
        return r3.getResult();
    L7:
        if (r3.isCanceled() == false) goto L11;
        throw new CancellationException("Task is already canceled");
    L11:
        throw new ExecutionException(r3.getException());
    }

    private static void zzb(Task r3, zzab r4) {
        Executor r5 = TaskExecutors.zza;
        r3.addOnSuccessListener(r5, r4);
        r3.addOnFailureListener(r5, r4);
        r3.addOnCanceledListener(r5, r4);
    }

    @NonNull
    @Deprecated
    public static <TResult> Task<TResult> call(@NonNull Executor r3, @NonNull Callable<TResult> r4) {
        Preconditions.checkNotNull(r3, "Executor must not be null");
        Preconditions.checkNotNull(r4, "Callback must not be null");
        zzw r5 = new zzw();
        r3.execute(new zzx(r5, r4));
        return r5;
    }

    @NonNull
    public static Task<List<Task<?>>> whenAllComplete(@NonNull Executor r3, @Nullable Collection<? extends Task<?>> r4) {
        if (r4 == null) goto L9;
        if (r4.isEmpty() == true) goto L9;
        return whenAll(r4).continueWithTask(r3, new zzz(r4));
    L9:
        return forResult(Collections.EMPTY_LIST);
    }

    @NonNull
    public static <TResult> Task<List<TResult>> whenAllSuccess(@NonNull Executor r3, @Nullable Collection<? extends Task> r4) {
        if (r4 == null) goto L9;
        if (r4.isEmpty() == true) goto L9;
        return (Task<List<TResult>>) whenAll(r4).continueWith(r3, new zzy(r4));
    L9:
        return forResult(Collections.EMPTY_LIST);
    }

    @NonNull
    public static Task<List<Task<?>>> whenAllComplete(@NonNull Executor r3, @Nullable Task<?>... r4) {
        if (r4 == null) goto L9;
        if (r4.length == 0) goto L9;
        return whenAllComplete(r3, Arrays.asList(r4));
    L9:
        return forResult(Collections.EMPTY_LIST);
    }

    @NonNull
    public static <TResult> Task<List<TResult>> whenAllSuccess(@NonNull Executor r3, @Nullable Task... r4) {
        if (r4 == null) goto L9;
        if (r4.length == 0) goto L9;
        return whenAllSuccess(r3, Arrays.asList(r4));
    L9:
        return forResult(Collections.EMPTY_LIST);
    }

    @NonNull
    public static Task<List<Task<?>>> whenAllComplete(@Nullable Task<?>... r3) {
        if (r3 == null) goto L9;
        if (r3.length == 0) goto L9;
        return whenAllComplete(Arrays.asList(r3));
    L9:
        return forResult(Collections.EMPTY_LIST);
    }

    @NonNull
    public static <TResult> Task<List<TResult>> whenAllSuccess(@Nullable Task... r3) {
        if (r3 == null) goto L9;
        if (r3.length == 0) goto L9;
        return whenAllSuccess(Arrays.asList(r3));
    L9:
        return forResult(Collections.EMPTY_LIST);
    }

    @NonNull
    public static Task<Void> whenAll(@Nullable Task<?>... r3) {
        if (r3 == null) goto L9;
        if (r3.length == 0) goto L9;
        return whenAll(Arrays.asList(r3));
    L9:
        return forResult(null);
    }

    public static <TResult> TResult await(@NonNull Task<TResult> r3, long r4, @NonNull TimeUnit r5) throws ExecutionException, InterruptedException, TimeoutException {
        Preconditions.checkNotMainThread();
        Preconditions.checkNotGoogleApiHandlerThread();
        Preconditions.checkNotNull(r3, "Task must not be null");
        Preconditions.checkNotNull(r5, "TimeUnit must not be null");
        if (r3.isComplete() == true) goto L5;
        zzaa r6 = new zzaa(null);
        zzb(r3, r6);
        if (r6.zzb(r4, r5) == false) goto L11;
        return (TResult) zza(r3);
    L11:
        throw new TimeoutException("Timed out waiting for Task");
    L5:
        return (TResult) zza(r3);
    }
}
