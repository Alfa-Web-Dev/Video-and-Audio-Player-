package com.mbridge.msdk.config.component.load.downloader.core;

import android.os.Process;
import java.util.concurrent.ThreadFactory;

/* JADX INFO: loaded from: classes5.dex */
public class o implements ThreadFactory {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final int f52189a;

    class a implements Runnable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ Runnable f52190a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ o f52191b;

        a(o r3, Runnable r4) {
            this.f52191b = r3;
            this.f52190a = r4;
        }

        @Override // java.lang.Runnable
        public void run() {
            Process.setThreadPriority(o.a(this.f52191b));     // Catch: Throwable -> L5
        L7:
            this.f52190a.run();     // Catch: Exception -> L6
            return;
        }
    }

    o(int r3) {
        this.f52189a = r3;
    }

    static /* synthetic */ int a(o r3) {
        return r3.f52189a;
    }

    @Override // java.util.concurrent.ThreadFactory
    public Thread newThread(Runnable r3) {
        Thread r4 = new Thread(new a(this, r3));
        r4.setName("mb_download_thread");
        return r4;
    }
}
