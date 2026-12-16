package androidx.media3.common.util;

/* JADX INFO: loaded from: classes2.dex */
@UnstableApi
public class ConditionVariable {
    private final Clock clock;
    private boolean isOpen;

    public ConditionVariable() {
        this(Clock.DEFAULT);
    }

    public synchronized void block() throws InterruptedException {
        monitor-enter(this);
    L13:
    L7:
        th = move-exception;
        throw th;
    L4:
        if (this.isOpen == true) goto L9;
        this.clock.onThreadBlocked();     // Catch: Throwable -> L7
        wait();     // Catch: Throwable -> L7
        goto L13
    L9:
        monitor-exit(this);
    }

    public synchronized void blockUninterruptible() {
        monitor-enter(this);
        boolean r3 = false;
    L19:
    L8:
        th = move-exception;
        throw th;
    L5:
        if (this.isOpen == true) goto L11;
        this.clock.onThreadBlocked();     // Catch: Throwable -> L8 InterruptedException -> L10
        wait();     // Catch: Throwable -> L8 InterruptedException -> L10
    L10:
        r3 = true;
        goto L19
    L11:
        if (r3 == false) goto L13;
        Thread.currentThread().interrupt();     // Catch: Throwable -> L8
    L13:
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

    public synchronized boolean isOpen() {
        monitor-enter(this);
        boolean r3 = this.isOpen;     // Catch: Throwable -> L6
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

    public ConditionVariable(Clock r3) {
        this.clock = r3;
    }

    public synchronized boolean block(long r4) throws InterruptedException {
        monitor-enter(this);
        if (r4 > 0) goto L10;
        boolean r5 = this.isOpen;     // Catch: Throwable -> L8
        monitor-exit(this);
        return r5;
    L10:
        long r3 = this.clock.elapsedRealtime();     // Catch: Throwable -> L8
        long r6 = r4 + r3;     // Catch: Throwable -> L8
        if (r6 >= r3) goto L14;
        block();     // Catch: Throwable -> L8
    L18:
        boolean r7 = this.isOpen;     // Catch: Throwable -> L8
        monitor-exit(this);
        return r7;
    L14:
        if (this.isOpen == true) goto L18;
        if (r3 >= r6) goto L18;
        this.clock.onThreadBlocked();     // Catch: Throwable -> L8
        wait(r6 - r3);     // Catch: Throwable -> L8
        r3 = this.clock.elapsedRealtime();     // Catch: Throwable -> L8
    L8:
        th = move-exception;
        throw th;
    }

    public synchronized boolean blockUninterruptible(long r5) {
        monitor-enter(this);
        if (r5 > 0) goto L10;
        boolean r6 = this.isOpen;     // Catch: Throwable -> L8
        monitor-exit(this);
        return r6;
    L10:
        long r3 = this.clock.elapsedRealtime();     // Catch: Throwable -> L8
        long r7 = r5 + r3;     // Catch: Throwable -> L8
        if (r7 >= r3) goto L13;
        blockUninterruptible();     // Catch: Throwable -> L8
    L24:
        boolean r8 = this.isOpen;     // Catch: Throwable -> L8
        monitor-exit(this);
        return r8;
    L13:
        boolean r4 = false;
    L15:
        if (this.isOpen == true) goto L22;
        if (r3 >= r7) goto L22;
        this.clock.onThreadBlocked();     // Catch: Throwable -> L8 InterruptedException -> L20
        wait(r7 - r3);     // Catch: Throwable -> L8 InterruptedException -> L20
    L21:
        r3 = this.clock.elapsedRealtime();     // Catch: Throwable -> L8
    L20:
        r4 = true;
    L22:
        if (r4 == false) goto L24;
        Thread.currentThread().interrupt();     // Catch: Throwable -> L8
    L8:
        th = move-exception;
        throw th;
    }
}
