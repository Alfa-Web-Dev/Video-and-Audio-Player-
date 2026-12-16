package com.mbridge.msdk.playercommon.exoplayer2.upstream;

/* JADX INFO: loaded from: classes5.dex */
public interface BandwidthMeter {

    public interface EventListener {
        void onBandwidthSample(int r3, long r4, long r5);
    }

    long getBitrateEstimate();
}
