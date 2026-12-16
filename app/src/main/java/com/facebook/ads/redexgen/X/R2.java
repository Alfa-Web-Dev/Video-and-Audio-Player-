package com.facebook.ads.redexgen.X;

import android.media.AudioTrack;
import android.media.metrics.LogSessionId;

/* JADX INFO: loaded from: assets/audience_network/classes.dex */
public final class R2 {
    public static void A00(AudioTrack r3, QD r4) {
        LogSessionId r5 = r4.A00();
        LogSessionId logSessionId = LogSessionId.LOG_SESSION_ID_NONE;
        if (r5.equals(logSessionId) == true) goto L6;
        r3.setLogSessionId(r5);
        return;
    }
}
