package com.mbridge.msdk.playercommon.exoplayer2.extractor.mkv;

import com.inmobi.media.core.config.models.AdConfig;
import com.mbridge.msdk.playercommon.exoplayer2.ParserException;
import com.mbridge.msdk.playercommon.exoplayer2.extractor.ExtractorInput;
import com.mbridge.msdk.playercommon.exoplayer2.util.Assertions;
import java.io.IOException;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.util.ArrayDeque;

/* JADX INFO: loaded from: classes5.dex */
final class DefaultEbmlReader implements EbmlReader {
    private static final int ELEMENT_STATE_READ_CONTENT = 2;
    private static final int ELEMENT_STATE_READ_CONTENT_SIZE = 1;
    private static final int ELEMENT_STATE_READ_ID = 0;
    private static final int MAX_ID_BYTES = 4;
    private static final int MAX_INTEGER_ELEMENT_SIZE_BYTES = 8;
    private static final int MAX_LENGTH_BYTES = 8;
    private static final int VALID_FLOAT32_ELEMENT_SIZE_BYTES = 4;
    private static final int VALID_FLOAT64_ELEMENT_SIZE_BYTES = 8;
    private long elementContentSize;
    private int elementId;
    private int elementState;
    private final ArrayDeque<MasterElement> masterElementsStack;
    private EbmlReaderOutput output;
    private final byte[] scratch;
    private final VarintReader varintReader;

    /* JADX INFO: renamed from: com.mbridge.msdk.playercommon.exoplayer2.extractor.mkv.DefaultEbmlReader$1, reason: invalid class name */
    static /* synthetic */ class AnonymousClass1 {
    }

    @Retention(RetentionPolicy.SOURCE)
    private @interface ElementState {
    }

    private static final class MasterElement {
        private final long elementEndPosition;
        private final int elementId;

        /* synthetic */ MasterElement(int r3, long r4, AnonymousClass1 r5) {
            this(r3, r4);
        }

        static /* synthetic */ long access$000(MasterElement r3) {
            return r3.elementEndPosition;
        }

        static /* synthetic */ int access$100(MasterElement r3) {
            return r3.elementId;
        }

        private MasterElement(int r3, long r4) {
            this.elementId = r3;
            this.elementEndPosition = r4;
        }
    }

    public DefaultEbmlReader() {
        this.scratch = new byte[8];
        this.masterElementsStack = new ArrayDeque();
        this.varintReader = new VarintReader();
    }

    private long maybeResyncToNextLevel1Element(ExtractorInput r5) throws IOException, InterruptedException {
        r5.resetPeekPosition();
    L3:
        r5.peekFully(this.scratch, 0, 4);
        int r3 = VarintReader.parseUnsignedVarintLength(this.scratch[0]);
        if (r3 == (-1)) goto L10;
        if (r3 > 4) goto L10;
        int r4 = (int) VarintReader.assembleVarint(this.scratch, r3, false);
        if (this.output.isLevel1Element(r4) == false) goto L10;
        r5.skipFully(r3);
        return r4;
    L10:
        r5.skipFully(1);
        goto L3
    }

    private double readFloat(ExtractorInput r3, int r4) throws IOException, InterruptedException {
        long r5 = readInteger(r3, r4);
        if (r4 != 4) goto L7;
        return Float.intBitsToFloat((int) r5);
    L7:
        return Double.longBitsToDouble(r5);
    }

    private long readInteger(ExtractorInput r7, int r8) throws IOException, InterruptedException {
        int r3 = 0;
        r7.readFully(this.scratch, 0, r8);
        long r4 = 0;
    L3:
        if (r3 >= r8) goto L5;
        r4 = (r4 << 8) | ((long) (this.scratch[r3] & AdConfig.NETWORK_LOAD_LIMIT_DISABLED));
        r3 = r3 + 1;
        goto L3
    L5:
        return r4;
    }

    private String readString(ExtractorInput r3, int r4) throws IOException, InterruptedException {
        if (r4 != 0) goto L5;
        return "";
    L5:
        byte[] r5 = new byte[r4];
        r3.readFully(r5, 0, r4);
    L6:
        if (r4 <= 0) goto L11;
        if (r5[r4 - 1] != 0) goto L11;
        r4 = r4 - 1;
    L11:
        return new String(r5, 0, r4);
    }

    @Override // com.mbridge.msdk.playercommon.exoplayer2.extractor.mkv.EbmlReader
    public void init(EbmlReaderOutput r3) {
        this.output = r3;
    }

    @Override // com.mbridge.msdk.playercommon.exoplayer2.extractor.mkv.EbmlReader
    public boolean read(ExtractorInput r10) throws IOException, InterruptedException {
        if (this.output == null) goto L5;
        boolean r3 = true;
    L6:
        Assertions.checkState(r3);
    L8:
        if (this.masterElementsStack.isEmpty() == true) goto L14;
        if (r10.getPosition() < MasterElement.access$000(this.masterElementsStack.peek())) goto L14;
        this.output.endMasterElement(MasterElement.access$100(this.masterElementsStack.pop()));
        return true;
    L14:
        if (this.elementState != 0) goto L23;
        long r4 = this.varintReader.readUnsignedVarint(r10, true, false, 4);
        if (r4 != (-2)) goto L19;
        r4 = maybeResyncToNextLevel1Element(r10);
    L19:
        if (r4 == (-1)) goto L20;
        this.elementId = (int) r4;
        this.elementState = 1;
        goto L23
    L20:
        return false;
    L23:
        if (this.elementState != 1) goto L25;
        this.elementContentSize = this.varintReader.readUnsignedVarint(r10, false, true, 8);
        this.elementState = 2;
    L25:
        int r5 = this.output.getElementType(this.elementId);
        if (r5 != 0) goto L27;
        r10.skipFully((int) this.elementContentSize);
        this.elementState = 0;
        goto L8
    L27:
        if (r5 != 1) goto L29;
        long r6 = r10.getPosition();
        this.masterElementsStack.push(new MasterElement(this.elementId, this.elementContentSize + r6, null));
        this.output.startMasterElement(this.elementId, r6, this.elementContentSize);
        this.elementState = 0;
        return true;
    L29:
        if (r5 != 2) goto L31;
        long r7 = this.elementContentSize;
        if (r7 > 8) goto L59;
        this.output.integerElement(this.elementId, readInteger(r10, (int) r7));
        this.elementState = 0;
        return true;
    L59:
        throw new ParserException("Invalid integer size: " + this.elementContentSize);
    L31:
        if (r5 == 3) goto L48;
        if (r5 != 4) goto L34;
        this.output.binaryElement(this.elementId, (int) this.elementContentSize, r10);
        this.elementState = 0;
        return true;
    L34:
        if (r5 != 5) goto L45;
        long r8 = this.elementContentSize;
        if (r8 != 4) goto L38;
    L42:
        this.output.floatElement(this.elementId, readFloat(r10, (int) r8));
        this.elementState = 0;
        return true;
    L38:
        if (r8 == 8) goto L42;
        throw new ParserException("Invalid float size: " + this.elementContentSize);
    L45:
        throw new ParserException("Invalid element type " + r5);
    L48:
        long r9 = this.elementContentSize;
        if (r9 > 2147483647L) goto L53;
        this.output.stringElement(this.elementId, readString(r10, (int) r9));
        this.elementState = 0;
        return true;
    L53:
        throw new ParserException("String element size: " + this.elementContentSize);
    L5:
        r3 = false;
        goto L6
    }

    @Override // com.mbridge.msdk.playercommon.exoplayer2.extractor.mkv.EbmlReader
    public void reset() {
        this.elementState = 0;
        this.masterElementsStack.clear();
        this.varintReader.reset();
    }
}
