package com.facebook.ads.redexgen.X;

import android.os.Handler;
import android.os.Looper;
import android.os.SystemClock;

/* JADX INFO: loaded from: assets/audience_network/classes.dex */
public final class TE implements InterfaceC1069Lu {
    public TE() {
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC1069Lu
    public final TC A5y(Looper r3, Handler.Callback r4) {
        return new TC(new Handler(r3, r4));
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC1069Lu
    public final long A6s() {
        return SystemClock.elapsedRealtime();
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC1069Lu
    public final long ALz() {
        return SystemClock.uptimeMillis();
    }
}
