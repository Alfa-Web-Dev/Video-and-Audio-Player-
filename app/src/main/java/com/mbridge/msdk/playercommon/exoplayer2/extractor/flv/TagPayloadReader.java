package com.mbridge.msdk.playercommon.exoplayer2.extractor.flv;

import com.mbridge.msdk.playercommon.exoplayer2.ParserException;
import com.mbridge.msdk.playercommon.exoplayer2.extractor.TrackOutput;
import com.mbridge.msdk.playercommon.exoplayer2.util.ParsableByteArray;

/* JADX INFO: loaded from: classes5.dex */
abstract class TagPayloadReader {
    protected final TrackOutput output;

    public static final class UnsupportedFormatException extends ParserException {
        public UnsupportedFormatException(String r3) {
            super(r3);
        }
    }

    protected TagPayloadReader(TrackOutput r3) {
        this.output = r3;
    }

    public final void consume(ParsableByteArray r3, long r4) throws ParserException {
        if (parseHeader(r3) == false) goto L6;
        parsePayload(r3, r4);
        return;
    }

    protected abstract boolean parseHeader(ParsableByteArray r3) throws ParserException;

    protected abstract void parsePayload(ParsableByteArray r3, long r4) throws ParserException;

    public abstract void seek();
}
