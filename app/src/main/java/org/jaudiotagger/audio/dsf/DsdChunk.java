package org.jaudiotagger.audio.dsf;

import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.nio.charset.StandardCharsets;
import org.jaudiotagger.audio.generic.Utils;
import org.jaudiotagger.audio.iff.IffHeaderChunk;

/* JADX INFO: loaded from: classes7.dex */
public class DsdChunk {
    public static final int CHUNKSIZE_LENGTH = 8;
    public static final int DSD_HEADER_LENGTH = 0;
    public static final int FILESIZE_LENGTH = 8;
    public static final int FMT_CHUNK_MIN_DATA_SIZE_ = 40;
    public static final int METADATA_OFFSET_LENGTH = 8;
    private long chunkSizeLength;
    private long fileLength;
    private long metadataOffset;

    static {
        DSD_HEADER_LENGTH = IffHeaderChunk.SIGNATURE_LENGTH + 24;
    }

    private DsdChunk(ByteBuffer r3) {
        this.chunkSizeLength = r3.getLong();
        this.fileLength = r3.getLong();
        this.metadataOffset = r3.getLong();
    }

    public static DsdChunk readChunk(ByteBuffer r3) {
        String r4 = Utils.readFourBytesAsChars(r3);
        if (DsfChunkType.DSD.getCode().equals(r4) == true) goto L5;
        return null;
    L5:
        return new DsdChunk(r3);
    }

    public long getChunkSizeLength() {
        return this.chunkSizeLength;
    }

    public long getFileLength() {
        return this.fileLength;
    }

    public long getMetadataOffset() {
        return this.metadataOffset;
    }

    public void setChunkSizeLength(long r3) {
        this.chunkSizeLength = r3;
    }

    public void setFileLength(long r3) {
        this.fileLength = r3;
    }

    public void setMetadataOffset(long r3) {
        this.metadataOffset = r3;
    }

    public String toString() {
        return "ChunkSize:" + this.chunkSizeLength + ":fileLength:" + this.fileLength + ":metadata:" + this.metadataOffset;
    }

    public ByteBuffer write() {
        ByteBuffer r3 = ByteBuffer.allocateDirect(DSD_HEADER_LENGTH);
        r3.order(ByteOrder.LITTLE_ENDIAN);
        r3.put(DsfChunkType.DSD.getCode().getBytes(StandardCharsets.US_ASCII));
        r3.putLong(this.chunkSizeLength);
        r3.putLong(this.fileLength);
        r3.putLong(this.metadataOffset);
        r3.flip();
        return r3;
    }
}
