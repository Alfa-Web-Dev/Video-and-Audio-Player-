package org.chromium.net.impl;

import internal.J.N;

/* JADX INFO: loaded from: classes7.dex */
final class CompletionOnceCallback implements AutoCloseable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final long f97716a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private boolean f97717b;

    public final void a(int r3) {
        if (this.f97717b == true) goto L7;
        N.MGR2x4WJ(this.f97716a, r3);
        this.f97717b = true;
        return;
    L7:
        throw new IllegalStateException("This callback can only be run once");
    }

    @Override // java.lang.AutoCloseable
    public final void close() {
        if (this.f97717b == false) goto L6;
        return;
    L6:
        throw new AssertionError("run should always be called prior to close");
    }
}
