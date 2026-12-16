package org.chromium.net;

import java.util.concurrent.Executor;

/* JADX INFO: loaded from: classes7.dex */
public abstract class NetworkQualityRttListener {
    private final Executor mExecutor;

    public NetworkQualityRttListener(Executor r3) {
        if (r3 == null) goto L7;
        this.mExecutor = r3;
        return;
    L7:
        throw new IllegalStateException("Executor must not be null");
    }

    public Executor getExecutor() {
        return this.mExecutor;
    }

    public abstract void onRttObservation(int r3, long r4, int r5);
}
