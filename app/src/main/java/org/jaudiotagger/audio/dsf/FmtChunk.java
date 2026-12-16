package org.jaudiotagger.audio.dsf;

import java.io.IOException;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.nio.channels.FileChannel;
import java.util.logging.Level;
import java.util.logging.Logger;
import org.jaudiotagger.audio.generic.GenericAudioHeader;
import org.jaudiotagger.audio.generic.Utils;
import org.jaudiotagger.audio.iff.IffHeaderChunk;

/* JADX INFO: loaded from: classes7.dex */
public class FmtChunk {
    public static final int FMT_CHUNK_MIN_DATA_SIZE_ = 40;
    public static Logger logger;
    private long chunkSizeLength;

    static {
        logger = Logger.getLogger("org.jaudiotagger.audio.dsf.FmtChunk");
    }

    private FmtChunk(ByteBuffer r3) {
        this.chunkSizeLength = r3.getLong();
    }

    private GenericAudioHeader readAudioInfo(DsdChunk r6, ByteBuffer r7) {
        GenericAudioHeader r8 = new GenericAudioHeader();
        if (r7.limit() >= 40) goto L6;
        logger.log(Level.WARNING, "Not enough bytes supplied for Generic audio header. Returning an empty one.");
        return r8;
    L6:
        r7.order(ByteOrder.LITTLE_ENDIAN);
        r7.getInt();
        r7.getInt();
        r7.getInt();
        int r3 = r7.getInt();
        int r4 = r7.getInt();
        int r5 = r7.getInt();
        long r9 = r7.getLong();
        r7.getInt();
        r8.setEncodingType("DSF");
        r8.setBitRate((r5 * r4) * r3);
        r8.setBitsPerSample(r5);
        r8.setChannelNumber(r3);
        r8.setSamplingRate(r4);
        r8.setNoOfSamples(Long.valueOf(r9));
        r8.setPreciseLength(r9 / r4);
        r8.setVariableBitRate(false);
        logger.log(Level.FINE, "Created audio header: " + r8);
        return r8;
    }

    public static FmtChunk readChunkHeader(ByteBuffer r3) {
        String r4 = Utils.readFourBytesAsChars(r3);
        if (DsfChunkType.FORMAT.getCode().equals(r4) == true) goto L5;
        return null;
    L5:
        return new FmtChunk(r3);
    }

    public GenericAudioHeader readChunkData(DsdChunk r5, FileChannel r6) throws IOException {
        return readAudioInfo(r5, Utils.readFileDataIntoBufferLE(r6, (int) (this.chunkSizeLength - ((long) (IffHeaderChunk.SIGNATURE_LENGTH + 8)))));
    }
}
