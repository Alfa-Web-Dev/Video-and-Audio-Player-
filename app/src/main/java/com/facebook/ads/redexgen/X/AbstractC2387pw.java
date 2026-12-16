package com.facebook.ads.redexgen.X;

import android.util.DisplayMetrics;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.pw, reason: case insensitive filesystem */
/* JADX INFO: loaded from: assets/audience_network/classes.dex */
public abstract class AbstractC2387pw {
    public static final AtomicReference<DisplayMetrics> A00 = null;

    static {
        A00 = new AtomicReference();
    }

    public static DisplayMetrics A00() {
        if (A00.get() == null) goto L7;
        return A00.get();
    L7:
        return AbstractC2388px.A04;
    }
}
