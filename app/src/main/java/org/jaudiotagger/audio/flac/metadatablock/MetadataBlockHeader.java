package org.jaudiotagger.audio.flac.metadatablock;

import java.io.IOException;
import java.nio.ByteBuffer;
import java.nio.channels.FileChannel;
import java.util.logging.Logger;
import org.jaudiotagger.audio.exceptions.CannotReadException;
import org.jaudiotagger.logging.ErrorMessage;

/* JADX INFO: loaded from: classes7.dex */
public class MetadataBlockHeader {
    public static final int BLOCK_LENGTH = 3;
    public static final int BLOCK_TYPE_LENGTH = 1;
    public static final int HEADER_LENGTH = 4;
    public static Logger logger;
    private BlockType blockType;
    private byte[] bytes;
    private int dataLength;
    private boolean isLastBlock;

    static {
        logger = Logger.getLogger("org.jaudiotagger.audio.flac");
    }

    public MetadataBlockHeader(ByteBuffer r5) throws CannotReadException {
        int r3 = 0;
        if (((r5.get(0) & 128) >>> 7) != 1) goto L5;
        boolean r4 = true;
    L6:
        this.isLastBlock = r4;
        int r6 = r5.get(0) & 127;
        if (r6 >= BlockType.values().length) goto L13;
        this.blockType = BlockType.values()[r6];
        this.dataLength = ((u(r5.get(1)) << 16) + (u(r5.get(2)) << 8)) + u(r5.get(3));
        this.bytes = new byte[4];
    L9:
        if (r3 >= 4) goto L11;
        this.bytes[r3] = r5.get(r3);
        r3 = r3 + 1;
        goto L9
    L11:
        return;
    L13:
        throw new CannotReadException(ErrorMessage.FLAC_NO_BLOCKTYPE.getMsg(new Object[]{Integer.valueOf(r6)}));
    L5:
        r4 = false;
        goto L6
    }

    public static MetadataBlockHeader readHeader(FileChannel r4) throws CannotReadException, IOException {
        ByteBuffer r3 = ByteBuffer.allocate(4);
        int r5 = r4.read(r3);
        if (r5 < 4) goto L7;
        r3.rewind();
        return new MetadataBlockHeader(r3);
    L7:
        throw new IOException("Unable to read required number of databytes read:" + r5 + ":required:4");
    }

    private int u(int r3) {
        return r3 & 255;
    }

    public BlockType getBlockType() {
        return this.blockType;
    }

    public byte[] getBytes() {
        return this.bytes;
    }

    public byte[] getBytesWithoutIsLastBlockFlag() {
        byte[] r3 = this.bytes;
        r3[0] = (byte) (r3[0] & 127);
        return r3;
    }

    public int getDataLength() {
        return this.dataLength;
    }

    public boolean isLastBlock() {
        return this.isLastBlock;
    }

    public String toString() {
        return "BlockType:" + this.blockType + " DataLength:" + this.dataLength + " isLastBlock:" + this.isLastBlock;
    }

    public MetadataBlockHeader(boolean r3, BlockType r4, int r5) {
        ByteBuffer r6 = ByteBuffer.allocate(4);
        this.blockType = r4;
        this.isLastBlock = r3;
        this.dataLength = r5;
        if (r3 == false) goto L6;
        int r7 = r4.getId() | 128;
    L7:
        r6.put((byte) r7);
        r6.put((byte) ((16711680 & r5) >>> 16));
        r6.put((byte) ((65280 & r5) >>> 8));
        r6.put((byte) (r5 & 255));
        this.bytes = new byte[4];
        int r8 = 0;
    L8:
        if (r8 >= 4) goto L10;
        this.bytes[r8] = r6.get(r8);
        r8 = r8 + 1;
        goto L8
    L10:
        return;
    L6:
        r7 = r4.getId();
        goto L7
    }
}
