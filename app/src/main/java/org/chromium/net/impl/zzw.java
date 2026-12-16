package org.chromium.net.impl;

import androidx.annotation.VisibleForTesting;

/* JADX INFO: loaded from: classes7.dex */
@VisibleForTesting
public final class zzw extends zzej {
    @Override // org.chromium.net.impl.zzej, org.chromium.net.NetworkException
    public final boolean immediatelyRetryable() {
        int r3 = this.f98232b;
        if (r3 != (-358)) goto L5;
        return true;
    L5:
        if (r3 != (-352)) goto L7;
        return true;
    L7:
        return super.immediatelyRetryable();
    }
}
