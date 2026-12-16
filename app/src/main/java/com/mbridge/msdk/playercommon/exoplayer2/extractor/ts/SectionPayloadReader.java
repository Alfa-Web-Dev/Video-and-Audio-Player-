package com.mbridge.msdk.playercommon.exoplayer2.extractor.ts;

import com.mbridge.msdk.playercommon.exoplayer2.extractor.ExtractorOutput;
import com.mbridge.msdk.playercommon.exoplayer2.util.ParsableByteArray;
import com.mbridge.msdk.playercommon.exoplayer2.util.TimestampAdjuster;

/* JADX INFO: loaded from: classes5.dex */
public interface SectionPayloadReader {
    void consume(ParsableByteArray r3);

    void init(TimestampAdjuster r3, ExtractorOutput r4, TsPayloadReader.TrackIdGenerator r5);
}
