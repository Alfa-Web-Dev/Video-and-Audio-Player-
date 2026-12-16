package org.chromium.net.impl;

import org.chromium.net.QuicException;

/* JADX INFO: loaded from: classes7.dex */
public final class zzem extends QuicException {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final int f98233a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final int f98234b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final zzej f98235c;

    @Override // org.chromium.net.QuicException
    public final int getConnectionCloseSource() {
        return this.f98234b;
    }

    @Override // org.chromium.net.NetworkException
    public final int getCronetInternalErrorCode() {
        return this.f98235c.f98232b;
    }

    @Override // org.chromium.net.NetworkException
    public final int getErrorCode() {
        return this.f98235c.f98231a;
    }

    @Override // java.lang.Throwable
    public final String getMessage() {
        return this.f98235c.getMessage() + ", QuicDetailedErrorCode=" + this.f98233a + ", Source=" + this.f98234b;
    }

    @Override // org.chromium.net.QuicException
    public final int getQuicDetailedErrorCode() {
        return this.f98233a;
    }

    @Override // org.chromium.net.NetworkException
    public final boolean immediatelyRetryable() {
        return this.f98235c.immediatelyRetryable();
    }
}
