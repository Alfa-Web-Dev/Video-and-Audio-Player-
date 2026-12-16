package org.jaudiotagger.audio.wav.chunk;

import java.io.IOException;
import java.nio.ByteBuffer;
import org.jaudiotagger.audio.generic.GenericAudioHeader;
import org.jaudiotagger.audio.generic.Utils;
import org.jaudiotagger.audio.iff.Chunk;
import org.jaudiotagger.audio.iff.ChunkHeader;
import org.jaudiotagger.audio.wav.WavSubFormat;
import org.jaudiotagger.logging.Hex;

/* JADX INFO: loaded from: classes7.dex */
public class WavFormatChunk extends Chunk {
    private static final int EXTENSIBLE_DATA_SIZE = 22;
    private static final int EXTENSIBLE_DATA_SIZE_WE_NEED = 10;
    private static final int STANDARD_DATA_SIZE = 18;
    private static final String WAV_RIFF_ENCODING_PREPEND = "WAV-RIFF ";
    private int blockAlign;
    private int channelMask;
    private GenericAudioHeader info;
    private boolean isValid;
    private WavSubFormat wsf;

    public WavFormatChunk(ByteBuffer r3, ChunkHeader r4, GenericAudioHeader r5) throws IOException {
        super(r3, r4);
        this.isValid = false;
        this.info = r5;
    }

    @Override // org.jaudiotagger.audio.iff.Chunk
    public boolean readChunk() throws IOException {
        int r3 = Utils.u(this.chunkData.getShort());
        this.wsf = WavSubFormat.getByCode(Integer.valueOf(r3));
        this.info.setChannelNumber(Utils.u(this.chunkData.getShort()));
        this.info.setSamplingRate(this.chunkData.getInt());
        this.info.setByteRate(this.chunkData.getInt());
        GenericAudioHeader r4 = this.info;
        r4.setBitRate((r4.getByteRate().intValue() * Utils.BITS_IN_BYTE_MULTIPLIER) / Utils.KILOBYTE_MULTIPLIER);
        this.info.setVariableBitRate(false);
        this.blockAlign = Utils.u(this.chunkData.getShort());
        this.info.setBitsPerSample(Utils.u(this.chunkData.getShort()));
        WavSubFormat r5 = this.wsf;
        if (r5 == null) goto L10;
        if (r5 != WavSubFormat.FORMAT_EXTENSIBLE) goto L10;
        if (Utils.u(this.chunkData.getShort()) != 22) goto L10;
        this.info.setBitsPerSample(Utils.u(this.chunkData.getShort()));
        this.channelMask = this.chunkData.getInt();
        this.wsf = WavSubFormat.getByCode(Integer.valueOf(Utils.u(this.chunkData.getShort())));
    L10:
        if (this.wsf != null) goto L12;
        this.info.setEncodingType("Unknown Sub Format Code:" + Hex.asHex(r3));
        return true;
    L12:
        if (this.info.getBitsPerSample() <= 0) goto L14;
        this.info.setEncodingType(this.wsf.getDescription() + " " + this.info.getBitsPerSample() + " bits");
        return true;
    L14:
        this.info.setEncodingType(this.wsf.getDescription());
        return true;
    }

    public String toString() {
        return "RIFF-WAVE Header:\nIs valid?: " + this.isValid;
    }
}
