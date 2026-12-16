package androidx.media3.exoplayer.video;

import androidx.media3.common.VideoSize;
import androidx.media3.common.util.Clock;
import androidx.media3.common.util.LongArrayQueue;
import androidx.media3.common.util.TimedValueQueue;
import androidx.media3.exoplayer.ExoPlaybackException;
import com.google.common.base.Preconditions;

/* JADX INFO: loaded from: classes2.dex */
final class VideoFrameRenderControl {
    private final FrameRenderer frameRenderer;
    private long lastPresentationTimeUs;
    private long latestInputPresentationTimeUs;
    private long latestOutputPresentationTimeUs;
    private long outputStreamStartPositionUs;
    private VideoSize outputVideoSize;
    private final LongArrayQueue presentationTimestampsUs;
    private final TimedValueQueue<Long> streamStartPositionsUs;
    private final VideoFrameReleaseControl videoFrameReleaseControl;
    private final VideoFrameReleaseEarlyTimeForecaster videoFrameReleaseEarlyTimeForecaster;
    private final VideoFrameReleaseControl.FrameReleaseInfo videoFrameReleaseInfo;
    private final TimedValueQueue<VideoSize> videoSizes;

    interface FrameRenderer {
        void dropFrame();

        void onVideoSizeChanged(VideoSize r3);

        void renderFrame(long r3, long r4, boolean r5);
    }

    public VideoFrameRenderControl(FrameRenderer r3, VideoFrameReleaseControl r4, VideoFrameReleaseEarlyTimeForecaster r5) {
        this.frameRenderer = r3;
        this.videoFrameReleaseControl = r4;
        this.videoFrameReleaseEarlyTimeForecaster = r5;
        this.videoFrameReleaseInfo = new VideoFrameReleaseControl.FrameReleaseInfo();
        this.videoSizes = new TimedValueQueue();
        this.streamStartPositionsUs = new TimedValueQueue();
        this.presentationTimestampsUs = new LongArrayQueue();
        this.latestInputPresentationTimeUs = -9223372036854775807L;
        this.outputVideoSize = VideoSize.UNKNOWN;
        this.latestOutputPresentationTimeUs = -9223372036854775807L;
        this.lastPresentationTimeUs = -9223372036854775807L;
    }

    private void dropFrame() {
        this.presentationTimestampsUs.remove();
        this.frameRenderer.dropFrame();
    }

    private static <T> T getLastAndClear(TimedValueQueue<T> r3) {
        if (r3.size() <= 0) goto L5;
        boolean r4 = true;
    L6:
        Preconditions.d(r4);
    L8:
        if (r3.size() <= 1) goto L11;
        r3.pollFirst();
        goto L8
    L11:
        return (T) Preconditions.t(r3.pollFirst());
    L5:
        r4 = false;
        goto L6
    }

    private boolean maybeUpdateOutputStream(long r5) {
        Long r6 = this.streamStartPositionsUs.pollFloor(r5);
        if (r6 != null) goto L5;
        return false;
    L5:
        if (r6.longValue() == this.outputStreamStartPositionUs) goto L10;
        this.outputStreamStartPositionUs = r6.longValue();
        return true;
    L10:
        return false;
    }

    private boolean maybeUpdateOutputVideoSize(long r3) {
        VideoSize r4 = this.videoSizes.pollFloor(r3);
        if (r4 != null) goto L5;
        return false;
    L5:
        if (r4.equals(VideoSize.UNKNOWN) == false) goto L7;
        return false;
    L7:
        if (r4.equals(this.outputVideoSize) == true) goto L13;
        this.outputVideoSize = r4;
        return true;
    L13:
        return false;
    }

    private void renderFrame(boolean r8) {
        long r4 = this.presentationTimestampsUs.remove();
        if (maybeUpdateOutputVideoSize(r4) == false) goto L5;
        this.frameRenderer.onVideoSizeChanged(this.outputVideoSize);
    L5:
        if (r8 == false) goto L8;
        long r3 = Clock.DEFAULT.nanoTime();
    L7:
        long r5 = r3;
        this.frameRenderer.renderFrame(r5, r4, this.videoFrameReleaseControl.onFrameReleasedIsFirstFrame());
        return;
    L8:
        r3 = this.videoFrameReleaseInfo.getReleaseTimeNs();
        goto L7
    }

    public void flush() {
        this.presentationTimestampsUs.clear();
        this.latestInputPresentationTimeUs = -9223372036854775807L;
        this.latestOutputPresentationTimeUs = -9223372036854775807L;
        this.lastPresentationTimeUs = -9223372036854775807L;
        if (this.streamStartPositionsUs.size() <= 0) goto L6;
        this.outputStreamStartPositionUs = ((Long) getLastAndClear(this.streamStartPositionsUs)).longValue();
    L6:
        if (this.videoSizes.size() <= 0) goto L9;
        VideoSize r3 = (VideoSize) getLastAndClear(this.videoSizes);
        this.videoSizes.add(0, r3);
        return;
    }

    public boolean isEnded() {
        long r3 = this.lastPresentationTimeUs;
        if (r3 != (-9223372036854775807L)) goto L5;
        return false;
    L5:
        if (this.latestOutputPresentationTimeUs != r3) goto L10;
        return true;
    L10:
        return false;
    }

    public void onFrameAvailableForRendering(long r3) {
        this.presentationTimestampsUs.add(r3);
        this.latestInputPresentationTimeUs = r3;
        this.lastPresentationTimeUs = -9223372036854775807L;
    }

    public void onStreamChanged(int r5, long r6) {
        if (this.presentationTimestampsUs.isEmpty() == false) goto L6;
        this.videoFrameReleaseControl.onStreamChanged(r5);
        this.outputStreamStartPositionUs = r6;
        return;
    L6:
        TimedValueQueue<Long> r7 = this.streamStartPositionsUs;
        long r3 = this.latestInputPresentationTimeUs;
        if (r3 != (-9223372036854775807L)) goto L9;
        long r4 = -4611686018427387904L;
    L10:
        r7.add(r4, Long.valueOf(r6));
        return;
    L9:
        r4 = r3 + 1;
        goto L10
    }

    public void onVideoSizeChanged(int r6, int r7) {
        TimedValueQueue<VideoSize> r3 = this.videoSizes;
        long r4 = this.latestInputPresentationTimeUs;
        if (r4 != (-9223372036854775807L)) goto L5;
        long r5 = 0;
    L6:
        r3.add(r5, new VideoSize(r6, r7));
        return;
    L5:
        r5 = r4 + 1;
        goto L6
    }

    public void render(long r15, long r17) throws ExoPlaybackException {
    L3:
        if (this.presentationTimestampsUs.isEmpty() == true) goto L42;
        long r3 = this.presentationTimestampsUs.element();
        if (maybeUpdateOutputStream(r3) == false) goto L7;
        this.videoFrameReleaseControl.onStreamChanged(2);
    L7:
        int r4 = this.videoFrameReleaseControl.getFrameReleaseAction(r3, r15, r17, this.outputStreamStartPositionUs, false, false, this.videoFrameReleaseInfo);
        if (r4 == 5) goto L11;
        if (r4 == 4) goto L11;
        this.videoFrameReleaseEarlyTimeForecaster.onVideoFrameProcessed(r3, this.videoFrameReleaseInfo.getEarlyUs());
    L11:
        boolean r5 = true;
        if (r4 == 0) goto L24;
        if (r4 == 1) goto L24;
        if (r4 == 2) goto L23;
        if (r4 == 3) goto L23;
        if (r4 != 4) goto L18;
        this.latestOutputPresentationTimeUs = r3;
        goto L3
    L18:
        if (r4 != 5) goto L21;
        return;
    L21:
        throw new IllegalStateException(String.valueOf(r4));
    L23:
        this.latestOutputPresentationTimeUs = r3;
        dropFrame();
    L24:
        this.latestOutputPresentationTimeUs = r3;
        if (r4 == 0) goto L28;
        r5 = false;
    L28:
        renderFrame(r5);
        goto L3
    }

    public void signalEndOfInput() {
        if (this.latestInputPresentationTimeUs != (-9223372036854775807L)) goto L5;
        this.latestInputPresentationTimeUs = Long.MIN_VALUE;
        this.latestOutputPresentationTimeUs = Long.MIN_VALUE;
    L5:
        this.lastPresentationTimeUs = this.latestInputPresentationTimeUs;
    }
}
