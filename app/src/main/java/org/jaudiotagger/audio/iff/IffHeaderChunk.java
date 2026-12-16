package org.jaudiotagger.audio.iff;

import java.io.IOException;
import java.io.RandomAccessFile;
import java.nio.channels.FileChannel;
import java.util.logging.Logger;
import org.jaudiotagger.audio.generic.Utils;

/* JADX INFO: loaded from: classes7.dex */
public class IffHeaderChunk {
    public static int HEADER_LENGTH;
    public static int SIGNATURE_LENGTH;
    public static int SIZE_LENGTH;
    public static int TYPE_LENGTH;
    public static Logger logger;

    static {
        logger = Logger.getLogger("org.jaudiotagger.audio.iff");
        SIGNATURE_LENGTH = 4;
        SIZE_LENGTH = 4;
        TYPE_LENGTH = 4;
        HEADER_LENGTH = (4 + 4) + 4;
    }

    public IffHeaderChunk() {
    }

    public static void ensureOnEqualBoundary(RandomAccessFile r4, ChunkHeader r5) throws IOException {
        if (Utils.isOddLength(r5.getSize()) == true) goto L5;
        return;
    L5:
        if (r4.getFilePointer() >= r4.length()) goto L9;
        logger.config("Skipping Byte because on odd boundary");
        r4.skipBytes(1);
        return;
    }

    public static void ensureOnEqualBoundary(FileChannel r4, ChunkHeader r5) throws IOException {
        if (Utils.isOddLength(r5.getSize()) == true) goto L5;
        return;
    L5:
        if (r4.position() >= r4.size()) goto L9;
        logger.config("Skipping Byte because on odd boundary");
        r4.position(r4.position() + 1);
        return;
    }
}
