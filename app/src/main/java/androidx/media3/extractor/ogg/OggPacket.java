package androidx.media3.extractor.ogg;

import androidx.media3.common.util.ParsableByteArray;
import androidx.media3.extractor.ExtractorInput;
import androidx.media3.extractor.ExtractorUtil;
import com.google.common.base.Preconditions;
import java.io.IOException;
import java.util.Arrays;

/* JADX INFO: loaded from: classes2.dex */
final class OggPacket {
    private int currentSegmentIndex;
    private final ParsableByteArray packetArray;
    private final OggPageHeader pageHeader;
    private boolean populated;
    private int segmentCount;

    OggPacket() {
        this.pageHeader = new OggPageHeader();
        this.packetArray = new ParsableByteArray(new byte[65025], 0);
        this.currentSegmentIndex = -1;
    }

    private int calculatePacketSize(int r6) {
        int r3 = 0;
        this.segmentCount = 0;
    L3:
        int r4 = this.segmentCount;
        int r5 = r6 + r4;
        OggPageHeader r7 = this.pageHeader;
        if (r5 >= r7.pageSegmentCount) goto L7;
        int[] r8 = r7.laces;
        this.segmentCount = r4 + 1;
        int r9 = r8[r4 + r6];
        r3 = r3 + r9;
        if (r9 == 255) goto L3;
    L7:
        return r3;
    }

    public OggPageHeader getPageHeader() {
        return this.pageHeader;
    }

    public ParsableByteArray getPayload() {
        return this.packetArray;
    }

    public boolean populate(ExtractorInput r7) throws IOException {
        if (r7 == null) goto L5;
        boolean r3 = true;
    L6:
        Preconditions.z(r3);
        if (this.populated == false) goto L10;
        this.populated = false;
        this.packetArray.reset(0);
    L10:
        if (this.populated == true) goto L43;
        if (this.currentSegmentIndex < 0) goto L14;
    L29:
        int r4 = calculatePacketSize(this.currentSegmentIndex);
        int r5 = this.currentSegmentIndex + this.segmentCount;
        if (r4 <= 0) goto L40;
        ParsableByteArray r6 = this.packetArray;
        r6.ensureCapacity(r6.limit() + r4);
        if (ExtractorUtil.readFullyQuietly(r7, this.packetArray.getData(), this.packetArray.limit(), r4) == false) goto L33;
        ParsableByteArray r8 = this.packetArray;
        r8.setLimit(r8.limit() + r4);
        if (this.pageHeader.laces[r5 - 1] == 255) goto L37;
        boolean r9 = true;
    L38:
        this.populated = r9;
        goto L40
    L37:
        r9 = false;
        goto L38
    L33:
        return false;
    L40:
        if (r5 != this.pageHeader.pageSegmentCount) goto L42;
        r5 = -1;
    L42:
        this.currentSegmentIndex = r5;
        goto L10
    L14:
        if (this.pageHeader.skipToNextPage(r7) == false) goto L28;
        if (this.pageHeader.populate(r7, true) == false) goto L28;
        OggPageHeader r10 = this.pageHeader;
        int r11 = r10.headerSize;
        if ((r10.type & 1) == 1) goto L21;
    L23:
        int r12 = 0;
    L25:
        if (ExtractorUtil.skipFullyQuietly(r7, r11) == false) goto L26;
        this.currentSegmentIndex = r12;
        goto L29
    L26:
        return false;
    L21:
        if (this.packetArray.limit() != 0) goto L23;
        r11 = r11 + calculatePacketSize(0);
        r12 = this.segmentCount;
    L28:
        return false;
    L43:
        return true;
    L5:
        r3 = false;
        goto L6
    }

    public void reset() {
        this.pageHeader.reset();
        this.packetArray.reset(0);
        this.currentSegmentIndex = -1;
        this.populated = false;
    }

    public void trimPayload() {
        if (this.packetArray.getData().length != 65025) goto L5;
        return;
    L5:
        ParsableByteArray r3 = this.packetArray;
        r3.reset(Arrays.copyOf(r3.getData(), Math.max(65025, this.packetArray.limit())), this.packetArray.limit());
    }
}
