package com.mbridge.msdk.playercommon.exoplayer2.upstream;

import android.os.Handler;
import android.support.v4.media.session.PlaybackStateCompat;
import androidx.annotation.Nullable;
import com.mbridge.msdk.playercommon.exoplayer2.util.Assertions;
import com.mbridge.msdk.playercommon.exoplayer2.util.Clock;
import com.mbridge.msdk.playercommon.exoplayer2.util.SlidingPercentile;

/* JADX INFO: loaded from: classes5.dex */
public final class DefaultBandwidthMeter implements BandwidthMeter, TransferListener<Object> {
    private static final int BYTES_TRANSFERRED_FOR_ESTIMATE = 524288;
    public static final long DEFAULT_INITIAL_BITRATE_ESTIMATE = 1000000;
    public static final int DEFAULT_SLIDING_WINDOW_MAX_WEIGHT = 2000;
    private static final int ELAPSED_MILLIS_FOR_ESTIMATE = 2000;
    private long bitrateEstimate;
    private final Clock clock;

    @Nullable
    private final Handler eventHandler;

    @Nullable
    private final BandwidthMeter.EventListener eventListener;
    private long sampleBytesTransferred;
    private long sampleStartTimeMs;
    private final SlidingPercentile slidingPercentile;
    private int streamCount;
    private long totalBytesTransferred;
    private long totalElapsedTimeMs;

    public static final class Builder {
        private Clock clock;

        @Nullable
        private Handler eventHandler;

        @Nullable
        private BandwidthMeter.EventListener eventListener;
        private long initialBitrateEstimate;
        private int slidingWindowMaxWeight;

        public Builder() {
            this.initialBitrateEstimate = 1000000;
            this.slidingWindowMaxWeight = 2000;
            this.clock = Clock.DEFAULT;
        }

        public DefaultBandwidthMeter build() {
            return new DefaultBandwidthMeter(this.eventHandler, this.eventListener, this.initialBitrateEstimate, this.slidingWindowMaxWeight, this.clock, null);
        }

        public Builder setClock(Clock r3) {
            this.clock = r3;
            return this;
        }

        public Builder setEventListener(Handler r3, BandwidthMeter.EventListener r4) {
            if (r3 == null) goto L5;
            if (r4 == null) goto L5;
            boolean r5 = true;
        L6:
            Assertions.checkArgument(r5);
            this.eventHandler = r3;
            this.eventListener = r4;
            return this;
        L5:
            r5 = false;
            goto L6
        }

        public Builder setInitialBitrateEstimate(long r3) {
            this.initialBitrateEstimate = r3;
            return this;
        }

        public Builder setSlidingWindowMaxWeight(int r3) {
            this.slidingWindowMaxWeight = r3;
            return this;
        }
    }

    /* synthetic */ DefaultBandwidthMeter(Handler r3, BandwidthMeter.EventListener r4, long r5, int r6, Clock r7, AnonymousClass1 r8) {
        this(r3, r4, r5, r6, r7);
    }

    static /* synthetic */ BandwidthMeter.EventListener access$100(DefaultBandwidthMeter r3) {
        return r3.eventListener;
    }

    private void notifyBandwidthSample(final int r10, final long r11, final long r13) {
        Handler r3 = this.eventHandler;
        if (r3 != null) goto L5;
        return;
    L5:
        if (this.eventListener == null) goto L9;
        r3.post(new AnonymousClass1(this, r10, r11, r13));
        return;
    }

    @Override // com.mbridge.msdk.playercommon.exoplayer2.upstream.BandwidthMeter
    public synchronized long getBitrateEstimate() {
        monitor-enter(this);
        long r3 = this.bitrateEstimate;     // Catch: Throwable -> L6
        monitor-exit(this);
        return r3;
    L6:
        th = move-exception;
        throw th;
    }

    @Override // com.mbridge.msdk.playercommon.exoplayer2.upstream.TransferListener
    public synchronized void onBytesTransferred(Object r3, int r4) {
        monitor-enter(this);
        this.sampleBytesTransferred += (long) r4;     // Catch: Throwable -> L6
        monitor-exit(this);
        return;
    L6:
        th = move-exception;
        throw th;
    }

    @Override // com.mbridge.msdk.playercommon.exoplayer2.upstream.TransferListener
    public synchronized void onTransferEnd(Object r12) {
        monitor-enter(this);
    L28:
        th = th;
    L24:
        Throwable r13 = th;
    L30:
        monitor-exit(this);     // Catch: Throwable -> L23
        throw r13;
    L4:
        if (this.streamCount <= 0) goto L6;
        boolean r14 = true;
    L7:
        Assertions.checkState(r14);     // Catch: Throwable -> L28
        long r3 = this.clock.elapsedRealtime();     // Catch: Throwable -> L28
        int r6 = (int) (r3 - this.sampleStartTimeMs);     // Catch: Throwable -> L28
        long r7 = r6;
        this.totalElapsedTimeMs += r7;     // Catch: Throwable -> L28
        long r4 = this.totalBytesTransferred;     // Catch: Throwable -> L28
        long r9 = this.sampleBytesTransferred;     // Catch: Throwable -> L28
        this.totalBytesTransferred = r4 + r9;     // Catch: Throwable -> L28
        if (r6 > 0) goto L34;
    L18:
        notifyBandwidthSample(r6, this.sampleBytesTransferred, this.bitrateEstimate);     // Catch: Throwable -> L23
        int r15 = this.streamCount - 1;     // Catch: Throwable -> L23
        this.streamCount = r15;     // Catch: Throwable -> L23
        if (r15 <= 0) goto L25;
        this.sampleStartTimeMs = r3;     // Catch: Throwable -> L23
    L25:
        this.sampleBytesTransferred = 0;     // Catch: Throwable -> L23
        monitor-exit(this);
        return;
    L34:
        this.slidingPercentile.addSample((int) Math.sqrt(r9), (8000 * r9) / r7);     // Catch: Throwable -> L15
        if (this.totalElapsedTimeMs < 2000) goto L13;
    L17:
        this.bitrateEstimate = (long) this.slidingPercentile.getPercentile(0.5f);     // Catch: Throwable -> L15
        goto L18
    L13:
        if (this.totalBytesTransferred < PlaybackStateCompat.ACTION_SET_SHUFFLE_MODE_ENABLED) goto L18;
    L15:
        th = move-exception;
        r13 = th;
        goto L30
    L6:
        r14 = false;
    L23:
        th = th;
        goto L24
    }

    @Override // com.mbridge.msdk.playercommon.exoplayer2.upstream.TransferListener
    public synchronized void onTransferStart(Object r3, DataSpec r4) {
        monitor-enter(this);
    L6:
        th = move-exception;
        throw th;
    L4:
        if (this.streamCount != 0) goto L8;
        this.sampleStartTimeMs = this.clock.elapsedRealtime();     // Catch: Throwable -> L6
    L8:
        this.streamCount++;     // Catch: Throwable -> L6
        monitor-exit(this);
    }

    public DefaultBandwidthMeter() {
        this(null, null, 1000000, 2000, Clock.DEFAULT);
    }

    @Deprecated
    public DefaultBandwidthMeter(Handler r8, BandwidthMeter.EventListener r9) {
        this(r8, r9, 1000000, 2000, Clock.DEFAULT);
    }

    @Deprecated
    public DefaultBandwidthMeter(Handler r8, BandwidthMeter.EventListener r9, int r10) {
        this(r8, r9, 1000000, r10, Clock.DEFAULT);
    }

    private DefaultBandwidthMeter(@Nullable Handler r3, @Nullable BandwidthMeter.EventListener r4, long r5, int r6, Clock r7) {
        this.eventHandler = r3;
        this.eventListener = r4;
        this.slidingPercentile = new SlidingPercentile(r6);
        this.clock = r7;
        this.bitrateEstimate = r5;
    }
}
