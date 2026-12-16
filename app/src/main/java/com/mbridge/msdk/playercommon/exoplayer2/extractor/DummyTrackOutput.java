package com.mbridge.msdk.playercommon.exoplayer2.extractor;

import com.mbridge.msdk.playercommon.exoplayer2.Format;
import com.mbridge.msdk.playercommon.exoplayer2.util.ParsableByteArray;
import java.io.EOFException;
import java.io.IOException;

/* JADX INFO: loaded from: classes5.dex */
public final class DummyTrackOutput implements TrackOutput {
    public DummyTrackOutput() {
    }

    @Override // com.mbridge.msdk.playercommon.exoplayer2.extractor.TrackOutput
    public void format(Format r3) {
    }

    @Override // com.mbridge.msdk.playercommon.exoplayer2.extractor.TrackOutput
    public int sampleData(ExtractorInput r3, int r4, boolean r5) throws IOException, InterruptedException {
        int r6 = r3.skip(r4);
        if (r6 != (-1)) goto L8;
        if (r5 == false) goto L7;
        return -1;
    L7:
        throw new EOFException();
    L8:
        return r6;
    }

    @Override // com.mbridge.msdk.playercommon.exoplayer2.extractor.TrackOutput
    public void sampleMetadata(long r3, int r4, int r5, int r6, TrackOutput.CryptoData r7) {
    }

    @Override // com.mbridge.msdk.playercommon.exoplayer2.extractor.TrackOutput
    public void sampleData(ParsableByteArray r3, int r4) {
        r3.skipBytes(r4);
    }
}
