package androidx.media3.extractor;

import androidx.annotation.Nullable;
import androidx.annotation.VisibleForTesting;
import androidx.media3.common.Format;
import androidx.media3.common.Metadata;
import androidx.media3.common.util.ParsableBitArray;
import androidx.media3.common.util.UnstableApi;
import androidx.media3.common.util.Util;
import androidx.media3.extractor.metadata.flac.PictureFrame;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
@UnstableApi
public final class FlacStreamMetadata {
    public static final int NOT_IN_LOOKUP_TABLE = -1;
    private static final String TAG = "FlacStreamMetadata";
    public final int bitsPerSample;
    public final int bitsPerSampleLookupKey;
    public final int channels;
    public final int maxBlockSizeSamples;
    public final int maxFrameSize;

    @Nullable
    private final Metadata metadata;
    public final int minBlockSizeSamples;
    public final int minFrameSize;
    public final int sampleRate;
    public final int sampleRateLookupKey;

    @Nullable
    public final SeekTable seekTable;
    public final long totalSamples;

    public static class SeekTable {
        public final long[] pointOffsets;
        public final long[] pointSampleNumbers;

        public SeekTable(long[] r3, long[] r4) {
            this.pointSampleNumbers = r3;
            this.pointOffsets = r4;
        }
    }

    public FlacStreamMetadata(byte[] r3, int r4) {
        ParsableBitArray r5 = new ParsableBitArray(r3);
        r5.setPosition(r4 * 8);
        this.minBlockSizeSamples = r5.readBits(16);
        this.maxBlockSizeSamples = r5.readBits(16);
        this.minFrameSize = r5.readBits(24);
        this.maxFrameSize = r5.readBits(24);
        int r6 = r5.readBits(20);
        this.sampleRate = r6;
        this.sampleRateLookupKey = getSampleRateLookupKey(r6);
        this.channels = r5.readBits(3) + 1;
        int r7 = r5.readBits(5) + 1;
        this.bitsPerSample = r7;
        this.bitsPerSampleLookupKey = getBitsPerSampleLookupKey(r7);
        this.totalSamples = r5.readBitsToLong(36);
        this.seekTable = null;
        this.metadata = null;
    }

    @Nullable
    private static Metadata concatenateVorbisMetadata(List<String> r3, List<PictureFrame> r4) {
        Metadata r5 = VorbisUtil.parseVorbisComments(r3);
        if (r5 != null) goto L9;
        if (r4.isEmpty() == false) goto L9;
        return null;
    L9:
        return new Metadata(r4).copyWithAppendedEntriesFrom(r5);
    }

    private static int getBitsPerSampleLookupKey(int r3) {
        if (r3 != 8) goto L5;
        return 1;
    L5:
        if (r3 != 12) goto L7;
        return 2;
    L7:
        if (r3 != 16) goto L9;
        return 4;
    L9:
        if (r3 != 20) goto L11;
        return 5;
    L11:
        if (r3 != 24) goto L13;
        return 6;
    L13:
        if (r3 == 32) goto L16;
        return -1;
    L16:
        return 7;
    }

    private static int getSampleRateLookupKey(int r3) {
        switch(r3) {
            case 8000: goto L25;
            case 16000: goto L23;
            case 22050: goto L21;
            case 24000: goto L19;
            case 32000: goto L17;
            case 44100: goto L15;
            case 48000: goto L13;
            case 88200: goto L11;
            case 96000: goto L9;
            case 176400: goto L7;
            case 192000: goto L5;
            default: goto L3;
        };
    L3:
        return -1;
    L5:
        return 3;
    L7:
        return 2;
    L9:
        return 11;
    L11:
        return 1;
    L13:
        return 10;
    L15:
        return 9;
    L17:
        return 8;
    L19:
        return 7;
    L21:
        return 6;
    L23:
        return 5;
    L25:
        return 4;
    }

    public FlacStreamMetadata copyWithPictureFrames(List<PictureFrame> r14) {
        Metadata r12 = getMetadataCopyWithAppendedEntriesFrom(new Metadata(r14));
        return new FlacStreamMetadata(this.minBlockSizeSamples, this.maxBlockSizeSamples, this.minFrameSize, this.maxFrameSize, this.sampleRate, this.channels, this.bitsPerSample, this.totalSamples, this.seekTable, r12);
    }

    public FlacStreamMetadata copyWithSeekTable(@Nullable SeekTable r13) {
        return new FlacStreamMetadata(this.minBlockSizeSamples, this.maxBlockSizeSamples, this.minFrameSize, this.maxFrameSize, this.sampleRate, this.channels, this.bitsPerSample, this.totalSamples, r13, this.metadata);
    }

    public FlacStreamMetadata copyWithVorbisComments(List<String> r13) {
        Metadata r11 = getMetadataCopyWithAppendedEntriesFrom(VorbisUtil.parseVorbisComments(r13));
        return new FlacStreamMetadata(this.minBlockSizeSamples, this.maxBlockSizeSamples, this.minFrameSize, this.maxFrameSize, this.sampleRate, this.channels, this.bitsPerSample, this.totalSamples, this.seekTable, r11);
    }

    public long getApproxBytesPerFrame() {
        int r3 = this.maxFrameSize;
        if (r3 <= 0) goto L7;
        long r4 = (((long) r3) + ((long) this.minFrameSize)) / 2;
        long r5 = 1;
    L6:
        return r4 + r5;
    L7:
        int r6 = this.minBlockSizeSamples;
        if (r6 != this.maxBlockSizeSamples) goto L11;
        if (r6 <= 0) goto L11;
        long r7 = r6;
    L12:
        r4 = ((r7 * ((long) this.channels)) * ((long) this.bitsPerSample)) / 8;
        r5 = 64;
    L11:
        r7 = 4096;
        goto L12
    }

    public int getDecodedBitrate() {
        return (this.bitsPerSample * this.sampleRate) * this.channels;
    }

    public long getDurationUs() {
        long r3 = this.totalSamples;
        if (r3 != 0) goto L7;
        return -9223372036854775807L;
    L7:
        return (r3 * 1000000) / ((long) this.sampleRate);
    }

    public Format getFormat(byte[] r4, @Nullable Metadata r5) {
        r4[4] = -128;
        int r3 = this.maxFrameSize;
        if (r3 > 0) goto L6;
        r3 = -1;
    L6:
        Metadata r6 = getMetadataCopyWithAppendedEntriesFrom(r5);
        return new Format.Builder().setSampleMimeType("audio/flac").setMaxInputSize(r3).setChannelCount(this.channels).setSampleRate(this.sampleRate).setPcmEncoding(Util.getPcmEncoding(this.bitsPerSample)).setInitializationData(Collections.singletonList(r4)).setMetadata(r6).build();
    }

    public int getMaxDecodedFrameSize() {
        return (this.maxBlockSizeSamples * this.channels) * (this.bitsPerSample / 8);
    }

    @Nullable
    public Metadata getMetadataCopyWithAppendedEntriesFrom(@Nullable Metadata r3) {
        Metadata r4 = this.metadata;
        if (r4 != null) goto L6;
        return r3;
    L6:
        return r4.copyWithAppendedEntriesFrom(r3);
    }

    public long getSampleNumber(long r9) {
        return Util.constrainValue((r9 * ((long) this.sampleRate)) / 1000000, 0, this.totalSamples - 1);
    }

    public FlacStreamMetadata(int r13, int r14, int r15, int r16, int r17, int r18, int r19, long r20, ArrayList<String> r22, ArrayList<PictureFrame> r23) {
        this(r13, r14, r15, r16, r17, r18, r19, r20, null, concatenateVorbisMetadata(r22, r23));
    }

    @VisibleForTesting
    FlacStreamMetadata(int r3, int r4, int r5, int r6, int r7, int r8, int r9, long r10, @Nullable SeekTable r11, @Nullable Metadata r12) {
        this.minBlockSizeSamples = r3;
        this.maxBlockSizeSamples = r4;
        this.minFrameSize = r5;
        this.maxFrameSize = r6;
        this.sampleRate = r7;
        this.sampleRateLookupKey = getSampleRateLookupKey(r7);
        this.channels = r8;
        this.bitsPerSample = r9;
        this.bitsPerSampleLookupKey = getBitsPerSampleLookupKey(r9);
        this.totalSamples = r10;
        this.seekTable = r11;
        this.metadata = r12;
    }
}
