package com.google.android.gms.common.internal;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.google.android.gms.common.annotation.KeepForSdk;
import com.google.android.gms.common.api.PendingResult;
import com.google.android.gms.common.api.Response;
import com.google.android.gms.common.api.Result;
import com.google.android.gms.tasks.Task;
import com.google.android.gms.tasks.TaskCompletionSource;

/* JADX INFO: loaded from: classes3.dex */
@KeepForSdk
public class PendingResultUtil {
    private static final zav zaa = null;

    @KeepForSdk
    public interface ResultConverter<R extends Result, T> {
        @Nullable
        @KeepForSdk
        T convert(@NonNull R r3);
    }

    static {
        zaa = new zar();
    }

    public PendingResultUtil() {
    }

    @NonNull
    @KeepForSdk
    public static <R extends Result, T extends Response<R>> Task<T> toResponseTask(@NonNull PendingResult<R> r3, @NonNull T r4) {
        return toTask(r3, new zat(r4));
    }

    @NonNull
    @KeepForSdk
    public static <R extends Result, T> Task<T> toTask(@NonNull PendingResult<R> r3, @NonNull ResultConverter<R, T> r4) {
        zav r5 = zaa;
        TaskCompletionSource r6 = new TaskCompletionSource();
        r3.addStatusListener(new zas(r3, r6, r4, r5));
        return r6.getTask();
    }

    @NonNull
    @KeepForSdk
    public static <R extends Result> Task<Void> toVoidTask(@NonNull PendingResult<R> r3) {
        return toTask(r3, new zau());
    }
}
