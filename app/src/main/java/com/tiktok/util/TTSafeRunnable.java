package com.tiktok.util;

/* JADX INFO: loaded from: classes6.dex */
public abstract class TTSafeRunnable implements Runnable {
    public TTSafeRunnable() {
    }

    public abstract void doSafeRun();

    @Override // java.lang.Runnable
    public void run() {
        doSafeRun();     // Catch: Throwable -> L4
        return;
    }
}
