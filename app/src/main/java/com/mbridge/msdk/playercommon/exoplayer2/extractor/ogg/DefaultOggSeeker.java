package com.mbridge.msdk.playercommon.exoplayer2.extractor.ogg;

import androidx.media3.exoplayer.audio.SilenceSkippingAudioProcessor;
import com.mbridge.msdk.playercommon.exoplayer2.extractor.ExtractorInput;
import com.mbridge.msdk.playercommon.exoplayer2.extractor.SeekMap;
import com.mbridge.msdk.playercommon.exoplayer2.extractor.SeekPoint;
import com.mbridge.msdk.playercommon.exoplayer2.util.Assertions;
import java.io.EOFException;
import java.io.IOException;

/* JADX INFO: loaded from: classes5.dex */
final class DefaultOggSeeker implements OggSeeker {
    private static final int DEFAULT_OFFSET = 30000;
    public static final int MATCH_BYTE_RANGE = 100000;
    public static final int MATCH_RANGE = 72000;
    private static final int STATE_IDLE = 3;
    private static final int STATE_READ_LAST_PAGE = 1;
    private static final int STATE_SEEK = 2;
    private static final int STATE_SEEK_TO_END = 0;
    private long end;
    private long endGranule;
    private final long endPosition;
    private final OggPageHeader pageHeader;
    private long positionBeforeSeekToEnd;
    private long start;
    private long startGranule;
    private final long startPosition;
    private int state;
    private final StreamReader streamReader;
    private long targetGranule;
    private long totalGranules;

    /* JADX INFO: renamed from: com.mbridge.msdk.playercommon.exoplayer2.extractor.ogg.DefaultOggSeeker$1, reason: invalid class name */
    static /* synthetic */ class AnonymousClass1 {
    }

    private class OggSeekMap implements SeekMap {
        final /* synthetic */ DefaultOggSeeker this$0;

        private OggSeekMap(DefaultOggSeeker r3) {
            this.this$0 = r3;
        }

        @Override // com.mbridge.msdk.playercommon.exoplayer2.extractor.SeekMap
        public long getDurationUs() {
            return DefaultOggSeeker.access$200(this.this$0).convertGranuleToTime(DefaultOggSeeker.access$400(this.this$0));
        }

        @Override // com.mbridge.msdk.playercommon.exoplayer2.extractor.SeekMap
        public SeekMap.SeekPoints getSeekPoints(long r9) {
            if (r9 == 0) goto L5;
            long r4 = DefaultOggSeeker.access$200(this.this$0).convertTimeToGranule(r9);
            DefaultOggSeeker r3 = this.this$0;
            return new SeekMap.SeekPoints(new SeekPoint(r9, DefaultOggSeeker.access$300(r3, DefaultOggSeeker.access$100(r3), r4, 30000)));
        L5:
            return new SeekMap.SeekPoints(new SeekPoint(0, DefaultOggSeeker.access$100(this.this$0)));
        }

        @Override // com.mbridge.msdk.playercommon.exoplayer2.extractor.SeekMap
        public boolean isSeekable() {
            return true;
        }

        /* synthetic */ OggSeekMap(DefaultOggSeeker r3, AnonymousClass1 r4) {
            this(r3);
        }
    }

    public DefaultOggSeeker(long r3, long r5, StreamReader r7, int r8, long r9) {
        this.pageHeader = new OggPageHeader();
        if (r3 >= 0) goto L5;
    L7:
        boolean r4 = false;
    L8:
        Assertions.checkArgument(r4);
        this.streamReader = r7;
        this.startPosition = r3;
        this.endPosition = r5;
        if (r8 != (r5 - r3)) goto L12;
        this.totalGranules = r9;
        this.state = 3;
        return;
    L12:
        this.state = 0;
        return;
    L5:
        if (r5 <= r3) goto L7;
        r4 = true;
        goto L8
    }

    static /* synthetic */ long access$100(DefaultOggSeeker r3) {
        return r3.startPosition;
    }

    static /* synthetic */ StreamReader access$200(DefaultOggSeeker r3) {
        return r3.streamReader;
    }

    static /* synthetic */ long access$300(DefaultOggSeeker r3, long r4, long r5, long r6) {
        return r3.getEstimatedPosition(r4, r5, r6);
    }

    static /* synthetic */ long access$400(DefaultOggSeeker r3) {
        return r3.totalGranules;
    }

    private long getEstimatedPosition(long r7, long r9, long r11) {
        long r3 = this.endPosition;
        long r4 = this.startPosition;
        long r8 = r7 + (((r9 * (r3 - r4)) / this.totalGranules) - r11);
        if (r8 < r4) goto L7;
        r4 = r8;
    L7:
        if (r4 >= r3) goto L9;
        return r4;
    L9:
        return r3 - 1;
    }

    @Override // com.mbridge.msdk.playercommon.exoplayer2.extractor.ogg.OggSeeker
    public /* bridge */ /* synthetic */ SeekMap createSeekMap() {
        return createSeekMap();
    }

    public long getNextSeekPosition(long r13, ExtractorInput r15) throws IOException, InterruptedException {
        long r3 = 2;
        if (this.start == this.end) goto L5;
        long r4 = r15.getPosition();
        if (skipToNextPage(r15, this.end) == true) goto L13;
        long r14 = this.start;
        if (r14 == r4) goto L12;
        return r14;
    L12:
        throw new IOException("No ogg page can be found.");
    L13:
        this.pageHeader.populate(r15, false);
        r15.resetPeekPosition();
        OggPageHeader r5 = this.pageHeader;
        long r6 = r5.granulePosition;
        long r16 = r13 - r6;
        int r7 = r5.headerSize + r5.bodySize;
        if (r16 < 0) goto L21;
        if (r16 > 72000) goto L21;
        r15.skipFully(r7);
        return -(this.pageHeader.granulePosition + 2);
    L21:
        if (r16 >= 0) goto L23;
        this.end = r4;
        this.endGranule = r6;
    L27:
        long r8 = this.end;
        long r9 = this.start;
        if ((r8 - r9) >= SilenceSkippingAudioProcessor.DEFAULT_MINIMUM_SILENCE_DURATION_US) goto L31;
        this.end = r9;
        return r9;
    L31:
        long r10 = r7;
        if (r16 <= 0) goto L35;
        r3 = 1;
    L35:
        long r11 = r15.getPosition();
        long r12 = this.end;
        long r17 = this.start;
        return Math.min(Math.max((r11 - (r10 * r3)) + ((r16 * (r12 - r17)) / (this.endGranule - this.startGranule)), r17), this.end - 1);
    L23:
        long r18 = r7;
        long r19 = r15.getPosition() + r18;
        this.start = r19;
        this.startGranule = this.pageHeader.granulePosition;
        if (((this.end - r19) + r18) >= SilenceSkippingAudioProcessor.DEFAULT_MINIMUM_SILENCE_DURATION_US) goto L27;
        r15.skipFully(r7);
        return -(this.startGranule + 2);
    L5:
        return -(this.startGranule + 2);
    }

    @Override // com.mbridge.msdk.playercommon.exoplayer2.extractor.ogg.OggSeeker
    public long read(ExtractorInput r15) throws IOException, InterruptedException {
        int r3 = this.state;
        if (r3 == 0) goto L22;
        if (r3 != 1) goto L6;
        DefaultOggSeeker r8 = this;
        ExtractorInput r9 = r15;
    L25:
        r8.totalGranules = readGranuleOfLastPage(r9);
        r8.state = 3;
        return r8.positionBeforeSeekToEnd;
    L6:
        if (r3 == 2) goto L12;
        if (r3 != 3) goto L11;
        return -1;
    L11:
        throw new IllegalStateException();
    L12:
        long r4 = this.targetGranule;
        long r5 = 0;
        if (r4 != 0) goto L15;
        DefaultOggSeeker r10 = this;
    L19:
        r10.state = 3;
        return -(r5 + 2);
    L15:
        long r6 = getNextSeekPosition(r4, r15);
        if (r6 < 0) goto L18;
        return r6;
    L18:
        r10 = this;
        r5 = r10.skipToPageOfGranule(r15, this.targetGranule, -(r6 + 2));
        goto L19
    L22:
        r8 = this;
        r9 = r15;
        long r7 = r9.getPosition();
        r8.positionBeforeSeekToEnd = r7;
        r8.state = 1;
        long r11 = r8.endPosition - 65307;
        if (r11 <= r7) goto L25;
        return r11;
    }

    long readGranuleOfLastPage(ExtractorInput r5) throws IOException, InterruptedException {
        skipToNextPage(r5);
        this.pageHeader.reset();
    L4:
        if ((this.pageHeader.type & 4) == 4) goto L9;
        if (r5.getPosition() >= this.endPosition) goto L9;
        this.pageHeader.populate(r5, false);
        OggPageHeader r3 = this.pageHeader;
        r5.skipFully(r3.headerSize + r3.bodySize);
    L9:
        return this.pageHeader.granulePosition;
    }

    public void resetSeeking() {
        this.start = this.startPosition;
        this.end = this.endPosition;
        this.startGranule = 0;
        this.endGranule = this.totalGranules;
    }

    void skipToNextPage(ExtractorInput r3) throws IOException, InterruptedException {
        if (skipToNextPage(r3, this.endPosition) == false) goto L6;
        return;
    L6:
        throw new EOFException();
    }

    long skipToPageOfGranule(ExtractorInput r5, long r6, long r8) throws IOException, InterruptedException {
        this.pageHeader.populate(r5, false);
    L3:
        OggPageHeader r3 = this.pageHeader;
        if (r3.granulePosition >= r6) goto L6;
        r5.skipFully(r3.headerSize + r3.bodySize);
        OggPageHeader r9 = this.pageHeader;
        long r4 = r9.granulePosition;
        r9.populate(r5, false);
        r8 = r4;
        goto L3
    L6:
        r5.resetPeekPosition();
        return r8;
    }

    @Override // com.mbridge.msdk.playercommon.exoplayer2.extractor.ogg.OggSeeker
    public long startSeek(long r5) {
        int r3 = this.state;
        if (r3 == 3) goto L7;
        if (r3 == 2) goto L7;
        boolean r4 = false;
    L8:
        Assertions.checkArgument(r4);
        long r6 = 0;
        if (r5 == 0) goto L12;
        r6 = this.streamReader.convertTimeToGranule(r5);
    L12:
        this.targetGranule = r6;
        this.state = 2;
        resetSeeking();
        return this.targetGranule;
    L7:
        r4 = true;
        goto L8
    }

    @Override // com.mbridge.msdk.playercommon.exoplayer2.extractor.ogg.OggSeeker
    public OggSeekMap createSeekMap() {
        AnonymousClass1 r3 = null;
        if (this.totalGranules != 0) goto L5;
        return null;
    L5:
        return new OggSeekMap(this, r3);
    }

    boolean skipToNextPage(ExtractorInput r7, long r8) throws IOException, InterruptedException {
        long r9 = Math.min(r8 + 3, this.endPosition);
        int r3 = 2048;
        byte[] r4 = new byte[2048];
    L3:
        int r5 = 0;
        if ((r7.getPosition() + ((long) r3)) <= r9) goto L8;
        r3 = (int) (r9 - r7.getPosition());
        if (r3 >= 4) goto L8;
        return false;
    L8:
        r7.peekFully(r4, 0, r3, false);
    L9:
        int r6 = r3 - 3;
        if (r5 >= r6) goto L22;
        if (r4[r5] != 79) goto L21;
        if (r4[r5 + 1] != 103) goto L21;
        if (r4[r5 + 2] != 103) goto L21;
        if (r4[r5 + 3] != 83) goto L21;
        r7.skipFully(r5);
        return true;
    L21:
        r5 = r5 + 1;
        goto L9
    L22:
        r7.skipFully(r6);
        goto L3
    }
}
