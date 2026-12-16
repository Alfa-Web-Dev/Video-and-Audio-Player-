package org.chromium.net.impl;

import java.util.concurrent.Executor;
import org.chromium.net.NetworkQualityRttListener;

/* JADX INFO: loaded from: classes7.dex */
public final class zzev extends NetworkQualityRttListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final NetworkQualityRttListener f98282a;

    public zzev(NetworkQualityRttListener r3) {
        super(r3.getExecutor());
        this.f98282a = r3;
    }

    public final boolean equals(Object r3) {
        if (r3 != null) goto L4;
        return false;
    L4:
        if ((r3 instanceof zzev) == true) goto L7;
        return false;
    L7:
        return this.f98282a.equals(((zzev) r3).f98282a);
    }

    @Override // org.chromium.net.NetworkQualityRttListener
    public final Executor getExecutor() {
        return this.f98282a.getExecutor();
    }

    public final int hashCode() {
        return this.f98282a.hashCode();
    }

    @Override // org.chromium.net.NetworkQualityRttListener
    public final void onRttObservation(int r3, long r4, int r5) {
        this.f98282a.onRttObservation(r3, r4, r5);
    }
}
