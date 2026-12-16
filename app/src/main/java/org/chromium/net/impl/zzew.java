package org.chromium.net.impl;

import java.util.concurrent.Executor;
import org.chromium.net.NetworkQualityThroughputListener;

/* JADX INFO: loaded from: classes7.dex */
public final class zzew extends NetworkQualityThroughputListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final NetworkQualityThroughputListener f98283a;

    public zzew(NetworkQualityThroughputListener r3) {
        super(r3.getExecutor());
        this.f98283a = r3;
    }

    public final boolean equals(Object r3) {
        if (r3 != null) goto L4;
        return false;
    L4:
        if ((r3 instanceof zzew) == true) goto L7;
        return false;
    L7:
        return this.f98283a.equals(((zzew) r3).f98283a);
    }

    @Override // org.chromium.net.NetworkQualityThroughputListener
    public final Executor getExecutor() {
        return this.f98283a.getExecutor();
    }

    public final int hashCode() {
        return this.f98283a.hashCode();
    }

    @Override // org.chromium.net.NetworkQualityThroughputListener
    public final void onThroughputObservation(int r3, long r4, int r5) {
        this.f98283a.onThroughputObservation(r3, r4, r5);
    }
}
