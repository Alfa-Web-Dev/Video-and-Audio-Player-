package com.google.android.gms.tasks;

import android.app.Activity;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.google.android.gms.common.internal.Preconditions;
import java.util.concurrent.CancellationException;
import java.util.concurrent.Executor;

/* JADX INFO: loaded from: classes4.dex */
final class zzw<TResult> extends Task<TResult> {
    private final Object zza;
    private final zzr zzb;
    private boolean zzc;
    private volatile boolean zzd;

    @Nullable
    private Object zze;
    private Exception zzf;

    zzw() {
        this.zza = new Object();
        this.zzb = new zzr();
    }

    private final void zzf() {
        Preconditions.checkState(this.zzc, "Task is not yet complete");
    }

    private final void zzg() {
        if (this.zzc == true) goto L6;
        return;
    L6:
        throw DuplicateTaskCompletionException.of(this);
    }

    private final void zzh() {
        if (this.zzd == true) goto L6;
        return;
    L6:
        throw new CancellationException("Task is already canceled.");
    }

    private final void zzi() {
        Object r3 = this.zza;
        monitor-enter(r3);
    L8:
        th = move-exception;
        throw th;
    L5:
        if (this.zzc == true) goto L10;
        monitor-exit(r3);     // Catch: Throwable -> L8
        return;
    L10:
        monitor-exit(r3);     // Catch: Throwable -> L8
        this.zzb.zzb(this);
    }

    @Override // com.google.android.gms.tasks.Task
    @NonNull
    public final Task<TResult> addOnCanceledListener(@NonNull Activity r3, @NonNull OnCanceledListener r4) {
        zzh r5 = new zzh(TaskExecutors.MAIN_THREAD, r4);
        this.zzb.zza(r5);
        zzv.zza(r3).zzb(r5);
        zzi();
        return this;
    }

    @Override // com.google.android.gms.tasks.Task
    @NonNull
    public final Task<TResult> addOnCompleteListener(@NonNull Activity r3, @NonNull OnCompleteListener<TResult> r4) {
        zzj r5 = new zzj(TaskExecutors.MAIN_THREAD, r4);
        this.zzb.zza(r5);
        zzv.zza(r3).zzb(r5);
        zzi();
        return this;
    }

    @Override // com.google.android.gms.tasks.Task
    @NonNull
    public final Task<TResult> addOnFailureListener(@NonNull Activity r3, @NonNull OnFailureListener r4) {
        zzl r5 = new zzl(TaskExecutors.MAIN_THREAD, r4);
        this.zzb.zza(r5);
        zzv.zza(r3).zzb(r5);
        zzi();
        return this;
    }

    @Override // com.google.android.gms.tasks.Task
    @NonNull
    public final Task<TResult> addOnSuccessListener(@NonNull Activity r3, @NonNull OnSuccessListener<? super TResult> r4) {
        zzn r5 = new zzn(TaskExecutors.MAIN_THREAD, r4);
        this.zzb.zza(r5);
        zzv.zza(r3).zzb(r5);
        zzi();
        return this;
    }

    @Override // com.google.android.gms.tasks.Task
    @NonNull
    public final <TContinuationResult> Task<TContinuationResult> continueWith(@NonNull Continuation<TResult, TContinuationResult> r3) {
        return continueWith(TaskExecutors.MAIN_THREAD, r3);
    }

    @Override // com.google.android.gms.tasks.Task
    @NonNull
    public final <TContinuationResult> Task<TContinuationResult> continueWithTask(@NonNull Continuation<TResult, Task<TContinuationResult>> r3) {
        return continueWithTask(TaskExecutors.MAIN_THREAD, r3);
    }

    @Override // com.google.android.gms.tasks.Task
    @Nullable
    public final Exception getException() {
        Object r3 = this.zza;
        monitor-enter(r3);
        Exception r4 = this.zzf;     // Catch: Throwable -> L7
        monitor-exit(r3);     // Catch: Throwable -> L7
        return r4;
    L7:
        th = move-exception;
        throw th;
    }

    @Override // com.google.android.gms.tasks.Task
    public final TResult getResult() {
        Object r3 = this.zza;
        monitor-enter(r3);
        zzf();     // Catch: Throwable -> L9
        zzh();     // Catch: Throwable -> L9
        Exception r4 = this.zzf;     // Catch: Throwable -> L9
        if (r4 != null) goto L12;
        TResult r5 = (TResult) this.zze;
        monitor-exit(r3);     // Catch: Throwable -> L9
        return r5;
    L12:
        throw new RuntimeExecutionException(r4);     // Catch: Throwable -> L9
    L9:
        th = move-exception;
        throw th;
    }

    @Override // com.google.android.gms.tasks.Task
    public final boolean isCanceled() {
        return this.zzd;
    }

    @Override // com.google.android.gms.tasks.Task
    public final boolean isComplete() {
        Object r3 = this.zza;
        monitor-enter(r3);
        boolean r4 = this.zzc;     // Catch: Throwable -> L7
        monitor-exit(r3);     // Catch: Throwable -> L7
        return r4;
    L7:
        th = move-exception;
        throw th;
    }

    @Override // com.google.android.gms.tasks.Task
    public final boolean isSuccessful() {
        Object r3 = this.zza;
        monitor-enter(r3);
        boolean r4 = false;
        if (this.zzc == true) goto L7;
    L13:
        monitor-exit(r3);     // Catch: Throwable -> L11
        return r4;
    L7:
        if (this.zzd == true) goto L13;
        if (this.zzf != null) goto L13;
        r4 = true;
    L11:
        th = move-exception;
        throw th;
    }

    @Override // com.google.android.gms.tasks.Task
    @NonNull
    public final <TContinuationResult> Task<TContinuationResult> onSuccessTask(@NonNull SuccessContinuation<TResult, TContinuationResult> r4) {
        Executor r3 = TaskExecutors.MAIN_THREAD;
        zzw r5 = new zzw();
        zzp r6 = new zzp(r3, r4, r5);
        this.zzb.zza(r6);
        zzi();
        return r5;
    }

    public final void zza(@Nullable Object r3) {
        Object r4 = this.zza;
        monitor-enter(r4);
        zzg();     // Catch: Throwable -> L8
        this.zzc = true;     // Catch: Throwable -> L8
        this.zze = r3;     // Catch: Throwable -> L8
        monitor-exit(r4);     // Catch: Throwable -> L8
        this.zzb.zzb(this);
        return;
    L8:
        th = move-exception;
        throw th;
    }

    public final boolean zzb(@Nullable Object r3) {
        Object r4 = this.zza;
        monitor-enter(r4);
    L9:
        th = move-exception;
        throw th;
    L5:
        if (this.zzc == false) goto L11;
        monitor-exit(r4);     // Catch: Throwable -> L9
        return false;
    L11:
        this.zzc = true;     // Catch: Throwable -> L9
        this.zze = r3;     // Catch: Throwable -> L9
        monitor-exit(r4);     // Catch: Throwable -> L9
        this.zzb.zzb(this);
        return true;
    }

    public final void zzc(@NonNull Exception r3) {
        Preconditions.checkNotNull(r3, "Exception must not be null");
        Object r4 = this.zza;
        monitor-enter(r4);
        zzg();     // Catch: Throwable -> L8
        this.zzc = true;     // Catch: Throwable -> L8
        this.zzf = r3;     // Catch: Throwable -> L8
        monitor-exit(r4);     // Catch: Throwable -> L8
        this.zzb.zzb(this);
        return;
    L8:
        th = move-exception;
        throw th;
    }

    public final boolean zzd(@NonNull Exception r3) {
        Preconditions.checkNotNull(r3, "Exception must not be null");
        Object r4 = this.zza;
        monitor-enter(r4);
    L9:
        th = move-exception;
        throw th;
    L5:
        if (this.zzc == false) goto L11;
        monitor-exit(r4);     // Catch: Throwable -> L9
        return false;
    L11:
        this.zzc = true;     // Catch: Throwable -> L9
        this.zzf = r3;     // Catch: Throwable -> L9
        monitor-exit(r4);     // Catch: Throwable -> L9
        this.zzb.zzb(this);
        return true;
    }

    public final boolean zze() {
        Object r3 = this.zza;
        monitor-enter(r3);
    L9:
        th = move-exception;
        throw th;
    L5:
        if (this.zzc == false) goto L11;
        monitor-exit(r3);     // Catch: Throwable -> L9
        return false;
    L11:
        this.zzc = true;     // Catch: Throwable -> L9
        this.zzd = true;     // Catch: Throwable -> L9
        monitor-exit(r3);     // Catch: Throwable -> L9
        this.zzb.zzb(this);
        return true;
    }

    @Override // com.google.android.gms.tasks.Task
    @NonNull
    public final <TContinuationResult> Task<TContinuationResult> continueWith(@NonNull Executor r3, @NonNull Continuation<TResult, TContinuationResult> r4) {
        zzw r5 = new zzw();
        zzd r6 = new zzd(r3, r4, r5);
        this.zzb.zza(r6);
        zzi();
        return r5;
    }

    @Override // com.google.android.gms.tasks.Task
    @NonNull
    public final <TContinuationResult> Task<TContinuationResult> continueWithTask(@NonNull Executor r3, @NonNull Continuation<TResult, Task<TContinuationResult>> r4) {
        zzw r5 = new zzw();
        zzf r6 = new zzf(r3, r4, r5);
        this.zzb.zza(r6);
        zzi();
        return r5;
    }

    @Override // com.google.android.gms.tasks.Task
    @NonNull
    public final Task<TResult> addOnCanceledListener(@NonNull OnCanceledListener r3) {
        addOnCanceledListener(TaskExecutors.MAIN_THREAD, r3);
        return this;
    }

    @Override // com.google.android.gms.tasks.Task
    @NonNull
    public final Task<TResult> addOnCompleteListener(@NonNull OnCompleteListener<TResult> r3) {
        zzj r4 = new zzj(TaskExecutors.MAIN_THREAD, r3);
        this.zzb.zza(r4);
        zzi();
        return this;
    }

    @Override // com.google.android.gms.tasks.Task
    @NonNull
    public final Task<TResult> addOnFailureListener(@NonNull OnFailureListener r3) {
        addOnFailureListener(TaskExecutors.MAIN_THREAD, r3);
        return this;
    }

    @Override // com.google.android.gms.tasks.Task
    @NonNull
    public final Task<TResult> addOnSuccessListener(@NonNull OnSuccessListener<? super TResult> r3) {
        addOnSuccessListener(TaskExecutors.MAIN_THREAD, r3);
        return this;
    }

    @Override // com.google.android.gms.tasks.Task
    @NonNull
    public final <TContinuationResult> Task<TContinuationResult> onSuccessTask(Executor r3, SuccessContinuation<TResult, TContinuationResult> r4) {
        zzw r5 = new zzw();
        zzp r6 = new zzp(r3, r4, r5);
        this.zzb.zza(r6);
        zzi();
        return r5;
    }

    @Override // com.google.android.gms.tasks.Task
    @NonNull
    public final Task<TResult> addOnCanceledListener(@NonNull Executor r3, @NonNull OnCanceledListener r4) {
        zzh r5 = new zzh(r3, r4);
        this.zzb.zza(r5);
        zzi();
        return this;
    }

    @Override // com.google.android.gms.tasks.Task
    @NonNull
    public final Task<TResult> addOnFailureListener(@NonNull Executor r3, @NonNull OnFailureListener r4) {
        zzl r5 = new zzl(r3, r4);
        this.zzb.zza(r5);
        zzi();
        return this;
    }

    @Override // com.google.android.gms.tasks.Task
    @NonNull
    public final Task<TResult> addOnSuccessListener(@NonNull Executor r3, @NonNull OnSuccessListener<? super TResult> r4) {
        zzn r5 = new zzn(r3, r4);
        this.zzb.zza(r5);
        zzi();
        return this;
    }

    @Override // com.google.android.gms.tasks.Task
    @NonNull
    public final Task<TResult> addOnCompleteListener(@NonNull Executor r3, @NonNull OnCompleteListener<TResult> r4) {
        zzj r5 = new zzj(r3, r4);
        this.zzb.zza(r5);
        zzi();
        return this;
    }

    @Override // com.google.android.gms.tasks.Task
    public final <X extends Throwable> TResult getResult(@NonNull Class<X> r3) throws Throwable {
        Object r4 = this.zza;
        monitor-enter(r4);
        zzf();     // Catch: Throwable -> L11
        zzh();     // Catch: Throwable -> L11
        if (r3.isInstance(this.zzf) == true) goto L16;
        Exception r5 = this.zzf;     // Catch: Throwable -> L11
        if (r5 != null) goto L14;
        TResult r6 = (TResult) this.zze;
        monitor-exit(r4);     // Catch: Throwable -> L11
        return r6;
    L14:
        throw new RuntimeExecutionException(r5);     // Catch: Throwable -> L11
    L16:
        throw r3.cast(this.zzf);     // Catch: Throwable -> L11
    L11:
        th = move-exception;
        throw th;
    }
}
