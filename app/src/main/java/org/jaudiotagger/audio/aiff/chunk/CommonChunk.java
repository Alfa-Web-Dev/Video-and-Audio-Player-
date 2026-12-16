package org.jaudiotagger.audio.aiff.chunk;

import java.io.IOException;
import java.nio.ByteBuffer;
import org.jaudiotagger.audio.aiff.AiffAudioHeader;
import org.jaudiotagger.audio.aiff.AiffType;
import org.jaudiotagger.audio.aiff.AiffUtil;
import org.jaudiotagger.audio.generic.Utils;
import org.jaudiotagger.audio.iff.Chunk;
import org.jaudiotagger.audio.iff.ChunkHeader;

/* JADX INFO: loaded from: classes7.dex */
public class CommonChunk extends Chunk {
    private AiffAudioHeader aiffHeader;

    public CommonChunk(ChunkHeader r3, ByteBuffer r4, AiffAudioHeader r5) {
        super(r4, r3);
        this.aiffHeader = r5;
    }

    @Override // org.jaudiotagger.audio.iff.Chunk
    public boolean readChunk() throws IOException {
        int r3 = Utils.u(this.chunkData.getShort());
        long r4 = this.chunkData.getInt();
        int r5 = Utils.u(this.chunkData.getShort());
        double r6 = AiffUtil.read80BitDouble(this.chunkData);
        if (this.aiffHeader.getFileType() == AiffType.AIFC) goto L5;
        this.aiffHeader.setLossless(true);
        this.aiffHeader.setEncodingType(AiffCompressionType.NONE.getCompression());
        this.aiffHeader.setVariableBitRate(false);
    L21:
        this.aiffHeader.setBitsPerSample(r5);
        this.aiffHeader.setSamplingRate((int) r6);
        this.aiffHeader.setChannelNumber(r3);
        this.aiffHeader.setPreciseLength(r4 / r6);
        this.aiffHeader.setNoOfSamples(Long.valueOf(r4));
        return true;
    L5:
        if (this.chunkData.remaining() != 0) goto L7;
        return false;
    L7:
        String r7 = Utils.readFourBytesAsChars(this.chunkData);
        if (r7.equals(AiffCompressionType.SOWT.getCode()) == false) goto L10;
        this.aiffHeader.setEndian(AiffAudioHeader.Endian.LITTLE_ENDIAN);
    L10:
        String r8 = Utils.readPascalString(this.chunkData);
        AiffCompressionType r10 = AiffCompressionType.getByCode(r7);
        if (r10 == null) goto L15;
        r8 = r10.getCompression();
        this.aiffHeader.setLossless(r10.isLossless());
        if (r10 != AiffCompressionType.NONE) goto L17;
        this.aiffHeader.setVariableBitRate(false);
    L17:
        if (r8.isEmpty() == false) goto L19;
        this.aiffHeader.setEncodingType(r7);
        goto L21
    L19:
        this.aiffHeader.setEncodingType(r8);
        goto L21
    L15:
        this.aiffHeader.setLossless(false);
        goto L17
    }
}
