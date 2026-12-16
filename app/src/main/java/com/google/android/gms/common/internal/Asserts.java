package com.google.android.gms.common.internal;

import android.os.Looper;
import android.util.Log;
import androidx.annotation.NonNull;
import com.google.android.gms.common.annotation.KeepForSdk;
import javax.annotation.Nullable;

/* JADX INFO: loaded from: classes3.dex */
@KeepForSdk
public final class Asserts {
    private Asserts() {
        throw new AssertionError("Uninstantiable");
    }

    @KeepForSdk
    public static void checkMainThread(@NonNull String r4) {
        if (Looper.getMainLooper().getThread() != Thread.currentThread()) goto L5;
        return;
    L5:
        String r3 = String.valueOf(Thread.currentThread());
        String r5 = String.valueOf(Looper.getMainLooper().getThread());
        StringBuilder r6 = new StringBuilder(((r3.length() + 56) + r5.length()) + 1);
        r6.append("checkMainThread: current thread ");
        r6.append(r3);
        r6.append(" IS NOT the main thread ");
        r6.append(r5);
        r6.append("!");
        Log.e("Asserts", r6.toString());
        throw new IllegalStateException(r4);
    }

    @KeepForSdk
    public static void checkNotMainThread(@NonNull String r4) {
        if (Looper.getMainLooper().getThread() == Thread.currentThread()) goto L5;
        return;
    L5:
        String r3 = String.valueOf(Thread.currentThread());
        String r5 = String.valueOf(Looper.getMainLooper().getThread());
        StringBuilder r6 = new StringBuilder(((r3.length() + 55) + r5.length()) + 1);
        r6.append("checkNotMainThread: current thread ");
        r6.append(r3);
        r6.append(" IS the main thread ");
        r6.append(r5);
        r6.append("!");
        Log.e("Asserts", r6.toString());
        throw new IllegalStateException(r4);
    }

    @KeepForSdk
    public static void checkNotNull(@Nullable Object r3) {
        if (r3 == null) goto L5;
        return;
    L5:
        throw new IllegalArgumentException("null reference");
    }

    @KeepForSdk
    public static void checkNull(@Nullable Object r3) {
        if (r3 != null) goto L5;
        return;
    L5:
        throw new IllegalArgumentException("non-null reference");
    }

    @KeepForSdk
    public static void checkState(boolean r3) {
        if (r3 == false) goto L5;
        return;
    L5:
        throw new IllegalStateException();
    }

    @KeepForSdk
    public static void checkNotNull(@Nullable Object r3, @NonNull Object r4) {
        if (r3 == null) goto L5;
        return;
    L5:
        throw new IllegalArgumentException(String.valueOf(r4));
    }

    @KeepForSdk
    public static void checkNull(@Nullable Object r3, @NonNull Object r4) {
        if (r3 != null) goto L5;
        return;
    L5:
        throw new IllegalArgumentException(String.valueOf(r4));
    }

    @KeepForSdk
    public static void checkState(boolean r3, @NonNull Object r4) {
        if (r3 == false) goto L5;
        return;
    L5:
        throw new IllegalStateException(String.valueOf(r4));
    }
}
