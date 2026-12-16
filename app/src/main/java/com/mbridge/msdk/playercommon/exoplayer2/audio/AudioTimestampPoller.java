package com.mbridge.msdk.playercommon.exoplayer2.audio;

import android.annotation.TargetApi;
import android.media.AudioTimestamp;
import android.media.AudioTrack;
import androidx.annotation.Nullable;
import com.mbridge.msdk.playercommon.exoplayer2.util.Util;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;

/* JADX INFO: loaded from: classes5.dex */
final class AudioTimestampPoller {
    private static final int ERROR_POLL_INTERVAL_US = 500000;
    private static final int FAST_POLL_INTERVAL_US = 5000;
    private static final int INITIALIZING_DURATION_US = 500000;
    private static final int SLOW_POLL_INTERVAL_US = 10000000;
    private static final int STATE_ERROR = 4;
    private static final int STATE_INITIALIZING = 0;
    private static final int STATE_NO_TIMESTAMP = 3;
    private static final int STATE_TIMESTAMP = 1;
    private static final int STATE_TIMESTAMP_ADVANCING = 2;

    @Nullable
    private final AudioTimestampV19 audioTimestamp;
    private long initialTimestampPositionFrames;
    private long initializeSystemTimeUs;
    private long lastTimestampSampleTimeUs;
    private long sampleIntervalUs;
    private int state;

    @TargetApi(19)
    private static final class AudioTimestampV19 {
        private final AudioTimestamp audioTimestamp;
        private final AudioTrack audioTrack;
        private long lastTimestampPositionFrames;
        private long lastTimestampRawPositionFrames;
        private long rawTimestampFramePositionWrapCount;

        public AudioTimestampV19(AudioTrack r3) {
            this.audioTrack = r3;
            this.audioTimestamp = new AudioTimestamp();
        }

        public long getTimestampPositionFrames() {
            return this.lastTimestampPositionFrames;
        }

        public long getTimestampSystemTimeUs() {
            return this.audioTimestamp.nanoTime / 1000;
        }

        public boolean maybeUpdateTimestamp() {
            boolean r3 = this.audioTrack.getTimestamp(this.audioTimestamp);
            if (r3 == false) goto L8;
            long r4 = this.audioTimestamp.framePosition;
            if (this.lastTimestampRawPositionFrames <= r4) goto L7;
            this.rawTimestampFramePositionWrapCount++;
        L7:
            this.lastTimestampRawPositionFrames = r4;
            this.lastTimestampPositionFrames = r4 + (this.rawTimestampFramePositionWrapCount << 32);
        L8:
            return r3;
        }
    }

    @Retention(RetentionPolicy.SOURCE)
    private @interface State {
    }

    public AudioTimestampPoller(AudioTrack r3) {
        if (Util.SDK_INT < 19) goto L6;
        this.audioTimestamp = new AudioTimestampV19(r3);
        reset();
        return;
    L6:
        this.audioTimestamp = null;
        updateState(3);
    }

    private void updateState(int r7) {
        this.state = r7;
        if (r7 != 0) goto L5;
        this.lastTimestampSampleTimeUs = 0;
        this.initialTimestampPositionFrames = -1;
        this.initializeSystemTimeUs = System.nanoTime() / 1000;
        this.sampleIntervalUs = 5000;
        return;
    L5:
        if (r7 != 1) goto L7;
        this.sampleIntervalUs = 5000;
        return;
    L7:
        if (r7 != 2) goto L9;
    L16:
        this.sampleIntervalUs = 10000000;
        return;
    L9:
        if (r7 == 3) goto L16;
        if (r7 != 4) goto L15;
        this.sampleIntervalUs = 500000;
        return;
    L15:
        throw new IllegalStateException();
    }

    public void acceptTimestamp() {
        if (this.state != 4) goto L6;
        reset();
        return;
    }

    public long getTimestampPositionFrames() {
        AudioTimestampV19 r3 = this.audioTimestamp;
        if (r3 != null) goto L5;
        return -1;
    L5:
        return r3.getTimestampPositionFrames();
    }

    public long getTimestampSystemTimeUs() {
        AudioTimestampV19 r3 = this.audioTimestamp;
        if (r3 != null) goto L5;
        return -9223372036854775807L;
    L5:
        return r3.getTimestampSystemTimeUs();
    }

    public boolean hasTimestamp() {
        int r3 = this.state;
        if (r3 != 1) goto L5;
    L9:
        return true;
    L5:
        if (r3 == 2) goto L9;
        return false;
    }

    public boolean isTimestampAdvancing() {
        if (this.state != 2) goto L6;
        return true;
    L6:
        return false;
    }

    public boolean maybePollTimestamp(long r7) {
        AudioTimestampV19 r3 = this.audioTimestamp;
        if (r3 != null) goto L5;
    L41:
        return false;
    L5:
        if ((r7 - this.lastTimestampSampleTimeUs) < this.sampleIntervalUs) goto L41;
        this.lastTimestampSampleTimeUs = r7;
        boolean r4 = r3.maybeUpdateTimestamp();
        int r5 = this.state;
        if (r5 != 0) goto L10;
        if (r4 == false) goto L38;
        if (this.audioTimestamp.getTimestampSystemTimeUs() < this.initializeSystemTimeUs) goto L36;
        this.initialTimestampPositionFrames = this.audioTimestamp.getTimestampPositionFrames();
        updateState(1);
        return r4;
    L36:
        return false;
    L38:
        if ((r7 - this.initializeSystemTimeUs) <= 500000) goto L40;
        updateState(3);
    L40:
        return r4;
    L10:
        if (r5 == 1) goto L24;
        if (r5 == 2) goto L21;
        if (r5 != 3) goto L14;
        if (r4 == false) goto L40;
        reset();
        return r4;
    L14:
        if (r5 == 4) goto L40;
        throw new IllegalStateException();
    L21:
        if (r4 == true) goto L40;
        reset();
        return r4;
    L24:
        if (r4 == true) goto L26;
        reset();
        return r4;
    L26:
        if (this.audioTimestamp.getTimestampPositionFrames() <= this.initialTimestampPositionFrames) goto L40;
        updateState(2);
        return r4;
    }

    public void rejectTimestamp() {
        updateState(4);
    }

    public void reset() {
        if (this.audioTimestamp == null) goto L6;
        updateState(0);
        return;
    }
}
