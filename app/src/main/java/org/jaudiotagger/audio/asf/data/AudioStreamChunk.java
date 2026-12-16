package org.jaudiotagger.audio.asf.data;

import java.math.BigInteger;
import org.jaudiotagger.audio.asf.util.Utils;

/* JADX INFO: loaded from: classes7.dex */
public final class AudioStreamChunk extends StreamChunk {
    public static final String[][] CODEC_DESCRIPTIONS = null;
    public static final long WMA = 353;
    public static final long WMA_CBR = 31265;
    public static final long WMA_LOSSLESS = 355;
    public static final long WMA_PRO = 354;
    public static final long WMA_VBR = 31266;
    private long averageBytesPerSec;
    private int bitsPerSample;
    private long blockAlignment;
    private long channelCount;
    private byte[] codecData;
    private long compressionFormat;
    private GUID errorConcealment;
    private long samplingRate;

    static {
        CODEC_DESCRIPTIONS = new String[][]{new String[]{"161", " (Windows Media Audio (ver 7,8,9))"}, new String[]{"162", " (Windows Media Audio 9 series (Professional))"}, new String[]{"163", "(Windows Media Audio 9 series (Lossless))"}, new String[]{"7A21", " (GSM-AMR (CBR))"}, new String[]{"7A22", " (GSM-AMR (VBR))"}};
    }

    public AudioStreamChunk(BigInteger r3) {
        super(GUID.GUID_AUDIOSTREAM, r3);
        this.codecData = new byte[0];
    }

    public long getAverageBytesPerSec() {
        return this.averageBytesPerSec;
    }

    public int getBitsPerSample() {
        return this.bitsPerSample;
    }

    public long getBlockAlignment() {
        return this.blockAlignment;
    }

    public long getChannelCount() {
        return this.channelCount;
    }

    public byte[] getCodecData() {
        return (byte[]) this.codecData.clone();
    }

    public String getCodecDescription() {
        StringBuilder r3 = new StringBuilder(Long.toHexString(getCompressionFormat()));
        String[][] r4 = CODEC_DESCRIPTIONS;
        int r5 = r4.length;
        int r6 = 0;
    L3:
        if (r6 >= r5) goto L8;
        String[] r7 = r4[r6];
        if (r7[0].equalsIgnoreCase(r3.toString()) == true) goto L6;
        r6 = r6 + 1;
        goto L3
    L6:
        String r8 = r7[1];
    L10:
        if ((r3.length() % 2) != 0) goto L12;
        r3.insert(0, "0x");
    L13:
        r3.append(r8);
        return r3.toString();
    L12:
        r3.insert(0, "0x0");
        goto L13
    L8:
        r8 = " (Unknown)";
        goto L10
    }

    public long getCompressionFormat() {
        return this.compressionFormat;
    }

    public GUID getErrorConcealment() {
        return this.errorConcealment;
    }

    public int getKbps() {
        return (((int) getAverageBytesPerSec()) * 8) / 1000;
    }

    public long getSamplingRate() {
        return this.samplingRate;
    }

    public boolean isErrorConcealed() {
        return getErrorConcealment().equals(GUID.GUID_AUDIO_ERROR_CONCEALEMENT_INTERLEAVED);
    }

    @Override // org.jaudiotagger.audio.asf.data.StreamChunk, org.jaudiotagger.audio.asf.data.Chunk
    public String prettyPrint(String r5) {
        StringBuilder r3 = new StringBuilder(super.prettyPrint(r5));
        r3.append(r5);
        r3.append("  |-> Audio info:");
        String r4 = Utils.LINE_SEPARATOR;
        r3.append(r4);
        r3.append(r5);
        r3.append("  |  : Bitrate : ");
        r3.append(getKbps());
        r3.append(r4);
        r3.append(r5);
        r3.append("  |  : Channels : ");
        r3.append(getChannelCount());
        r3.append(" at ");
        r3.append(getSamplingRate());
        r3.append(" Hz");
        r3.append(r4);
        r3.append(r5);
        r3.append("  |  : Bits per Sample: ");
        r3.append(getBitsPerSample());
        r3.append(r4);
        r3.append(r5);
        r3.append("  |  : Formatcode: ");
        r3.append(getCodecDescription());
        r3.append(r4);
        return r3.toString();
    }

    public void setAverageBytesPerSec(long r3) {
        this.averageBytesPerSec = r3;
    }

    public void setBitsPerSample(int r3) {
        this.bitsPerSample = r3;
    }

    public void setBlockAlignment(long r3) {
        this.blockAlignment = r3;
    }

    public void setChannelCount(long r3) {
        this.channelCount = r3;
    }

    public void setCodecData(byte[] r3) {
        if (r3 == null) goto L6;
        this.codecData = (byte[]) r3.clone();
        return;
    L6:
        throw new IllegalArgumentException();
    }

    public void setCompressionFormat(long r3) {
        this.compressionFormat = r3;
    }

    public void setErrorConcealment(GUID r3) {
        this.errorConcealment = r3;
    }

    public void setSamplingRate(long r3) {
        this.samplingRate = r3;
    }
}
