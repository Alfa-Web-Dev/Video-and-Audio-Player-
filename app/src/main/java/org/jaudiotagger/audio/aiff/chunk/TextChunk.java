package org.jaudiotagger.audio.aiff.chunk;

import java.io.IOException;
import java.nio.ByteBuffer;
import java.nio.charset.StandardCharsets;
import org.jaudiotagger.audio.aiff.AiffAudioHeader;
import org.jaudiotagger.audio.generic.Utils;
import org.jaudiotagger.audio.iff.Chunk;
import org.jaudiotagger.audio.iff.ChunkHeader;

/* JADX INFO: loaded from: classes7.dex */
public abstract class TextChunk extends Chunk {
    protected final AiffAudioHeader aiffAudioHeader;

    public TextChunk(ChunkHeader r3, ByteBuffer r4, AiffAudioHeader r5) {
        super(r4, r3);
        this.aiffAudioHeader = r5;
    }

    protected String readChunkText() throws IOException {
        ByteBuffer r3 = this.chunkData;
        return Utils.getString(r3, 0, r3.remaining(), StandardCharsets.ISO_8859_1);
    }
}
