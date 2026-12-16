package org.jaudiotagger.audio.aiff.chunk;

import java.io.IOException;
import java.nio.ByteBuffer;
import org.jaudiotagger.audio.aiff.AiffAudioHeader;
import org.jaudiotagger.audio.generic.Utils;
import org.jaudiotagger.audio.iff.Chunk;
import org.jaudiotagger.audio.iff.ChunkHeader;

/* JADX INFO: loaded from: classes7.dex */
public class ApplicationChunk extends Chunk {
    private static final String SIGNATURE_PDOS = "pdos";
    private static final String SIGNATURE_STOC = "stoc";
    private AiffAudioHeader aiffHeader;

    public ApplicationChunk(ChunkHeader r3, ByteBuffer r4, AiffAudioHeader r5) {
        super(r4, r3);
        this.aiffHeader = r5;
    }

    @Override // org.jaudiotagger.audio.iff.Chunk
    public boolean readChunk() throws IOException {
        String r3 = Utils.readFourBytesAsChars(this.chunkData);
        if (SIGNATURE_STOC.equals(r3) == false) goto L5;
    L8:
        String r4 = Utils.readPascalString(this.chunkData);
    L9:
        this.aiffHeader.addApplicationIdentifier(r3 + ": " + r4);
        return true;
    L5:
        if (SIGNATURE_PDOS.equals(r3) == true) goto L8;
        r4 = null;
        goto L9
    }
}
