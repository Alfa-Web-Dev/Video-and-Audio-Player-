package com.mbridge.msdk.playercommon.exoplayer2.util;

/* JADX INFO: loaded from: classes5.dex */
public final class ConditionVariable {
    private boolean isOpen;

    public ConditionVariable() {
    }

    public synchronized void block() throws InterruptedException {
        monitor-enter(this);
    L13:
    L7:
        th = move-exception;
        throw th;
    L4:
        if (this.isOpen == true) goto L9;
        wait();     // Catch: Throwable -> L7
        goto L13
    L9:
        monitor-exit(this);
    }

    public synchronized boolean close() {
        monitor-enter(this);
        boolean r3 = this.isOpen;     // Catch: Throwable -> L6
        this.isOpen = false;     // Catch: Throwable -> L6
        monitor-exit(this);
        return r3;
    L6:
        th = move-exception;
        throw th;
    }

    public synchronized boolean open() {
        monitor-enter(this);
    L12:
        th = move-exception;
        throw th;
    L4:
        if (this.isOpen == false) goto L9;
        monitor-exit(this);
        return false;
    L9:
        this.isOpen = true;     // Catch: Throwable -> L12
        notifyAll();     // Catch: Throwable -> L12
        monitor-exit(this);
        return true;
    }

    public synchronized boolean block(long r5) throws InterruptedException {
        monitor-enter(this);
        long r3 = android.os.SystemClock.elapsedRealtime();     // Catch: Throwable -> L10
        long r6 = r5 + r3;     // Catch: Throwable -> L10
    L4:
        boolean r4 = this.isOpen;     // Catch: Throwable -> L10
        if (r4 == true) goto L12;
        if (r3 >= r6) goto L12;
        wait(r6 - r3);     // Catch: Throwable -> L10
        r3 = android.os.SystemClock.elapsedRealtime();     // Catch: Throwable -> L10
    L12:
        monitor-exit(this);
        return r4;
    L10:
        th = move-exception;
        throw th;
    }
}
