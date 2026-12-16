package androidx.media3.exoplayer.video;

import android.content.Context;
import android.view.Surface;
import androidx.annotation.FloatRange;
import androidx.annotation.Nullable;
import androidx.media3.common.util.Clock;
import androidx.media3.common.util.UnstableApi;
import androidx.media3.common.util.Util;
import androidx.media3.exoplayer.ExoPlaybackException;
import com.google.common.base.Preconditions;
import java.lang.annotation.Documented;
import java.lang.annotation.ElementType;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Target;

/* JADX INFO: loaded from: classes2.dex */
@UnstableApi
public final class VideoFrameReleaseControl {
    public static final int FRAME_RELEASE_DROP = 2;
    public static final int FRAME_RELEASE_IGNORE = 4;
    public static final int FRAME_RELEASE_IMMEDIATELY = 0;
    public static final int FRAME_RELEASE_SCHEDULED = 1;
    public static final int FRAME_RELEASE_SKIP = 3;
    public static final int FRAME_RELEASE_TRY_AGAIN_LATER = 5;
    private static final long MAX_EARLY_US_THRESHOLD = 50000;
    private final long allowedJoiningTimeMs;
    private Clock clock;
    private boolean disableAdvancingTimestampChecks;
    private int firstFrameState;
    private boolean frameReadyWithoutSurface;
    private final VideoFrameReleaseHelper frameReleaseHelper;
    private final FrameTimingEvaluator frameTimingEvaluator;
    private boolean hasOutputSurface;
    private long initialPositionUs;
    private long joiningDeadlineMs;
    private boolean joiningRenderNextFrameImmediately;
    private long lastPresentationTimeUs;
    private long lastReleaseRealtimeUs;
    private float playbackSpeed;
    private boolean started;

    @Target({ElementType.TYPE_USE})
    @Documented
    @Retention(RetentionPolicy.SOURCE)
    @UnstableApi
    public @interface FrameReleaseAction {
    }

    public static class FrameReleaseInfo {
        private long earlyUs;
        private long releaseTimeNs;

        public FrameReleaseInfo() {
            this.earlyUs = -9223372036854775807L;
            this.releaseTimeNs = -9223372036854775807L;
        }

        static /* synthetic */ void access$000(FrameReleaseInfo r3) {
            r3.reset();
        }

        static /* synthetic */ long access$100(FrameReleaseInfo r3) {
            return r3.earlyUs;
        }

        static /* synthetic */ long access$102(FrameReleaseInfo r3, long r4) {
            r3.earlyUs = r4;
            return r4;
        }

        static /* synthetic */ long access$200(FrameReleaseInfo r3) {
            return r3.releaseTimeNs;
        }

        static /* synthetic */ long access$202(FrameReleaseInfo r3, long r4) {
            r3.releaseTimeNs = r4;
            return r4;
        }

        private void reset() {
            this.earlyUs = -9223372036854775807L;
            this.releaseTimeNs = -9223372036854775807L;
        }

        public long getEarlyUs() {
            return this.earlyUs;
        }

        public long getReleaseTimeNs() {
            return this.releaseTimeNs;
        }
    }

    public interface FrameTimingEvaluator {
        boolean shouldDropFrame(long r3, long r4, boolean r5);

        boolean shouldForceReleaseFrame(long r3, long r4);

        boolean shouldIgnoreFrame(long r3, long r4, long r5, boolean r7, boolean r8) throws ExoPlaybackException;
    }

    public VideoFrameReleaseControl(Context r3, FrameTimingEvaluator r4, long r5) {
        this.frameTimingEvaluator = r4;
        this.allowedJoiningTimeMs = r5;
        this.frameReleaseHelper = new VideoFrameReleaseHelper(r3);
        this.firstFrameState = 0;
        this.initialPositionUs = -9223372036854775807L;
        this.lastPresentationTimeUs = -9223372036854775807L;
        this.joiningDeadlineMs = -9223372036854775807L;
        this.playbackSpeed = 1.0f;
        this.clock = Clock.DEFAULT;
    }

    private long calculateEarlyTimeUs(long r3, long r4, long r5) {
        long r6 = (long) ((r5 - r3) / ((double) this.playbackSpeed));
        if (this.started == true) goto L5;
        return r6;
    L5:
        return r6 - (Util.msToUs(this.clock.elapsedRealtime()) - r4);
    }

    private void lowerFirstFrameState(int r3) {
        this.firstFrameState = Math.min(this.firstFrameState, r3);
    }

    private boolean shouldForceRelease(long r8, long r10, long r12) {
        if (this.joiningDeadlineMs != (-9223372036854775807L)) goto L5;
    L7:
        int r3 = this.firstFrameState;
        if (r3 == 0) goto L35;
        if (r3 != 1) goto L12;
        return true;
    L12:
        if (r3 == 2) goto L30;
        if (r3 != 3) goto L28;
        long r13 = Util.msToUs(this.clock.elapsedRealtime()) - this.lastReleaseRealtimeUs;
        if (this.started == true) goto L18;
    L26:
        return false;
    L18:
        if (this.disableAdvancingTimestampChecks == true) goto L24;
        long r5 = this.initialPositionUs;
        if (r5 == (-9223372036854775807L)) goto L26;
        if (r5 == r8) goto L26;
    L24:
        if (this.frameTimingEvaluator.shouldForceReleaseFrame(r10, r13) == false) goto L26;
        return true;
    L28:
        throw new IllegalStateException();
    L30:
        if (r8 < r12) goto L32;
        return true;
    L32:
        return false;
    L35:
        return this.started;
    L5:
        if (this.joiningRenderNextFrameImmediately == true) goto L7;
        return false;
    }

    public void allowReleaseFirstFrameBeforeStarted() {
        if (this.firstFrameState != 0) goto L6;
        this.firstFrameState = 1;
        return;
    }

    void experimentalDisableAdvancingTimestampChecks() {
        this.disableAdvancingTimestampChecks = true;
    }

    public int getFrameReleaseAction(long r20, long r22, long r24, long r26, boolean r28, boolean r29, FrameReleaseInfo r30) throws ExoPlaybackException {
        FrameReleaseInfo.access$000(r30);
        if (this.started == false) goto L8;
        if (this.initialPositionUs != (-9223372036854775807L)) goto L8;
        this.initialPositionUs = r22;
    L8:
        if (this.lastPresentationTimeUs == r20) goto L10;
        this.frameReleaseHelper.onNextFrame(r20);
        this.lastPresentationTimeUs = r20;
    L10:
        FrameReleaseInfo.access$102(r30, calculateEarlyTimeUs(r22, r24, r20));
        if (r28 == false) goto L15;
        if (r29 == true) goto L15;
        return 3;
    L15:
        if (this.hasOutputSurface == true) goto L27;
        if (this.frameTimingEvaluator.shouldIgnoreFrame(FrameReleaseInfo.access$100(r30), r22, r24, r29, true) == false) goto L20;
        return 4;
    L20:
        if (this.started == true) goto L22;
    L24:
        this.frameReadyWithoutSurface = true;
        return 5;
    L22:
        if (FrameReleaseInfo.access$100(r30) >= 30000) goto L24;
        return 3;
    L27:
        if (shouldForceRelease(r22, FrameReleaseInfo.access$100(r30), r26) == false) goto L30;
        return 0;
    L30:
        if (this.started == true) goto L32;
    L53:
        return 5;
    L32:
        if (r22 == this.initialPositionUs) goto L53;
        long r3 = this.clock.nanoTime();
        FrameReleaseInfo.access$202(r30, this.frameReleaseHelper.adjustReleaseTime((FrameReleaseInfo.access$100(r30) * 1000) + r3, r20));
        FrameReleaseInfo.access$102(r30, (FrameReleaseInfo.access$200(r30) - r3) / 1000);
        if (this.joiningDeadlineMs != (-9223372036854775807L)) goto L37;
    L39:
        boolean r8 = false;
    L41:
        if (this.frameTimingEvaluator.shouldIgnoreFrame(FrameReleaseInfo.access$100(r30), r22, r24, r29, r8) == false) goto L44;
        return 4;
    L44:
        if (this.frameTimingEvaluator.shouldDropFrame(FrameReleaseInfo.access$100(r30), r24, r29) == false) goto L50;
        if (r8 == false) goto L47;
        return 3;
    L47:
        return 2;
    L50:
        if (FrameReleaseInfo.access$100(r30) <= MAX_EARLY_US_THRESHOLD) goto L52;
        return 5;
    L52:
        return 1;
    L37:
        if (this.joiningRenderNextFrameImmediately == true) goto L39;
        r8 = true;
        goto L41
    }

    public boolean isReady(boolean r9) {
        if (r9 == false) goto L13;
        if (this.firstFrameState != 3) goto L7;
    L10:
        this.joiningDeadlineMs = -9223372036854775807L;
        return true;
    L7:
        if (this.hasOutputSurface == true) goto L13;
        if (this.frameReadyWithoutSurface == true) goto L10;
    L13:
        if (this.joiningDeadlineMs != (-9223372036854775807L)) goto L16;
        return false;
    L16:
        if (this.clock.elapsedRealtime() >= this.joiningDeadlineMs) goto L18;
        return true;
    L18:
        this.joiningDeadlineMs = -9223372036854775807L;
        return false;
    }

    public void join(boolean r5) {
        this.joiningRenderNextFrameImmediately = r5;
        if (this.allowedJoiningTimeMs <= 0) goto L5;
        long r3 = this.clock.elapsedRealtime() + this.allowedJoiningTimeMs;
    L6:
        this.joiningDeadlineMs = r3;
        return;
    L5:
        r3 = -9223372036854775807L;
        goto L6
    }

    public boolean onFrameReleasedIsFirstFrame() {
        if (this.firstFrameState == 3) goto L5;
        boolean r3 = true;
    L6:
        this.firstFrameState = 3;
        this.lastReleaseRealtimeUs = Util.msToUs(this.clock.elapsedRealtime());
        return r3;
    L5:
        r3 = false;
        goto L6
    }

    public void onStarted() {
        this.started = true;
        this.lastReleaseRealtimeUs = Util.msToUs(this.clock.elapsedRealtime());
        this.frameReleaseHelper.onStarted();
    }

    public void onStopped() {
        this.started = false;
        this.joiningDeadlineMs = -9223372036854775807L;
        this.frameReleaseHelper.onStopped();
    }

    public void onStreamChanged(int r3) {
        if (r3 == 0) goto L11;
        if (r3 != 1) goto L6;
        this.firstFrameState = 0;
    L12:
        this.frameReleaseHelper.onPositionReset();
        return;
    L6:
        if (r3 != 2) goto L9;
        lowerFirstFrameState(2);
        goto L12
    L9:
        throw new IllegalStateException();
    L11:
        this.firstFrameState = 1;
        goto L12
    }

    public void reset() {
        this.frameReleaseHelper.onPositionReset();
        this.lastPresentationTimeUs = -9223372036854775807L;
        this.initialPositionUs = -9223372036854775807L;
        lowerFirstFrameState(1);
        this.joiningDeadlineMs = -9223372036854775807L;
    }

    public void setChangeFrameRateStrategy(int r3) {
        this.frameReleaseHelper.setChangeFrameRateStrategy(r3);
    }

    public void setClock(Clock r3) {
        this.clock = r3;
    }

    public void setFrameRate(float r3) {
        this.frameReleaseHelper.onFormatChanged(r3);
    }

    public void setOutputSurface(@Nullable Surface r4) {
        if (r4 == null) goto L5;
        boolean r3 = true;
    L6:
        this.hasOutputSurface = r3;
        this.frameReadyWithoutSurface = false;
        this.frameReleaseHelper.onSurfaceChanged(r4);
        lowerFirstFrameState(1);
        return;
    L5:
        r3 = false;
        goto L6
    }

    public void setPlaybackSpeed(@FloatRange(from = 0.0d, fromInclusive = false) float r3) {
        if (r3 <= 0.0f) goto L5;
        boolean r4 = true;
    L6:
        Preconditions.d(r4);
        if (r3 != this.playbackSpeed) goto L9;
        return;
    L9:
        this.playbackSpeed = r3;
        this.frameReleaseHelper.onPlaybackSpeed(r3);
        return;
    L5:
        r4 = false;
        goto L6
    }
}
