package org.chromium.net.impl;

import androidx.annotation.RequiresApi;
import androidx.annotation.RequiresExtension;
import org.chromium.net.NetError;
import org.chromium.net.QuicException;

/* JADX INFO: loaded from: classes7.dex */
@RequiresExtension(extension = 31, version = 7)
@RequiresApi(31)
final class zzk extends QuicException {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final zzj f98299a;

    zzk(android.net.http.QuicException r3) {
        super(z1.a(r3), null);
        this.f98299a = new zzj(r3, true);
        zzj.a(this, r3);
    }

    @Override // org.chromium.net.QuicException
    public final int getConnectionCloseSource() {
        return 0;
    }

    @Override // org.chromium.net.NetworkException
    public final int getCronetInternalErrorCode() {
        return NetError.ERR_HTTPENGINE_PROVIDER_IN_USE;
    }

    @Override // org.chromium.net.NetworkException
    public final int getErrorCode() {
        return this.f98299a.getErrorCode();
    }

    @Override // org.chromium.net.QuicException
    public final int getQuicDetailedErrorCode() {
        return 0;
    }

    @Override // org.chromium.net.NetworkException
    public final boolean immediatelyRetryable() {
        return this.f98299a.immediatelyRetryable();
    }
}
