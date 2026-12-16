package com.google.android.gms.dynamite;

import android.os.Process;

/* JADX INFO: loaded from: classes3.dex */
final class zza extends Thread {
    zza(ThreadGroup r3, String r4) {
        super(r3, "GmsDynamite");
    }

    @Override // java.lang.Thread, java.lang.Runnable
    public final void run() {
        Process.setThreadPriority(19);
        monitor-enter(this);
    L12:
        wait();     // Catch: Throwable -> L6 InterruptedException -> L8
    L8:
        return;
    L6:
        th = move-exception;
        throw th;
    }
}
