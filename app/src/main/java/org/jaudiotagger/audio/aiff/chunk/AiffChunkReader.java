package org.jaudiotagger.audio.aiff.chunk;

import java.io.IOException;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.nio.channels.FileChannel;
import org.jaudiotagger.audio.iff.ChunkHeader;

/* JADX INFO: loaded from: classes7.dex */
public abstract class AiffChunkReader {
    public AiffChunkReader() {
    }

    protected ByteBuffer readChunkDataIntoBuffer(FileChannel r3, ChunkHeader r4) throws IOException {
        ByteBuffer r5 = ByteBuffer.allocateDirect((int) r4.getSize());
        r5.order(ByteOrder.BIG_ENDIAN);
        r3.read(r5);
        r5.position(0);
        return r5;
    }
}
