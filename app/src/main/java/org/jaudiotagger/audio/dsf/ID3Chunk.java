package org.jaudiotagger.audio.dsf;

import java.nio.ByteBuffer;
import java.util.logging.Level;
import java.util.logging.Logger;
import org.jaudiotagger.audio.generic.Utils;

/* JADX INFO: loaded from: classes7.dex */
public class ID3Chunk {
    public static Logger logger;
    private ByteBuffer dataBuffer;

    static {
        logger = Logger.getLogger("org.jaudiotagger.audio.generic.ID3Chunk");
    }

    public ID3Chunk(ByteBuffer r3) {
        this.dataBuffer = r3;
    }

    public static ID3Chunk readChunk(ByteBuffer r4) {
        String r3 = Utils.readThreeBytesAsChars(r4);
        if (DsfChunkType.ID3.getCode().equals(r3) == true) goto L5;
        logger.log(Level.WARNING, "Invalid type:" + r3 + " where expected ID3 tag");
        return null;
    L5:
        return new ID3Chunk(r4);
    }

    public ByteBuffer getDataBuffer() {
        return this.dataBuffer;
    }
}
