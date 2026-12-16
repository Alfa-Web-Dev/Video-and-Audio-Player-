package com.mbridge.msdk.playercommon.exoplayer2.extractor.ts;

import com.inmobi.media.core.config.models.AdConfig;
import com.mbridge.msdk.playercommon.exoplayer2.Format;
import com.mbridge.msdk.playercommon.exoplayer2.extractor.ExtractorOutput;
import com.mbridge.msdk.playercommon.exoplayer2.extractor.MpegAudioHeader;
import com.mbridge.msdk.playercommon.exoplayer2.extractor.TrackOutput;
import com.mbridge.msdk.playercommon.exoplayer2.util.ParsableByteArray;

/* JADX INFO: loaded from: classes5.dex */
public final class MpegAudioReader implements ElementaryStreamReader {
    private static final int HEADER_SIZE = 4;
    private static final int STATE_FINDING_HEADER = 0;
    private static final int STATE_READING_FRAME = 2;
    private static final int STATE_READING_HEADER = 1;
    private String formatId;
    private int frameBytesRead;
    private long frameDurationUs;
    private int frameSize;
    private boolean hasOutputFormat;
    private final MpegAudioHeader header;
    private final ParsableByteArray headerScratch;
    private final String language;
    private boolean lastByteWasFF;
    private TrackOutput output;
    private int state;
    private long timeUs;

    public MpegAudioReader() {
        this(null);
    }

    private void findHeader(ParsableByteArray r9) {
        byte[] r3 = r9.data;
        int r4 = r9.getPosition();
        int r5 = r9.limit();
    L3:
        if (r4 >= r5) goto L19;
        byte r6 = r3[r4];
        if ((r6 & AdConfig.NETWORK_LOAD_LIMIT_DISABLED) != 255) goto L7;
        boolean r7 = true;
    L9:
        if (this.lastByteWasFF == true) goto L11;
    L13:
        boolean r8 = false;
    L14:
        this.lastByteWasFF = r7;
        if (r8 == true) goto L16;
        r4 = r4 + 1;
        goto L3
    L16:
        r9.setPosition(r4 + 1);
        this.lastByteWasFF = false;
        this.headerScratch.data[1] = r3[r4];
        this.frameBytesRead = 2;
        this.state = 1;
        return;
    L11:
        if ((r6 & 224) != 224) goto L13;
        r8 = true;
        goto L14
    L7:
        r7 = false;
        goto L9
    L19:
        r9.setPosition(r5);
    }

    private void readFrameRemainder(ParsableByteArray r8) {
        int r3 = Math.min(r8.bytesLeft(), this.frameSize - this.frameBytesRead);
        this.output.sampleData(r8, r3);
        int r9 = this.frameBytesRead + r3;
        this.frameBytesRead = r9;
        int r4 = this.frameSize;
        if (r9 >= r4) goto L5;
        return;
    L5:
        this.output.sampleMetadata(this.timeUs, 1, r4, 0, null);
        this.timeUs += this.frameDurationUs;
        this.frameBytesRead = 0;
        this.state = 0;
    }

    private void readHeaderRemainder(ParsableByteArray r19) {
        int r3 = Math.min(r19.bytesLeft(), 4 - this.frameBytesRead);
        r19.readBytes(this.headerScratch.data, this.frameBytesRead, r3);
        int r4 = this.frameBytesRead + r3;
        this.frameBytesRead = r4;
        if (r4 >= 4) goto L5;
        return;
    L5:
        this.headerScratch.setPosition(0);
        if (MpegAudioHeader.populateHeader(this.headerScratch.readInt(), this.header) == true) goto L9;
        this.frameBytesRead = 0;
        this.state = 1;
        return;
    L9:
        MpegAudioHeader r5 = this.header;
        this.frameSize = r5.frameSize;
        if (this.hasOutputFormat == true) goto L12;
        long r6 = ((long) r5.samplesPerFrame) * 1000000;
        int r13 = r5.sampleRate;
        this.frameDurationUs = r6 / ((long) r13);
        Format r7 = Format.createAudioSampleFormat(this.formatId, r5.mimeType, null, -1, 4096, r5.channels, r13, null, null, 0, this.language);
        this.output.format(r7);
        this.hasOutputFormat = true;
    L12:
        this.headerScratch.setPosition(0);
        this.output.sampleData(this.headerScratch, 4);
        this.state = 2;
    }

    @Override // com.mbridge.msdk.playercommon.exoplayer2.extractor.ts.ElementaryStreamReader
    public void consume(ParsableByteArray r3) {
    L3:
        if (r3.bytesLeft() <= 0) goto L14;
        int r4 = this.state;
        if (r4 != 0) goto L7;
        findHeader(r3);
        goto L3
    L7:
        if (r4 != 1) goto L9;
        readHeaderRemainder(r3);
        goto L3
    L9:
        if (r4 != 2) goto L3;
        readFrameRemainder(r3);
        goto L3
    }

    @Override // com.mbridge.msdk.playercommon.exoplayer2.extractor.ts.ElementaryStreamReader
    public void createTracks(ExtractorOutput r3, TsPayloadReader.TrackIdGenerator r4) {
        r4.generateNewId();
        this.formatId = r4.getFormatId();
        this.output = r3.track(r4.getTrackId(), 1);
    }

    @Override // com.mbridge.msdk.playercommon.exoplayer2.extractor.ts.ElementaryStreamReader
    public void packetFinished() {
    }

    @Override // com.mbridge.msdk.playercommon.exoplayer2.extractor.ts.ElementaryStreamReader
    public void packetStarted(long r3, boolean r4) {
        this.timeUs = r3;
    }

    @Override // com.mbridge.msdk.playercommon.exoplayer2.extractor.ts.ElementaryStreamReader
    public void seek() {
        this.state = 0;
        this.frameBytesRead = 0;
        this.lastByteWasFF = false;
    }

    public MpegAudioReader(String r4) {
        this.state = 0;
        ParsableByteArray r3 = new ParsableByteArray(4);
        this.headerScratch = r3;
        r3.data[0] = -1;
        this.header = new MpegAudioHeader();
        this.language = r4;
    }
}
