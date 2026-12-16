package androidx.media3.exoplayer.upstream.experimental;

import androidx.media3.common.util.UnstableApi;
import com.google.common.base.Preconditions;
import java.util.ArrayDeque;
import java.util.Iterator;
import java.util.TreeSet;

/* JADX INFO: loaded from: classes2.dex */
@UnstableApi
public class SlidingPercentileBandwidthStatistic implements BandwidthStatistic {
    public static final int DEFAULT_MAX_SAMPLES_COUNT = 10;
    public static final double DEFAULT_PERCENTILE = 0.5d;
    private long bitrateEstimate;
    private final int maxSampleCount;
    private final double percentile;
    private final ArrayDeque<Sample> samples;
    private final TreeSet<Sample> sortedSamples;
    private double weightSum;

    private static class Sample implements Comparable<Sample> {
        private final long bitrate;
        private final double weight;

        public Sample(long r3, double r4) {
            this.bitrate = r3;
            this.weight = r4;
        }

        static /* synthetic */ double access$000(Sample r3) {
            return r3.weight;
        }

        static /* synthetic */ long access$100(Sample r3) {
            return r3.bitrate;
        }

        @Override // java.lang.Comparable
        public /* bridge */ /* synthetic */ int compareTo(Sample r3) {
            return compareTo2(r3);
        }

        /* JADX INFO: renamed from: compareTo, reason: avoid collision after fix types in other method */
        public int compareTo2(Sample r5) {
            return Long.compare(this.bitrate, r5.bitrate);
        }
    }

    public SlidingPercentileBandwidthStatistic() {
        this(10, 0.5d);
    }

    private long calculateBitrateEstimate() {
        if (this.samples.isEmpty() == false) goto L6;
        return Long.MIN_VALUE;
    L6:
        double r3 = this.weightSum * this.percentile;
        Iterator<Sample> r4 = this.sortedSamples.iterator();
        double r6 = 0.0d;
        long r10 = 0;
        double r8 = 0.0d;
    L8:
        if (r4.hasNext() == false) goto L18;
        Sample r12 = r4.next();
        double r7 = r6 + (Sample.access$000(r12) / 2.0d);
        if (r7 >= r3) goto L12;
        r10 = Sample.access$100(r12);
        r8 = r7;
        r6 = (Sample.access$000(r12) / 2.0d) + r7;
        goto L8
    L12:
        if (r10 != 0) goto L16;
        return Sample.access$100(r12);
    L16:
        return r10 + ((long) (((Sample.access$100(r12) - r10) * (r3 - r8)) / (r7 - r8)));
    L18:
        return r10;
    }

    @Override // androidx.media3.exoplayer.upstream.experimental.BandwidthStatistic
    public void addSample(long r6, long r8) {
    L3:
        if (this.samples.size() < this.maxSampleCount) goto L5;
        Sample r3 = this.samples.remove();
        this.sortedSamples.remove(r3);
        this.weightSum -= Sample.access$000(r3);
        goto L3
    L5:
        double r4 = Math.sqrt(r6);
        Sample r9 = new Sample((r6 * 8000000) / r8, r4);
        this.samples.add(r9);
        this.sortedSamples.add(r9);
        this.weightSum += r4;
        this.bitrateEstimate = calculateBitrateEstimate();
    }

    @Override // androidx.media3.exoplayer.upstream.experimental.BandwidthStatistic
    public long getBandwidthEstimate() {
        return this.bitrateEstimate;
    }

    @Override // androidx.media3.exoplayer.upstream.experimental.BandwidthStatistic
    public void reset() {
        this.samples.clear();
        this.sortedSamples.clear();
        this.weightSum = 0.0d;
        this.bitrateEstimate = Long.MIN_VALUE;
    }

    public SlidingPercentileBandwidthStatistic(int r3, double r4) {
        if (r4 >= 0.0d) goto L5;
    L7:
        boolean r5 = false;
    L8:
        Preconditions.d(r5);
        this.maxSampleCount = r3;
        this.percentile = r4;
        this.samples = new ArrayDeque();
        this.sortedSamples = new TreeSet();
        this.bitrateEstimate = Long.MIN_VALUE;
        return;
    L5:
        if (r4 > 1.0d) goto L7;
        r5 = true;
        goto L8
    }
}
