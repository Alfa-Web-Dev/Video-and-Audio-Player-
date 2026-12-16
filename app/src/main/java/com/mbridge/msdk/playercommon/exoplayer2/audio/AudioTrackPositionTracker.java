package com.mbridge.msdk.playercommon.exoplayer2.audio;

import android.media.AudioTrack;
import android.os.SystemClock;
import androidx.media3.exoplayer.dash.DashMediaSource;
import androidx.media3.muxer.MuxerUtil;
import com.mbridge.msdk.playercommon.exoplayer2.C;
import com.mbridge.msdk.playercommon.exoplayer2.util.Assertions;
import com.mbridge.msdk.playercommon.exoplayer2.util.Util;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;

/* JADX INFO: loaded from: classes5.dex */
final class AudioTrackPositionTracker {
    private static final long FORCE_RESET_WORKAROUND_TIMEOUT_MS = 200;
    private static final long MAX_AUDIO_TIMESTAMP_OFFSET_US = 5000000;
    private static final long MAX_LATENCY_US = 5000000;
    private static final int MAX_PLAYHEAD_OFFSET_COUNT = 10;
    private static final int MIN_LATENCY_SAMPLE_INTERVAL_US = 500000;
    private static final int MIN_PLAYHEAD_OFFSET_SAMPLE_INTERVAL_US = 30000;
    private static final int PLAYSTATE_PAUSED = 2;
    private static final int PLAYSTATE_PLAYING = 3;
    private static final int PLAYSTATE_STOPPED = 1;
    private AudioTimestampPoller audioTimestampPoller;
    private AudioTrack audioTrack;
    private int bufferSize;
    private long bufferSizeUs;
    private long endPlaybackHeadPosition;
    private long forceResetWorkaroundTimeMs;
    private boolean hasData;
    private boolean isOutputPcm;
    private long lastLatencySampleTimeUs;
    private long lastPlayheadSampleTimeUs;
    private long lastRawPlaybackHeadPosition;
    private long latencyUs;
    private final Listener listener;
    private boolean needsPassthroughWorkarounds;
    private int nextPlayheadOffsetIndex;
    private int outputPcmFrameSize;
    private int outputSampleRate;
    private long passthroughWorkaroundPauseOffset;
    private int playheadOffsetCount;
    private final long[] playheadOffsets;
    private long rawPlaybackHeadWrapCount;
    private long smoothedPlayheadOffsetUs;
    private long stopPlaybackHeadPosition;
    private long stopTimestampUs;

    public interface Listener {
        void onInvalidLatency(long r3);

        void onPositionFramesMismatch(long r3, long r4, long r5, long r7);

        void onSystemTimeUsMismatch(long r3, long r4, long r5, long r7);

        void onUnderrun(int r3, long r4);
    }

    @Retention(RetentionPolicy.SOURCE)
    private @interface PlayState {
    }

    public AudioTrackPositionTracker(Listener r3) {
        this.listener = (Listener) Assertions.checkNotNull(r3);
        this.playheadOffsets = new long[10];
    }

    private boolean forceHasPendingData() {
        if (this.needsPassthroughWorkarounds == true) goto L5;
        return false;
    L5:
        if (this.audioTrack.getPlayState() == 2) goto L7;
        return false;
    L7:
        if (getPlaybackHeadPosition() != 0) goto L13;
        return true;
    L13:
        return false;
    }

    private long framesToDurationUs(long r3) {
        return (r3 * 1000000) / ((long) this.outputSampleRate);
    }

    private long getPlaybackHeadPosition() {
        if (this.stopTimestampUs != (-9223372036854775807L)) goto L5;
        int r3 = this.audioTrack.getPlayState();
        if (r3 != 1) goto L9;
        return 0;
    L9:
        long r6 = ((long) this.audioTrack.getPlaybackHeadPosition()) & MuxerUtil.UNSIGNED_INT_MAX_VALUE;
        if (this.needsPassthroughWorkarounds == false) goto L18;
        if (r3 == 2) goto L14;
    L16:
        r6 = r6 + this.passthroughWorkaroundPauseOffset;
        goto L18
    L14:
        if (r6 != 0) goto L16;
        this.passthroughWorkaroundPauseOffset = this.lastRawPlaybackHeadPosition;
    L18:
        if (Util.SDK_INT > 28) goto L32;
        if (r6 == 0) goto L22;
    L30:
        this.forceResetWorkaroundTimeMs = -9223372036854775807L;
        goto L32
    L22:
        if (this.lastRawPlaybackHeadPosition <= 0) goto L30;
        if (r3 != 3) goto L30;
        if (this.forceResetWorkaroundTimeMs != (-9223372036854775807L)) goto L29;
        this.forceResetWorkaroundTimeMs = SystemClock.elapsedRealtime();
    L29:
        return this.lastRawPlaybackHeadPosition;
    L32:
        if (this.lastRawPlaybackHeadPosition <= r6) goto L34;
        this.rawPlaybackHeadWrapCount++;
    L34:
        this.lastRawPlaybackHeadPosition = r6;
        return r6 + (this.rawPlaybackHeadWrapCount << 32);
    L5:
        return Math.min(this.endPlaybackHeadPosition, this.stopPlaybackHeadPosition + ((((SystemClock.elapsedRealtime() * 1000) - this.stopTimestampUs) * ((long) this.outputSampleRate)) / 1000000));
    }

    private long getPlaybackHeadPositionUs() {
        return framesToDurationUs(getPlaybackHeadPosition());
    }

    private void maybePollAndCheckTimestamp(long r11, long r13) {
        if (this.audioTimestampPoller.maybePollTimestamp(r11) == true) goto L5;
        return;
    L5:
        long r4 = this.audioTimestampPoller.getTimestampSystemTimeUs();
        long r3 = this.audioTimestampPoller.getTimestampPositionFrames();
        if (Math.abs(r4 - r11) <= DashMediaSource.MIN_LIVE_DEFAULT_START_POSITION_US) goto L10;
        this.listener.onSystemTimeUsMismatch(r3, r4, r11, r13);
        this.audioTimestampPoller.rejectTimestamp();
        return;
    L10:
        if (Math.abs(framesToDurationUs(r3) - r13) <= DashMediaSource.MIN_LIVE_DEFAULT_START_POSITION_US) goto L13;
        this.listener.onPositionFramesMismatch(r3, r4, r11, r13);
        this.audioTimestampPoller.rejectTimestamp();
        return;
    L13:
        this.audioTimestampPoller.acceptTimestamp();
    }

    private void maybeSampleSyncParams() {
        long r3 = getPlaybackHeadPositionUs();
        if (r3 == 0) goto L20;
        long r4 = System.nanoTime() / 1000;
        if ((r4 - this.lastPlayheadSampleTimeUs) < 30000) goto L15;
        long[] r6 = this.playheadOffsets;
        int r7 = this.nextPlayheadOffsetIndex;
        r6[r7] = r3 - r4;
        this.nextPlayheadOffsetIndex = (r7 + 1) % 10;
        int r8 = this.playheadOffsetCount;
        if (r8 >= 10) goto L10;
        this.playheadOffsetCount = r8 + 1;
    L10:
        this.lastPlayheadSampleTimeUs = r4;
        this.smoothedPlayheadOffsetUs = 0;
        int r5 = 0;
    L11:
        int r9 = this.playheadOffsetCount;
        if (r5 >= r9) goto L15;
        this.smoothedPlayheadOffsetUs += this.playheadOffsets[r5] / ((long) r9);
        r5 = r5 + 1;
    L15:
        if (this.needsPassthroughWorkarounds == false) goto L17;
        return;
    L17:
        maybePollAndCheckTimestamp(r4, r3);
        maybeUpdateLatency(r4);
        return;
    }

    private void maybeUpdateLatency(long r5) {
        if (this.isOutputPcm == true) goto L5;
        return;
    L5:
        if ((r5 - this.lastLatencySampleTimeUs) < 500000) goto L9;
        this.latencyUs = 90000;
        this.lastLatencySampleTimeUs = r5;
        return;
    }

    private static boolean needsPassthroughWorkarounds(int r3) {
        if (Util.SDK_INT < 23) goto L5;
        return false;
    L5:
        if (r3 != 5) goto L7;
        return true;
    L7:
        if (r3 != 6) goto L13;
        return true;
    L13:
        return false;
    }

    private void resetSyncParams() {
        this.smoothedPlayheadOffsetUs = 0;
        this.playheadOffsetCount = 0;
        this.nextPlayheadOffsetIndex = 0;
        this.lastPlayheadSampleTimeUs = 0;
    }

    public int getAvailableBufferSize(long r5) {
        int r6 = (int) (r5 - (getPlaybackHeadPosition() * ((long) this.outputPcmFrameSize)));
        return this.bufferSize - r6;
    }

    public long getCurrentPositionUs(boolean r7) {
        if (this.audioTrack.getPlayState() != 3) goto L5;
        maybeSampleSyncParams();
    L5:
        long r3 = System.nanoTime() / 1000;
        if (this.audioTimestampPoller.hasTimestamp() == false) goto L13;
        long r4 = framesToDurationUs(this.audioTimestampPoller.getTimestampPositionFrames());
        if (this.audioTimestampPoller.isTimestampAdvancing() == true) goto L11;
        return r4;
    L11:
        return r4 + (r3 - this.audioTimestampPoller.getTimestampSystemTimeUs());
    L13:
        if (this.playheadOffsetCount != 0) goto L15;
        long r5 = getPlaybackHeadPositionUs();
    L16:
        if (r7 == false) goto L18;
        return r5;
    L18:
        return r5 - this.latencyUs;
    L15:
        r5 = r3 + this.smoothedPlayheadOffsetUs;
        goto L16
    }

    public void handleEndOfStream(long r5) {
        this.stopPlaybackHeadPosition = getPlaybackHeadPosition();
        this.stopTimestampUs = SystemClock.elapsedRealtime() * 1000;
        this.endPlaybackHeadPosition = r5;
    }

    public boolean hasPendingData(long r3) {
        if (r3 <= getPlaybackHeadPosition()) goto L5;
        return true;
    L5:
        if (forceHasPendingData() == true) goto L11;
        return false;
    L11:
        return true;
    }

    public boolean isPlaying() {
        if (this.audioTrack.getPlayState() != 3) goto L6;
        return true;
    L6:
        return false;
    }

    public boolean isStalled(long r5) {
        if (this.forceResetWorkaroundTimeMs != (-9223372036854775807L)) goto L5;
        return false;
    L5:
        if (r5 > 0) goto L7;
        return false;
    L7:
        if ((SystemClock.elapsedRealtime() - this.forceResetWorkaroundTimeMs) < FORCE_RESET_WORKAROUND_TIMEOUT_MS) goto L13;
        return true;
    L13:
        return false;
    }

    public boolean mayHandleBuffer(long r9) {
        int r3 = this.audioTrack.getPlayState();
        if (this.needsPassthroughWorkarounds == true) goto L5;
    L12:
        boolean r4 = this.hasData;
        boolean r10 = hasPendingData(r9);
        this.hasData = r10;
        if (r4 == false) goto L19;
        if (r10 == true) goto L19;
        if (r3 == 1) goto L19;
        Listener r11 = this.listener;
        if (r11 == null) goto L19;
        r11.onUnderrun(this.bufferSize, C.usToMs(this.bufferSizeUs));
    L19:
        return true;
    L5:
        if (r3 != 2) goto L8;
        this.hasData = false;
        return false;
    L8:
        if (r3 != 1) goto L12;
        if (getPlaybackHeadPosition() != 0) goto L12;
        return false;
    }

    public boolean pause() {
        resetSyncParams();
        if (this.stopTimestampUs != (-9223372036854775807L)) goto L6;
        this.audioTimestampPoller.reset();
        return true;
    L6:
        return false;
    }

    public void reset() {
        resetSyncParams();
        this.audioTrack = null;
        this.audioTimestampPoller = null;
    }

    public void setAudioTrack(AudioTrack r3, int r4, int r5, int r6) {
        this.audioTrack = r3;
        this.outputPcmFrameSize = r5;
        this.bufferSize = r6;
        this.audioTimestampPoller = new AudioTimestampPoller(r3);
        this.outputSampleRate = r3.getSampleRate();
        this.needsPassthroughWorkarounds = needsPassthroughWorkarounds(r4);
        boolean r7 = Util.isEncodingPcm(r4);
        this.isOutputPcm = r7;
        if (r7 == false) goto L5;
        long r8 = framesToDurationUs(r6 / r5);
    L6:
        this.bufferSizeUs = r8;
        this.lastRawPlaybackHeadPosition = 0;
        this.rawPlaybackHeadWrapCount = 0;
        this.passthroughWorkaroundPauseOffset = 0;
        this.hasData = false;
        this.stopTimestampUs = -9223372036854775807L;
        this.forceResetWorkaroundTimeMs = -9223372036854775807L;
        this.latencyUs = 0;
        return;
    L5:
        r8 = -9223372036854775807L;
        goto L6
    }

    public void start() {
        this.audioTimestampPoller.reset();
    }
}
