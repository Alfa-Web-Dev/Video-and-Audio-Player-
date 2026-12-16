package com.mbridge.msdk.playercommon.exoplayer2.extractor.ogg;

import com.mbridge.msdk.playercommon.exoplayer2.ParserException;
import com.mbridge.msdk.playercommon.exoplayer2.extractor.ExtractorInput;
import com.mbridge.msdk.playercommon.exoplayer2.util.ParsableByteArray;
import com.mbridge.msdk.playercommon.exoplayer2.util.Util;
import java.io.EOFException;
import java.io.IOException;

/* JADX INFO: loaded from: classes5.dex */
final class OggPageHeader {
    public static final int EMPTY_PAGE_HEADER_SIZE = 27;
    public static final int MAX_PAGE_PAYLOAD = 65025;
    public static final int MAX_PAGE_SIZE = 65307;
    public static final int MAX_SEGMENT_COUNT = 255;
    private static final int TYPE_OGGS = 0;
    public int bodySize;
    public long granulePosition;
    public int headerSize;
    public final int[] laces;
    public long pageChecksum;
    public int pageSegmentCount;
    public long pageSequenceNumber;
    public int revision;
    private final ParsableByteArray scratch;
    public long streamSerialNumber;
    public int type;

    static {
        TYPE_OGGS = Util.getIntegerCodeForString("OggS");
    }

    OggPageHeader() {
        this.laces = new int[255];
        this.scratch = new ParsableByteArray(255);
    }

    public boolean populate(ExtractorInput r9, boolean r10) throws IOException, InterruptedException {
        this.scratch.reset();
        reset();
        int r3 = 0;
        if (r9.getLength() == (-1)) goto L7;
        if ((r9.getLength() - r9.getPeekPosition()) >= 27) goto L7;
    L8:
        if (r10 == false) goto L11;
        return false;
    L11:
        throw new EOFException();
    L7:
        if (r9.peekFully(this.scratch.data, 0, 27, true) == false) goto L8;
        if (this.scratch.readUnsignedInt() == TYPE_OGGS) goto L18;
        if (r10 == false) goto L17;
        return false;
    L17:
        throw new ParserException("expected OggS capture pattern at begin of page");
    L18:
        int r4 = this.scratch.readUnsignedByte();
        this.revision = r4;
        if (r4 == 0) goto L24;
        if (r10 == false) goto L23;
        return false;
    L23:
        throw new ParserException("unsupported bit stream revision");
    L24:
        this.type = this.scratch.readUnsignedByte();
        this.granulePosition = this.scratch.readLittleEndianLong();
        this.streamSerialNumber = this.scratch.readLittleEndianUnsignedInt();
        this.pageSequenceNumber = this.scratch.readLittleEndianUnsignedInt();
        this.pageChecksum = this.scratch.readLittleEndianUnsignedInt();
        int r11 = this.scratch.readUnsignedByte();
        this.pageSegmentCount = r11;
        this.headerSize = r11 + 27;
        this.scratch.reset();
        r9.peekFully(this.scratch.data, 0, this.pageSegmentCount);
    L26:
        if (r3 >= this.pageSegmentCount) goto L28;
        this.laces[r3] = this.scratch.readUnsignedByte();
        this.bodySize += this.laces[r3];
        r3 = r3 + 1;
        goto L26
    L28:
        return true;
    }

    public void reset() {
        this.revision = 0;
        this.type = 0;
        this.granulePosition = 0;
        this.streamSerialNumber = 0;
        this.pageSequenceNumber = 0;
        this.pageChecksum = 0;
        this.pageSegmentCount = 0;
        this.headerSize = 0;
        this.bodySize = 0;
    }
}
