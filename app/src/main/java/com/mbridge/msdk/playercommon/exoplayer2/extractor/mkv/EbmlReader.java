package com.mbridge.msdk.playercommon.exoplayer2.extractor.mkv;

import com.mbridge.msdk.playercommon.exoplayer2.extractor.ExtractorInput;
import java.io.IOException;

/* JADX INFO: loaded from: classes5.dex */
interface EbmlReader {
    void init(EbmlReaderOutput r3);

    boolean read(ExtractorInput r3) throws IOException, InterruptedException;

    void reset();
}
