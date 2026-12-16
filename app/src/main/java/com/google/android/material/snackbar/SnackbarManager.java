package com.google.android.material.snackbar;

import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import java.lang.ref.WeakReference;

/* JADX INFO: loaded from: classes4.dex */
class SnackbarManager {
    private static final int LONG_DURATION_MS = 2750;
    static final int MSG_TIMEOUT = 0;
    private static final int SHORT_DURATION_MS = 1500;
    private static SnackbarManager snackbarManager;

    @Nullable
    private SnackbarRecord currentSnackbar;

    @NonNull
    private final Handler handler;

    @NonNull
    private final Object lock;

    @Nullable
    private SnackbarRecord nextSnackbar;

    interface Callback {
        void dismiss(int r3);

        void show();
    }

    private static class SnackbarRecord {

        @NonNull
        final WeakReference<Callback> callback;
        int duration;
        boolean paused;

        SnackbarRecord(int r3, Callback r4) {
            this.callback = new WeakReference(r4);
            this.duration = r3;
        }

        boolean isSnackbar(@Nullable Callback r3) {
            if (r3 != null) goto L4;
            return false;
        L4:
            if (this.callback.get() != r3) goto L9;
            return true;
        L9:
            return false;
        }
    }

    private SnackbarManager() {
        this.lock = new Object();
        this.handler = new Handler(Looper.getMainLooper(), new AnonymousClass1(this));
    }

    private boolean cancelSnackbarLocked(@NonNull SnackbarRecord r3, int r4) {
        Callback r5 = r3.callback.get();
        if (r5 == null) goto L6;
        this.handler.removeCallbacksAndMessages(r3);
        r5.dismiss(r4);
        return true;
    L6:
        return false;
    }

    static SnackbarManager getInstance() {
        if (snackbarManager != null) goto L6;
        snackbarManager = new SnackbarManager();
    L6:
        return snackbarManager;
    }

    private boolean isCurrentSnackbarLocked(Callback r3) {
        SnackbarRecord r4 = this.currentSnackbar;
        if (r4 != null) goto L5;
        return false;
    L5:
        if (r4.isSnackbar(r3) == false) goto L10;
        return true;
    L10:
        return false;
    }

    private boolean isNextSnackbarLocked(Callback r3) {
        SnackbarRecord r4 = this.nextSnackbar;
        if (r4 != null) goto L5;
        return false;
    L5:
        if (r4.isSnackbar(r3) == false) goto L10;
        return true;
    L10:
        return false;
    }

    private void scheduleTimeoutLocked(@NonNull SnackbarRecord r5) {
        int r3 = r5.duration;
        if (r3 != (-2)) goto L5;
        return;
    L5:
        if (r3 <= 0) goto L8;
    L11:
        this.handler.removeCallbacksAndMessages(r5);
        Handler r4 = this.handler;
        r4.sendMessageDelayed(Message.obtain(r4, 0, r5), r3);
        return;
    L8:
        if (r3 != (-1)) goto L10;
        r3 = 1500;
        goto L11
    L10:
        r3 = LONG_DURATION_MS;
        goto L11
    }

    private void showNextSnackbarLocked() {
        SnackbarRecord r3 = this.nextSnackbar;
        if (r3 == null) goto L10;
        this.currentSnackbar = r3;
        this.nextSnackbar = null;
        Callback r4 = r3.callback.get();
        if (r4 == null) goto L8;
        r4.show();
        return;
    L8:
        this.currentSnackbar = null;
        return;
    }

    public void dismiss(Callback r3, int r4) {
        Object r5 = this.lock;
        monitor-enter(r5);
    L7:
        th = move-exception;
        throw th;
    L5:
        if (isCurrentSnackbarLocked(r3) == false) goto L10;
        cancelSnackbarLocked(this.currentSnackbar, r4);     // Catch: Throwable -> L7
    L12:
        monitor-exit(r5);     // Catch: Throwable -> L7
        return;
    L10:
        if (isNextSnackbarLocked(r3) == false) goto L12;
        cancelSnackbarLocked(this.nextSnackbar, r4);     // Catch: Throwable -> L7
        goto L12
    }

    void handleTimeout(@NonNull SnackbarRecord r3) {
        Object r4 = this.lock;
        monitor-enter(r4);
    L9:
        th = move-exception;
        throw th;
    L5:
        if (this.currentSnackbar != r3) goto L7;
    L11:
        cancelSnackbarLocked(r3, 2);     // Catch: Throwable -> L9
    L12:
        monitor-exit(r4);     // Catch: Throwable -> L9
        return;
    L7:
        if (this.nextSnackbar != r3) goto L12;
        goto L12
    }

    public boolean isCurrent(Callback r3) {
        Object r4 = this.lock;
        monitor-enter(r4);
        boolean r5 = isCurrentSnackbarLocked(r3);     // Catch: Throwable -> L7
        monitor-exit(r4);     // Catch: Throwable -> L7
        return r5;
    L7:
        th = move-exception;
        throw th;
    }

    public boolean isCurrentOrNext(Callback r3) {
        Object r4 = this.lock;
        monitor-enter(r4);
    L10:
        th = move-exception;
        throw th;
    L5:
        if (isCurrentSnackbarLocked(r3) == false) goto L7;
    L12:
        boolean r5 = true;
    L13:
        monitor-exit(r4);     // Catch: Throwable -> L10
        return r5;
    L7:
        if (isNextSnackbarLocked(r3) == true) goto L12;
        r5 = false;
        goto L13
    }

    public void onDismissed(Callback r3) {
        Object r4 = this.lock;
        monitor-enter(r4);
    L9:
        th = move-exception;
        throw th;
    L5:
        if (isCurrentSnackbarLocked(r3) == false) goto L11;
        this.currentSnackbar = null;     // Catch: Throwable -> L9
        if (this.nextSnackbar == null) goto L11;
        showNextSnackbarLocked();     // Catch: Throwable -> L9
    L11:
        monitor-exit(r4);     // Catch: Throwable -> L9
    }

    public void onShown(Callback r3) {
        Object r4 = this.lock;
        monitor-enter(r4);
    L7:
        th = move-exception;
        throw th;
    L5:
        if (isCurrentSnackbarLocked(r3) == false) goto L9;
        scheduleTimeoutLocked(this.currentSnackbar);     // Catch: Throwable -> L7
    L9:
        monitor-exit(r4);     // Catch: Throwable -> L7
    }

    public void pauseTimeout(Callback r3) {
        Object r4 = this.lock;
        monitor-enter(r4);
    L9:
        th = move-exception;
        throw th;
    L5:
        if (isCurrentSnackbarLocked(r3) == false) goto L11;
        SnackbarRecord r5 = this.currentSnackbar;     // Catch: Throwable -> L9
        if (r5.paused == true) goto L11;
        r5.paused = true;     // Catch: Throwable -> L9
        this.handler.removeCallbacksAndMessages(r5);     // Catch: Throwable -> L9
    L11:
        monitor-exit(r4);     // Catch: Throwable -> L9
    }

    public void restoreTimeoutIfPaused(Callback r3) {
        Object r4 = this.lock;
        monitor-enter(r4);
    L9:
        th = move-exception;
        throw th;
    L5:
        if (isCurrentSnackbarLocked(r3) == false) goto L11;
        SnackbarRecord r5 = this.currentSnackbar;     // Catch: Throwable -> L9
        if (r5.paused == false) goto L11;
        r5.paused = false;     // Catch: Throwable -> L9
        scheduleTimeoutLocked(r5);     // Catch: Throwable -> L9
    L11:
        monitor-exit(r4);     // Catch: Throwable -> L9
    }

    public void show(int r3, Callback r4) {
        Object r5 = this.lock;
        monitor-enter(r5);
    L9:
        th = move-exception;
        throw th;
    L5:
        if (isCurrentSnackbarLocked(r4) == false) goto L12;
        SnackbarRecord r6 = this.currentSnackbar;     // Catch: Throwable -> L9
        r6.duration = r3;     // Catch: Throwable -> L9
        this.handler.removeCallbacksAndMessages(r6);     // Catch: Throwable -> L9
        scheduleTimeoutLocked(this.currentSnackbar);     // Catch: Throwable -> L9
        monitor-exit(r5);     // Catch: Throwable -> L9
        return;
    L12:
        if (isNextSnackbarLocked(r4) == false) goto L14;
        this.nextSnackbar.duration = r3;     // Catch: Throwable -> L9
    L15:
        SnackbarRecord r7 = this.currentSnackbar;     // Catch: Throwable -> L9
        if (r7 != null) goto L18;
    L21:
        this.currentSnackbar = null;     // Catch: Throwable -> L9
        showNextSnackbarLocked();     // Catch: Throwable -> L9
        monitor-exit(r5);     // Catch: Throwable -> L9
        return;
    L18:
        if (cancelSnackbarLocked(r7, 4) == false) goto L21;
        monitor-exit(r5);     // Catch: Throwable -> L9
        return;
    L14:
        this.nextSnackbar = new SnackbarRecord(r3, r4);     // Catch: Throwable -> L9
        goto L15
    }
}
