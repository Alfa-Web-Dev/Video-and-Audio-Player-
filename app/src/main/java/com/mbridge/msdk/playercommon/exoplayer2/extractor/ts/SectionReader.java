package com.mbridge.msdk.playercommon.exoplayer2.extractor.ts;

import com.mbridge.msdk.playercommon.exoplayer2.extractor.ExtractorOutput;
import com.mbridge.msdk.playercommon.exoplayer2.util.ParsableByteArray;
import com.mbridge.msdk.playercommon.exoplayer2.util.TimestampAdjuster;
import com.mbridge.msdk.playercommon.exoplayer2.util.Util;

/* JADX INFO: loaded from: classes5.dex */
public final class SectionReader implements TsPayloadReader {
    private static final int DEFAULT_SECTION_BUFFER_LENGTH = 32;
    private static final int MAX_SECTION_LENGTH = 4098;
    private static final int SECTION_HEADER_LENGTH = 3;
    private int bytesRead;
    private final SectionPayloadReader reader;
    private final ParsableByteArray sectionData;
    private boolean sectionSyntaxIndicator;
    private int totalSectionLength;
    private boolean waitingForPayloadStart;

    public SectionReader(SectionPayloadReader r3) {
        this.reader = r3;
        this.sectionData = new ParsableByteArray(32);
    }

    @Override // com.mbridge.msdk.playercommon.exoplayer2.extractor.ts.TsPayloadReader
    public void consume(ParsableByteArray r7, boolean r8) {
        if (r8 == false) goto L5;
        int r3 = r7.getPosition() + r7.readUnsignedByte();
    L7:
        if (this.waitingForPayloadStart == false) goto L12;
        if (r8 == false) goto L40;
        this.waitingForPayloadStart = false;
        r7.setPosition(r3);
        this.bytesRead = 0;
        goto L12
    L40:
        return;
    L12:
        if (r7.bytesLeft() <= 0) goto L56;
        int r9 = this.bytesRead;
        boolean r4 = true;
        if (r9 < 3) goto L15;
        int r10 = Math.min(r7.bytesLeft(), this.totalSectionLength - this.bytesRead);
        r7.readBytes(this.sectionData.data, this.bytesRead, r10);
        int r5 = this.bytesRead + r10;
        this.bytesRead = r5;
        int r11 = this.totalSectionLength;
        if (r5 != r11) goto L12;
        if (this.sectionSyntaxIndicator == true) goto L34;
        this.sectionData.reset(r11);
    L39:
        this.reader.consume(this.sectionData);
        this.bytesRead = 0;
        goto L12
    L34:
        if (Util.crc(this.sectionData.data, 0, r11, -1) != 0) goto L35;
        this.sectionData.reset(this.totalSectionLength - 4);
        goto L39
    L35:
        this.waitingForPayloadStart = true;
        return;
    L15:
        if (r9 != 0) goto L20;
        int r12 = r7.readUnsignedByte();
        r7.setPosition(r7.getPosition() - 1);
        if (r12 != 255) goto L20;
        this.waitingForPayloadStart = true;
        return;
    L20:
        int r13 = Math.min(r7.bytesLeft(), 3 - this.bytesRead);
        r7.readBytes(this.sectionData.data, this.bytesRead, r13);
        int r6 = this.bytesRead + r13;
        this.bytesRead = r6;
        if (r6 != 3) goto L12;
        this.sectionData.reset(3);
        this.sectionData.skipBytes(1);
        int r14 = this.sectionData.readUnsignedByte();
        int r15 = this.sectionData.readUnsignedByte();
        if ((r14 & 128) != 0) goto L26;
        r4 = false;
    L26:
        this.sectionSyntaxIndicator = r4;
        this.totalSectionLength = (((r14 & 15) << 8) | r15) + 3;
        int r16 = this.sectionData.capacity();
        int r17 = this.totalSectionLength;
        if (r16 >= r17) goto L12;
        ParsableByteArray r18 = this.sectionData;
        byte[] r19 = r18.data;
        r18.reset(Math.min(4098, Math.max(r17, r19.length * 2)));
        System.arraycopy(r19, 0, this.sectionData.data, 0, 3);
        goto L12
    L56:
        return;
    L5:
        r3 = -1;
        goto L7
    }

    @Override // com.mbridge.msdk.playercommon.exoplayer2.extractor.ts.TsPayloadReader
    public void init(TimestampAdjuster r3, ExtractorOutput r4, TsPayloadReader.TrackIdGenerator r5) {
        this.reader.init(r3, r4, r5);
        this.waitingForPayloadStart = true;
    }

    @Override // com.mbridge.msdk.playercommon.exoplayer2.extractor.ts.TsPayloadReader
    public void seek() {
        this.waitingForPayloadStart = true;
    }
}
