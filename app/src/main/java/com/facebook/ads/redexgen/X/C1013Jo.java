package com.facebook.ads.redexgen.X;

import android.media.AudioAttributes;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.Jo, reason: case insensitive filesystem */
/* JADX INFO: loaded from: assets/audience_network/classes.dex */
public final class C1013Jo {
    public final AudioAttributes A00;

    public C1013Jo(C1290Ux r4) {
        AudioAttributes.Builder r3 = new AudioAttributes.Builder().setContentType(r4.A02).setFlags(r4.A03).setUsage(r4.A05);
        if (N1.A02 < 29) goto L6;
        C1011Jm.A00(r3, r4.A01);
    L6:
        if (N1.A02 < 32) goto L8;
        C1012Jn.A00(r3, r4.A04);
    L8:
        this.A00 = r3.build();
    }

    public /* synthetic */ C1013Jo(C1290Ux r3, C1010Jl r4) {
        this(r3);
    }
}
