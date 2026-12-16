package com.mbridge.msdk.playercommon.exoplayer2.extractor.ogg;

import com.mbridge.msdk.playercommon.exoplayer2.extractor.ExtractorInput;
import com.mbridge.msdk.playercommon.exoplayer2.util.Assertions;
import com.mbridge.msdk.playercommon.exoplayer2.util.ParsableByteArray;
import java.io.IOException;
import java.util.Arrays;

/* JADX INFO: loaded from: classes5.dex */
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
        int r9 = r8[r5];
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

    public boolean populate(ExtractorInput r8) throws IOException, InterruptedException {
        if (r8 == null) goto L5;
        boolean r3 = true;
    L6:
        Assertions.checkState(r3);
        if (this.populated == false) goto L10;
        this.populated = false;
        this.packetArray.reset();
    L10:
        if (this.populated == true) goto L37;
        if (this.currentSegmentIndex < 0) goto L14;
    L23:
        int r4 = calculatePacketSize(this.currentSegmentIndex);
        int r5 = this.currentSegmentIndex + this.segmentCount;
        if (r4 <= 0) goto L34;
        if (this.packetArray.capacity() >= (this.packetArray.limit() + r4)) goto L28;
        ParsableByteArray r6 = this.packetArray;
        r6.data = Arrays.copyOf(r6.data, r6.limit() + r4);
    L28:
        ParsableByteArray r7 = this.packetArray;
        r8.readFully(r7.data, r7.limit(), r4);
        ParsableByteArray r9 = this.packetArray;
        r9.setLimit(r9.limit() + r4);
        if (this.pageHeader.laces[r5 - 1] == 255) goto L31;
        boolean r10 = true;
    L32:
        this.populated = r10;
        goto L34
    L31:
        r10 = false;
    L34:
        if (r5 != this.pageHeader.pageSegmentCount) goto L36;
        r5 = -1;
    L36:
        this.currentSegmentIndex = r5;
        goto L10
    L14:
        if (this.pageHeader.populate(r8, true) == false) goto L15;
        OggPageHeader r11 = this.pageHeader;
        int r12 = r11.headerSize;
        if ((r11.type & 1) == 1) goto L19;
    L21:
        int r13 = 0;
    L22:
        r8.skipFully(r12);
        this.currentSegmentIndex = r13;
        goto L23
    L19:
        if (this.packetArray.limit() != 0) goto L21;
        r12 = r12 + calculatePacketSize(0);
        r13 = this.segmentCount;
        goto L22
    L15:
        return false;
    L37:
        return true;
    L5:
        r3 = false;
        goto L6
    }

    public void reset() {
        this.pageHeader.reset();
        this.packetArray.reset();
        this.currentSegmentIndex = -1;
        this.populated = false;
    }

    public void trimPayload() {
        ParsableByteArray r3 = this.packetArray;
        byte[] r4 = r3.data;
        if (r4.length != 65025) goto L5;
        return;
    L5:
        r3.data = Arrays.copyOf(r4, Math.max(65025, r3.limit()));
    }
}
