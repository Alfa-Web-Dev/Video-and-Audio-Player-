package androidx.media3.extractor.flv;

import androidx.media3.common.ParserException;
import androidx.media3.common.util.ParsableByteArray;
import androidx.media3.extractor.TrackOutput;

/* JADX INFO: loaded from: classes2.dex */
abstract class TagPayloadReader {
    protected final TrackOutput output;

    public static final class UnsupportedFormatException extends ParserException {
        public UnsupportedFormatException(String r4) {
            super(r4, null, false, 1);
        }
    }

    protected TagPayloadReader(TrackOutput r3) {
        this.output = r3;
    }

    public final boolean consume(ParsableByteArray r3, long r4) throws ParserException {
        if (parseHeader(r3) == true) goto L5;
        return false;
    L5:
        if (parsePayload(r3, r4) == false) goto L10;
        return true;
    L10:
        return false;
    }

    protected abstract boolean parseHeader(ParsableByteArray r3) throws ParserException;

    protected abstract boolean parsePayload(ParsableByteArray r3, long r4) throws ParserException;

    public abstract void seek();
}
