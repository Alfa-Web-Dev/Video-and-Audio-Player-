package com.mbridge.msdk.playercommon.exoplayer2.extractor.ts;

import com.mbridge.msdk.playercommon.exoplayer2.Format;
import com.mbridge.msdk.playercommon.exoplayer2.audio.DtsUtil;
import com.mbridge.msdk.playercommon.exoplayer2.extractor.ExtractorOutput;
import com.mbridge.msdk.playercommon.exoplayer2.extractor.TrackOutput;
import com.mbridge.msdk.playercommon.exoplayer2.util.ParsableByteArray;

/* JADX INFO: loaded from: classes5.dex */
public final class DtsReader implements ElementaryStreamReader {
    private static final int HEADER_SIZE = 18;
    private static final int STATE_FINDING_SYNC = 0;
    private static final int STATE_READING_HEADER = 1;
    private static final int STATE_READING_SAMPLE = 2;
    private int bytesRead;
    private Format format;
    private String formatId;
    private final ParsableByteArray headerScratchBytes;
    private final String language;
    private TrackOutput output;
    private long sampleDurationUs;
    private int sampleSize;
    private int state;
    private int syncBytes;
    private long timeUs;

    public DtsReader(String r3) {
        this.headerScratchBytes = new ParsableByteArray(new byte[18]);
        this.state = 0;
        this.language = r3;
    }

    private boolean continueRead(ParsableByteArray r3, byte[] r4, int r5) {
        int r6 = Math.min(r3.bytesLeft(), r5 - this.bytesRead);
        r3.readBytes(r4, this.bytesRead, r6);
        int r7 = this.bytesRead + r6;
        this.bytesRead = r7;
        if (r7 != r5) goto L6;
        return true;
    L6:
        return false;
    }

    private void parseHeader() {
        byte[] r3 = this.headerScratchBytes.data;
        if (this.format != null) goto L5;
        Format r4 = DtsUtil.parseDtsFormat(r3, this.formatId, this.language, null);
        this.format = r4;
        this.output.format(r4);
    L5:
        this.sampleSize = DtsUtil.getDtsFrameSize(r3);
        this.sampleDurationUs = (int) ((((long) DtsUtil.parseDtsAudioSampleCount(r3)) * 1000000) / ((long) this.format.sampleRate));
    }

    private boolean skipToNextSync(ParsableByteArray r6) {
    L3:
        if (r6.bytesLeft() <= 0) goto L8;
        int r3 = this.syncBytes << 8;
        this.syncBytes = r3;
        int r4 = r3 | r6.readUnsignedByte();
        this.syncBytes = r4;
        if (DtsUtil.isSyncWord(r4) == false) goto L3;
        byte[] r7 = this.headerScratchBytes.data;
        int r5 = this.syncBytes;
        r7[0] = (byte) ((r5 >> 24) & 255);
        r7[1] = (byte) ((r5 >> 16) & 255);
        r7[2] = (byte) ((r5 >> 8) & 255);
        r7[3] = (byte) (r5 & 255);
        this.bytesRead = 4;
        this.syncBytes = 0;
        return true;
    L8:
        return false;
    }

    @Override // com.mbridge.msdk.playercommon.exoplayer2.extractor.ts.ElementaryStreamReader
    public void consume(ParsableByteArray r11) {
    L3:
        if (r11.bytesLeft() <= 0) goto L19;
        int r3 = this.state;
        if (r3 != 0) goto L7;
        if (skipToNextSync(r11) == false) goto L3;
        this.state = 1;
        goto L3
    L7:
        if (r3 != 1) goto L8;
        if (continueRead(r11, this.headerScratchBytes.data, 18) == false) goto L3;
        parseHeader();
        this.headerScratchBytes.setPosition(0);
        this.output.sampleData(this.headerScratchBytes, 18);
        this.state = 2;
        goto L3
    L8:
        if (r3 != 2) goto L3;
        int r4 = Math.min(r11.bytesLeft(), this.sampleSize - this.bytesRead);
        this.output.sampleData(r11, r4);
        int r5 = this.bytesRead + r4;
        this.bytesRead = r5;
        int r7 = this.sampleSize;
        if (r5 != r7) goto L3;
        this.output.sampleMetadata(this.timeUs, 1, r7, 0, null);
        this.timeUs += this.sampleDurationUs;
        this.state = 0;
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
        this.bytesRead = 0;
        this.syncBytes = 0;
    }
}
