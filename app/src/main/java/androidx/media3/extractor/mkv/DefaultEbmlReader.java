package androidx.media3.extractor.mkv;

import androidx.media3.common.ParserException;
import androidx.media3.extractor.ExtractorInput;
import com.google.common.base.Preconditions;
import com.inmobi.media.core.config.models.AdConfig;
import java.io.IOException;
import java.util.ArrayDeque;
import org.checkerframework.checker.nullness.qual.RequiresNonNull;

/* JADX INFO: loaded from: classes2.dex */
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
    private EbmlProcessor processor;
    private final byte[] scratch;
    private final VarintReader varintReader;

    /* JADX INFO: renamed from: androidx.media3.extractor.mkv.DefaultEbmlReader$1, reason: invalid class name */
    static /* synthetic */ class AnonymousClass1 {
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

    @RequiresNonNull
    private long maybeResyncToNextLevel1Element(ExtractorInput r5) throws IOException {
        r5.resetPeekPosition();
    L3:
        r5.peekFully(this.scratch, 0, 4);
        int r3 = VarintReader.parseUnsignedVarintLength(this.scratch[0]);
        if (r3 == (-1)) goto L10;
        if (r3 > 4) goto L10;
        int r4 = (int) VarintReader.assembleVarint(this.scratch, r3, false);
        if (this.processor.isLevel1Element(r4) == false) goto L10;
        r5.skipFully(r3);
        return r4;
    L10:
        r5.skipFully(1);
        goto L3
    }

    private double readFloat(ExtractorInput r3, int r4) throws IOException {
        long r5 = readInteger(r3, r4);
        if (r4 != 4) goto L7;
        return Float.intBitsToFloat((int) r5);
    L7:
        return Double.longBitsToDouble(r5);
    }

    private long readInteger(ExtractorInput r7, int r8) throws IOException {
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

    private static String readString(ExtractorInput r3, int r4) throws IOException {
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

    @Override // androidx.media3.extractor.mkv.EbmlReader
    public void init(EbmlProcessor r3) {
        this.processor = r3;
    }

    @Override // androidx.media3.extractor.mkv.EbmlReader
    public boolean read(ExtractorInput r13) throws IOException {
        Preconditions.t(this.processor);
    L3:
        MasterElement r3 = this.masterElementsStack.peek();
        if (r3 == null) goto L10;
        if (r13.getPosition() < MasterElement.access$000(r3)) goto L10;
        this.processor.endMasterElement(MasterElement.access$100(this.masterElementsStack.pop()));
        return true;
    L10:
        if (this.elementState != 0) goto L19;
        long r4 = this.varintReader.readUnsignedVarint(r13, true, false, 4);
        if (r4 != (-2)) goto L15;
        r4 = maybeResyncToNextLevel1Element(r13);
    L15:
        if (r4 == (-1)) goto L16;
        this.elementId = (int) r4;
        this.elementState = 1;
        goto L19
    L16:
        return false;
    L19:
        if (this.elementState != 1) goto L21;
        this.elementContentSize = this.varintReader.readUnsignedVarint(r13, false, true, 8);
        this.elementState = 2;
    L21:
        int r5 = this.processor.getElementType(this.elementId);
        if (r5 != 0) goto L23;
        r13.skipFully((int) this.elementContentSize);
        this.elementState = 0;
        goto L3
    L23:
        AnonymousClass1 r6 = null;
        if (r5 != 1) goto L26;
        long r7 = r13.getPosition();
        this.masterElementsStack.push(new MasterElement(this.elementId, this.elementContentSize + r7, r6));
        this.processor.startMasterElement(this.elementId, r7, this.elementContentSize);
        this.elementState = 0;
        return true;
    L26:
        if (r5 != 2) goto L28;
        long r8 = this.elementContentSize;
        if (r8 > 8) goto L56;
        this.processor.integerElement(this.elementId, readInteger(r13, (int) r8));
        this.elementState = 0;
        return true;
    L56:
        throw ParserException.createForMalformedContainer("Invalid integer size: " + this.elementContentSize, null);
    L28:
        if (r5 == 3) goto L45;
        if (r5 != 4) goto L31;
        this.processor.binaryElement(this.elementId, (int) this.elementContentSize, r13);
        this.elementState = 0;
        return true;
    L31:
        if (r5 != 5) goto L42;
        long r9 = this.elementContentSize;
        if (r9 != 4) goto L35;
    L39:
        this.processor.floatElement(this.elementId, readFloat(r13, (int) r9));
        this.elementState = 0;
        return true;
    L35:
        if (r9 == 8) goto L39;
        throw ParserException.createForMalformedContainer("Invalid float size: " + this.elementContentSize, null);
    L42:
        throw ParserException.createForMalformedContainer("Invalid element type " + r5, null);
    L45:
        long r10 = this.elementContentSize;
        if (r10 > 2147483647L) goto L50;
        this.processor.stringElement(this.elementId, readString(r13, (int) r10));
        this.elementState = 0;
        return true;
    L50:
        throw ParserException.createForMalformedContainer("String element size: " + this.elementContentSize, null);
    }

    @Override // androidx.media3.extractor.mkv.EbmlReader
    public void reset() {
        this.elementState = 0;
        this.masterElementsStack.clear();
        this.varintReader.reset();
    }
}
