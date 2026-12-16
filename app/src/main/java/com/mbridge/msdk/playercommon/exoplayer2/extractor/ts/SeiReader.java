package com.mbridge.msdk.playercommon.exoplayer2.extractor.ts;

import com.mbridge.msdk.playercommon.exoplayer2.Format;
import com.mbridge.msdk.playercommon.exoplayer2.extractor.ExtractorOutput;
import com.mbridge.msdk.playercommon.exoplayer2.extractor.TrackOutput;
import com.mbridge.msdk.playercommon.exoplayer2.text.cea.CeaUtil;
import com.mbridge.msdk.playercommon.exoplayer2.util.Assertions;
import com.mbridge.msdk.playercommon.exoplayer2.util.ParsableByteArray;
import java.util.List;

/* JADX INFO: loaded from: classes5.dex */
final class SeiReader {
    private final List<Format> closedCaptionFormats;
    private final TrackOutput[] outputs;

    public SeiReader(List<Format> r3) {
        this.closedCaptionFormats = r3;
        this.outputs = new TrackOutput[r3.size()];
    }

    public void consume(long r3, ParsableByteArray r4) {
        CeaUtil.consume(r3, r4, this.outputs);
    }

    public void createTracks(ExtractorOutput r13, TsPayloadReader.TrackIdGenerator r14) {
        int r3 = 0;
    L4:
        if (r3 >= this.outputs.length) goto L17;
        r14.generateNewId();
        TrackOutput r4 = r13.track(r14.getTrackId(), 3);
        Format r5 = this.closedCaptionFormats.get(r3);
        String r6 = r5.sampleMimeType;
        if ("application/cea-608".equals(r6) == false) goto L8;
    L11:
        boolean r7 = true;
    L12:
        Assertions.checkArgument(r7, "Invalid closed caption mime type provided: " + r6);
        String r8 = r5.id;
        if (r8 != null) goto L16;
        r8 = r14.getFormatId();
    L16:
        r4.format(Format.createTextSampleFormat(r8, r6, null, -1, r5.selectionFlags, r5.language, r5.accessibilityChannel, null));
        this.outputs[r3] = r4;
        r3 = r3 + 1;
        goto L4
    L8:
        if ("application/cea-708".equals(r6) == true) goto L11;
        r7 = false;
        goto L12
    }
}
