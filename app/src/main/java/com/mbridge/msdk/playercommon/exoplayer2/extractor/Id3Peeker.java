package com.mbridge.msdk.playercommon.exoplayer2.extractor;

import androidx.annotation.Nullable;
import com.mbridge.msdk.playercommon.exoplayer2.metadata.Metadata;
import com.mbridge.msdk.playercommon.exoplayer2.metadata.id3.Id3Decoder;
import com.mbridge.msdk.playercommon.exoplayer2.util.ParsableByteArray;
import java.io.EOFException;
import java.io.IOException;

/* JADX INFO: loaded from: classes5.dex */
public final class Id3Peeker {
    private final ParsableByteArray scratch;

    public Id3Peeker() {
        this.scratch = new ParsableByteArray(10);
    }

    @Nullable
    public Metadata peekId3Data(ExtractorInput r8, @Nullable Id3Decoder.FramePredicate r9) throws IOException, InterruptedException {
        Metadata r3 = null;
        int r4 = 0;
    L15:
        r8.peekFully(this.scratch.data, 0, 10);     // Catch: EOFException -> L14
        this.scratch.setPosition(0);
        if (this.scratch.readUnsignedInt24() != Id3Decoder.ID3_TAG) goto L12;
        this.scratch.skipBytes(3);
        int r5 = this.scratch.readSynchSafeInt();
        int r6 = r5 + 10;
        if (r3 != null) goto L10;
        byte[] r7 = new byte[r6];
        System.arraycopy(this.scratch.data, 0, r7, 0, 10);
        r8.peekFully(r7, 10, r5);
        r3 = new Id3Decoder(r9).decode(r7, r6);
    L11:
        r4 = r4 + r6;
        goto L15
    L10:
        r8.advancePeekPosition(r5);
    L12:
        r8.resetPeekPosition();
        r8.advancePeekPosition(r4);
        return r3;
    }
}
