package com.mbridge.msdk.playercommon.exoplayer2.extractor.ts;

import com.mbridge.msdk.playercommon.exoplayer2.ParserException;
import com.mbridge.msdk.playercommon.exoplayer2.extractor.ExtractorOutput;
import com.mbridge.msdk.playercommon.exoplayer2.util.ParsableByteArray;

/* JADX INFO: loaded from: classes5.dex */
public interface ElementaryStreamReader {
    void consume(ParsableByteArray r3) throws ParserException;

    void createTracks(ExtractorOutput r3, TsPayloadReader.TrackIdGenerator r4);

    void packetFinished();

    void packetStarted(long r3, boolean r4);

    void seek();
}
