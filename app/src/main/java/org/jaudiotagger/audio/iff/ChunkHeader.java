package org.jaudiotagger.audio.iff;

import java.io.IOException;
import java.io.RandomAccessFile;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.nio.channels.FileChannel;
import java.nio.charset.StandardCharsets;
import org.jaudiotagger.audio.generic.Utils;

/* JADX INFO: loaded from: classes7.dex */
public class ChunkHeader {
    public static final int CHUNK_HEADER_SIZE = 8;
    private ByteOrder byteOrder;
    private String chunkId;
    private long size;
    private long startLocationInFile;

    public ChunkHeader(ByteOrder r3) {
        this.byteOrder = r3;
    }

    public String getID() {
        return this.chunkId;
    }

    public long getSize() {
        return this.size;
    }

    public long getStartLocationInFile() {
        return this.startLocationInFile;
    }

    public boolean readHeader(FileChannel r4) throws IOException {
        ByteBuffer r3 = ByteBuffer.allocate(8);
        this.startLocationInFile = r4.position();
        r4.read(r3);
        r3.order(this.byteOrder);
        r3.position(0);
        this.chunkId = Utils.readFourBytesAsChars(r3);
        this.size = r3.getInt();
        return true;
    }

    public void setID(String r3) {
        this.chunkId = r3;
    }

    public void setSize(long r3) {
        this.size = r3;
    }

    public String toString() {
        return getID() + ":Size:" + getSize() + "startLocation:" + getStartLocationInFile();
    }

    public ByteBuffer writeHeader() {
        ByteBuffer r3 = ByteBuffer.allocate(8);
        r3.order(this.byteOrder);
        r3.put(this.chunkId.getBytes(StandardCharsets.US_ASCII));
        r3.putInt((int) this.size);
        r3.flip();
        return r3;
    }

    public boolean readHeader(RandomAccessFile r4) throws IOException {
        ByteBuffer r3 = ByteBuffer.allocate(8);
        this.startLocationInFile = r4.getFilePointer();
        r4.getChannel().read(r3);
        r3.order(this.byteOrder);
        r3.position(0);
        this.chunkId = Utils.readFourBytesAsChars(r3);
        this.size = r3.getInt();
        return true;
    }
}
