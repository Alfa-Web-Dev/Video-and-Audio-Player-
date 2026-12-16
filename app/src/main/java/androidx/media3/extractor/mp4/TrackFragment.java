package androidx.media3.extractor.mp4;

import androidx.annotation.Nullable;
import androidx.media3.common.util.ParsableByteArray;
import androidx.media3.extractor.ExtractorInput;
import com.vungle.ads.internal.protos.Sdk;
import java.io.IOException;

/* JADX INFO: loaded from: classes2.dex */
final class TrackFragment {
    public long atomPosition;
    public long auxiliaryDataPosition;
    public long dataPosition;
    public boolean definesEncryptionData;
    public DefaultSampleValues header;
    public long nextFragmentDecodeTime;
    public boolean nextFragmentDecodeTimeIncludesMoov;
    public int sampleCount;
    public final ParsableByteArray sampleEncryptionData;
    public boolean sampleEncryptionDataNeedsFill;
    public boolean[] sampleHasSubsampleEncryptionTable;
    public boolean[] sampleIsSyncFrameTable;
    public long[] samplePresentationTimesUs;
    public int[] sampleSizeTable;

    @Nullable
    public TrackEncryptionBox trackEncryptionBox;
    public int trunCount;
    public long[] trunDataPosition;
    public int[] trunLength;

    public TrackFragment() {
        this.trunDataPosition = new long[0];
        this.trunLength = new int[0];
        this.sampleSizeTable = new int[0];
        this.samplePresentationTimesUs = new long[0];
        this.sampleIsSyncFrameTable = new boolean[0];
        this.sampleHasSubsampleEncryptionTable = new boolean[0];
        this.sampleEncryptionData = new ParsableByteArray();
    }

    public void fillEncryptionData(ExtractorInput r4) throws IOException {
        r4.readFully(this.sampleEncryptionData.getData(), 0, this.sampleEncryptionData.limit());
        this.sampleEncryptionData.setPosition(0);
        this.sampleEncryptionDataNeedsFill = false;
    }

    public long getSamplePresentationTimeUs(int r4) {
        return this.samplePresentationTimesUs[r4];
    }

    public void initEncryptionData(int r3) {
        this.sampleEncryptionData.reset(r3);
        this.definesEncryptionData = true;
        this.sampleEncryptionDataNeedsFill = true;
    }

    public void initTables(int r3, int r4) {
        this.trunCount = r3;
        this.sampleCount = r4;
        if (this.trunLength.length >= r3) goto L6;
        this.trunDataPosition = new long[r3];
        this.trunLength = new int[r3];
    L6:
        if (this.sampleSizeTable.length >= r4) goto L9;
        int r5 = (r4 * Sdk.SDKError.Reason.INVALID_METRICS_ENDPOINT_VALUE) / 100;
        this.sampleSizeTable = new int[r5];
        this.samplePresentationTimesUs = new long[r5];
        this.sampleIsSyncFrameTable = new boolean[r5];
        this.sampleHasSubsampleEncryptionTable = new boolean[r5];
        return;
    }

    public void reset() {
        this.trunCount = 0;
        this.nextFragmentDecodeTime = 0;
        this.nextFragmentDecodeTimeIncludesMoov = false;
        this.definesEncryptionData = false;
        this.sampleEncryptionDataNeedsFill = false;
        this.trackEncryptionBox = null;
    }

    public boolean sampleHasSubsampleEncryptionTable(int r3) {
        if (this.definesEncryptionData == true) goto L5;
        return false;
    L5:
        if (this.sampleHasSubsampleEncryptionTable[r3] == false) goto L10;
        return true;
    L10:
        return false;
    }

    public void fillEncryptionData(ParsableByteArray r4) {
        r4.readBytes(this.sampleEncryptionData.getData(), 0, this.sampleEncryptionData.limit());
        this.sampleEncryptionData.setPosition(0);
        this.sampleEncryptionDataNeedsFill = false;
    }
}
