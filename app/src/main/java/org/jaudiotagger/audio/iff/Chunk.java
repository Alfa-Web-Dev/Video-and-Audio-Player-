package org.jaudiotagger.audio.iff;

import java.io.IOException;
import java.nio.ByteBuffer;

/* JADX INFO: loaded from: classes7.dex */
public abstract class Chunk {
    protected ByteBuffer chunkData;
    protected ChunkHeader chunkHeader;

    public Chunk(ByteBuffer r3, ChunkHeader r4) {
        this.chunkData = r3;
        this.chunkHeader = r4;
    }

    public abstract boolean readChunk() throws IOException;
}
