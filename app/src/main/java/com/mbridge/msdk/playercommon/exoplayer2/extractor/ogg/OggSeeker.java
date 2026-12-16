package com.mbridge.msdk.playercommon.exoplayer2.extractor.ogg;

import com.mbridge.msdk.playercommon.exoplayer2.extractor.ExtractorInput;
import com.mbridge.msdk.playercommon.exoplayer2.extractor.SeekMap;
import java.io.IOException;

/* JADX INFO: loaded from: classes5.dex */
interface OggSeeker {
    SeekMap createSeekMap();

    long read(ExtractorInput r3) throws IOException, InterruptedException;

    long startSeek(long r3);
}
