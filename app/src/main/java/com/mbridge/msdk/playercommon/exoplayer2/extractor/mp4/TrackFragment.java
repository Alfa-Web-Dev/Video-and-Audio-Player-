package com.mbridge.msdk.playercommon.exoplayer2.extractor.mp4;

import com.mbridge.msdk.playercommon.exoplayer2.extractor.ExtractorInput;
import com.mbridge.msdk.playercommon.exoplayer2.util.ParsableByteArray;
import com.vungle.ads.internal.protos.Sdk;
import java.io.IOException;

/* JADX INFO: loaded from: classes5.dex */
final class TrackFragment {
    public long atomPosition;
    public long auxiliaryDataPosition;
    public long dataPosition;
    public boolean definesEncryptionData;
    public DefaultSampleValues header;
    public long nextFragmentDecodeTime;
    public int[] sampleCompositionTimeOffsetTable;
    public int sampleCount;
    public long[] sampleDecodingTimeTable;
    public ParsableByteArray sampleEncryptionData;
    public int sampleEncryptionDataLength;
    public boolean sampleEncryptionDataNeedsFill;
    public boolean[] sampleHasSubsampleEncryptionTable;
    public boolean[] sampleIsSyncFrameTable;
    public int[] sampleSizeTable;
    public TrackEncryptionBox trackEncryptionBox;
    public int trunCount;
    public long[] trunDataPosition;
    public int[] trunLength;

    TrackFragment() {
    }

    public void fillEncryptionData(ExtractorInput r4) throws IOException, InterruptedException {
        r4.readFully(this.sampleEncryptionData.data, 0, this.sampleEncryptionDataLength);
        this.sampleEncryptionData.setPosition(0);
        this.sampleEncryptionDataNeedsFill = false;
    }

    public long getSamplePresentationTime(int r6) {
        return this.sampleDecodingTimeTable[r6] + ((long) this.sampleCompositionTimeOffsetTable[r6]);
    }

    public void initEncryptionData(int r3) {
        ParsableByteArray r4 = this.sampleEncryptionData;
        if (r4 != null) goto L5;
    L6:
        this.sampleEncryptionData = new ParsableByteArray(r3);
    L7:
        this.sampleEncryptionDataLength = r3;
        this.definesEncryptionData = true;
        this.sampleEncryptionDataNeedsFill = true;
        return;
    L5:
        if (r4.limit() >= r3) goto L7;
        goto L6
    }

    public void initTables(int r3, int r4) {
        this.trunCount = r3;
        this.sampleCount = r4;
        int[] r5 = this.trunLength;
        if (r5 != null) goto L5;
    L6:
        this.trunDataPosition = new long[r3];
        this.trunLength = new int[r3];
    L7:
        int[] r6 = this.sampleSizeTable;
        if (r6 != null) goto L10;
    L13:
        int r7 = (r4 * Sdk.SDKError.Reason.INVALID_METRICS_ENDPOINT_VALUE) / 100;
        this.sampleSizeTable = new int[r7];
        this.sampleCompositionTimeOffsetTable = new int[r7];
        this.sampleDecodingTimeTable = new long[r7];
        this.sampleIsSyncFrameTable = new boolean[r7];
        this.sampleHasSubsampleEncryptionTable = new boolean[r7];
        return;
    L10:
        if (r6.length < r4) goto L13;
        return;
    L5:
        if (r5.length >= r3) goto L7;
        goto L6
    }

    public void reset() {
        this.trunCount = 0;
        this.nextFragmentDecodeTime = 0;
        this.definesEncryptionData = false;
        this.sampleEncryptionDataNeedsFill = false;
        this.trackEncryptionBox = null;
    }

    public void fillEncryptionData(ParsableByteArray r4) {
        r4.readBytes(this.sampleEncryptionData.data, 0, this.sampleEncryptionDataLength);
        this.sampleEncryptionData.setPosition(0);
        this.sampleEncryptionDataNeedsFill = false;
    }
}
