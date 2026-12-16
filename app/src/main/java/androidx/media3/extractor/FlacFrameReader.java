package androidx.media3.extractor;

import androidx.media3.common.ParserException;
import androidx.media3.common.util.Log;
import androidx.media3.common.util.ParsableByteArray;
import androidx.media3.common.util.UnstableApi;
import androidx.media3.common.util.Util;
import com.vungle.ads.internal.protos.Sdk;
import java.io.IOException;

/* JADX INFO: loaded from: classes2.dex */
@UnstableApi
public final class FlacFrameReader {
    private static final String TAG = "FlacFrameReader";

    public static final class SampleNumberHolder {
        public long sampleNumber;

        public SampleNumberHolder() {
        }
    }

    private FlacFrameReader() {
    }

    private static boolean checkAndReadBlockSizeSamples(ParsableByteArray r6, FlacStreamMetadata r7, int r8, long r9) {
        int r10 = readFrameBlockSizeSamplesFromKey(r6, r8);
        long r3 = r7.totalSamples;
        if (r3 != 0) goto L5;
    L8:
        boolean r11 = true;
    L10:
        if (r10 == (-1)) goto L17;
        if (r11 == true) goto L15;
        if (r10 < r7.minBlockSizeSamples) goto L17;
    L15:
        if (r10 > r7.maxBlockSizeSamples) goto L17;
        return true;
    L17:
        return false;
    L5:
        if ((r9 + ((long) r10)) >= r3) goto L8;
        r11 = false;
        goto L10
    }

    private static boolean checkAndReadCrc(ParsableByteArray r4, int r5) {
        int r3 = r4.readUnsignedByte();
        int r6 = r4.getPosition();
        if (r3 != Util.crc8(r4.getData(), r5, r6 - 1, 0)) goto L5;
        return true;
    L5:
        return false;
    }

    private static boolean checkAndReadFirstSampleNumber(ParsableByteArray r5, FlacStreamMetadata r6, boolean r7, SampleNumberHolder r8) {
        long r3 = r5.readUtf8EncodedLong();     // Catch: NumberFormatException -> L14
        if (r7 == true) goto L7;
        r3 = r3 * ((long) r6.maxBlockSizeSamples);
    L7:
        long r9 = r6.totalSamples;
        if (r9 != 0) goto L10;
    L12:
        r8.sampleNumber = r3;
        return true;
    L10:
        if (r3 <= r9) goto L12;
        return false;
    L14:
        return false;
    }

    public static boolean checkAndReadFrameHeader(ParsableByteArray r18, FlacStreamMetadata r19, int r20, SampleNumberHolder r21) {
        int r3 = r18.getPosition();
        long r4 = r18.readUnsignedInt();
        long r6 = r4 >>> 16;
        if (r6 == r20) goto L6;
        return false;
    L6:
        if ((r6 & 1) != 1) goto L8;
        boolean r7 = true;
    L9:
        int r8 = (int) ((r4 >> 12) & 15);
        int r12 = (int) ((r4 >> 8) & 15);
        int r13 = (int) ((r4 >> 4) & 15);
        int r14 = (int) ((r4 >> 1) & 7);
        if ((r4 & 1) != 1) goto L12;
        boolean r5 = true;
    L14:
        if (checkChannelAssignment(r13, r19) == true) goto L16;
    L29:
        return false;
    L16:
        if (checkBitsPerSample(r14, r19) == false) goto L29;
        if (r5 == true) goto L29;
        if (checkAndReadFirstSampleNumber(r18, r19, r7, r21) == false) goto L29;
        if (checkAndReadBlockSizeSamples(r18, r19, r8, r21.sampleNumber) == false) goto L29;
        if (checkAndReadSampleRate(r18, r19, r12) == false) goto L29;
        if (checkAndReadCrc(r18, r3) == false) goto L29;
        if (checkFirstSubframeHeaderFromPeek(r18) == false) goto L29;
        return true;
    L12:
        r5 = false;
        goto L14
    L8:
        r7 = false;
        goto L9
    }

    private static boolean checkAndReadSampleRate(ParsableByteArray r4, FlacStreamMetadata r5, int r6) {
        int r3 = r5.sampleRate;
        if (r6 != 0) goto L6;
        return true;
    L6:
        if (r6 > 11) goto L12;
        if (r6 != r5.sampleRateLookupKey) goto L10;
        return true;
    L10:
        return false;
    L12:
        if (r6 != 12) goto L18;
        if ((r4.readUnsignedByte() * 1000) != r3) goto L16;
        return true;
    L16:
        return false;
    L18:
        if (r6 > 14) goto L24;
        int r7 = r4.readUnsignedShort();
        if (r6 != 14) goto L22;
        r7 = r7 * 10;
    L22:
        if (r7 != r3) goto L24;
        return true;
    L24:
        return false;
    }

    private static boolean checkBitsPerSample(int r3, FlacStreamMetadata r4) {
        if (r3 != 0) goto L6;
        return true;
    L6:
        if (r3 != r4.bitsPerSampleLookupKey) goto L8;
        return true;
    L8:
        return false;
    }

    private static boolean checkChannelAssignment(int r3, FlacStreamMetadata r4) {
        if (r3 > 7) goto L9;
        if (r3 != (r4.channels - 1)) goto L7;
        return true;
    L7:
        return false;
    L9:
        if (r3 <= 10) goto L11;
    L13:
        return false;
    L11:
        if (r4.channels != 2) goto L13;
        return true;
    }

    private static boolean checkFirstSubframeHeaderFromPeek(ParsableByteArray r3) {
        if (r3.bytesLeft() != 0) goto L5;
        return true;
    L5:
        int r4 = r3.peekUnsignedByte();
        if ((r4 & 128) == 0) goto L8;
        return false;
    L8:
        int r5 = (r4 & Sdk.SDKError.Reason.ASSET_FAILED_INSUFFICIENT_SPACE_VALUE) >> 1;
        if (r5 < 2) goto L13;
        if (r5 > 7) goto L13;
    L16:
        Log.i(TAG, "Ignoring frame where first subframe has a reserved type: " + r5);
        return false;
    L13:
        if (r5 >= 13) goto L15;
    L18:
        return true;
    L15:
        if (r5 > 31) goto L18;
        goto L16
    }

    public static boolean checkFrameHeaderFromPeek(ExtractorInput r6, FlacStreamMetadata r7, int r8, SampleNumberHolder r9) throws IOException {
        long r3 = r6.getPeekPosition();
        ParsableByteArray r4 = new ParsableByteArray(17);
        r6.peekFully(r4.getData(), 0, 2);
        if (r4.peekChar() == r8) goto L6;
        r6.resetPeekPosition();
        r6.advancePeekPosition((int) (r3 - r6.getPosition()));
        return false;
    L6:
        r4.setLimit(ExtractorUtil.peekToLength(r6, r4.getData(), 2, 15) + 2);
        r6.resetPeekPosition();
        r6.advancePeekPosition((int) (r3 - r6.getPosition()));
        return checkAndReadFrameHeader(r4, r7, r8, r9);
    }

    public static long getFirstSampleNumber(ExtractorInput r5, FlacStreamMetadata r6) throws IOException {
        r5.resetPeekPosition();
        boolean r3 = true;
        r5.advancePeekPosition(1);
        byte[] r4 = new byte[1];
        r5.peekFully(r4, 0, 1);
        if ((r4[0] & 1) == 1) goto L6;
        r3 = false;
    L6:
        r5.advancePeekPosition(2);
        if (r3 == false) goto L9;
        int r7 = 7;
    L10:
        ParsableByteArray r8 = new ParsableByteArray(r7);
        r8.setLimit(ExtractorUtil.peekToLength(r5, r8.getData(), 0, r7));
        r5.resetPeekPosition();
        SampleNumberHolder r9 = new SampleNumberHolder();
        if (checkAndReadFirstSampleNumber(r8, r6, r3, r9) == false) goto L15;
        return r9.sampleNumber;
    L15:
        throw ParserException.createForMalformedContainer(null, null);
    L9:
        r7 = 6;
        goto L10
    }

    public static int readFrameBlockSizeSamplesFromKey(ParsableByteArray r3, int r4) {
        switch(r4) {
            case 1: goto L13;
            case 2: goto L12;
            case 3: goto L12;
            case 4: goto L12;
            case 5: goto L12;
            case 6: goto L10;
            case 7: goto L8;
            case 8: goto L6;
            case 9: goto L6;
            case 10: goto L6;
            case 11: goto L6;
            case 12: goto L6;
            case 13: goto L6;
            case 14: goto L6;
            case 15: goto L6;
            default: goto L3;
        };
    L3:
        return -1;
    L13:
        return 192;
    L6:
        return 256 << (r4 - 8);
    L8:
        return r3.readUnsignedShort() + 1;
    L10:
        return r3.readUnsignedByte() + 1;
    L12:
        return 576 << (r4 - 2);
    }
}
