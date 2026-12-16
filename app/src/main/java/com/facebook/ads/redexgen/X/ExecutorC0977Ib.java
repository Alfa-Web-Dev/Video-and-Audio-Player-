package com.facebook.ads.redexgen.X;

import android.os.Handler;
import java.util.concurrent.Executor;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.Ib, reason: case insensitive filesystem */
/* JADX INFO: loaded from: assets/audience_network/classes.dex */
public final /* synthetic */ class ExecutorC0977Ib implements Executor {
    public final /* synthetic */ Handler A00;

    public /* synthetic */ ExecutorC0977Ib(Handler r3) {
        this.A00 = r3;
    }

    @Override // java.util.concurrent.Executor
    public final void execute(Runnable r3) {
        this.A00.post(r3);
    }
}
