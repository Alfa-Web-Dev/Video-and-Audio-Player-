package com.mbridge.msdk.playercommon.exoplayer2.util;

/* JADX INFO: loaded from: classes5.dex */
public final class LibraryLoader {
    private boolean isAvailable;
    private boolean loadAttempted;
    private String[] nativeLibraries;

    public LibraryLoader(String... r3) {
        this.nativeLibraries = r3;
    }

    public synchronized boolean isAvailable() {
        monitor-enter(this);
    L8:
        th = move-exception;
        throw th;
    L4:
        if (this.loadAttempted == false) goto L11;
        boolean r3 = this.isAvailable;     // Catch: Throwable -> L8
        monitor-exit(this);
        return r3;
    L11:
        this.loadAttempted = true;     // Catch: Throwable -> L8
        String[] r4 = this.nativeLibraries;     // Catch: Throwable -> L8 UnsatisfiedLinkError -> L21
        int r5 = r4.length;     // Catch: Throwable -> L8 UnsatisfiedLinkError -> L21
        int r6 = 0;
    L13:
        if (r6 >= r5) goto L15;
        System.loadLibrary(r4[r6]);     // Catch: Throwable -> L8 UnsatisfiedLinkError -> L21
        r6 = r6 + 1;     // Catch: Throwable -> L8 UnsatisfiedLinkError -> L21
        goto L13
    L15:
        this.isAvailable = true;     // Catch: Throwable -> L8 UnsatisfiedLinkError -> L21
    L16:
        boolean r7 = this.isAvailable;     // Catch: Throwable -> L8
        monitor-exit(this);
        return r7;
    }

    public synchronized void setLibraries(String... r3) {
        monitor-enter(this);
        Assertions.checkState(!this.loadAttempted, "Cannot set libraries after loading");     // Catch: Throwable -> L6
        this.nativeLibraries = r3;     // Catch: Throwable -> L6
        monitor-exit(this);
        return;
    L6:
        th = move-exception;
        throw th;
    }
}
