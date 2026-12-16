package androidx.core.app;

import android.annotation.SuppressLint;
import android.app.PendingIntent;
import android.content.Context;
import android.content.Intent;
import android.os.Build;
import android.os.Bundle;
import android.os.Handler;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.RequiresApi;
import androidx.annotation.RestrictTo;
import java.io.Closeable;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.util.concurrent.CountDownLatch;

/* JADX INFO: loaded from: classes.dex */
public final class PendingIntentCompat {

    @RequiresApi(23)
    private static class Api23Impl {
        private Api23Impl() {
        }

        public static void send(@NonNull PendingIntent r3, @NonNull Context r4, int r5, @NonNull Intent r6, @Nullable PendingIntent.OnFinished r7, @Nullable Handler r8, @Nullable String r9, @Nullable Bundle r10) throws PendingIntent.CanceledException {
            r3.send(r4, r5, r6, r7, r8, r9, r10);
        }
    }

    @RequiresApi(26)
    private static class Api26Impl {
        private Api26Impl() {
        }

        public static PendingIntent getForegroundService(Context r3, int r4, Intent r5, int r6) {
            return PendingIntent.getForegroundService(r3, r4, r5, r6);
        }
    }

    @Retention(RetentionPolicy.SOURCE)
    @RestrictTo({RestrictTo.Scope.LIBRARY})
    public @interface Flags {
    }

    private static class GatedCallback implements Closeable {

        @Nullable
        private PendingIntent.OnFinished mCallback;
        private final CountDownLatch mComplete;
        private boolean mSuccess;

        GatedCallback(@Nullable PendingIntent.OnFinished r3) {
            this.mComplete = new CountDownLatch(1);
            this.mCallback = r3;
            this.mSuccess = false;
        }

        public static /* synthetic */ void a(GatedCallback r3, PendingIntent r4, Intent r5, int r6, String r7, Bundle r8) {
            r3.onSendFinished(r4, r5, r6, r7, r8);
        }

        private void onSendFinished(PendingIntent r8, Intent r9, int r10, String r11, Bundle r12) {
            boolean r3 = false;
        L17:
            this.mComplete.await();     // Catch: Throwable -> L10 InterruptedException -> L12
            goto L16
        L4:
            if (r3 == false) goto L6;
            Thread.currentThread().interrupt();
        L6:
            PendingIntent.OnFinished r4 = this.mCallback;
            if (r4 == null) goto L20;
            r4.onSendFinished(r8, r9, r10, r11, r12);
            this.mCallback = null;
            return;
        L20:
            return;
        L10:
            th = move-exception;
            if (r3 == false) goto L21;
            Thread.currentThread().interrupt();
            throw th;
        L21:
            throw th;
        L16:
            r3 = true;
            r8 = r8;
            r9 = r9;
            r10 = r10;
            r11 = r11;
            r12 = r12;
            goto L17
        }

        @Override // java.io.Closeable, java.lang.AutoCloseable
        public void close() {
            if (this.mSuccess == true) goto L5;
            this.mCallback = null;
        L5:
            this.mComplete.countDown();
        }

        public void complete() {
            this.mSuccess = true;
        }

        @Nullable
        public PendingIntent.OnFinished getCallback() {
            if (this.mCallback != null) goto L7;
            return null;
        L7:
            return new m(this);
        }
    }

    private PendingIntentCompat() {
    }

    private static int addMutabilityFlags(boolean r3, int r4) {
        if (r3 == true) goto L4;
        int r5 = 67108864;
    L7:
        return r5 | r4;
    L4:
        if (Build.VERSION.SDK_INT < 31) goto L8;
        r5 = 33554432;
        goto L7
    L8:
        return r4;
    }

    @NonNull
    public static PendingIntent getActivities(@NonNull Context r3, int r4, @NonNull @SuppressLint({"ArrayReturn"}) Intent[] r5, int r6, @Nullable Bundle r7, boolean r8) {
        return PendingIntent.getActivities(r3, r4, r5, addMutabilityFlags(r8, r6), r7);
    }

    @Nullable
    public static PendingIntent getActivity(@NonNull Context r3, int r4, @NonNull Intent r5, int r6, boolean r7) {
        return PendingIntent.getActivity(r3, r4, r5, addMutabilityFlags(r7, r6));
    }

    @Nullable
    public static PendingIntent getBroadcast(@NonNull Context r3, int r4, @NonNull Intent r5, int r6, boolean r7) {
        return PendingIntent.getBroadcast(r3, r4, r5, addMutabilityFlags(r7, r6));
    }

    @NonNull
    @RequiresApi(26)
    public static PendingIntent getForegroundService(@NonNull Context r3, int r4, @NonNull Intent r5, int r6, boolean r7) {
        return Api26Impl.getForegroundService(r3, r4, r5, addMutabilityFlags(r7, r6));
    }

    @Nullable
    public static PendingIntent getService(@NonNull Context r3, int r4, @NonNull Intent r5, int r6, boolean r7) {
        return PendingIntent.getService(r3, r4, r5, addMutabilityFlags(r7, r6));
    }

    @SuppressLint({"LambdaLast"})
    public static void send(@NonNull PendingIntent r3, int r4, @Nullable PendingIntent.OnFinished r5, @Nullable Handler r6) throws PendingIntent.CanceledException {
        GatedCallback r7 = new GatedCallback(r5);
        r3.send(r4, r7.getCallback(), r6);     // Catch: Throwable -> L6
        r7.complete();     // Catch: Throwable -> L6
        r7.close();
        return;
    L6:
        th = move-exception;
        r7.close();     // Catch: Throwable -> L9
    L11:
        throw th;
    L9:
        th = move-exception;
        th.addSuppressed(th);
        goto L11
    }

    @NonNull
    public static PendingIntent getActivities(@NonNull Context r3, int r4, @NonNull @SuppressLint({"ArrayReturn"}) Intent[] r5, int r6, boolean r7) {
        return PendingIntent.getActivities(r3, r4, r5, addMutabilityFlags(r7, r6));
    }

    @Nullable
    public static PendingIntent getActivity(@NonNull Context r3, int r4, @NonNull Intent r5, int r6, @Nullable Bundle r7, boolean r8) {
        return PendingIntent.getActivity(r3, r4, r5, addMutabilityFlags(r8, r6), r7);
    }

    @SuppressLint({"LambdaLast"})
    public static void send(@NonNull PendingIntent r8, @NonNull @SuppressLint({"ContextFirst"}) Context r9, int r10, @NonNull Intent r11, @Nullable PendingIntent.OnFinished r12, @Nullable Handler r13) throws PendingIntent.CanceledException {
        send(r8, r9, r10, r11, r12, r13, null, null);
    }

    @SuppressLint({"LambdaLast"})
    public static void send(@NonNull PendingIntent r3, @NonNull @SuppressLint({"ContextFirst"}) Context r4, int r5, @NonNull Intent r6, @Nullable PendingIntent.OnFinished r7, @Nullable Handler r8, @Nullable String r9, @Nullable Bundle r10) throws PendingIntent.CanceledException {
        GatedCallback r11 = new GatedCallback(r7);
        Api23Impl.send(r3, r4, r5, r6, r7, r8, r9, r10);     // Catch: Throwable -> L6
        r11.complete();     // Catch: Throwable -> L6
        r11.close();
        return;
    L6:
        th = move-exception;
        r11.close();     // Catch: Throwable -> L10
        throw th;
    L10:
        th = move-exception;
        th.addSuppressed(th);
        throw th;
    }
}
