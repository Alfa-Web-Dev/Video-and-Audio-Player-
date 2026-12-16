package com.mbridge.msdk.playercommon.exoplayer2.extractor.ts;

import com.mbridge.msdk.playercommon.exoplayer2.Format;
import com.mbridge.msdk.playercommon.exoplayer2.extractor.ExtractorOutput;
import com.mbridge.msdk.playercommon.exoplayer2.extractor.TrackOutput;
import com.mbridge.msdk.playercommon.exoplayer2.util.ParsableByteArray;
import com.mbridge.msdk.playercommon.exoplayer2.util.TimestampAdjuster;

/* JADX INFO: loaded from: classes5.dex */
public final class SpliceInfoSectionReader implements SectionPayloadReader {
    private boolean formatDeclared;
    private TrackOutput output;
    private TimestampAdjuster timestampAdjuster;

    public SpliceInfoSectionReader() {
    }

    @Override // com.mbridge.msdk.playercommon.exoplayer2.extractor.ts.SectionPayloadReader
    public void consume(ParsableByteArray r9) {
        if (this.formatDeclared == false) goto L5;
    L8:
        int r5 = r9.bytesLeft();
        this.output.sampleData(r9, r5);
        this.output.sampleMetadata(this.timestampAdjuster.getLastAdjustedTimestampUs(), 1, r5, 0, null);
        return;
    L5:
        if (this.timestampAdjuster.getTimestampOffsetUs() != (-9223372036854775807L)) goto L7;
        return;
    L7:
        this.output.format(Format.createSampleFormat(null, "application/x-scte35", this.timestampAdjuster.getTimestampOffsetUs()));
        this.formatDeclared = true;
        goto L8
    }

    @Override // com.mbridge.msdk.playercommon.exoplayer2.extractor.ts.SectionPayloadReader
    public void init(TimestampAdjuster r3, ExtractorOutput r4, TsPayloadReader.TrackIdGenerator r5) {
        this.timestampAdjuster = r3;
        r5.generateNewId();
        TrackOutput r6 = r4.track(r5.getTrackId(), 4);
        this.output = r6;
        r6.format(Format.createSampleFormat(r5.getFormatId(), "application/x-scte35", null, -1, null));
    }
}
