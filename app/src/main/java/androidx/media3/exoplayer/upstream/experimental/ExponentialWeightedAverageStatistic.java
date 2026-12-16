package androidx.media3.exoplayer.upstream.experimental;

import androidx.media3.common.util.UnstableApi;

/* JADX INFO: loaded from: classes2.dex */
@UnstableApi
public class ExponentialWeightedAverageStatistic implements BandwidthStatistic {
    public static final double DEFAULT_SMOOTHING_FACTOR = 0.9999d;
    private long bitrateEstimate;
    private final double smoothingFactor;

    public ExponentialWeightedAverageStatistic() {
        this(0.9999d);
    }

    @Override // androidx.media3.exoplayer.upstream.experimental.BandwidthStatistic
    public void addSample(long r5, long r7) {
        long r3 = (8000000 * r5) / r7;
        if (this.bitrateEstimate != Long.MIN_VALUE) goto L6;
        this.bitrateEstimate = r3;
        return;
    L6:
        double r6 = Math.pow(this.smoothingFactor, Math.sqrt(r5));
        this.bitrateEstimate = (long) ((this.bitrateEstimate * r6) + ((1.0d - r6) * r3));
    }

    @Override // androidx.media3.exoplayer.upstream.experimental.BandwidthStatistic
    public long getBandwidthEstimate() {
        return this.bitrateEstimate;
    }

    @Override // androidx.media3.exoplayer.upstream.experimental.BandwidthStatistic
    public void reset() {
        this.bitrateEstimate = Long.MIN_VALUE;
    }

    public ExponentialWeightedAverageStatistic(double r3) {
        this.smoothingFactor = r3;
        this.bitrateEstimate = Long.MIN_VALUE;
    }
}
