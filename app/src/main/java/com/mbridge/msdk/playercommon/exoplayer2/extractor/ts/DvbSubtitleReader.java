package com.mbridge.msdk.playercommon.exoplayer2.extractor.ts;

import com.mbridge.msdk.playercommon.exoplayer2.Format;
import com.mbridge.msdk.playercommon.exoplayer2.extractor.ExtractorOutput;
import com.mbridge.msdk.playercommon.exoplayer2.extractor.TrackOutput;
import com.mbridge.msdk.playercommon.exoplayer2.util.ParsableByteArray;
import java.util.Collections;
import java.util.List;

/* JADX INFO: loaded from: classes5.dex */
public final class DvbSubtitleReader implements ElementaryStreamReader {
    private int bytesToCheck;
    private final TrackOutput[] outputs;
    private int sampleBytesWritten;
    private long sampleTimeUs;
    private final List<TsPayloadReader.DvbSubtitleInfo> subtitleInfos;
    private boolean writingSample;

    public DvbSubtitleReader(List<TsPayloadReader.DvbSubtitleInfo> r3) {
        this.subtitleInfos = r3;
        this.outputs = new TrackOutput[r3.size()];
    }

    private boolean checkNextByte(ParsableByteArray r3, int r4) {
        if (r3.bytesLeft() != 0) goto L6;
        return false;
    L6:
        if (r3.readUnsignedByte() == r4) goto L8;
        this.writingSample = false;
    L8:
        this.bytesToCheck--;
        return this.writingSample;
    }

    @Override // com.mbridge.msdk.playercommon.exoplayer2.extractor.ts.ElementaryStreamReader
    public void consume(ParsableByteArray r7) {
        if (this.writingSample == true) goto L5;
        return;
    L5:
        if (this.bytesToCheck == 2) goto L7;
    L9:
        int r3 = 0;
        if (this.bytesToCheck == 1) goto L12;
    L14:
        int r4 = r7.getPosition();
        int r5 = r7.bytesLeft();
        TrackOutput[] r6 = this.outputs;
        int r8 = r6.length;
    L15:
        if (r3 >= r8) goto L17;
        TrackOutput r9 = r6[r3];
        r7.setPosition(r4);
        r9.sampleData(r7, r5);
        r3 = r3 + 1;
        goto L15
    L17:
        this.sampleBytesWritten += r5;
        return;
    L12:
        if (checkNextByte(r7, 0) == true) goto L14;
        return;
    L7:
        if (checkNextByte(r7, 32) == true) goto L9;
    }

    @Override // com.mbridge.msdk.playercommon.exoplayer2.extractor.ts.ElementaryStreamReader
    public void createTracks(ExtractorOutput r12, TsPayloadReader.TrackIdGenerator r13) {
        int r3 = 0;
    L4:
        if (r3 >= this.outputs.length) goto L6;
        TsPayloadReader.DvbSubtitleInfo r4 = this.subtitleInfos.get(r3);
        r13.generateNewId();
        TrackOutput r5 = r12.track(r13.getTrackId(), 3);
        r5.format(Format.createImageSampleFormat(r13.getFormatId(), "application/dvbsubs", null, -1, 0, Collections.singletonList(r4.initializationData), r4.language, null));
        this.outputs[r3] = r5;
        r3 = r3 + 1;
        goto L4
    }

    @Override // com.mbridge.msdk.playercommon.exoplayer2.extractor.ts.ElementaryStreamReader
    public void packetFinished() {
        if (this.writingSample == false) goto L10;
        TrackOutput[] r3 = this.outputs;
        int r4 = r3.length;
        int r5 = 0;
    L5:
        if (r5 >= r4) goto L7;
        r3[r5].sampleMetadata(this.sampleTimeUs, 1, this.sampleBytesWritten, 0, null);
        r5 = r5 + 1;
        goto L5
    L7:
        this.writingSample = false;
        return;
    }

    @Override // com.mbridge.msdk.playercommon.exoplayer2.extractor.ts.ElementaryStreamReader
    public void packetStarted(long r3, boolean r4) {
        if (r4 == true) goto L4;
        return;
    L4:
        this.writingSample = true;
        this.sampleTimeUs = r3;
        this.sampleBytesWritten = 0;
        this.bytesToCheck = 2;
    }

    @Override // com.mbridge.msdk.playercommon.exoplayer2.extractor.ts.ElementaryStreamReader
    public void seek() {
        this.writingSample = false;
    }
}
