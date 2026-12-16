package com.mbridge.msdk.playercommon.exoplayer2.extractor.ogg;

import com.mbridge.msdk.playercommon.exoplayer2.Format;
import com.mbridge.msdk.playercommon.exoplayer2.extractor.ExtractorInput;
import com.mbridge.msdk.playercommon.exoplayer2.extractor.ExtractorOutput;
import com.mbridge.msdk.playercommon.exoplayer2.extractor.PositionHolder;
import com.mbridge.msdk.playercommon.exoplayer2.extractor.SeekMap;
import com.mbridge.msdk.playercommon.exoplayer2.extractor.TrackOutput;
import com.mbridge.msdk.playercommon.exoplayer2.util.ParsableByteArray;
import java.io.IOException;

/* JADX INFO: loaded from: classes5.dex */
abstract class StreamReader {
    private static final int STATE_END_OF_INPUT = 3;
    private static final int STATE_READ_HEADERS = 0;
    private static final int STATE_READ_PAYLOAD = 2;
    private static final int STATE_SKIP_HEADERS = 1;
    private long currentGranule;
    private ExtractorOutput extractorOutput;
    private boolean formatSet;
    private long lengthOfReadPacket;
    private final OggPacket oggPacket;
    private OggSeeker oggSeeker;
    private long payloadStartPosition;
    private int sampleRate;
    private boolean seekMapSet;
    private SetupData setupData;
    private int state;
    private long targetGranule;
    private TrackOutput trackOutput;

    /* JADX INFO: renamed from: com.mbridge.msdk.playercommon.exoplayer2.extractor.ogg.StreamReader$1, reason: invalid class name */
    static /* synthetic */ class AnonymousClass1 {
    }

    static class SetupData {
        Format format;
        OggSeeker oggSeeker;

        SetupData() {
        }
    }

    private static final class UnseekableOggSeeker implements OggSeeker {
        private UnseekableOggSeeker() {
        }

        @Override // com.mbridge.msdk.playercommon.exoplayer2.extractor.ogg.OggSeeker
        public SeekMap createSeekMap() {
            return new SeekMap.Unseekable(-9223372036854775807L);
        }

        @Override // com.mbridge.msdk.playercommon.exoplayer2.extractor.ogg.OggSeeker
        public long read(ExtractorInput r3) throws IOException, InterruptedException {
            return -1;
        }

        @Override // com.mbridge.msdk.playercommon.exoplayer2.extractor.ogg.OggSeeker
        public long startSeek(long r3) {
            return 0;
        }

        /* synthetic */ UnseekableOggSeeker(AnonymousClass1 r3) {
            this();
        }
    }

    public StreamReader() {
        this.oggPacket = new OggPacket();
    }

    private int readHeaders(ExtractorInput r12) throws IOException, InterruptedException {
        boolean r3 = true;
    L3:
        if (r3 == false) goto L11;
        if (this.oggPacket.populate(r12) == false) goto L6;
        this.lengthOfReadPacket = r12.getPosition() - this.payloadStartPosition;
        r3 = readHeaders(this.oggPacket.getPayload(), this.payloadStartPosition, this.setupData);
        if (r3 == false) goto L3;
        this.payloadStartPosition = r12.getPosition();
        goto L3
    L6:
        this.state = 3;
        return -1;
    L11:
        Format r4 = this.setupData.format;
        this.sampleRate = r4.sampleRate;
        if (this.formatSet == true) goto L14;
        this.trackOutput.format(r4);
        this.formatSet = true;
    L14:
        OggSeeker r5 = this.setupData.oggSeeker;
        AnonymousClass1 r6 = null;
        if (r5 == null) goto L19;
        this.oggSeeker = r5;
    L17:
        StreamReader r7 = this;
    L22:
        r7.setupData = null;
        r7.state = 2;
        r7.oggPacket.trimPayload();
        return 0;
    L19:
        if (r12.getLength() != (-1)) goto L21;
        this.oggSeeker = new UnseekableOggSeeker(r6);
        goto L17
    L21:
        OggPageHeader r8 = this.oggPacket.getPageHeader();
        r7 = this;
        r7.oggSeeker = new DefaultOggSeeker(this.payloadStartPosition, r12.getLength(), r7, r8.headerSize + r8.bodySize, r8.granulePosition);
        goto L22
    }

    private int readPayload(ExtractorInput r18, PositionHolder r19) throws IOException, InterruptedException {
        long r3 = this.oggSeeker.read(r18);
        if (r3 < 0) goto L7;
        r19.position = r3;
        return 1;
    L7:
        if (r3 >= (-1)) goto L10;
        onSeekEnd(-(r3 + 2));
    L10:
        if (this.seekMapSet == true) goto L13;
        this.extractorOutput.seekMap(this.oggSeeker.createSeekMap());
        this.seekMapSet = true;
    L13:
        if (this.lengthOfReadPacket <= 0) goto L15;
    L19:
        this.lengthOfReadPacket = 0;
        ParsableByteArray r4 = this.oggPacket.getPayload();
        long r5 = preparePayload(r4);
        if (r5 < 0) goto L24;
        long r6 = this.currentGranule;
        if ((r6 + r5) < this.targetGranule) goto L24;
        long r11 = convertGranuleToTime(r6);
        this.trackOutput.sampleData(r4, r4.limit());
        this.trackOutput.sampleMetadata(r11, 1, r4.limit(), 0, null);
        this.targetGranule = -1;
    L24:
        this.currentGranule += r5;
        return 0;
    L15:
        if (this.oggPacket.populate(r18) == true) goto L19;
        this.state = 3;
        return -1;
    }

    protected long convertGranuleToTime(long r3) {
        return (r3 * 1000000) / ((long) this.sampleRate);
    }

    protected long convertTimeToGranule(long r3) {
        return (((long) this.sampleRate) * r3) / 1000000;
    }

    void init(ExtractorOutput r3, TrackOutput r4) {
        this.extractorOutput = r3;
        this.trackOutput = r4;
        reset(true);
    }

    protected void onSeekEnd(long r3) {
        this.currentGranule = r3;
    }

    protected abstract long preparePayload(ParsableByteArray r3);

    final int read(ExtractorInput r4, PositionHolder r5) throws IOException, InterruptedException {
        int r3 = this.state;
        if (r3 == 0) goto L14;
        if (r3 == 1) goto L11;
        if (r3 != 2) goto L10;
        return readPayload(r4, r5);
    L10:
        throw new IllegalStateException();
    L11:
        r4.skipFully((int) this.payloadStartPosition);
        this.state = 2;
        return 0;
    L14:
        return readHeaders(r4);
    }

    protected abstract boolean readHeaders(ParsableByteArray r3, long r4, SetupData r5) throws IOException, InterruptedException;

    protected void reset(boolean r5) {
        if (r5 == false) goto L5;
        this.setupData = new SetupData();
        this.payloadStartPosition = 0;
        this.state = 0;
    L6:
        this.targetGranule = -1;
        this.currentGranule = 0;
        return;
    L5:
        this.state = 1;
        goto L6
    }

    final void seek(long r3, long r5) {
        this.oggPacket.reset();
        if (r3 != 0) goto L7;
        reset(!this.seekMapSet);
        return;
    L7:
        if (this.state == 0) goto L10;
        this.targetGranule = this.oggSeeker.startSeek(r5);
        this.state = 2;
        return;
    }
}
