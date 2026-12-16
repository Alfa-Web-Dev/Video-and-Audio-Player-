package org.chromium.net.impl;

import org.chromium.net.NetworkException;

/* JADX INFO: loaded from: classes7.dex */
public class zzej extends NetworkException {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    protected final int f98231a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    protected final int f98232b;

    public zzej(String r3, int r4, int r5) {
        super(r3, null);
        this.f98231a = r4;
        this.f98232b = r5;
    }

    @Override // org.chromium.net.NetworkException
    public final int getCronetInternalErrorCode() {
        return this.f98232b;
    }

    @Override // org.chromium.net.NetworkException
    public final int getErrorCode() {
        return this.f98231a;
    }

    @Override // java.lang.Throwable
    public final String getMessage() {
        StringBuilder r3 = new StringBuilder(super.getMessage());
        r3.append(", ErrorCode=");
        r3.append(this.f98231a);
        int r4 = this.f98232b;
        if (r4 == 0) goto L5;
        r3.append(", InternalErrorCode=");
        r3.append(r4);
    L5:
        r3.append(", Retryable=");
        r3.append(immediatelyRetryable());
        return r3.toString();
    }

    @Override // org.chromium.net.NetworkException
    public boolean immediatelyRetryable() {
        int r3 = this.f98231a;
        if (r3 != 3) goto L5;
        return true;
    L5:
        if (r3 != 4) goto L7;
        return true;
    L7:
        if (r3 != 5) goto L9;
        return true;
    L9:
        if (r3 != 6) goto L11;
        return true;
    L11:
        if (r3 == 8) goto L19;
        return false;
    L19:
        return true;
    }
}
