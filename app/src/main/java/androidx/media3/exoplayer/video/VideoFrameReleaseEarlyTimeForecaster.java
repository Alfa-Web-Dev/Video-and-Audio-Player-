package androidx.media3.exoplayer.video;

import android.util.Range;
import androidx.annotation.FloatRange;
import com.google.common.base.Preconditions;

/* JADX INFO: loaded from: classes2.dex */
class VideoFrameReleaseEarlyTimeForecaster {
    private static final float SMOOTHING_FACTOR = 0.2f;
    private double derivativeOfEarlyTime;
    private Range<Double> derivativeOfEarlyTimeRange;
    private long lastFrameEarlyUs;
    private long lastFramePresentationTimeUs;

    public VideoFrameReleaseEarlyTimeForecaster(@FloatRange(from = 0.0d, fromInclusive = false) float r7) {
        if (r7 <= 0.0f) goto L5;
        boolean r3 = true;
    L6:
        Preconditions.d(r3);
        Range<Double> r4 = new Range(Double.valueOf(0.0d), Double.valueOf(1.0d / ((double) r7)));
        this.derivativeOfEarlyTimeRange = r4;
        this.derivativeOfEarlyTime = ((Double) r4.getUpper()).doubleValue();
        this.lastFramePresentationTimeUs = -9223372036854775807L;
        this.lastFrameEarlyUs = -9223372036854775807L;
        return;
    L5:
        r3 = false;
        goto L6
    }

    private double calculateDerivativeFromLastFrame(long r7, long r9) {
        long r3 = this.lastFramePresentationTimeUs;
        if (r3 == (-9223372036854775807L)) goto L11;
        long r4 = this.lastFrameEarlyUs;
        if (r4 == (-9223372036854775807L)) goto L11;
        if (r7 == r3) goto L11;
        return (r9 - r4) / (r7 - r3);
    L11:
        return ((Double) this.derivativeOfEarlyTimeRange.getUpper()).doubleValue();
    }

    private void updateDerivativeWithExponentialMovingAverage(double r5) {
        this.derivativeOfEarlyTime = (this.derivativeOfEarlyTime * 0.800000011920929d) + (r5 * 0.20000000298023224d);
    }

    public void onVideoFrameProcessed(long r6, long r8) {
        boolean r3 = false;
        if (r6 == (-9223372036854775807L)) goto L5;
        boolean r4 = true;
    L6:
        Preconditions.d(r4);
        if (r8 == (-9223372036854775807L)) goto L9;
        r3 = true;
    L9:
        Preconditions.d(r3);
        updateDerivativeWithExponentialMovingAverage(((Double) this.derivativeOfEarlyTimeRange.clamp(Double.valueOf(calculateDerivativeFromLastFrame(r6, r8)))).doubleValue());
        this.lastFramePresentationTimeUs = r6;
        this.lastFrameEarlyUs = r8;
        return;
    L5:
        r4 = false;
        goto L6
    }

    public long predictEarlyUs(long r6) {
        long r3 = this.lastFramePresentationTimeUs;
        if (r3 != (-9223372036854775807L)) goto L6;
        return -9223372036854775807L;
    L6:
        return (long) (this.lastFrameEarlyUs + ((r6 - r3) * this.derivativeOfEarlyTime));
    }

    public void reset() {
        this.derivativeOfEarlyTime = ((Double) this.derivativeOfEarlyTimeRange.getUpper()).doubleValue();
        this.lastFramePresentationTimeUs = -9223372036854775807L;
        this.lastFrameEarlyUs = -9223372036854775807L;
    }

    public void setPlaybackSpeed(@FloatRange(from = 0.0d, fromInclusive = false) float r7) {
        if (r7 <= 0.0f) goto L5;
        boolean r3 = true;
    L6:
        Preconditions.d(r3);
        this.derivativeOfEarlyTimeRange = new Range(Double.valueOf(0.0d), Double.valueOf(1.0d / ((double) r7)));
        reset();
        return;
    L5:
        r3 = false;
        goto L6
    }
}
