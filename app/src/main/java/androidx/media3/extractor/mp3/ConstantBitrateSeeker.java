package androidx.media3.extractor.mp3;

import androidx.media3.extractor.ConstantBitrateSeekMap;
import androidx.media3.extractor.MpegAudioUtil;

/* JADX INFO: loaded from: classes2.dex */
final class ConstantBitrateSeeker extends ConstantBitrateSeekMap implements Seeker {
    private final boolean allowSeeksIfLengthUnknown;
    private final int bitrate;
    private final long dataEndPosition;
    private final long firstFramePosition;
    private final int frameSize;

    public ConstantBitrateSeeker(long r10, long r12, MpegAudioUtil.Header r14, boolean r15) {
        this(r10, r12, r14.bitrate, r14.frameSize, r15, true);
    }

    public ConstantBitrateSeeker copyWithNewDataEndPosition(long r10) {
        return new ConstantBitrateSeeker(r10, this.firstFramePosition, this.bitrate, this.frameSize, this.allowSeeksIfLengthUnknown, false);
    }

    @Override // androidx.media3.extractor.mp3.Seeker
    public int getAverageBitrate() {
        return this.bitrate;
    }

    @Override // androidx.media3.extractor.mp3.Seeker
    public long getDataEndPosition() {
        return this.dataEndPosition;
    }

    @Override // androidx.media3.extractor.mp3.Seeker
    public long getDataStartPosition() {
        return this.firstFramePosition;
    }

    @Override // androidx.media3.extractor.mp3.Seeker
    public long getTimeUs(long r3) {
        return getTimeUsAtPosition(r3);
    }

    public ConstantBitrateSeeker(long r10, long r12, int r14, int r15, boolean r16) {
        this(r10, r12, r14, r15, r16, true);
    }

    private ConstantBitrateSeeker(long r3, long r4, int r5, int r6, boolean r7, boolean r8) {
        super(r3, r4, r5, r6, r7, r8);
        long r9 = r3;
        this.firstFramePosition = r4;
        this.bitrate = r5;
        this.frameSize = r6;
        this.allowSeeksIfLengthUnknown = r7;
        if (r9 != (-1)) goto L6;
        r9 = -1;
    L6:
        this.dataEndPosition = r9;
    }
}
