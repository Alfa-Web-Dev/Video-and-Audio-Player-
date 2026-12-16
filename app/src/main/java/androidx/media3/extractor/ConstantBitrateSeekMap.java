package androidx.media3.extractor;

import androidx.media3.common.util.UnstableApi;

/* JADX INFO: loaded from: classes2.dex */
@UnstableApi
public class ConstantBitrateSeekMap implements SeekMap {
    private final boolean allowSeeksIfLengthUnknown;
    private final int bitrate;
    private final long dataSize;
    private final long durationUs;
    private final long firstFrameBytePosition;
    private final int frameSize;
    private final long inputLength;
    private final boolean isEstimated;

    public ConstantBitrateSeekMap(long r9, long r11, int r13, int r14) {
        this(r9, r11, r13, r14, false);
    }

    private long getFramePositionForTimeUs(long r6) {
        long r7 = (r6 * ((long) this.bitrate)) / 8000000;
        int r3 = this.frameSize;
        long r8 = (r7 / ((long) r3)) * ((long) r3);
        long r4 = this.dataSize;
        if (r4 == (-1)) goto L5;
        r8 = Math.min(r8, r4 - ((long) r3));
    L5:
        long r9 = Math.max(r8, 0);
        return this.firstFrameBytePosition + r9;
    }

    @Override // androidx.media3.extractor.SeekMap
    public long getDurationUs() {
        return this.durationUs;
    }

    @Override // androidx.media3.extractor.SeekMap
    public SeekMap.SeekPoints getSeekPoints(long r10) {
        if (this.dataSize == (-1)) goto L5;
    L8:
        long r3 = getFramePositionForTimeUs(r10);
        long r4 = getTimeUsAtPosition(r3);
        SeekPoint r6 = new SeekPoint(r4, r3);
        if (this.dataSize == (-1)) goto L18;
        if (r4 >= r10) goto L18;
        int r11 = this.frameSize;
        if ((((long) r11) + r3) >= this.inputLength) goto L18;
        long r5 = r3 + ((long) r11);
        return new SeekMap.SeekPoints(r6, new SeekPoint(getTimeUsAtPosition(r5), r5));
    L18:
        return new SeekMap.SeekPoints(r6);
    L5:
        if (this.allowSeeksIfLengthUnknown == true) goto L8;
        return new SeekMap.SeekPoints(new SeekPoint(0, this.firstFrameBytePosition));
    }

    public long getTimeUsAtPosition(long r4) {
        return getTimeUsAtPosition(r4, this.firstFrameBytePosition, this.bitrate);
    }

    @Override // androidx.media3.extractor.SeekMap
    public boolean isEstimated() {
        return this.isEstimated;
    }

    @Override // androidx.media3.extractor.SeekMap
    public boolean isSeekable() {
        if (this.dataSize == (-1)) goto L5;
        return true;
    L5:
        if (this.allowSeeksIfLengthUnknown == true) goto L11;
        return false;
    L11:
        return true;
    }

    public ConstantBitrateSeekMap(long r10, long r12, int r14, int r15, boolean r16) {
        this(r10, r12, r14, r15, r16, true);
    }

    private static long getTimeUsAtPosition(long r3, long r4, int r6) {
        return (Math.max(0, r3 - r4) * 8000000) / ((long) r6);
    }

    protected ConstantBitrateSeekMap(long r3, long r4, int r6, int r7, boolean r8, boolean r9) {
        this.inputLength = r3;
        this.firstFrameBytePosition = r4;
        if (r7 != (-1)) goto L5;
        r7 = 1;
    L5:
        this.frameSize = r7;
        this.bitrate = r6;
        this.allowSeeksIfLengthUnknown = r8;
        this.isEstimated = r9;
        if (r3 != (-1)) goto L9;
        this.dataSize = -1;
        this.durationUs = -9223372036854775807L;
        return;
    L9:
        this.dataSize = r3 - r4;
        this.durationUs = getTimeUsAtPosition(r3, r4, r6);
    }
}
