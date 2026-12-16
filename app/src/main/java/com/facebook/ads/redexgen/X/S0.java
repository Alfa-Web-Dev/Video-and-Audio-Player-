package com.facebook.ads.redexgen.X;

import android.media.MediaCodecInfo;
import android.media.MediaCodecList;
import org.checkerframework.checker.nullness.qual.EnsuresNonNull;

/* JADX INFO: loaded from: assets/audience_network/classes.dex */
public final class S0 implements TL {
    public MediaCodecInfo[] A00;
    public final int A01;

    public S0(boolean r3, boolean r4) {
        if (r3 == true) goto L5;
        if (r4 == true) goto L5;
        int r5 = 0;
    L6:
        this.A01 = r5;
        return;
    L5:
        r5 = 1;
        goto L6
    }

    @EnsuresNonNull
    private void A00() {
        if (this.A00 != null) goto L6;
        this.A00 = new MediaCodecList(this.A01).getCodecInfos();
        return;
    }

    @Override // com.facebook.ads.redexgen.X.TL
    public final int A80() {
        A00();
        return this.A00.length;
    }

    @Override // com.facebook.ads.redexgen.X.TL
    public final MediaCodecInfo A81(int r3) {
        A00();
        return this.A00[r3];
    }

    @Override // com.facebook.ads.redexgen.X.TL
    public final boolean AB9(String r3, String r4, MediaCodecInfo.CodecCapabilities r5) {
        return r5.isFeatureRequired(r3);
    }

    @Override // com.facebook.ads.redexgen.X.TL
    public final boolean ABA(String r3, String r4, MediaCodecInfo.CodecCapabilities r5) {
        return r5.isFeatureSupported(r3);
    }

    @Override // com.facebook.ads.redexgen.X.TL
    public final boolean AKN() {
        return true;
    }
}
