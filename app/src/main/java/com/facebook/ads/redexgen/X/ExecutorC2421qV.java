package com.facebook.ads.redexgen.X;

import android.os.Handler;
import android.os.Looper;
import java.util.concurrent.Executor;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.qV, reason: case insensitive filesystem */
/* JADX INFO: loaded from: assets/audience_network/classes.dex */
public final class ExecutorC2421qV implements Executor {
    public static final ExecutorC2421qV A01 = null;
    public final Handler A00;

    static {
        A01 = new ExecutorC2421qV();
    }

    public ExecutorC2421qV() {
        this.A00 = new Handler(Looper.getMainLooper());
    }

    public static void A00(Runnable r3) {
        if (Looper.myLooper() != Looper.getMainLooper()) goto L6;
        r3.run();
        return;
    L6:
        A01.execute(r3);
    }

    public final Handler A01() {
        return this.A00;
    }

    @Override // java.util.concurrent.Executor
    public final void execute(Runnable r3) {
        this.A00.post(r3);
    }
}
