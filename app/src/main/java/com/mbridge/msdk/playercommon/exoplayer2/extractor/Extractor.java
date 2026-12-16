package com.mbridge.msdk.playercommon.exoplayer2.extractor;

import java.io.IOException;

/* JADX INFO: loaded from: classes5.dex */
public interface Extractor {
    public static final int RESULT_CONTINUE = 0;
    public static final int RESULT_END_OF_INPUT = -1;
    public static final int RESULT_SEEK = 1;

    void init(ExtractorOutput r3);

    int read(ExtractorInput r3, PositionHolder r4) throws IOException, InterruptedException;

    void release();

    void seek(long r3, long r4);

    boolean sniff(ExtractorInput r3) throws IOException, InterruptedException;
}
