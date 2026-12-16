package org.jaudiotagger.audio.flac.metadatablock;

import com.inmobi.media.core.config.models.AdConfig;
import java.io.IOException;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.nio.channels.FileChannel;
import java.util.logging.Logger;
import org.jaudiotagger.audio.generic.Utils;

/* JADX INFO: loaded from: classes7.dex */
public class MetadataBlockDataStreamInfo implements MetadataBlockData {
    public static final int STREAM_INFO_DATA_LENGTH = 34;
    private static final char[] hexArray = null;
    public static Logger logger;
    private int bitsPerSample;
    private boolean isValid;
    private int maxBlockSize;
    private int maxFrameSize;
    private String md5;
    private int minBlockSize;
    private int minFrameSize;
    private int noOfChannels;
    private int noOfSamples;
    private ByteBuffer rawdata;
    private int samplingRate;
    private int samplingRatePerChannel;
    private float trackLength;

    static {
        logger = Logger.getLogger("org.jaudiotagger.audio.flac.MetadataBlockDataStreamInfo");
        hexArray = "0123456789abcdef".toCharArray();
    }

    public MetadataBlockDataStreamInfo(MetadataBlockHeader r4, FileChannel r5) throws IOException {
        this.isValid = true;
        ByteBuffer r3 = ByteBuffer.allocate(r4.getDataLength());
        this.rawdata = r3;
        r3.order(ByteOrder.BIG_ENDIAN);
        int r6 = r5.read(this.rawdata);
        if (r6 < r4.getDataLength()) goto L7;
        this.rawdata.flip();
        this.minBlockSize = Utils.u(this.rawdata.getShort());
        this.maxBlockSize = Utils.u(this.rawdata.getShort());
        this.minFrameSize = readThreeByteInteger(this.rawdata.get(), this.rawdata.get(), this.rawdata.get());
        this.maxFrameSize = readThreeByteInteger(this.rawdata.get(), this.rawdata.get(), this.rawdata.get());
        this.samplingRate = readSamplingRate();
        this.noOfChannels = readNoOfChannels();
        this.bitsPerSample = readBitsPerSample();
        this.noOfSamples = readTotalNumberOfSamples();
        this.md5 = readMd5();
        double r7 = this.noOfSamples;
        int r8 = this.samplingRate;
        this.trackLength = (float) (r7 / ((double) r8));
        this.samplingRatePerChannel = r8 / this.noOfChannels;
        this.rawdata.rewind();
        return;
    L7:
        throw new IOException("Unable to read required number of bytes, read:" + r6 + ":required:" + r4.getDataLength());
    }

    private int readBitsPerSample() {
        return (((Utils.u(this.rawdata.get(12)) & 1) << 4) + ((Utils.u(this.rawdata.get(13)) & 240) >>> 4)) + 1;
    }

    private String readMd5() {
        char[] r3 = new char[32];
        if (this.rawdata.limit() < 34) goto L9;
        int r4 = 0;
    L6:
        if (r4 >= 16) goto L9;
        byte r5 = this.rawdata.get(r4 + 18);
        int r6 = r5 & AdConfig.NETWORK_LOAD_LIMIT_DISABLED;
        int r7 = r4 * 2;
        char[] r8 = hexArray;
        r3[r7] = r8[r6 >>> 4];
        r3[r7 + 1] = r8[r5 & 15];
        r4 = r4 + 1;
    L9:
        return new String(r3);
    }

    private int readNoOfChannels() {
        return ((Utils.u(this.rawdata.get(12)) & 14) >>> 1) + 1;
    }

    private int readSamplingRate() {
        return ((Utils.u(this.rawdata.get(10)) << 12) + (Utils.u(this.rawdata.get(11)) << 4)) + ((Utils.u(this.rawdata.get(12)) & 240) >>> 4);
    }

    private int readThreeByteInteger(byte r3, byte r4, byte r5) {
        return ((Utils.u(r3) << 16) + (Utils.u(r4) << 8)) + Utils.u(r5);
    }

    private int readTotalNumberOfSamples() {
        return (((Utils.u(this.rawdata.get(17)) + (Utils.u(this.rawdata.get(16)) << 8)) + (Utils.u(this.rawdata.get(15)) << 16)) + (Utils.u(this.rawdata.get(14)) << 24)) + ((Utils.u(this.rawdata.get(13)) & 15) << 32);
    }

    public int getBitsPerSample() {
        return this.bitsPerSample;
    }

    @Override // org.jaudiotagger.audio.flac.metadatablock.MetadataBlockData
    public ByteBuffer getBytes() {
        return this.rawdata;
    }

    public String getEncodingType() {
        return "FLAC " + this.bitsPerSample + " bits";
    }

    @Override // org.jaudiotagger.audio.flac.metadatablock.MetadataBlockData
    public int getLength() {
        return this.rawdata.limit();
    }

    public String getMD5Signature() {
        return this.md5;
    }

    public int getNoOfChannels() {
        return this.noOfChannels;
    }

    public long getNoOfSamples() {
        return this.noOfSamples;
    }

    public float getPreciseLength() {
        return this.trackLength;
    }

    public int getSamplingRate() {
        return this.samplingRate;
    }

    public int getSamplingRatePerChannel() {
        return this.samplingRatePerChannel;
    }

    public boolean isValid() {
        return this.isValid;
    }

    public String toString() {
        return "MinBlockSize:" + this.minBlockSize + "MaxBlockSize:" + this.maxBlockSize + "MinFrameSize:" + this.minFrameSize + "MaxFrameSize:" + this.maxFrameSize + "SampleRateTotal:" + this.samplingRate + "SampleRatePerChannel:" + this.samplingRatePerChannel + ":Channel number:" + this.noOfChannels + ":Bits per sample: " + this.bitsPerSample + ":TotalNumberOfSamples: " + this.noOfSamples + ":Length: " + this.trackLength;
    }
}
