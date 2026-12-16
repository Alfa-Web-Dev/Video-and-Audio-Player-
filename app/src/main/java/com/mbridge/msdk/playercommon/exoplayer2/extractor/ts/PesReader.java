package com.mbridge.msdk.playercommon.exoplayer2.extractor.ts;

import android.util.Log;
import com.mbridge.msdk.playercommon.exoplayer2.ParserException;
import com.mbridge.msdk.playercommon.exoplayer2.extractor.ExtractorOutput;
import com.mbridge.msdk.playercommon.exoplayer2.util.ParsableBitArray;
import com.mbridge.msdk.playercommon.exoplayer2.util.ParsableByteArray;
import com.mbridge.msdk.playercommon.exoplayer2.util.TimestampAdjuster;

/* JADX INFO: loaded from: classes5.dex */
public final class PesReader implements TsPayloadReader {
    private static final int HEADER_SIZE = 9;
    private static final int MAX_HEADER_EXTENSION_SIZE = 10;
    private static final int PES_SCRATCH_SIZE = 10;
    private static final int STATE_FINDING_HEADER = 0;
    private static final int STATE_READING_BODY = 3;
    private static final int STATE_READING_HEADER = 1;
    private static final int STATE_READING_HEADER_EXTENSION = 2;
    private static final String TAG = "PesReader";
    private int bytesRead;
    private boolean dataAlignmentIndicator;
    private boolean dtsFlag;
    private int extendedHeaderLength;
    private int payloadSize;
    private final ParsableBitArray pesScratch;
    private boolean ptsFlag;
    private final ElementaryStreamReader reader;
    private boolean seenFirstDts;
    private int state;
    private long timeUs;
    private TimestampAdjuster timestampAdjuster;

    public PesReader(ElementaryStreamReader r3) {
        this.reader = r3;
        this.pesScratch = new ParsableBitArray(new byte[10]);
        this.state = 0;
    }

    private boolean continueRead(ParsableByteArray r4, byte[] r5, int r6) {
        int r3 = Math.min(r4.bytesLeft(), r6 - this.bytesRead);
        if (r3 > 0) goto L5;
        return true;
    L5:
        if (r5 != null) goto L7;
        r4.skipBytes(r3);
    L8:
        int r7 = this.bytesRead + r3;
        this.bytesRead = r7;
        if (r7 != r6) goto L11;
        return true;
    L11:
        return false;
    L7:
        r4.readBytes(r5, this.bytesRead, r3);
        goto L8
    }

    private boolean parseHeader() {
        this.pesScratch.setPosition(0);
        int r3 = this.pesScratch.readBits(24);
        if (r3 == 1) goto L6;
        Log.w(TAG, "Unexpected start code prefix: " + r3);
        this.payloadSize = -1;
        return false;
    L6:
        this.pesScratch.skipBits(8);
        int r4 = this.pesScratch.readBits(16);
        this.pesScratch.skipBits(5);
        this.dataAlignmentIndicator = this.pesScratch.readBit();
        this.pesScratch.skipBits(2);
        this.ptsFlag = this.pesScratch.readBit();
        this.dtsFlag = this.pesScratch.readBit();
        this.pesScratch.skipBits(6);
        int r5 = this.pesScratch.readBits(8);
        this.extendedHeaderLength = r5;
        if (r4 != 0) goto L9;
        this.payloadSize = -1;
    L10:
        return true;
    L9:
        this.payloadSize = (r4 - 3) - r5;
        goto L10
    }

    private void parseHeaderExtension() {
        this.pesScratch.setPosition(0);
        this.timeUs = -9223372036854775807L;
        if (this.ptsFlag == false) goto L11;
        this.pesScratch.skipBits(4);
        long r3 = ((long) this.pesScratch.readBits(3)) << 30;
        this.pesScratch.skipBits(1);
        long r4 = r3 | ((long) (this.pesScratch.readBits(15) << 15));
        this.pesScratch.skipBits(1);
        long r5 = r4 | ((long) this.pesScratch.readBits(15));
        this.pesScratch.skipBits(1);
        if (this.seenFirstDts == false) goto L7;
    L9:
        this.timeUs = this.timestampAdjuster.adjustTsTimestamp(r5);
        return;
    L7:
        if (this.dtsFlag == false) goto L9;
        this.pesScratch.skipBits(4);
        long r6 = ((long) this.pesScratch.readBits(3)) << 30;
        this.pesScratch.skipBits(1);
        long r7 = r6 | ((long) (this.pesScratch.readBits(15) << 15));
        this.pesScratch.skipBits(1);
        long r8 = r7 | ((long) this.pesScratch.readBits(15));
        this.pesScratch.skipBits(1);
        this.timestampAdjuster.adjustTsTimestamp(r8);
        this.seenFirstDts = true;
        goto L9
    }

    private void setState(int r3) {
        this.state = r3;
        this.bytesRead = 0;
    }

    @Override // com.mbridge.msdk.playercommon.exoplayer2.extractor.ts.TsPayloadReader
    public final void consume(ParsableByteArray r8, boolean r9) throws ParserException {
        if (r9 == false) goto L15;
        int r10 = this.state;
        if (r10 == 2) goto L12;
        if (r10 == 3) goto L9;
    L13:
        setState(1);
        goto L15
    L9:
        if (this.payloadSize == (-1)) goto L11;
        Log.w(TAG, "Unexpected start indicator: expected " + this.payloadSize + " more bytes");
    L11:
        this.reader.packetFinished();
        goto L13
    L12:
        Log.w(TAG, "Unexpected start indicator reading extended header");
    L15:
        if (r8.bytesLeft() <= 0) goto L46;
        int r11 = this.state;
        if (r11 != 0) goto L18;
        r8.skipBytes(r8.bytesLeft());
        goto L15
    L18:
        int r4 = 0;
        if (r11 != 1) goto L20;
        if (continueRead(r8, this.pesScratch.data, 9) == false) goto L15;
        if (parseHeader() == false) goto L44;
        r4 = 2;
    L44:
        setState(r4);
        goto L15
    L20:
        if (r11 != 2) goto L21;
        if (continueRead(r8, this.pesScratch.data, Math.min(10, this.extendedHeaderLength)) == false) goto L15;
        if (continueRead(r8, null, this.extendedHeaderLength) == false) goto L15;
        parseHeaderExtension();
        this.reader.packetStarted(this.timeUs, this.dataAlignmentIndicator);
        setState(3);
        goto L15
    L21:
        if (r11 != 3) goto L15;
        int r12 = r8.bytesLeft();
        int r5 = this.payloadSize;
        if (r5 == (-1)) goto L27;
        r4 = r12 - r5;
    L27:
        if (r4 <= 0) goto L29;
        r12 = r12 - r4;
        r8.setLimit(r8.getPosition() + r12);
    L29:
        this.reader.consume(r8);
        int r6 = this.payloadSize;
        if (r6 == (-1)) goto L15;
        int r7 = r6 - r12;
        this.payloadSize = r7;
        if (r7 != 0) goto L15;
        this.reader.packetFinished();
        setState(1);
        goto L15
    }

    @Override // com.mbridge.msdk.playercommon.exoplayer2.extractor.ts.TsPayloadReader
    public void init(TimestampAdjuster r3, ExtractorOutput r4, TsPayloadReader.TrackIdGenerator r5) {
        this.timestampAdjuster = r3;
        this.reader.createTracks(r4, r5);
    }

    @Override // com.mbridge.msdk.playercommon.exoplayer2.extractor.ts.TsPayloadReader
    public final void seek() {
        this.state = 0;
        this.bytesRead = 0;
        this.seenFirstDts = false;
        this.reader.seek();
    }
}
