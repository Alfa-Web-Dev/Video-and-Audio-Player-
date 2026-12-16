package org.jaudiotagger.audio.asf.io;

import java.io.IOException;
import java.io.InputStream;
import java.math.BigInteger;
import org.jaudiotagger.audio.asf.data.AudioStreamChunk;
import org.jaudiotagger.audio.asf.data.Chunk;
import org.jaudiotagger.audio.asf.data.GUID;
import org.jaudiotagger.audio.asf.data.StreamChunk;
import org.jaudiotagger.audio.asf.data.VideoStreamChunk;
import org.jaudiotagger.audio.asf.util.Utils;

/* JADX INFO: loaded from: classes7.dex */
public class StreamChunkReader implements ChunkReader {
    private static final GUID[] APPLYING = null;

    static {
        APPLYING = new GUID[]{GUID.GUID_STREAM};
    }

    protected StreamChunkReader() {
    }

    @Override // org.jaudiotagger.audio.asf.io.ChunkReader
    public boolean canFail() {
        return true;
    }

    @Override // org.jaudiotagger.audio.asf.io.ChunkReader
    public GUID[] getApplyingIds() {
        return (GUID[]) APPLYING.clone();
    }

    @Override // org.jaudiotagger.audio.asf.io.ChunkReader
    public Chunk read(GUID r25, InputStream r26, long r27) throws IOException {
        BigInteger r3 = Utils.readBig64(r26);
        GUID r4 = Utils.readGUID(r26);
        GUID r5 = GUID.GUID_AUDIOSTREAM;
        if (r5.equals(r4) == false) goto L5;
    L9:
        GUID r6 = Utils.readGUID(r26);
        long r7 = Utils.readUINT64(r26);
        long r8 = Utils.readUINT32(r26);
        long r9 = Utils.readUINT32(r26);
        int r11 = Utils.readUINT16(r26);
        int r12 = r11 & 127;
        if ((r11 & 32768) == 0) goto L12;
        boolean r13 = true;
    L13:
        r26.skip(4);
        if (r5.equals(r4) == false) goto L17;
        AudioStreamChunk r10 = new AudioStreamChunk(r3);
        long r14 = Utils.readUINT16(r26);
        long r15 = Utils.readUINT16(r26);
        long r16 = Utils.readUINT32(r26);
        long r17 = Utils.readUINT32(r26);
        long r18 = Utils.readUINT16(r26);
        int r19 = Utils.readUINT16(r26);
        long r22 = r7;
        int r110 = Utils.readUINT16(r26);
        byte[] r20 = new byte[r110];
        r26.read(r20);
        r10.setCompressionFormat(r14);
        r10.setChannelCount(r15);
        r10.setSamplingRate(r16);
        r10.setAverageBytesPerSec(r17);
        r10.setErrorConcealment(r6);
        r10.setBlockAlignment(r18);
        r10.setBitsPerSample(r19);
        r10.setCodecData(r20);
        long r21 = r110 + 18;
        r3 = r3;
        StreamChunk r23 = r10;
    L18:
        r23.setStreamNumber(r12);
        r23.setStreamSpecificDataSize(r9);
        r23.setTypeSpecificDataSize(r8);
        r23.setTimeOffset(r22);
        r23.setContentEncrypted(r13);
        r23.setPosition(r27);
        r26.skip(((r3.longValue() - 24) - r21) - 54);
        return r23;
    L17:
        r22 = r7;
        VideoStreamChunk r24 = new VideoStreamChunk(r3);
        long r28 = Utils.readUINT32(r26);
        long r29 = Utils.readUINT32(r26);
        r26.skip(1);
        r26.skip(2);
        r26.skip(16);
        byte[] r30 = new byte[4];
        r26.read(r30);
        r24.setPictureWidth(r28);
        r24.setPictureHeight(r29);
        r24.setCodecId(r30);
        r21 = 31;
        r23 = r24;
        goto L18
    L12:
        r13 = false;
        goto L13
    L5:
        if (GUID.GUID_VIDEOSTREAM.equals(r4) == true) goto L9;
        return null;
    }
}
