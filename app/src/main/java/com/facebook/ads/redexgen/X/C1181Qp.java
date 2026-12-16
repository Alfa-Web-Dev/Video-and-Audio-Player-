package com.facebook.ads.redexgen.X;

import android.media.AudioTimestamp;
import android.media.AudioTrack;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.Qp, reason: case insensitive filesystem */
/* JADX INFO: loaded from: assets/audience_network/classes.dex */
public final class C1181Qp {
    public long A00;
    public long A01;
    public long A02;
    public final AudioTimestamp A03;
    public final AudioTrack A04;

    public C1181Qp(AudioTrack r3) {
        this.A04 = r3;
        this.A03 = new AudioTimestamp();
    }

    public final long A00() {
        return this.A00;
    }

    public final long A01() {
        return this.A03.nanoTime / 1000;
    }

    public final boolean A02() {
        boolean r6 = this.A04.getTimestamp(this.A03);
        if (r6 == false) goto L8;
        long r4 = this.A03.framePosition;
        long rawPositionFrames = this.A01;
        if (rawPositionFrames <= r4) goto L7;
        this.A02++;
    L7:
        this.A01 = r4;
        long rawPositionFrames2 = this.A02;
        this.A00 = (rawPositionFrames2 << 32) + r4;
    L8:
        return r6;
    }
}
