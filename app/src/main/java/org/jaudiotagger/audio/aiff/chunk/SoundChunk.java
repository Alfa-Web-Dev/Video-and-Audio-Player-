package org.jaudiotagger.audio.aiff.chunk;

import java.io.IOException;
import java.nio.ByteBuffer;
import org.jaudiotagger.audio.iff.Chunk;
import org.jaudiotagger.audio.iff.ChunkHeader;

/* JADX INFO: loaded from: classes7.dex */
public class SoundChunk extends Chunk {
    public SoundChunk(ChunkHeader r3, ByteBuffer r4) {
        super(r4, r3);
    }

    @Override // org.jaudiotagger.audio.iff.Chunk
    public boolean readChunk() throws IOException {
        return true;
    }
}
