package com.mbridge.msdk.playercommon.exoplayer2.metadata.scte35;

import com.mbridge.msdk.playercommon.exoplayer2.metadata.Metadata;
import com.mbridge.msdk.playercommon.exoplayer2.metadata.MetadataDecoder;
import com.mbridge.msdk.playercommon.exoplayer2.metadata.MetadataDecoderException;
import com.mbridge.msdk.playercommon.exoplayer2.metadata.MetadataInputBuffer;
import com.mbridge.msdk.playercommon.exoplayer2.util.ParsableBitArray;
import com.mbridge.msdk.playercommon.exoplayer2.util.ParsableByteArray;
import com.mbridge.msdk.playercommon.exoplayer2.util.TimestampAdjuster;
import java.nio.ByteBuffer;

/* JADX INFO: loaded from: classes5.dex */
public final class SpliceInfoDecoder implements MetadataDecoder {
    private static final int TYPE_PRIVATE_COMMAND = 255;
    private static final int TYPE_SPLICE_INSERT = 5;
    private static final int TYPE_SPLICE_NULL = 0;
    private static final int TYPE_SPLICE_SCHEDULE = 4;
    private static final int TYPE_TIME_SIGNAL = 6;
    private final ParsableByteArray sectionData;
    private final ParsableBitArray sectionHeader;
    private TimestampAdjuster timestampAdjuster;

    public SpliceInfoDecoder() {
        this.sectionData = new ParsableByteArray();
        this.sectionHeader = new ParsableBitArray();
    }

    @Override // com.mbridge.msdk.playercommon.exoplayer2.metadata.MetadataDecoder
    public Metadata decode(MetadataInputBuffer r7) throws MetadataDecoderException {
        TimestampAdjuster r3 = this.timestampAdjuster;
        if (r3 != null) goto L5;
    L6:
        TimestampAdjuster r4 = new TimestampAdjuster(r7.timeUs);
        this.timestampAdjuster = r4;
        r4.adjustSampleTimestamp(r7.timeUs - r7.subsampleOffsetUs);
    L7:
        ByteBuffer r8 = r7.data;
        byte[] r5 = r8.array();
        int r9 = r8.limit();
        this.sectionData.reset(r5, r9);
        this.sectionHeader.reset(r5, r9);
        this.sectionHeader.skipBits(39);
        long r6 = (((long) this.sectionHeader.readBits(1)) << 32) | ((long) this.sectionHeader.readBits(32));
        this.sectionHeader.skipBits(20);
        int r10 = this.sectionHeader.readBits(12);
        int r11 = this.sectionHeader.readBits(8);
        this.sectionData.skipBytes(14);
        if (r11 != 0) goto L10;
        Metadata.Entry r12 = new SpliceNullCommand();
    L24:
        if (r12 != null) goto L28;
        return new Metadata(new Metadata.Entry[0]);
    L28:
        return new Metadata(new Metadata.Entry[]{r12});
    L10:
        if (r11 != 255) goto L12;
        r12 = PrivateCommand.parseFromSection(this.sectionData, r10, r6);
        goto L24
    L12:
        if (r11 != 4) goto L14;
        r12 = SpliceScheduleCommand.parseFromSection(this.sectionData);
        goto L24
    L14:
        if (r11 != 5) goto L16;
        r12 = SpliceInsertCommand.parseFromSection(this.sectionData, r6, this.timestampAdjuster);
        goto L24
    L16:
        if (r11 == 6) goto L18;
        r12 = null;
        goto L24
    L18:
        r12 = TimeSignalCommand.parseFromSection(this.sectionData, r6, this.timestampAdjuster);
        goto L24
    L5:
        if (r7.subsampleOffsetUs == r3.getTimestampOffsetUs()) goto L7;
        goto L6
    }
}
