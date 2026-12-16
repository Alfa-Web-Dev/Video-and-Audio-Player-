package androidx.media3.extractor.wav;

/* JADX INFO: loaded from: classes2.dex */
final class WavFormat {
    public final int averageBytesPerSecond;
    public final int bitsPerSample;
    public final int blockSize;
    public final byte[] extraData;
    public final int formatType;
    public final int frameRateHz;
    public final int numChannels;

    public WavFormat(int r3, int r4, int r5, int r6, int r7, int r8, byte[] r9) {
        this.formatType = r3;
        this.numChannels = r4;
        this.frameRateHz = r5;
        this.averageBytesPerSecond = r6;
        this.blockSize = r7;
        this.bitsPerSample = r8;
        this.extraData = r9;
    }
}
