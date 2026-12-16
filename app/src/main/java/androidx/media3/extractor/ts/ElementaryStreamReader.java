package androidx.media3.extractor.ts;

import androidx.media3.common.ParserException;
import androidx.media3.common.util.ParsableByteArray;
import androidx.media3.common.util.UnstableApi;
import androidx.media3.extractor.ExtractorOutput;

/* JADX INFO: loaded from: classes2.dex */
@UnstableApi
public interface ElementaryStreamReader {
    void consume(ParsableByteArray r3) throws ParserException;

    void createTracks(ExtractorOutput r3, TsPayloadReader.TrackIdGenerator r4);

    void packetFinished(boolean r3);

    void packetStarted(long r3, int r4);

    void seek();
}
