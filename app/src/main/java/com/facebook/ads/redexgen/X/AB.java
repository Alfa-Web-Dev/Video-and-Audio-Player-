package com.facebook.ads.redexgen.X;

import android.os.SystemClock;
import kotlin.Metadata;

/* JADX INFO: loaded from: assets/audience_network/classes.dex */
@Metadata
public final class AB implements YG {
    public static final AB A00 = null;

    static {
        A00 = new AB();
    }

    public AB() {
    }

    @Override // com.facebook.ads.redexgen.X.YG
    public final long ADW() {
        return SystemClock.elapsedRealtime();
    }
}
