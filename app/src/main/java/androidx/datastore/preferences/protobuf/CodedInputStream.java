package androidx.datastore.preferences.protobuf;

import com.inmobi.media.core.config.models.AdConfig;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.nio.ByteBuffer;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public abstract class CodedInputStream {
    private static final int DEFAULT_BUFFER_SIZE = 4096;
    private static final int DEFAULT_SIZE_LIMIT = Integer.MAX_VALUE;
    private static volatile int defaultRecursionLimit = 100;
    int recursionDepth;
    int recursionLimit;
    private boolean shouldDiscardUnknownFields;
    int sizeLimit;
    CodedInputStreamReader wrapper;

    /* JADX INFO: renamed from: androidx.datastore.preferences.protobuf.CodedInputStream$1, reason: invalid class name */
    static /* synthetic */ class AnonymousClass1 {
    }

    private static final class ArrayDecoder extends CodedInputStream {
        private final byte[] buffer;
        private int bufferSizeAfterLimit;
        private int currentLimit;
        private boolean enableAliasing;
        private final boolean immutable;
        private int lastTag;
        private int limit;
        private int pos;
        private int startPos;

        /* synthetic */ ArrayDecoder(byte[] r3, int r4, int r5, boolean r6, AnonymousClass1 r7) {
            this(r3, r4, r5, r6);
        }

        private void recomputeBufferSizeAfterLimit() {
            int r3 = this.limit + this.bufferSizeAfterLimit;
            this.limit = r3;
            int r4 = r3 - this.startPos;
            int r5 = this.currentLimit;
            if (r4 <= r5) goto L6;
            int r6 = r4 - r5;
            this.bufferSizeAfterLimit = r6;
            this.limit = r3 - r6;
            return;
        L6:
            this.bufferSizeAfterLimit = 0;
        }

        private void skipRawVarint() throws IOException {
            if ((this.limit - this.pos) < 10) goto L6;
            skipRawVarintFastPath();
            return;
        L6:
            skipRawVarintSlowPath();
        }

        private void skipRawVarintFastPath() throws IOException {
            int r3 = 0;
        L4:
            if (r3 >= 10) goto L10;
            byte[] r4 = this.buffer;
            int r5 = this.pos;
            this.pos = r5 + 1;
            if (r4[r5] >= 0) goto L7;
            r3 = r3 + 1;
            goto L4
        L7:
            return;
        L10:
            throw InvalidProtocolBufferException.malformedVarint();
        }

        private void skipRawVarintSlowPath() throws IOException {
            int r3 = 0;
        L4:
            if (r3 >= 10) goto L10;
            if (readRawByte() >= 0) goto L7;
            r3 = r3 + 1;
            goto L4
        L7:
            return;
        L10:
            throw InvalidProtocolBufferException.malformedVarint();
        }

        @Override // androidx.datastore.preferences.protobuf.CodedInputStream
        public void checkLastTagWas(int r3) throws InvalidProtocolBufferException {
            if (this.lastTag != r3) goto L6;
            return;
        L6:
            throw InvalidProtocolBufferException.invalidEndTag();
        }

        @Override // androidx.datastore.preferences.protobuf.CodedInputStream
        public void enableAliasing(boolean r3) {
            this.enableAliasing = r3;
        }

        @Override // androidx.datastore.preferences.protobuf.CodedInputStream
        public int getBytesUntilLimit() {
            int r3 = this.currentLimit;
            if (r3 != Integer.MAX_VALUE) goto L7;
            return -1;
        L7:
            return r3 - getTotalBytesRead();
        }

        @Override // androidx.datastore.preferences.protobuf.CodedInputStream
        public int getLastTag() {
            return this.lastTag;
        }

        @Override // androidx.datastore.preferences.protobuf.CodedInputStream
        public int getTotalBytesRead() {
            return this.pos - this.startPos;
        }

        @Override // androidx.datastore.preferences.protobuf.CodedInputStream
        public boolean isAtEnd() throws IOException {
            if (this.pos != this.limit) goto L6;
            return true;
        L6:
            return false;
        }

        @Override // androidx.datastore.preferences.protobuf.CodedInputStream
        public void popLimit(int r3) {
            this.currentLimit = r3;
            recomputeBufferSizeAfterLimit();
        }

        @Override // androidx.datastore.preferences.protobuf.CodedInputStream
        public int pushLimit(int r3) throws InvalidProtocolBufferException {
            if (r3 < 0) goto L14;
            int r4 = r3 + getTotalBytesRead();
            if (r4 < 0) goto L12;
            int r5 = this.currentLimit;
            if (r4 > r5) goto L10;
            this.currentLimit = r4;
            recomputeBufferSizeAfterLimit();
            return r5;
        L10:
            throw InvalidProtocolBufferException.truncatedMessage();
        L12:
            throw InvalidProtocolBufferException.parseFailure();
        L14:
            throw InvalidProtocolBufferException.negativeSize();
        }

        @Override // androidx.datastore.preferences.protobuf.CodedInputStream
        public boolean readBool() throws IOException {
            if (readRawVarint64() == 0) goto L6;
            return true;
        L6:
            return false;
        }

        @Override // androidx.datastore.preferences.protobuf.CodedInputStream
        public byte[] readByteArray() throws IOException {
            return readRawBytes(readRawVarint32());
        }

        @Override // androidx.datastore.preferences.protobuf.CodedInputStream
        public ByteBuffer readByteBuffer() throws IOException {
            int r3 = readRawVarint32();
            if (r3 <= 0) goto L14;
            int r4 = this.limit;
            int r5 = this.pos;
            if (r3 > (r4 - r5)) goto L14;
            if (this.immutable == false) goto L9;
        L11:
            ByteBuffer r6 = ByteBuffer.wrap(Arrays.copyOfRange(this.buffer, r5, r5 + r3));
        L12:
            this.pos += r3;
            return r6;
        L9:
            if (this.enableAliasing == false) goto L11;
            r6 = ByteBuffer.wrap(this.buffer, r5, r3).slice();
        L14:
            if (r3 == 0) goto L16;
            if (r3 >= 0) goto L21;
            throw InvalidProtocolBufferException.negativeSize();
        L21:
            throw InvalidProtocolBufferException.truncatedMessage();
        L16:
            return Internal.EMPTY_BYTE_BUFFER;
        }

        @Override // androidx.datastore.preferences.protobuf.CodedInputStream
        public ByteString readBytes() throws IOException {
            int r3 = readRawVarint32();
            if (r3 <= 0) goto L14;
            int r4 = this.limit;
            int r5 = this.pos;
            if (r3 > (r4 - r5)) goto L14;
            if (this.immutable == true) goto L9;
        L11:
            ByteString r6 = ByteString.copyFrom(this.buffer, r5, r3);
        L12:
            this.pos += r3;
            return r6;
        L9:
            if (this.enableAliasing == false) goto L11;
            r6 = ByteString.wrap(this.buffer, r5, r3);
        L14:
            if (r3 != 0) goto L18;
            return ByteString.EMPTY;
        L18:
            return ByteString.wrap(readRawBytes(r3));
        }

        @Override // androidx.datastore.preferences.protobuf.CodedInputStream
        public double readDouble() throws IOException {
            return Double.longBitsToDouble(readRawLittleEndian64());
        }

        @Override // androidx.datastore.preferences.protobuf.CodedInputStream
        public int readEnum() throws IOException {
            return readRawVarint32();
        }

        @Override // androidx.datastore.preferences.protobuf.CodedInputStream
        public int readFixed32() throws IOException {
            return readRawLittleEndian32();
        }

        @Override // androidx.datastore.preferences.protobuf.CodedInputStream
        public long readFixed64() throws IOException {
            return readRawLittleEndian64();
        }

        @Override // androidx.datastore.preferences.protobuf.CodedInputStream
        public float readFloat() throws IOException {
            return Float.intBitsToFloat(readRawLittleEndian32());
        }

        @Override // androidx.datastore.preferences.protobuf.CodedInputStream
        public void readGroup(int r3, MessageLite.Builder r4, ExtensionRegistryLite r5) throws IOException {
            checkRecursionLimit();
            this.recursionDepth++;
            r4.mergeFrom(this, r5);
            checkLastTagWas(WireFormat.makeTag(r3, 4));
            this.recursionDepth--;
        }

        @Override // androidx.datastore.preferences.protobuf.CodedInputStream
        public int readInt32() throws IOException {
            return readRawVarint32();
        }

        @Override // androidx.datastore.preferences.protobuf.CodedInputStream
        public long readInt64() throws IOException {
            return readRawVarint64();
        }

        @Override // androidx.datastore.preferences.protobuf.CodedInputStream
        public void readMessage(MessageLite.Builder r3, ExtensionRegistryLite r4) throws IOException {
            int r5 = readRawVarint32();
            checkRecursionLimit();
            int r6 = pushLimit(r5);
            this.recursionDepth++;
            r3.mergeFrom(this, r4);
            checkLastTagWas(0);
            this.recursionDepth--;
            if (getBytesUntilLimit() != 0) goto L7;
            popLimit(r6);
            return;
        L7:
            throw InvalidProtocolBufferException.truncatedMessage();
        }

        @Override // androidx.datastore.preferences.protobuf.CodedInputStream
        public byte readRawByte() throws IOException {
            int r3 = this.pos;
            if (r3 == this.limit) goto L7;
            byte[] r4 = this.buffer;
            this.pos = r3 + 1;
            return r4[r3];
        L7:
            throw InvalidProtocolBufferException.truncatedMessage();
        }

        @Override // androidx.datastore.preferences.protobuf.CodedInputStream
        public byte[] readRawBytes(int r3) throws IOException {
            if (r3 <= 0) goto L7;
            int r4 = this.limit;
            int r5 = this.pos;
            if (r3 > (r4 - r5)) goto L7;
            int r6 = r3 + r5;
            this.pos = r6;
            return Arrays.copyOfRange(this.buffer, r5, r6);
        L7:
            if (r3 > 0) goto L14;
            if (r3 != 0) goto L12;
            return Internal.EMPTY_BYTE_ARRAY;
        L12:
            throw InvalidProtocolBufferException.negativeSize();
        L14:
            throw InvalidProtocolBufferException.truncatedMessage();
        }

        @Override // androidx.datastore.preferences.protobuf.CodedInputStream
        public int readRawLittleEndian32() throws IOException {
            int r3 = this.pos;
            if ((this.limit - r3) < 4) goto L7;
            byte[] r4 = this.buffer;
            this.pos = r3 + 4;
            int r5 = ((r4[r3] & AdConfig.NETWORK_LOAD_LIMIT_DISABLED) | ((r4[r3 + 1] & AdConfig.NETWORK_LOAD_LIMIT_DISABLED) << 8)) | ((r4[r3 + 2] & AdConfig.NETWORK_LOAD_LIMIT_DISABLED) << 16);
            return ((r4[r3 + 3] & AdConfig.NETWORK_LOAD_LIMIT_DISABLED) << 24) | r5;
        L7:
            throw InvalidProtocolBufferException.truncatedMessage();
        }

        @Override // androidx.datastore.preferences.protobuf.CodedInputStream
        public long readRawLittleEndian64() throws IOException {
            int r3 = this.pos;
            if ((this.limit - r3) < 8) goto L7;
            byte[] r4 = this.buffer;
            this.pos = r3 + 8;
            long r5 = ((((((((long) r4[r3]) & 255) | ((((long) r4[r3 + 1]) & 255) << 8)) | ((((long) r4[r3 + 2]) & 255) << 16)) | ((((long) r4[r3 + 3]) & 255) << 24)) | ((((long) r4[r3 + 4]) & 255) << 32)) | ((((long) r4[r3 + 5]) & 255) << 40)) | ((((long) r4[r3 + 6]) & 255) << 48);
            return ((((long) r4[r3 + 7]) & 255) << 56) | r5;
        L7:
            throw InvalidProtocolBufferException.truncatedMessage();
        }

        @Override // androidx.datastore.preferences.protobuf.CodedInputStream
        public int readRawVarint32() throws IOException {
            int r3 = this.pos;
            int r4 = this.limit;
            if (r4 == r3) goto L36;
            byte[] r5 = this.buffer;
            int r6 = r3 + 1;
            byte r7 = r5[r3];
            if (r7 < 0) goto L10;
            this.pos = r6;
            return r7;
        L10:
            if ((r4 - r6) < 9) goto L36;
            int r8 = r3 + 2;
            int r9 = (r5[r6] << 7) ^ r7;
            if (r9 >= 0) goto L15;
            int r10 = r9 ^ (-128);
        L40:
            this.pos = r8;
            return r10;
        L15:
            int r11 = r3 + 3;
            int r12 = (r5[r8] << 14) ^ r9;
            if (r12 < 0) goto L19;
            r10 = r12 ^ 16256;
        L18:
            r8 = r11;
            goto L40
        L19:
            int r13 = r3 + 4;
            int r14 = r12 ^ (r5[r11] << 21);
            if (r14 >= 0) goto L23;
            r10 = (-2080896) ^ r14;
        L22:
            r8 = r13;
            goto L40
        L23:
            r11 = r3 + 5;
            byte r15 = r5[r13];
            int r16 = (r14 ^ (r15 << 28)) ^ 266354560;
            if (r15 >= 0) goto L38;
            r13 = r3 + 6;
            if (r5[r11] >= 0) goto L39;
            r11 = r3 + 7;
            if (r5[r13] >= 0) goto L38;
            r13 = r3 + 8;
            if (r5[r11] >= 0) goto L39;
            r11 = r3 + 9;
            if (r5[r13] >= 0) goto L38;
            int r17 = r3 + 10;
            if (r5[r11] < 0) goto L36;
            r8 = r17;
            r10 = r16;
        L39:
            r10 = r16;
        L38:
            r10 = r16;
        L36:
            return (int) readRawVarint64SlowPath();
        }

        @Override // androidx.datastore.preferences.protobuf.CodedInputStream
        public long readRawVarint64() throws IOException {
            int r3 = this.pos;
            int r4 = this.limit;
            if (r4 == r3) goto L40;
            byte[] r5 = this.buffer;
            int r6 = r3 + 1;
            byte r7 = r5[r3];
            if (r7 < 0) goto L10;
            this.pos = r6;
            return r7;
        L10:
            if ((r4 - r6) < 9) goto L40;
            int r8 = r3 + 2;
            int r9 = (r5[r6] << 7) ^ r7;
            if (r9 >= 0) goto L15;
            long r10 = r9 ^ (-128);
        L43:
            this.pos = r8;
            return r10;
        L15:
            int r11 = r3 + 3;
            int r12 = (r5[r8] << 14) ^ r9;
            if (r12 < 0) goto L18;
            r10 = r12 ^ 16256;
            r8 = r11;
            goto L43
        L18:
            int r13 = r3 + 4;
            int r14 = r12 ^ (r5[r11] << 21);
            if (r14 >= 0) goto L21;
            long r15 = (-2080896) ^ r14;
            r8 = r13;
            r10 = r15;
            goto L43
        L21:
            long r16 = r14;
            r8 = r3 + 5;
            long r17 = r16 ^ (((long) r5[r13]) << 28);
            if (r17 < 0) goto L25;
            long r18 = 266354560;
        L24:
            r10 = r17 ^ r18;
            goto L43
        L25:
            int r19 = r3 + 6;
            long r20 = r17 ^ (((long) r5[r8]) << 35);
            if (r20 >= 0) goto L29;
            long r21 = -34093383808L;
        L28:
            r10 = r20 ^ r21;
            r8 = r19;
            goto L43
        L29:
            r8 = r3 + 7;
            r17 = r20 ^ (((long) r5[r19]) << 42);
            if (r17 < 0) goto L32;
            r18 = 4363953127296L;
            goto L24
        L32:
            r19 = r3 + 8;
            r20 = r17 ^ (((long) r5[r8]) << 49);
            if (r20 >= 0) goto L35;
            r21 = -558586000294016L;
            goto L28
        L35:
            r8 = r3 + 9;
            long r22 = (r20 ^ (((long) r5[r19]) << 56)) ^ 71499008037633920L;
            if (r22 >= 0) goto L42;
            int r23 = r3 + 10;
            if (r5[r8] < 0) goto L40;
            r8 = r23;
        L42:
            r10 = r22;
        L40:
            return readRawVarint64SlowPath();
        }

        @Override // androidx.datastore.preferences.protobuf.CodedInputStream
        long readRawVarint64SlowPath() throws IOException {
            long r3 = 0;
            int r4 = 0;
        L4:
            if (r4 >= 64) goto L10;
            byte r5 = readRawByte();
            r3 = r3 | (((long) (r5 & 127)) << r4);
            if ((r5 & 128) == 0) goto L7;
            r4 = r4 + 7;
            goto L4
        L7:
            return r3;
        L10:
            throw InvalidProtocolBufferException.malformedVarint();
        }

        @Override // androidx.datastore.preferences.protobuf.CodedInputStream
        public int readSFixed32() throws IOException {
            return readRawLittleEndian32();
        }

        @Override // androidx.datastore.preferences.protobuf.CodedInputStream
        public long readSFixed64() throws IOException {
            return readRawLittleEndian64();
        }

        @Override // androidx.datastore.preferences.protobuf.CodedInputStream
        public int readSInt32() throws IOException {
            return CodedInputStream.decodeZigZag32(readRawVarint32());
        }

        @Override // androidx.datastore.preferences.protobuf.CodedInputStream
        public long readSInt64() throws IOException {
            return CodedInputStream.decodeZigZag64(readRawVarint64());
        }

        @Override // androidx.datastore.preferences.protobuf.CodedInputStream
        public String readString() throws IOException {
            int r3 = readRawVarint32();
            if (r3 <= 0) goto L8;
            int r4 = this.limit;
            int r5 = this.pos;
            if (r3 > (r4 - r5)) goto L8;
            String r6 = new String(this.buffer, r5, r3, Internal.UTF_8);
            this.pos += r3;
            return r6;
        L8:
            if (r3 != 0) goto L11;
            return "";
        L11:
            if (r3 >= 0) goto L15;
            throw InvalidProtocolBufferException.negativeSize();
        L15:
            throw InvalidProtocolBufferException.truncatedMessage();
        }

        @Override // androidx.datastore.preferences.protobuf.CodedInputStream
        public String readStringRequireUtf8() throws IOException {
            int r3 = readRawVarint32();
            if (r3 <= 0) goto L8;
            int r4 = this.limit;
            int r5 = this.pos;
            if (r3 > (r4 - r5)) goto L8;
            String r6 = Utf8.decodeUtf8(this.buffer, r5, r3);
            this.pos += r3;
            return r6;
        L8:
            if (r3 != 0) goto L11;
            return "";
        L11:
            if (r3 > 0) goto L15;
            throw InvalidProtocolBufferException.negativeSize();
        L15:
            throw InvalidProtocolBufferException.truncatedMessage();
        }

        @Override // androidx.datastore.preferences.protobuf.CodedInputStream
        public int readTag() throws IOException {
            if (isAtEnd() == false) goto L6;
            this.lastTag = 0;
            return 0;
        L6:
            int r3 = readRawVarint32();
            this.lastTag = r3;
            if (WireFormat.getTagFieldNumber(r3) == 0) goto L11;
            return this.lastTag;
        L11:
            throw InvalidProtocolBufferException.invalidTag();
        }

        @Override // androidx.datastore.preferences.protobuf.CodedInputStream
        public int readUInt32() throws IOException {
            return readRawVarint32();
        }

        @Override // androidx.datastore.preferences.protobuf.CodedInputStream
        public long readUInt64() throws IOException {
            return readRawVarint64();
        }

        @Override // androidx.datastore.preferences.protobuf.CodedInputStream
        @Deprecated
        public void readUnknownGroup(int r3, MessageLite.Builder r4) throws IOException {
            readGroup(r3, r4, ExtensionRegistryLite.getEmptyRegistry());
        }

        @Override // androidx.datastore.preferences.protobuf.CodedInputStream
        public void resetSizeCounter() {
            this.startPos = this.pos;
        }

        @Override // androidx.datastore.preferences.protobuf.CodedInputStream
        public boolean skipField(int r5) throws IOException {
            int r3 = WireFormat.getTagWireType(r5);
            if (r3 == 0) goto L24;
            if (r3 != 1) goto L6;
            skipRawBytes(8);
            return true;
        L6:
            if (r3 != 2) goto L8;
            skipRawBytes(readRawVarint32());
            return true;
        L8:
            if (r3 == 3) goto L18;
            if (r3 != 4) goto L11;
            return false;
        L11:
            if (r3 != 5) goto L15;
            skipRawBytes(4);
            return true;
        L15:
            throw InvalidProtocolBufferException.invalidWireType();
        L18:
            skipMessage();
            checkLastTagWas(WireFormat.makeTag(WireFormat.getTagFieldNumber(r5), 4));
            return true;
        L24:
            skipRawVarint();
            return true;
        }

        @Override // androidx.datastore.preferences.protobuf.CodedInputStream
        public void skipRawBytes(int r3) throws IOException {
            if (r3 < 0) goto L7;
            int r4 = this.limit;
            int r5 = this.pos;
            if (r3 > (r4 - r5)) goto L7;
            this.pos = r5 + r3;
            return;
        L7:
            if (r3 >= 0) goto L11;
            throw InvalidProtocolBufferException.negativeSize();
        L11:
            throw InvalidProtocolBufferException.truncatedMessage();
        }

        private ArrayDecoder(byte[] r3, int r4, int r5, boolean r6) {
            super(null);
            this.currentLimit = Integer.MAX_VALUE;
            this.buffer = r3;
            this.limit = r5 + r4;
            this.pos = r4;
            this.startPos = r4;
            this.immutable = r6;
        }

        @Override // androidx.datastore.preferences.protobuf.CodedInputStream
        public <T extends MessageLite> T readGroup(int r3, Parser<T> r4, ExtensionRegistryLite r5) throws IOException {
            checkRecursionLimit();
            this.recursionDepth++;
            T r6 = r4.parsePartialFrom(this, r5);
            checkLastTagWas(WireFormat.makeTag(r3, 4));
            this.recursionDepth--;
            return r6;
        }

        @Override // androidx.datastore.preferences.protobuf.CodedInputStream
        public boolean skipField(int r5, CodedOutputStream r6) throws IOException {
            int r3 = WireFormat.getTagWireType(r5);
            if (r3 == 0) goto L24;
            if (r3 != 1) goto L6;
            long r4 = readRawLittleEndian64();
            r6.writeUInt32NoTag(r5);
            r6.writeFixed64NoTag(r4);
            return true;
        L6:
            if (r3 != 2) goto L8;
            ByteString r7 = readBytes();
            r6.writeUInt32NoTag(r5);
            r6.writeBytesNoTag(r7);
            return true;
        L8:
            if (r3 == 3) goto L18;
            if (r3 != 4) goto L11;
            return false;
        L11:
            if (r3 != 5) goto L15;
            int r8 = readRawLittleEndian32();
            r6.writeUInt32NoTag(r5);
            r6.writeFixed32NoTag(r8);
            return true;
        L15:
            throw InvalidProtocolBufferException.invalidWireType();
        L18:
            r6.writeUInt32NoTag(r5);
            skipMessage(r6);
            int r9 = WireFormat.makeTag(WireFormat.getTagFieldNumber(r5), 4);
            checkLastTagWas(r9);
            r6.writeUInt32NoTag(r9);
            return true;
        L24:
            long r10 = readInt64();
            r6.writeUInt32NoTag(r5);
            r6.writeUInt64NoTag(r10);
            return true;
        }

        @Override // androidx.datastore.preferences.protobuf.CodedInputStream
        public <T extends MessageLite> T readMessage(Parser<T> r3, ExtensionRegistryLite r4) throws IOException {
            int r5 = readRawVarint32();
            checkRecursionLimit();
            int r6 = pushLimit(r5);
            this.recursionDepth++;
            T r7 = r3.parsePartialFrom(this, r4);
            checkLastTagWas(0);
            this.recursionDepth--;
            if (getBytesUntilLimit() != 0) goto L7;
            popLimit(r6);
            return r7;
        L7:
            throw InvalidProtocolBufferException.truncatedMessage();
        }
    }

    private static final class IterableDirectByteBufferDecoder extends CodedInputStream {
        private int bufferSizeAfterCurrentLimit;
        private long currentAddress;
        private ByteBuffer currentByteBuffer;
        private long currentByteBufferLimit;
        private long currentByteBufferPos;
        private long currentByteBufferStartPos;
        private int currentLimit;
        private boolean enableAliasing;
        private final boolean immutable;
        private final Iterable<ByteBuffer> input;
        private final Iterator<ByteBuffer> iterator;
        private int lastTag;
        private int startOffset;
        private int totalBufferSize;
        private int totalBytesRead;

        /* synthetic */ IterableDirectByteBufferDecoder(Iterable r3, int r4, boolean r5, AnonymousClass1 r6) {
            this(r3, r4, r5);
        }

        private long currentRemaining() {
            return this.currentByteBufferLimit - this.currentByteBufferPos;
        }

        private void getNextByteBuffer() throws InvalidProtocolBufferException {
            if (this.iterator.hasNext() == false) goto L7;
            tryGetNextByteBuffer();
            return;
        L7:
            throw InvalidProtocolBufferException.truncatedMessage();
        }

        private void readRawBytesTo(byte[] r10, int r11, int r12) throws IOException {
            if (r12 >= 0) goto L4;
        L11:
            if (r12 > 0) goto L17;
            if (r12 != 0) goto L15;
            return;
        L15:
            throw InvalidProtocolBufferException.negativeSize();
        L17:
            throw InvalidProtocolBufferException.truncatedMessage();
        L4:
            if (r12 > remaining()) goto L11;
            int r3 = r12;
        L6:
            if (r3 <= 0) goto L21;
            if (currentRemaining() != 0) goto L10;
            getNextByteBuffer();
        L10:
            int r4 = Math.min(r3, (int) currentRemaining());
            long r7 = r4;
            UnsafeUtil.copyMemory(this.currentByteBufferPos, r10, (r12 - r3) + r11, r7);
            r3 = r3 - r4;
            this.currentByteBufferPos += r7;
            goto L6
        }

        private void recomputeBufferSizeAfterLimit() {
            int r3 = this.totalBufferSize + this.bufferSizeAfterCurrentLimit;
            this.totalBufferSize = r3;
            int r4 = r3 - this.startOffset;
            int r5 = this.currentLimit;
            if (r4 <= r5) goto L6;
            int r6 = r4 - r5;
            this.bufferSizeAfterCurrentLimit = r6;
            this.totalBufferSize = r3 - r6;
            return;
        L6:
            this.bufferSizeAfterCurrentLimit = 0;
        }

        private int remaining() {
            return (int) ((((long) (this.totalBufferSize - this.totalBytesRead)) - this.currentByteBufferPos) + this.currentByteBufferStartPos);
        }

        private void skipRawVarint() throws IOException {
            int r3 = 0;
        L4:
            if (r3 >= 10) goto L10;
            if (readRawByte() >= 0) goto L7;
            r3 = r3 + 1;
            goto L4
        L7:
            return;
        L10:
            throw InvalidProtocolBufferException.malformedVarint();
        }

        private ByteBuffer slice(int r4, int r5) throws IOException {
            int r3 = this.currentByteBuffer.position();
            int r6 = this.currentByteBuffer.limit();
            ByteBuffer r7 = this.currentByteBuffer;
            r7.position(r4);     // Catch: Throwable -> L6 IllegalArgumentException -> L8
            r7.limit(r5);     // Catch: Throwable -> L6 IllegalArgumentException -> L8
            ByteBuffer r8 = this.currentByteBuffer.slice();     // Catch: Throwable -> L6 IllegalArgumentException -> L8
            r7.position(r3);
            r7.limit(r6);
            return r8;
        L6:
            th = move-exception;
            r7.position(r3);
            r7.limit(r6);
            throw th;
        L9:
            throw InvalidProtocolBufferException.truncatedMessage();     // Catch: Throwable -> L6
        }

        private void tryGetNextByteBuffer() {
            ByteBuffer r3 = this.iterator.next();
            this.currentByteBuffer = r3;
            this.totalBytesRead += (int) (this.currentByteBufferPos - this.currentByteBufferStartPos);
            long r4 = r3.position();
            this.currentByteBufferPos = r4;
            this.currentByteBufferStartPos = r4;
            this.currentByteBufferLimit = this.currentByteBuffer.limit();
            long r5 = UnsafeUtil.addressOffset(this.currentByteBuffer);
            this.currentAddress = r5;
            this.currentByteBufferPos += r5;
            this.currentByteBufferStartPos += r5;
            this.currentByteBufferLimit += r5;
        }

        @Override // androidx.datastore.preferences.protobuf.CodedInputStream
        public void checkLastTagWas(int r3) throws InvalidProtocolBufferException {
            if (this.lastTag != r3) goto L6;
            return;
        L6:
            throw InvalidProtocolBufferException.invalidEndTag();
        }

        @Override // androidx.datastore.preferences.protobuf.CodedInputStream
        public void enableAliasing(boolean r3) {
            this.enableAliasing = r3;
        }

        @Override // androidx.datastore.preferences.protobuf.CodedInputStream
        public int getBytesUntilLimit() {
            int r3 = this.currentLimit;
            if (r3 != Integer.MAX_VALUE) goto L7;
            return -1;
        L7:
            return r3 - getTotalBytesRead();
        }

        @Override // androidx.datastore.preferences.protobuf.CodedInputStream
        public int getLastTag() {
            return this.lastTag;
        }

        @Override // androidx.datastore.preferences.protobuf.CodedInputStream
        public int getTotalBytesRead() {
            return (int) ((((long) (this.totalBytesRead - this.startOffset)) + this.currentByteBufferPos) - this.currentByteBufferStartPos);
        }

        @Override // androidx.datastore.preferences.protobuf.CodedInputStream
        public boolean isAtEnd() throws IOException {
            if (((((long) this.totalBytesRead) + this.currentByteBufferPos) - this.currentByteBufferStartPos) != this.totalBufferSize) goto L6;
            return true;
        L6:
            return false;
        }

        @Override // androidx.datastore.preferences.protobuf.CodedInputStream
        public void popLimit(int r3) {
            this.currentLimit = r3;
            recomputeBufferSizeAfterLimit();
        }

        @Override // androidx.datastore.preferences.protobuf.CodedInputStream
        public int pushLimit(int r3) throws InvalidProtocolBufferException {
            if (r3 < 0) goto L10;
            int r4 = r3 + getTotalBytesRead();
            int r5 = this.currentLimit;
            if (r4 > r5) goto L8;
            this.currentLimit = r4;
            recomputeBufferSizeAfterLimit();
            return r5;
        L8:
            throw InvalidProtocolBufferException.truncatedMessage();
        L10:
            throw InvalidProtocolBufferException.negativeSize();
        }

        @Override // androidx.datastore.preferences.protobuf.CodedInputStream
        public boolean readBool() throws IOException {
            if (readRawVarint64() == 0) goto L6;
            return true;
        L6:
            return false;
        }

        @Override // androidx.datastore.preferences.protobuf.CodedInputStream
        public byte[] readByteArray() throws IOException {
            return readRawBytes(readRawVarint32());
        }

        @Override // androidx.datastore.preferences.protobuf.CodedInputStream
        public ByteBuffer readByteBuffer() throws IOException {
            int r3 = readRawVarint32();
            if (r3 <= 0) goto L14;
            long r6 = r3;
            if (r6 > currentRemaining()) goto L14;
            if (this.immutable == false) goto L9;
        L12:
            byte[] r4 = new byte[r3];
            UnsafeUtil.copyMemory(this.currentByteBufferPos, r4, 0, r6);
            this.currentByteBufferPos += r6;
            return ByteBuffer.wrap(r4);
        L9:
            if (this.enableAliasing == false) goto L12;
            long r5 = this.currentByteBufferPos + r6;
            this.currentByteBufferPos = r5;
            long r7 = this.currentAddress;
            return slice((int) ((r5 - r7) - r6), (int) (r5 - r7));
        L14:
            if (r3 > 0) goto L16;
        L19:
            if (r3 == 0) goto L21;
            if (r3 >= 0) goto L26;
            throw InvalidProtocolBufferException.negativeSize();
        L26:
            throw InvalidProtocolBufferException.truncatedMessage();
        L21:
            return Internal.EMPTY_BYTE_BUFFER;
        L16:
            if (r3 > remaining()) goto L19;
            byte[] r8 = new byte[r3];
            readRawBytesTo(r8, 0, r3);
            return ByteBuffer.wrap(r8);
        }

        @Override // androidx.datastore.preferences.protobuf.CodedInputStream
        public ByteString readBytes() throws IOException {
            int r3 = readRawVarint32();
            if (r3 <= 0) goto L14;
            long r6 = r3;
            long r4 = this.currentByteBufferLimit;
            long r5 = this.currentByteBufferPos;
            if (r6 > (r4 - r5)) goto L14;
            if (this.immutable == true) goto L9;
        L12:
            byte[] r7 = new byte[r3];
            UnsafeUtil.copyMemory(r5, r7, 0, r6);
            this.currentByteBufferPos += r6;
            return ByteString.wrap(r7);
        L9:
            if (this.enableAliasing == false) goto L12;
            int r8 = (int) (r5 - this.currentAddress);
            ByteString r9 = ByteString.wrap(slice(r8, r3 + r8));
            this.currentByteBufferPos += r6;
            return r9;
        L14:
            if (r3 > 0) goto L16;
        L31:
            if (r3 == 0) goto L33;
            if (r3 >= 0) goto L38;
            throw InvalidProtocolBufferException.negativeSize();
        L38:
            throw InvalidProtocolBufferException.truncatedMessage();
        L33:
            return ByteString.EMPTY;
        L16:
            if (r3 > remaining()) goto L31;
            if (this.immutable == true) goto L20;
        L29:
            byte[] r10 = new byte[r3];
            readRawBytesTo(r10, 0, r3);
            return ByteString.wrap(r10);
        L20:
            if (this.enableAliasing == false) goto L29;
            ArrayList r11 = new ArrayList();
        L22:
            if (r3 <= 0) goto L28;
            if (currentRemaining() != 0) goto L26;
            getNextByteBuffer();
        L26:
            int r12 = Math.min(r3, (int) currentRemaining());
            int r13 = (int) (this.currentByteBufferPos - this.currentAddress);
            r11.add(ByteString.wrap(slice(r13, r13 + r12)));
            r3 = r3 - r12;
            this.currentByteBufferPos += (long) r12;
            goto L22
        L28:
            return ByteString.copyFrom(r11);
        }

        @Override // androidx.datastore.preferences.protobuf.CodedInputStream
        public double readDouble() throws IOException {
            return Double.longBitsToDouble(readRawLittleEndian64());
        }

        @Override // androidx.datastore.preferences.protobuf.CodedInputStream
        public int readEnum() throws IOException {
            return readRawVarint32();
        }

        @Override // androidx.datastore.preferences.protobuf.CodedInputStream
        public int readFixed32() throws IOException {
            return readRawLittleEndian32();
        }

        @Override // androidx.datastore.preferences.protobuf.CodedInputStream
        public long readFixed64() throws IOException {
            return readRawLittleEndian64();
        }

        @Override // androidx.datastore.preferences.protobuf.CodedInputStream
        public float readFloat() throws IOException {
            return Float.intBitsToFloat(readRawLittleEndian32());
        }

        @Override // androidx.datastore.preferences.protobuf.CodedInputStream
        public void readGroup(int r3, MessageLite.Builder r4, ExtensionRegistryLite r5) throws IOException {
            checkRecursionLimit();
            this.recursionDepth++;
            r4.mergeFrom(this, r5);
            checkLastTagWas(WireFormat.makeTag(r3, 4));
            this.recursionDepth--;
        }

        @Override // androidx.datastore.preferences.protobuf.CodedInputStream
        public int readInt32() throws IOException {
            return readRawVarint32();
        }

        @Override // androidx.datastore.preferences.protobuf.CodedInputStream
        public long readInt64() throws IOException {
            return readRawVarint64();
        }

        @Override // androidx.datastore.preferences.protobuf.CodedInputStream
        public void readMessage(MessageLite.Builder r3, ExtensionRegistryLite r4) throws IOException {
            int r5 = readRawVarint32();
            checkRecursionLimit();
            int r6 = pushLimit(r5);
            this.recursionDepth++;
            r3.mergeFrom(this, r4);
            checkLastTagWas(0);
            this.recursionDepth--;
            if (getBytesUntilLimit() != 0) goto L7;
            popLimit(r6);
            return;
        L7:
            throw InvalidProtocolBufferException.truncatedMessage();
        }

        @Override // androidx.datastore.preferences.protobuf.CodedInputStream
        public byte readRawByte() throws IOException {
            if (currentRemaining() != 0) goto L5;
            getNextByteBuffer();
        L5:
            long r3 = this.currentByteBufferPos;
            this.currentByteBufferPos = 1 + r3;
            return UnsafeUtil.getByte(r3);
        }

        @Override // androidx.datastore.preferences.protobuf.CodedInputStream
        public byte[] readRawBytes(int r8) throws IOException {
            if (r8 < 0) goto L7;
            long r5 = r8;
            if (r5 > currentRemaining()) goto L7;
            byte[] r3 = new byte[r8];
            UnsafeUtil.copyMemory(this.currentByteBufferPos, r3, 0, r5);
            this.currentByteBufferPos += r5;
            return r3;
        L7:
            if (r8 >= 0) goto L9;
        L12:
            if (r8 > 0) goto L19;
            if (r8 != 0) goto L17;
            return Internal.EMPTY_BYTE_ARRAY;
        L17:
            throw InvalidProtocolBufferException.negativeSize();
        L19:
            throw InvalidProtocolBufferException.truncatedMessage();
        L9:
            if (r8 > remaining()) goto L12;
            byte[] r4 = new byte[r8];
            readRawBytesTo(r4, 0, r8);
            return r4;
        }

        @Override // androidx.datastore.preferences.protobuf.CodedInputStream
        public int readRawLittleEndian32() throws IOException {
            if (currentRemaining() < 4) goto L7;
            long r3 = this.currentByteBufferPos;
            this.currentByteBufferPos = 4 + r3;
            int r4 = ((UnsafeUtil.getByte(r3) & AdConfig.NETWORK_LOAD_LIMIT_DISABLED) | ((UnsafeUtil.getByte(1 + r3) & AdConfig.NETWORK_LOAD_LIMIT_DISABLED) << 8)) | ((UnsafeUtil.getByte(2 + r3) & AdConfig.NETWORK_LOAD_LIMIT_DISABLED) << 16);
            return ((UnsafeUtil.getByte(r3 + 3) & AdConfig.NETWORK_LOAD_LIMIT_DISABLED) << 24) | r4;
        L7:
            return (((readRawByte() & AdConfig.NETWORK_LOAD_LIMIT_DISABLED) | ((readRawByte() & AdConfig.NETWORK_LOAD_LIMIT_DISABLED) << 8)) | ((readRawByte() & AdConfig.NETWORK_LOAD_LIMIT_DISABLED) << 16)) | ((readRawByte() & AdConfig.NETWORK_LOAD_LIMIT_DISABLED) << 24);
        }

        @Override // androidx.datastore.preferences.protobuf.CodedInputStream
        public long readRawLittleEndian64() throws IOException {
            if (currentRemaining() < 8) goto L7;
            long r13 = this.currentByteBufferPos;
            this.currentByteBufferPos = 8 + r13;
            long r3 = ((long) UnsafeUtil.getByte(r13)) & 255;
            byte r4 = UnsafeUtil.getByte(1 + r13);
            char r15 = '8';
            long r5 = (((((r3 | ((((long) r4) & 255) << 8)) | ((((long) UnsafeUtil.getByte(2 + r13)) & 255) << 16)) | ((((long) UnsafeUtil.getByte(3 + r13)) & 255) << 24)) | ((((long) UnsafeUtil.getByte(4 + r13)) & 255) << 32)) | ((((long) UnsafeUtil.getByte(5 + r13)) & 255) << 40)) | ((((long) UnsafeUtil.getByte(6 + r13)) & 255) << 48);
            byte r6 = UnsafeUtil.getByte(r13 + 7);
        L6:
            return r5 | ((((long) r6) & 255) << r15);
        L7:
            r15 = '8';
            r5 = ((((((((long) readRawByte()) & 255) | ((((long) readRawByte()) & 255) << 8)) | ((((long) readRawByte()) & 255) << 16)) | ((((long) readRawByte()) & 255) << 24)) | ((((long) readRawByte()) & 255) << 32)) | ((((long) readRawByte()) & 255) << 40)) | ((((long) readRawByte()) & 255) << 48);
            r6 = readRawByte();
            goto L6
        }

        @Override // androidx.datastore.preferences.protobuf.CodedInputStream
        public int readRawVarint32() throws IOException {
            long r3 = this.currentByteBufferPos;
            if (this.currentByteBufferLimit == r3) goto L36;
            long r4 = r3 + 1;
            byte r6 = UnsafeUtil.getByte(r3);
            if (r6 < 0) goto L10;
            this.currentByteBufferPos++;
            return r6;
        L10:
            if ((this.currentByteBufferLimit - this.currentByteBufferPos) < 10) goto L36;
            long r5 = 2 + r3;
            int r7 = (UnsafeUtil.getByte(r4) << 7) ^ r6;
            if (r7 >= 0) goto L15;
            int r8 = r7 ^ (-128);
        L40:
            this.currentByteBufferPos = r5;
            return r8;
        L15:
            long r9 = 3 + r3;
            int r10 = (UnsafeUtil.getByte(r5) << 14) ^ r7;
            if (r10 < 0) goto L19;
            r8 = r10 ^ 16256;
        L18:
            r5 = r9;
            goto L40
        L19:
            long r11 = 4 + r3;
            int r12 = r10 ^ (UnsafeUtil.getByte(r9) << 21);
            if (r12 >= 0) goto L23;
            r8 = (-2080896) ^ r12;
        L22:
            r5 = r11;
            goto L40
        L23:
            r9 = 5 + r3;
            byte r13 = UnsafeUtil.getByte(r11);
            int r14 = (r12 ^ (r13 << 28)) ^ 266354560;
            if (r13 >= 0) goto L38;
            r11 = 6 + r3;
            if (UnsafeUtil.getByte(r9) >= 0) goto L39;
            r9 = 7 + r3;
            if (UnsafeUtil.getByte(r11) >= 0) goto L38;
            r11 = 8 + r3;
            if (UnsafeUtil.getByte(r9) >= 0) goto L39;
            r9 = 9 + r3;
            if (UnsafeUtil.getByte(r11) >= 0) goto L38;
            long r15 = r3 + 10;
            if (UnsafeUtil.getByte(r9) < 0) goto L36;
            r8 = r14;
            r5 = r15;
        L39:
            r8 = r14;
        L38:
            r8 = r14;
        L36:
            return (int) readRawVarint64SlowPath();
        }

        @Override // androidx.datastore.preferences.protobuf.CodedInputStream
        public long readRawVarint64() throws IOException {
            long r3 = this.currentByteBufferPos;
            if (this.currentByteBufferLimit == r3) goto L41;
            long r4 = r3 + 1;
            byte r6 = UnsafeUtil.getByte(r3);
            if (r6 < 0) goto L10;
            this.currentByteBufferPos++;
            return r6;
        L10:
            if ((this.currentByteBufferLimit - this.currentByteBufferPos) < 10) goto L41;
            long r5 = 2 + r3;
            int r7 = (UnsafeUtil.getByte(r4) << 7) ^ r6;
            if (r7 >= 0) goto L15;
            long r8 = r7 ^ (-128);
        L44:
            this.currentByteBufferPos = r5;
            return r8;
        L15:
            long r9 = 3 + r3;
            int r10 = (UnsafeUtil.getByte(r5) << 14) ^ r7;
            if (r10 < 0) goto L18;
            r8 = r10 ^ 16256;
            r5 = r9;
            goto L44
        L18:
            long r11 = 4 + r3;
            int r12 = r10 ^ (UnsafeUtil.getByte(r9) << 21);
            if (r12 >= 0) goto L21;
            r8 = (-2080896) ^ r12;
            r5 = r11;
            goto L44
        L21:
            long r13 = 5 + r3;
            long r14 = (((long) UnsafeUtil.getByte(r11)) << 28) ^ r12;
            if (r14 < 0) goto L26;
            long r15 = 266354560;
        L24:
            r8 = r15 ^ r14;
        L25:
            r5 = r13;
            goto L44
        L26:
            long r16 = 6 + r3;
            long r17 = r14 ^ (((long) UnsafeUtil.getByte(r13)) << 35);
            if (r17 >= 0) goto L30;
            long r18 = -34093383808L;
        L29:
            r8 = r18 ^ r17;
            r5 = r16;
            goto L44
        L30:
            r13 = 7 + r3;
            r14 = r17 ^ (((long) UnsafeUtil.getByte(r16)) << 42);
            if (r14 < 0) goto L33;
            r15 = 4363953127296L;
            goto L24
        L33:
            r16 = 8 + r3;
            r17 = r14 ^ (((long) UnsafeUtil.getByte(r13)) << 49);
            if (r17 >= 0) goto L36;
            r18 = -558586000294016L;
            goto L29
        L36:
            r13 = 9 + r3;
            long r19 = (r17 ^ (((long) UnsafeUtil.getByte(r16)) << 56)) ^ 71499008037633920L;
            if (r19 >= 0) goto L43;
            long r20 = r3 + 10;
            if (UnsafeUtil.getByte(r13) < 0) goto L41;
            r5 = r20;
            r8 = r19;
            goto L44
        L43:
            r8 = r19;
        L41:
            return readRawVarint64SlowPath();
        }

        @Override // androidx.datastore.preferences.protobuf.CodedInputStream
        long readRawVarint64SlowPath() throws IOException {
            long r3 = 0;
            int r4 = 0;
        L4:
            if (r4 >= 64) goto L10;
            byte r5 = readRawByte();
            r3 = r3 | (((long) (r5 & 127)) << r4);
            if ((r5 & 128) == 0) goto L7;
            r4 = r4 + 7;
            goto L4
        L7:
            return r3;
        L10:
            throw InvalidProtocolBufferException.malformedVarint();
        }

        @Override // androidx.datastore.preferences.protobuf.CodedInputStream
        public int readSFixed32() throws IOException {
            return readRawLittleEndian32();
        }

        @Override // androidx.datastore.preferences.protobuf.CodedInputStream
        public long readSFixed64() throws IOException {
            return readRawLittleEndian64();
        }

        @Override // androidx.datastore.preferences.protobuf.CodedInputStream
        public int readSInt32() throws IOException {
            return CodedInputStream.decodeZigZag32(readRawVarint32());
        }

        @Override // androidx.datastore.preferences.protobuf.CodedInputStream
        public long readSInt64() throws IOException {
            return CodedInputStream.decodeZigZag64(readRawVarint64());
        }

        @Override // androidx.datastore.preferences.protobuf.CodedInputStream
        public String readString() throws IOException {
            int r3 = readRawVarint32();
            if (r3 <= 0) goto L8;
            long r6 = r3;
            long r4 = this.currentByteBufferLimit;
            long r5 = this.currentByteBufferPos;
            if (r6 > (r4 - r5)) goto L8;
            byte[] r7 = new byte[r3];
            UnsafeUtil.copyMemory(r5, r7, 0, r6);
            String r8 = new String(r7, Internal.UTF_8);
            this.currentByteBufferPos += r6;
            return r8;
        L8:
            if (r3 > 0) goto L10;
        L13:
            if (r3 != 0) goto L16;
            return "";
        L16:
            if (r3 >= 0) goto L20;
            throw InvalidProtocolBufferException.negativeSize();
        L20:
            throw InvalidProtocolBufferException.truncatedMessage();
        L10:
            if (r3 > remaining()) goto L13;
            byte[] r9 = new byte[r3];
            readRawBytesTo(r9, 0, r3);
            return new String(r9, Internal.UTF_8);
        }

        @Override // androidx.datastore.preferences.protobuf.CodedInputStream
        public String readStringRequireUtf8() throws IOException {
            int r3 = readRawVarint32();
            if (r3 <= 0) goto L8;
            long r4 = r3;
            long r5 = this.currentByteBufferLimit;
            long r6 = this.currentByteBufferPos;
            if (r4 > (r5 - r6)) goto L8;
            String r7 = Utf8.decodeUtf8(this.currentByteBuffer, (int) (r6 - this.currentByteBufferStartPos), r3);
            this.currentByteBufferPos += r4;
            return r7;
        L8:
            if (r3 >= 0) goto L10;
        L13:
            if (r3 != 0) goto L16;
            return "";
        L16:
            if (r3 > 0) goto L20;
            throw InvalidProtocolBufferException.negativeSize();
        L20:
            throw InvalidProtocolBufferException.truncatedMessage();
        L10:
            if (r3 > remaining()) goto L13;
            byte[] r8 = new byte[r3];
            readRawBytesTo(r8, 0, r3);
            return Utf8.decodeUtf8(r8, 0, r3);
        }

        @Override // androidx.datastore.preferences.protobuf.CodedInputStream
        public int readTag() throws IOException {
            if (isAtEnd() == false) goto L6;
            this.lastTag = 0;
            return 0;
        L6:
            int r3 = readRawVarint32();
            this.lastTag = r3;
            if (WireFormat.getTagFieldNumber(r3) == 0) goto L11;
            return this.lastTag;
        L11:
            throw InvalidProtocolBufferException.invalidTag();
        }

        @Override // androidx.datastore.preferences.protobuf.CodedInputStream
        public int readUInt32() throws IOException {
            return readRawVarint32();
        }

        @Override // androidx.datastore.preferences.protobuf.CodedInputStream
        public long readUInt64() throws IOException {
            return readRawVarint64();
        }

        @Override // androidx.datastore.preferences.protobuf.CodedInputStream
        @Deprecated
        public void readUnknownGroup(int r3, MessageLite.Builder r4) throws IOException {
            readGroup(r3, r4, ExtensionRegistryLite.getEmptyRegistry());
        }

        @Override // androidx.datastore.preferences.protobuf.CodedInputStream
        public void resetSizeCounter() {
            this.startOffset = (int) ((((long) this.totalBytesRead) + this.currentByteBufferPos) - this.currentByteBufferStartPos);
        }

        @Override // androidx.datastore.preferences.protobuf.CodedInputStream
        public boolean skipField(int r5) throws IOException {
            int r3 = WireFormat.getTagWireType(r5);
            if (r3 == 0) goto L24;
            if (r3 != 1) goto L6;
            skipRawBytes(8);
            return true;
        L6:
            if (r3 != 2) goto L8;
            skipRawBytes(readRawVarint32());
            return true;
        L8:
            if (r3 == 3) goto L18;
            if (r3 != 4) goto L11;
            return false;
        L11:
            if (r3 != 5) goto L15;
            skipRawBytes(4);
            return true;
        L15:
            throw InvalidProtocolBufferException.invalidWireType();
        L18:
            skipMessage();
            checkLastTagWas(WireFormat.makeTag(WireFormat.getTagFieldNumber(r5), 4));
            return true;
        L24:
            skipRawVarint();
            return true;
        }

        @Override // androidx.datastore.preferences.protobuf.CodedInputStream
        public void skipRawBytes(int r7) throws IOException {
            if (r7 >= 0) goto L4;
        L11:
            if (r7 >= 0) goto L15;
            throw InvalidProtocolBufferException.negativeSize();
        L15:
            throw InvalidProtocolBufferException.truncatedMessage();
        L4:
            if (r7 > ((((long) (this.totalBufferSize - this.totalBytesRead)) - this.currentByteBufferPos) + this.currentByteBufferStartPos)) goto L11;
        L5:
            if (r7 <= 0) goto L10;
            if (currentRemaining() != 0) goto L9;
            getNextByteBuffer();
        L9:
            int r3 = Math.min(r7, (int) currentRemaining());
            r7 = r7 - r3;
            this.currentByteBufferPos += (long) r3;
            goto L5
        }

        private IterableDirectByteBufferDecoder(Iterable<ByteBuffer> r3, int r4, boolean r5) {
            super(null);
            this.currentLimit = Integer.MAX_VALUE;
            this.totalBufferSize = r4;
            this.input = r3;
            this.iterator = r3.iterator();
            this.immutable = r5;
            this.totalBytesRead = 0;
            this.startOffset = 0;
            if (r4 != 0) goto L6;
            this.currentByteBuffer = Internal.EMPTY_BYTE_BUFFER;
            this.currentByteBufferPos = 0;
            this.currentByteBufferStartPos = 0;
            this.currentByteBufferLimit = 0;
            this.currentAddress = 0;
            return;
        L6:
            tryGetNextByteBuffer();
        }

        @Override // androidx.datastore.preferences.protobuf.CodedInputStream
        public <T extends MessageLite> T readGroup(int r3, Parser<T> r4, ExtensionRegistryLite r5) throws IOException {
            checkRecursionLimit();
            this.recursionDepth++;
            T r6 = r4.parsePartialFrom(this, r5);
            checkLastTagWas(WireFormat.makeTag(r3, 4));
            this.recursionDepth--;
            return r6;
        }

        @Override // androidx.datastore.preferences.protobuf.CodedInputStream
        public boolean skipField(int r5, CodedOutputStream r6) throws IOException {
            int r3 = WireFormat.getTagWireType(r5);
            if (r3 == 0) goto L24;
            if (r3 != 1) goto L6;
            long r4 = readRawLittleEndian64();
            r6.writeUInt32NoTag(r5);
            r6.writeFixed64NoTag(r4);
            return true;
        L6:
            if (r3 != 2) goto L8;
            ByteString r7 = readBytes();
            r6.writeUInt32NoTag(r5);
            r6.writeBytesNoTag(r7);
            return true;
        L8:
            if (r3 == 3) goto L18;
            if (r3 != 4) goto L11;
            return false;
        L11:
            if (r3 != 5) goto L15;
            int r8 = readRawLittleEndian32();
            r6.writeUInt32NoTag(r5);
            r6.writeFixed32NoTag(r8);
            return true;
        L15:
            throw InvalidProtocolBufferException.invalidWireType();
        L18:
            r6.writeUInt32NoTag(r5);
            skipMessage(r6);
            int r9 = WireFormat.makeTag(WireFormat.getTagFieldNumber(r5), 4);
            checkLastTagWas(r9);
            r6.writeUInt32NoTag(r9);
            return true;
        L24:
            long r10 = readInt64();
            r6.writeUInt32NoTag(r5);
            r6.writeUInt64NoTag(r10);
            return true;
        }

        @Override // androidx.datastore.preferences.protobuf.CodedInputStream
        public <T extends MessageLite> T readMessage(Parser<T> r3, ExtensionRegistryLite r4) throws IOException {
            int r5 = readRawVarint32();
            checkRecursionLimit();
            int r6 = pushLimit(r5);
            this.recursionDepth++;
            T r7 = r3.parsePartialFrom(this, r4);
            checkLastTagWas(0);
            this.recursionDepth--;
            if (getBytesUntilLimit() != 0) goto L7;
            popLimit(r6);
            return r7;
        L7:
            throw InvalidProtocolBufferException.truncatedMessage();
        }
    }

    private static final class StreamDecoder extends CodedInputStream {
        private final byte[] buffer;
        private int bufferSize;
        private int bufferSizeAfterLimit;
        private int currentLimit;
        private final InputStream input;
        private int lastTag;
        private int pos;
        private RefillCallback refillCallback;
        private int totalBytesRetired;

        private interface RefillCallback {
            void onRefill();
        }

        private class SkippedDataSink implements RefillCallback {
            private ByteArrayOutputStream byteArrayStream;
            private int lastPos;
            final /* synthetic */ StreamDecoder this$0;

            private SkippedDataSink(StreamDecoder r3) {
                this.this$0 = r3;
                this.lastPos = StreamDecoder.access$500(r3);
            }

            ByteBuffer getSkippedData() {
                ByteArrayOutputStream r3 = this.byteArrayStream;
                if (r3 == null) goto L5;
                r3.write(StreamDecoder.access$600(this.this$0), this.lastPos, StreamDecoder.access$500(this.this$0));
                return ByteBuffer.wrap(this.byteArrayStream.toByteArray());
            L5:
                return ByteBuffer.wrap(StreamDecoder.access$600(this.this$0), this.lastPos, StreamDecoder.access$500(this.this$0) - this.lastPos);
            }

            @Override // androidx.datastore.preferences.protobuf.CodedInputStream.StreamDecoder.RefillCallback
            public void onRefill() {
                if (this.byteArrayStream != null) goto L5;
                this.byteArrayStream = new ByteArrayOutputStream();
            L5:
                this.byteArrayStream.write(StreamDecoder.access$600(this.this$0), this.lastPos, StreamDecoder.access$500(this.this$0) - this.lastPos);
                this.lastPos = 0;
            }
        }

        /* synthetic */ StreamDecoder(InputStream r3, int r4, AnonymousClass1 r5) {
            this(r3, r4);
        }

        static /* synthetic */ int access$500(StreamDecoder r3) {
            return r3.pos;
        }

        static /* synthetic */ byte[] access$600(StreamDecoder r3) {
            return r3.buffer;
        }

        private static int available(InputStream r3) throws IOException {
            return r3.available();
        L4:
            e = move-exception;
            e.setThrownFromInputStream();
            throw e;
        }

        private static int read(InputStream r3, byte[] r4, int r5, int r6) throws IOException {
            return r3.read(r4, r5, r6);
        L4:
            e = move-exception;
            e.setThrownFromInputStream();
            throw e;
        }

        private ByteString readBytesSlowPath(int r6) throws IOException {
            byte[] r3 = readRawBytesSlowPathOneChunk(r6);
            if (r3 != null) goto L5;
            int r4 = this.pos;
            int r5 = this.bufferSize;
            int r7 = r5 - r4;
            this.totalBytesRetired += r5;
            this.pos = 0;
            this.bufferSize = 0;
            List<byte[]> r8 = readRawBytesSlowPathRemainingChunks(r6 - r7);
            byte[] r9 = new byte[r6];
            System.arraycopy(this.buffer, r4, r9, 0, r7);
            Iterator<byte[]> r10 = r8.iterator();
        L8:
            if (r10.hasNext() == false) goto L11;
            byte[] r11 = r10.next();
            System.arraycopy(r11, 0, r9, r7, r11.length);
            r7 = r7 + r11.length;
            goto L8
        L11:
            return ByteString.wrap(r9);
        L5:
            return ByteString.copyFrom(r3);
        }

        private byte[] readRawBytesSlowPath(int r5, boolean r6) throws IOException {
            byte[] r3 = readRawBytesSlowPathOneChunk(r5);
            if (r3 == null) goto L8;
            if (r6 == true) goto L6;
            return r3;
        L6:
            return (byte[]) r3.clone();
        L8:
            int r7 = this.pos;
            int r4 = this.bufferSize;
            int r8 = r4 - r7;
            this.totalBytesRetired += r4;
            this.pos = 0;
            this.bufferSize = 0;
            List<byte[]> r9 = readRawBytesSlowPathRemainingChunks(r5 - r8);
            byte[] r10 = new byte[r5];
            System.arraycopy(this.buffer, r7, r10, 0, r8);
            Iterator<byte[]> r11 = r9.iterator();
        L10:
            if (r11.hasNext() == false) goto L12;
            byte[] r12 = r11.next();
            System.arraycopy(r12, 0, r10, r8, r12.length);
            r8 = r8 + r12.length;
            goto L10
        L12:
            return r10;
        }

        private byte[] readRawBytesSlowPathOneChunk(int r6) throws IOException {
            if (r6 == 0) goto L4;
            if (r6 < 0) goto L30;
            int r3 = this.totalBytesRetired;
            int r4 = this.pos;
            int r5 = (r3 + r4) + r6;
            if ((r5 - this.sizeLimit) > 0) goto L28;
            int r7 = this.currentLimit;
            if (r5 > r7) goto L25;
            int r8 = this.bufferSize - r4;
            int r9 = r6 - r8;
            if (r9 >= 4096) goto L13;
        L17:
            byte[] r10 = new byte[r6];
            System.arraycopy(this.buffer, this.pos, r10, 0, r8);
            this.totalBytesRetired += this.bufferSize;
            this.pos = 0;
            this.bufferSize = 0;
        L18:
            if (r8 >= r6) goto L24;
            int r11 = read(this.input, r10, r8, r6 - r8);
            if (r11 == (-1)) goto L23;
            this.totalBytesRetired += r11;
            r8 = r8 + r11;
            goto L18
        L23:
            throw InvalidProtocolBufferException.truncatedMessage();
        L24:
            return r10;
        L13:
            if (r9 <= available(this.input)) goto L17;
            return null;
        L25:
            skipRawBytes((r7 - r3) - r4);
            throw InvalidProtocolBufferException.truncatedMessage();
        L28:
            throw InvalidProtocolBufferException.sizeLimitExceeded();
        L30:
            throw InvalidProtocolBufferException.negativeSize();
        L4:
            return Internal.EMPTY_BYTE_ARRAY;
        }

        private List<byte[]> readRawBytesSlowPathRemainingChunks(int r7) throws IOException {
            ArrayList r3 = new ArrayList();
        L3:
            if (r7 <= 0) goto L12;
            int r4 = Math.min(r7, 4096);
            byte[] r5 = new byte[r4];
            int r6 = 0;
        L5:
            if (r6 >= r4) goto L11;
            int r8 = this.input.read(r5, r6, r4 - r6);
            if (r8 == (-1)) goto L10;
            this.totalBytesRetired += r8;
            r6 = r6 + r8;
            goto L5
        L10:
            throw InvalidProtocolBufferException.truncatedMessage();
        L11:
            r7 = r7 - r4;
            r3.add(r5);
            goto L3
        L12:
            return r3;
        }

        private void recomputeBufferSizeAfterLimit() {
            int r3 = this.bufferSize + this.bufferSizeAfterLimit;
            this.bufferSize = r3;
            int r4 = this.totalBytesRetired + r3;
            int r5 = this.currentLimit;
            if (r4 <= r5) goto L6;
            int r6 = r4 - r5;
            this.bufferSizeAfterLimit = r6;
            this.bufferSize = r3 - r6;
            return;
        L6:
            this.bufferSizeAfterLimit = 0;
        }

        private void refillBuffer(int r3) throws IOException {
            if (tryRefillBuffer(r3) == false) goto L5;
            return;
        L5:
            if (r3 <= ((this.sizeLimit - this.totalBytesRetired) - this.pos)) goto L9;
            throw InvalidProtocolBufferException.sizeLimitExceeded();
        L9:
            throw InvalidProtocolBufferException.truncatedMessage();
        }

        private static long skip(InputStream r3, long r4) throws IOException {
            return r3.skip(r4);
        L4:
            e = move-exception;
            e.setThrownFromInputStream();
            throw e;
        }

        private void skipRawBytesSlowPath(int r9) throws IOException {
            if (r9 < 0) goto L33;
            int r3 = this.totalBytesRetired;
            int r4 = this.pos;
            int r5 = (r3 + r4) + r9;
            int r6 = this.currentLimit;
            if (r5 > r6) goto L30;
            int r7 = 0;
            if (this.refillCallback != null) goto L23;
            this.totalBytesRetired = r3 + r4;
            int r8 = this.bufferSize - r4;
            this.bufferSize = 0;
            this.pos = 0;
            r7 = r8;
        L8:
            if (r7 >= r9) goto L22;
            long r10 = r9 - r7;
            long r11 = skip(this.input, r10);     // Catch: Throwable -> L19
            if (r11 < 0) goto L18;
            if (r11 > r10) goto L18;
            if (r11 == 0) goto L22;
            r7 = r7 + ((int) r11);     // Catch: Throwable -> L19
        L18:
            throw new IllegalStateException(this.input.getClass() + "#skip returned invalid result: " + r11 + "\nThe InputStream implementation is buggy.");     // Catch: Throwable -> L19
        L19:
            th = move-exception;
            this.totalBytesRetired += r7;
            recomputeBufferSizeAfterLimit();
            throw th;
        L22:
            this.totalBytesRetired += r7;
            recomputeBufferSizeAfterLimit();
        L23:
            if (r7 >= r9) goto L41;
            int r12 = this.bufferSize;
            int r13 = r12 - this.pos;
            this.pos = r12;
            refillBuffer(1);
        L25:
            int r14 = r9 - r13;
            int r15 = this.bufferSize;
            if (r14 <= r15) goto L28;
            r13 = r13 + r15;
            this.pos = r15;
            refillBuffer(1);
            goto L25
        L28:
            this.pos = r14;
            return;
        L41:
            return;
        L30:
            skipRawBytes((r6 - r3) - r4);
            throw InvalidProtocolBufferException.truncatedMessage();
        L33:
            throw InvalidProtocolBufferException.negativeSize();
        }

        private void skipRawVarint() throws IOException {
            if ((this.bufferSize - this.pos) < 10) goto L6;
            skipRawVarintFastPath();
            return;
        L6:
            skipRawVarintSlowPath();
        }

        private void skipRawVarintFastPath() throws IOException {
            int r3 = 0;
        L4:
            if (r3 >= 10) goto L10;
            byte[] r4 = this.buffer;
            int r5 = this.pos;
            this.pos = r5 + 1;
            if (r4[r5] >= 0) goto L7;
            r3 = r3 + 1;
            goto L4
        L7:
            return;
        L10:
            throw InvalidProtocolBufferException.malformedVarint();
        }

        private void skipRawVarintSlowPath() throws IOException {
            int r3 = 0;
        L4:
            if (r3 >= 10) goto L10;
            if (readRawByte() >= 0) goto L7;
            r3 = r3 + 1;
            goto L4
        L7:
            return;
        L10:
            throw InvalidProtocolBufferException.malformedVarint();
        }

        private boolean tryRefillBuffer(int r8) throws IOException {
            int r3 = this.pos;
            if ((r3 + r8) <= this.bufferSize) goto L36;
            int r4 = this.sizeLimit;
            int r5 = this.totalBytesRetired;
            if (r8 <= ((r4 - r5) - r3)) goto L8;
            return false;
        L8:
            if (((r5 + r3) + r8) <= this.currentLimit) goto L10;
            return false;
        L10:
            RefillCallback r6 = this.refillCallback;
            if (r6 == null) goto L13;
            r6.onRefill();
        L13:
            int r7 = this.pos;
            if (r7 <= 0) goto L19;
            int r9 = this.bufferSize;
            if (r9 <= r7) goto L18;
            byte[] r10 = this.buffer;
            System.arraycopy(r10, r7, r10, 0, r9 - r7);
        L18:
            this.totalBytesRetired += r7;
            this.bufferSize -= r7;
            this.pos = 0;
        L19:
            InputStream r11 = this.input;
            byte[] r12 = this.buffer;
            int r13 = this.bufferSize;
            int r14 = read(r11, r12, r13, Math.min(r12.length - r13, (this.sizeLimit - this.totalBytesRetired) - r13));
            if (r14 == 0) goto L34;
            if (r14 < (-1)) goto L34;
            if (r14 > this.buffer.length) goto L34;
            if (r14 <= 0) goto L32;
            this.bufferSize += r14;
            recomputeBufferSizeAfterLimit();
            if (this.bufferSize < r8) goto L31;
            return true;
        L31:
            return tryRefillBuffer(r8);
        L32:
            return false;
        L34:
            throw new IllegalStateException(this.input.getClass() + "#read(byte[]) returned invalid result: " + r14 + "\nThe InputStream implementation is buggy.");
        L36:
            throw new IllegalStateException("refillBuffer() called when " + r8 + " bytes were already available in buffer");
        }

        @Override // androidx.datastore.preferences.protobuf.CodedInputStream
        public void checkLastTagWas(int r3) throws InvalidProtocolBufferException {
            if (this.lastTag != r3) goto L6;
            return;
        L6:
            throw InvalidProtocolBufferException.invalidEndTag();
        }

        @Override // androidx.datastore.preferences.protobuf.CodedInputStream
        public void enableAliasing(boolean r3) {
        }

        @Override // androidx.datastore.preferences.protobuf.CodedInputStream
        public int getBytesUntilLimit() {
            int r3 = this.currentLimit;
            if (r3 != Integer.MAX_VALUE) goto L7;
            return -1;
        L7:
            return r3 - (this.totalBytesRetired + this.pos);
        }

        @Override // androidx.datastore.preferences.protobuf.CodedInputStream
        public int getLastTag() {
            return this.lastTag;
        }

        @Override // androidx.datastore.preferences.protobuf.CodedInputStream
        public int getTotalBytesRead() {
            return this.totalBytesRetired + this.pos;
        }

        @Override // androidx.datastore.preferences.protobuf.CodedInputStream
        public boolean isAtEnd() throws IOException {
            if (this.pos == this.bufferSize) goto L5;
            return false;
        L5:
            if (tryRefillBuffer(1) == true) goto L9;
            return true;
        L9:
            return false;
        }

        @Override // androidx.datastore.preferences.protobuf.CodedInputStream
        public void popLimit(int r3) {
            this.currentLimit = r3;
            recomputeBufferSizeAfterLimit();
        }

        @Override // androidx.datastore.preferences.protobuf.CodedInputStream
        public int pushLimit(int r3) throws InvalidProtocolBufferException {
            if (r3 < 0) goto L14;
            int r4 = r3 + (this.totalBytesRetired + this.pos);
            if (r4 < 0) goto L12;
            int r5 = this.currentLimit;
            if (r4 > r5) goto L10;
            this.currentLimit = r4;
            recomputeBufferSizeAfterLimit();
            return r5;
        L10:
            throw InvalidProtocolBufferException.truncatedMessage();
        L12:
            throw InvalidProtocolBufferException.parseFailure();
        L14:
            throw InvalidProtocolBufferException.negativeSize();
        }

        @Override // androidx.datastore.preferences.protobuf.CodedInputStream
        public boolean readBool() throws IOException {
            if (readRawVarint64() == 0) goto L6;
            return true;
        L6:
            return false;
        }

        @Override // androidx.datastore.preferences.protobuf.CodedInputStream
        public byte[] readByteArray() throws IOException {
            int r3 = readRawVarint32();
            int r4 = this.bufferSize;
            int r5 = this.pos;
            if (r3 > (r4 - r5)) goto L7;
            if (r3 <= 0) goto L7;
            byte[] r6 = Arrays.copyOfRange(this.buffer, r5, r5 + r3);
            this.pos += r3;
            return r6;
        L7:
            if (r3 < 0) goto L11;
            return readRawBytesSlowPath(r3, false);
        L11:
            throw InvalidProtocolBufferException.negativeSize();
        }

        @Override // androidx.datastore.preferences.protobuf.CodedInputStream
        public ByteBuffer readByteBuffer() throws IOException {
            int r3 = readRawVarint32();
            int r4 = this.bufferSize;
            int r5 = this.pos;
            if (r3 > (r4 - r5)) goto L7;
            if (r3 <= 0) goto L7;
            ByteBuffer r6 = ByteBuffer.wrap(Arrays.copyOfRange(this.buffer, r5, r5 + r3));
            this.pos += r3;
            return r6;
        L7:
            if (r3 == 0) goto L9;
            if (r3 < 0) goto L14;
            return ByteBuffer.wrap(readRawBytesSlowPath(r3, true));
        L14:
            throw InvalidProtocolBufferException.negativeSize();
        L9:
            return Internal.EMPTY_BYTE_BUFFER;
        }

        @Override // androidx.datastore.preferences.protobuf.CodedInputStream
        public ByteString readBytes() throws IOException {
            int r3 = readRawVarint32();
            int r4 = this.bufferSize;
            int r5 = this.pos;
            if (r3 > (r4 - r5)) goto L7;
            if (r3 <= 0) goto L7;
            ByteString r6 = ByteString.copyFrom(this.buffer, r5, r3);
            this.pos += r3;
            return r6;
        L7:
            if (r3 == 0) goto L9;
            if (r3 < 0) goto L14;
            return readBytesSlowPath(r3);
        L14:
            throw InvalidProtocolBufferException.negativeSize();
        L9:
            return ByteString.EMPTY;
        }

        @Override // androidx.datastore.preferences.protobuf.CodedInputStream
        public double readDouble() throws IOException {
            return Double.longBitsToDouble(readRawLittleEndian64());
        }

        @Override // androidx.datastore.preferences.protobuf.CodedInputStream
        public int readEnum() throws IOException {
            return readRawVarint32();
        }

        @Override // androidx.datastore.preferences.protobuf.CodedInputStream
        public int readFixed32() throws IOException {
            return readRawLittleEndian32();
        }

        @Override // androidx.datastore.preferences.protobuf.CodedInputStream
        public long readFixed64() throws IOException {
            return readRawLittleEndian64();
        }

        @Override // androidx.datastore.preferences.protobuf.CodedInputStream
        public float readFloat() throws IOException {
            return Float.intBitsToFloat(readRawLittleEndian32());
        }

        @Override // androidx.datastore.preferences.protobuf.CodedInputStream
        public void readGroup(int r3, MessageLite.Builder r4, ExtensionRegistryLite r5) throws IOException {
            checkRecursionLimit();
            this.recursionDepth++;
            r4.mergeFrom(this, r5);
            checkLastTagWas(WireFormat.makeTag(r3, 4));
            this.recursionDepth--;
        }

        @Override // androidx.datastore.preferences.protobuf.CodedInputStream
        public int readInt32() throws IOException {
            return readRawVarint32();
        }

        @Override // androidx.datastore.preferences.protobuf.CodedInputStream
        public long readInt64() throws IOException {
            return readRawVarint64();
        }

        @Override // androidx.datastore.preferences.protobuf.CodedInputStream
        public void readMessage(MessageLite.Builder r3, ExtensionRegistryLite r4) throws IOException {
            int r5 = readRawVarint32();
            checkRecursionLimit();
            int r6 = pushLimit(r5);
            this.recursionDepth++;
            r3.mergeFrom(this, r4);
            checkLastTagWas(0);
            this.recursionDepth--;
            if (getBytesUntilLimit() != 0) goto L7;
            popLimit(r6);
            return;
        L7:
            throw InvalidProtocolBufferException.truncatedMessage();
        }

        @Override // androidx.datastore.preferences.protobuf.CodedInputStream
        public byte readRawByte() throws IOException {
            if (this.pos != this.bufferSize) goto L5;
            refillBuffer(1);
        L5:
            byte[] r3 = this.buffer;
            int r4 = this.pos;
            this.pos = r4 + 1;
            return r3[r4];
        }

        @Override // androidx.datastore.preferences.protobuf.CodedInputStream
        public byte[] readRawBytes(int r3) throws IOException {
            int r4 = this.pos;
            if (r3 > (this.bufferSize - r4)) goto L8;
            if (r3 <= 0) goto L8;
            int r5 = r3 + r4;
            this.pos = r5;
            return Arrays.copyOfRange(this.buffer, r4, r5);
        L8:
            return readRawBytesSlowPath(r3, false);
        }

        @Override // androidx.datastore.preferences.protobuf.CodedInputStream
        public int readRawLittleEndian32() throws IOException {
            int r3 = this.pos;
            if ((this.bufferSize - r3) >= 4) goto L5;
            refillBuffer(4);
            r3 = this.pos;
        L5:
            byte[] r4 = this.buffer;
            this.pos = r3 + 4;
            int r5 = ((r4[r3] & AdConfig.NETWORK_LOAD_LIMIT_DISABLED) | ((r4[r3 + 1] & AdConfig.NETWORK_LOAD_LIMIT_DISABLED) << 8)) | ((r4[r3 + 2] & AdConfig.NETWORK_LOAD_LIMIT_DISABLED) << 16);
            return ((r4[r3 + 3] & AdConfig.NETWORK_LOAD_LIMIT_DISABLED) << 24) | r5;
        }

        @Override // androidx.datastore.preferences.protobuf.CodedInputStream
        public long readRawLittleEndian64() throws IOException {
            int r3 = this.pos;
            if ((this.bufferSize - r3) >= 8) goto L5;
            refillBuffer(8);
            r3 = this.pos;
        L5:
            byte[] r4 = this.buffer;
            this.pos = r3 + 8;
            long r5 = ((((((((long) r4[r3]) & 255) | ((((long) r4[r3 + 1]) & 255) << 8)) | ((((long) r4[r3 + 2]) & 255) << 16)) | ((((long) r4[r3 + 3]) & 255) << 24)) | ((((long) r4[r3 + 4]) & 255) << 32)) | ((((long) r4[r3 + 5]) & 255) << 40)) | ((((long) r4[r3 + 6]) & 255) << 48);
            return ((((long) r4[r3 + 7]) & 255) << 56) | r5;
        }

        @Override // androidx.datastore.preferences.protobuf.CodedInputStream
        public int readRawVarint32() throws IOException {
            int r3 = this.pos;
            int r4 = this.bufferSize;
            if (r4 == r3) goto L36;
            byte[] r5 = this.buffer;
            int r6 = r3 + 1;
            byte r7 = r5[r3];
            if (r7 < 0) goto L10;
            this.pos = r6;
            return r7;
        L10:
            if ((r4 - r6) < 9) goto L36;
            int r8 = r3 + 2;
            int r9 = (r5[r6] << 7) ^ r7;
            if (r9 >= 0) goto L15;
            int r10 = r9 ^ (-128);
        L40:
            this.pos = r8;
            return r10;
        L15:
            int r11 = r3 + 3;
            int r12 = (r5[r8] << 14) ^ r9;
            if (r12 < 0) goto L19;
            r10 = r12 ^ 16256;
        L18:
            r8 = r11;
            goto L40
        L19:
            int r13 = r3 + 4;
            int r14 = r12 ^ (r5[r11] << 21);
            if (r14 >= 0) goto L23;
            r10 = (-2080896) ^ r14;
        L22:
            r8 = r13;
            goto L40
        L23:
            r11 = r3 + 5;
            byte r15 = r5[r13];
            int r16 = (r14 ^ (r15 << 28)) ^ 266354560;
            if (r15 >= 0) goto L38;
            r13 = r3 + 6;
            if (r5[r11] >= 0) goto L39;
            r11 = r3 + 7;
            if (r5[r13] >= 0) goto L38;
            r13 = r3 + 8;
            if (r5[r11] >= 0) goto L39;
            r11 = r3 + 9;
            if (r5[r13] >= 0) goto L38;
            int r17 = r3 + 10;
            if (r5[r11] < 0) goto L36;
            r8 = r17;
            r10 = r16;
        L39:
            r10 = r16;
        L38:
            r10 = r16;
        L36:
            return (int) readRawVarint64SlowPath();
        }

        @Override // androidx.datastore.preferences.protobuf.CodedInputStream
        public long readRawVarint64() throws IOException {
            int r3 = this.pos;
            int r4 = this.bufferSize;
            if (r4 == r3) goto L40;
            byte[] r5 = this.buffer;
            int r6 = r3 + 1;
            byte r7 = r5[r3];
            if (r7 < 0) goto L10;
            this.pos = r6;
            return r7;
        L10:
            if ((r4 - r6) < 9) goto L40;
            int r8 = r3 + 2;
            int r9 = (r5[r6] << 7) ^ r7;
            if (r9 >= 0) goto L15;
            long r10 = r9 ^ (-128);
        L43:
            this.pos = r8;
            return r10;
        L15:
            int r11 = r3 + 3;
            int r12 = (r5[r8] << 14) ^ r9;
            if (r12 < 0) goto L18;
            r10 = r12 ^ 16256;
            r8 = r11;
            goto L43
        L18:
            int r13 = r3 + 4;
            int r14 = r12 ^ (r5[r11] << 21);
            if (r14 >= 0) goto L21;
            long r15 = (-2080896) ^ r14;
            r8 = r13;
            r10 = r15;
            goto L43
        L21:
            long r16 = r14;
            r8 = r3 + 5;
            long r17 = r16 ^ (((long) r5[r13]) << 28);
            if (r17 < 0) goto L25;
            long r18 = 266354560;
        L24:
            r10 = r17 ^ r18;
            goto L43
        L25:
            int r19 = r3 + 6;
            long r20 = r17 ^ (((long) r5[r8]) << 35);
            if (r20 >= 0) goto L29;
            long r21 = -34093383808L;
        L28:
            r10 = r20 ^ r21;
            r8 = r19;
            goto L43
        L29:
            r8 = r3 + 7;
            r17 = r20 ^ (((long) r5[r19]) << 42);
            if (r17 < 0) goto L32;
            r18 = 4363953127296L;
            goto L24
        L32:
            r19 = r3 + 8;
            r20 = r17 ^ (((long) r5[r8]) << 49);
            if (r20 >= 0) goto L35;
            r21 = -558586000294016L;
            goto L28
        L35:
            r8 = r3 + 9;
            long r22 = (r20 ^ (((long) r5[r19]) << 56)) ^ 71499008037633920L;
            if (r22 >= 0) goto L42;
            int r23 = r3 + 10;
            if (r5[r8] < 0) goto L40;
            r8 = r23;
        L42:
            r10 = r22;
        L40:
            return readRawVarint64SlowPath();
        }

        @Override // androidx.datastore.preferences.protobuf.CodedInputStream
        long readRawVarint64SlowPath() throws IOException {
            long r3 = 0;
            int r4 = 0;
        L4:
            if (r4 >= 64) goto L10;
            byte r5 = readRawByte();
            r3 = r3 | (((long) (r5 & 127)) << r4);
            if ((r5 & 128) == 0) goto L7;
            r4 = r4 + 7;
            goto L4
        L7:
            return r3;
        L10:
            throw InvalidProtocolBufferException.malformedVarint();
        }

        @Override // androidx.datastore.preferences.protobuf.CodedInputStream
        public int readSFixed32() throws IOException {
            return readRawLittleEndian32();
        }

        @Override // androidx.datastore.preferences.protobuf.CodedInputStream
        public long readSFixed64() throws IOException {
            return readRawLittleEndian64();
        }

        @Override // androidx.datastore.preferences.protobuf.CodedInputStream
        public int readSInt32() throws IOException {
            return CodedInputStream.decodeZigZag32(readRawVarint32());
        }

        @Override // androidx.datastore.preferences.protobuf.CodedInputStream
        public long readSInt64() throws IOException {
            return CodedInputStream.decodeZigZag64(readRawVarint64());
        }

        @Override // androidx.datastore.preferences.protobuf.CodedInputStream
        public String readString() throws IOException {
            int r3 = readRawVarint32();
            if (r3 <= 0) goto L8;
            int r4 = this.bufferSize;
            int r5 = this.pos;
            if (r3 > (r4 - r5)) goto L8;
            String r6 = new String(this.buffer, r5, r3, Internal.UTF_8);
            this.pos += r3;
            return r6;
        L8:
            if (r3 != 0) goto L11;
            return "";
        L11:
            if (r3 < 0) goto L19;
            if (r3 > this.bufferSize) goto L17;
            refillBuffer(r3);
            String r7 = new String(this.buffer, this.pos, r3, Internal.UTF_8);
            this.pos += r3;
            return r7;
        L17:
            return new String(readRawBytesSlowPath(r3, false), Internal.UTF_8);
        L19:
            throw InvalidProtocolBufferException.negativeSize();
        }

        @Override // androidx.datastore.preferences.protobuf.CodedInputStream
        public String readStringRequireUtf8() throws IOException {
            int r3 = readRawVarint32();
            int r4 = this.pos;
            int r5 = this.bufferSize;
            if (r3 > (r5 - r4)) goto L6;
            if (r3 <= 0) goto L6;
            byte[] r6 = this.buffer;
            this.pos = r4 + r3;
        L15:
            return Utf8.decodeUtf8(r6, r4, r3);
        L6:
            if (r3 != 0) goto L9;
            return "";
        L9:
            if (r3 < 0) goto L17;
            r4 = 0;
            if (r3 > r5) goto L13;
            refillBuffer(r3);
            r6 = this.buffer;
            this.pos = r3;
            goto L15
        L13:
            r6 = readRawBytesSlowPath(r3, false);
            goto L15
        L17:
            throw InvalidProtocolBufferException.negativeSize();
        }

        @Override // androidx.datastore.preferences.protobuf.CodedInputStream
        public int readTag() throws IOException {
            if (isAtEnd() == false) goto L6;
            this.lastTag = 0;
            return 0;
        L6:
            int r3 = readRawVarint32();
            this.lastTag = r3;
            if (WireFormat.getTagFieldNumber(r3) == 0) goto L11;
            return this.lastTag;
        L11:
            throw InvalidProtocolBufferException.invalidTag();
        }

        @Override // androidx.datastore.preferences.protobuf.CodedInputStream
        public int readUInt32() throws IOException {
            return readRawVarint32();
        }

        @Override // androidx.datastore.preferences.protobuf.CodedInputStream
        public long readUInt64() throws IOException {
            return readRawVarint64();
        }

        @Override // androidx.datastore.preferences.protobuf.CodedInputStream
        @Deprecated
        public void readUnknownGroup(int r3, MessageLite.Builder r4) throws IOException {
            readGroup(r3, r4, ExtensionRegistryLite.getEmptyRegistry());
        }

        @Override // androidx.datastore.preferences.protobuf.CodedInputStream
        public void resetSizeCounter() {
            this.totalBytesRetired = -this.pos;
        }

        @Override // androidx.datastore.preferences.protobuf.CodedInputStream
        public boolean skipField(int r5) throws IOException {
            int r3 = WireFormat.getTagWireType(r5);
            if (r3 == 0) goto L24;
            if (r3 != 1) goto L6;
            skipRawBytes(8);
            return true;
        L6:
            if (r3 != 2) goto L8;
            skipRawBytes(readRawVarint32());
            return true;
        L8:
            if (r3 == 3) goto L18;
            if (r3 != 4) goto L11;
            return false;
        L11:
            if (r3 != 5) goto L15;
            skipRawBytes(4);
            return true;
        L15:
            throw InvalidProtocolBufferException.invalidWireType();
        L18:
            skipMessage();
            checkLastTagWas(WireFormat.makeTag(WireFormat.getTagFieldNumber(r5), 4));
            return true;
        L24:
            skipRawVarint();
            return true;
        }

        @Override // androidx.datastore.preferences.protobuf.CodedInputStream
        public void skipRawBytes(int r3) throws IOException {
            int r4 = this.bufferSize;
            int r5 = this.pos;
            if (r3 > (r4 - r5)) goto L7;
            if (r3 < 0) goto L7;
            this.pos = r5 + r3;
            return;
        L7:
            skipRawBytesSlowPath(r3);
        }

        private StreamDecoder(InputStream r3, int r4) {
            super(null);
            this.currentLimit = Integer.MAX_VALUE;
            this.refillCallback = null;
            Internal.checkNotNull(r3, "input");
            this.input = r3;
            this.buffer = new byte[r4];
            this.bufferSize = 0;
            this.pos = 0;
            this.totalBytesRetired = 0;
        }

        @Override // androidx.datastore.preferences.protobuf.CodedInputStream
        public <T extends MessageLite> T readGroup(int r3, Parser<T> r4, ExtensionRegistryLite r5) throws IOException {
            checkRecursionLimit();
            this.recursionDepth++;
            T r6 = r4.parsePartialFrom(this, r5);
            checkLastTagWas(WireFormat.makeTag(r3, 4));
            this.recursionDepth--;
            return r6;
        }

        @Override // androidx.datastore.preferences.protobuf.CodedInputStream
        public boolean skipField(int r5, CodedOutputStream r6) throws IOException {
            int r3 = WireFormat.getTagWireType(r5);
            if (r3 == 0) goto L24;
            if (r3 != 1) goto L6;
            long r4 = readRawLittleEndian64();
            r6.writeUInt32NoTag(r5);
            r6.writeFixed64NoTag(r4);
            return true;
        L6:
            if (r3 != 2) goto L8;
            ByteString r7 = readBytes();
            r6.writeUInt32NoTag(r5);
            r6.writeBytesNoTag(r7);
            return true;
        L8:
            if (r3 == 3) goto L18;
            if (r3 != 4) goto L11;
            return false;
        L11:
            if (r3 != 5) goto L15;
            int r8 = readRawLittleEndian32();
            r6.writeUInt32NoTag(r5);
            r6.writeFixed32NoTag(r8);
            return true;
        L15:
            throw InvalidProtocolBufferException.invalidWireType();
        L18:
            r6.writeUInt32NoTag(r5);
            skipMessage(r6);
            int r9 = WireFormat.makeTag(WireFormat.getTagFieldNumber(r5), 4);
            checkLastTagWas(r9);
            r6.writeUInt32NoTag(r9);
            return true;
        L24:
            long r10 = readInt64();
            r6.writeUInt32NoTag(r5);
            r6.writeUInt64NoTag(r10);
            return true;
        }

        @Override // androidx.datastore.preferences.protobuf.CodedInputStream
        public <T extends MessageLite> T readMessage(Parser<T> r3, ExtensionRegistryLite r4) throws IOException {
            int r5 = readRawVarint32();
            checkRecursionLimit();
            int r6 = pushLimit(r5);
            this.recursionDepth++;
            T r7 = r3.parsePartialFrom(this, r4);
            checkLastTagWas(0);
            this.recursionDepth--;
            if (getBytesUntilLimit() != 0) goto L7;
            popLimit(r6);
            return r7;
        L7:
            throw InvalidProtocolBufferException.truncatedMessage();
        }
    }

    private static final class UnsafeDirectNioDecoder extends CodedInputStream {
        private final long address;
        private final ByteBuffer buffer;
        private int bufferSizeAfterLimit;
        private int currentLimit;
        private boolean enableAliasing;
        private final boolean immutable;
        private int lastTag;
        private long limit;
        private long pos;
        private long startPos;

        /* synthetic */ UnsafeDirectNioDecoder(ByteBuffer r3, boolean r4, AnonymousClass1 r5) {
            this(r3, r4);
        }

        private int bufferPos(long r3) {
            return (int) (r3 - this.address);
        }

        static boolean isSupported() {
            return UnsafeUtil.hasUnsafeByteBufferOperations();
        }

        private void recomputeBufferSizeAfterLimit() {
            long r3 = this.limit + ((long) this.bufferSizeAfterLimit);
            this.limit = r3;
            int r4 = (int) (r3 - this.startPos);
            int r5 = this.currentLimit;
            if (r4 <= r5) goto L6;
            int r6 = r4 - r5;
            this.bufferSizeAfterLimit = r6;
            this.limit = r3 - ((long) r6);
            return;
        L6:
            this.bufferSizeAfterLimit = 0;
        }

        private int remaining() {
            return (int) (this.limit - this.pos);
        }

        private void skipRawVarint() throws IOException {
            if (remaining() < 10) goto L6;
            skipRawVarintFastPath();
            return;
        L6:
            skipRawVarintSlowPath();
        }

        private void skipRawVarintFastPath() throws IOException {
            int r3 = 0;
        L4:
            if (r3 >= 10) goto L10;
            long r4 = this.pos;
            this.pos = 1 + r4;
            if (UnsafeUtil.getByte(r4) >= 0) goto L7;
            r3 = r3 + 1;
            goto L4
        L7:
            return;
        L10:
            throw InvalidProtocolBufferException.malformedVarint();
        }

        private void skipRawVarintSlowPath() throws IOException {
            int r3 = 0;
        L4:
            if (r3 >= 10) goto L10;
            if (readRawByte() >= 0) goto L7;
            r3 = r3 + 1;
            goto L4
        L7:
            return;
        L10:
            throw InvalidProtocolBufferException.malformedVarint();
        }

        private ByteBuffer slice(long r4, long r6) throws IOException {
            int r3 = this.buffer.position();
            int r5 = this.buffer.limit();
            ByteBuffer r7 = this.buffer;
            r7.position(bufferPos(r4));     // Catch: Throwable -> L6 IllegalArgumentException -> L8
            r7.limit(bufferPos(r6));     // Catch: Throwable -> L6 IllegalArgumentException -> L8
            ByteBuffer r8 = this.buffer.slice();     // Catch: Throwable -> L6 IllegalArgumentException -> L8
            r7.position(r3);
            r7.limit(r5);
            return r8;
        L8:
            e = move-exception;
            InvalidProtocolBufferException r9 = InvalidProtocolBufferException.truncatedMessage();     // Catch: Throwable -> L6
            r9.initCause(e);     // Catch: Throwable -> L6
            throw r9;     // Catch: Throwable -> L6
        L6:
            th = move-exception;
            r7.position(r3);
            r7.limit(r5);
            throw th;
        }

        @Override // androidx.datastore.preferences.protobuf.CodedInputStream
        public void checkLastTagWas(int r3) throws InvalidProtocolBufferException {
            if (this.lastTag != r3) goto L6;
            return;
        L6:
            throw InvalidProtocolBufferException.invalidEndTag();
        }

        @Override // androidx.datastore.preferences.protobuf.CodedInputStream
        public void enableAliasing(boolean r3) {
            this.enableAliasing = r3;
        }

        @Override // androidx.datastore.preferences.protobuf.CodedInputStream
        public int getBytesUntilLimit() {
            int r3 = this.currentLimit;
            if (r3 != Integer.MAX_VALUE) goto L7;
            return -1;
        L7:
            return r3 - getTotalBytesRead();
        }

        @Override // androidx.datastore.preferences.protobuf.CodedInputStream
        public int getLastTag() {
            return this.lastTag;
        }

        @Override // androidx.datastore.preferences.protobuf.CodedInputStream
        public int getTotalBytesRead() {
            return (int) (this.pos - this.startPos);
        }

        @Override // androidx.datastore.preferences.protobuf.CodedInputStream
        public boolean isAtEnd() throws IOException {
            if (this.pos != this.limit) goto L6;
            return true;
        L6:
            return false;
        }

        @Override // androidx.datastore.preferences.protobuf.CodedInputStream
        public void popLimit(int r3) {
            this.currentLimit = r3;
            recomputeBufferSizeAfterLimit();
        }

        @Override // androidx.datastore.preferences.protobuf.CodedInputStream
        public int pushLimit(int r3) throws InvalidProtocolBufferException {
            if (r3 < 0) goto L10;
            int r4 = r3 + getTotalBytesRead();
            int r5 = this.currentLimit;
            if (r4 > r5) goto L8;
            this.currentLimit = r4;
            recomputeBufferSizeAfterLimit();
            return r5;
        L8:
            throw InvalidProtocolBufferException.truncatedMessage();
        L10:
            throw InvalidProtocolBufferException.negativeSize();
        }

        @Override // androidx.datastore.preferences.protobuf.CodedInputStream
        public boolean readBool() throws IOException {
            if (readRawVarint64() == 0) goto L6;
            return true;
        L6:
            return false;
        }

        @Override // androidx.datastore.preferences.protobuf.CodedInputStream
        public byte[] readByteArray() throws IOException {
            return readRawBytes(readRawVarint32());
        }

        @Override // androidx.datastore.preferences.protobuf.CodedInputStream
        public ByteBuffer readByteBuffer() throws IOException {
            int r3 = readRawVarint32();
            if (r3 > 0) goto L5;
        L14:
            if (r3 == 0) goto L16;
            if (r3 >= 0) goto L21;
            throw InvalidProtocolBufferException.negativeSize();
        L21:
            throw InvalidProtocolBufferException.truncatedMessage();
        L16:
            return Internal.EMPTY_BYTE_BUFFER;
        L5:
            if (r3 > remaining()) goto L14;
            if (this.immutable == false) goto L9;
        L12:
            byte[] r5 = new byte[r3];
            long r8 = r3;
            UnsafeUtil.copyMemory(this.pos, r5, 0, r8);
            this.pos += r8;
            return ByteBuffer.wrap(r5);
        L9:
            if (this.enableAliasing == false) goto L12;
            long r4 = this.pos;
            long r6 = r3;
            ByteBuffer r7 = slice(r4, r4 + r6);
            this.pos += r6;
            return r7;
        }

        @Override // androidx.datastore.preferences.protobuf.CodedInputStream
        public ByteString readBytes() throws IOException {
            int r3 = readRawVarint32();
            if (r3 > 0) goto L5;
        L14:
            if (r3 == 0) goto L16;
            if (r3 >= 0) goto L21;
            throw InvalidProtocolBufferException.negativeSize();
        L21:
            throw InvalidProtocolBufferException.truncatedMessage();
        L16:
            return ByteString.EMPTY;
        L5:
            if (r3 > remaining()) goto L14;
            if (this.immutable == true) goto L9;
        L12:
            byte[] r4 = new byte[r3];
            long r6 = r3;
            UnsafeUtil.copyMemory(this.pos, r4, 0, r6);
            this.pos += r6;
            return ByteString.wrap(r4);
        L9:
            if (this.enableAliasing == false) goto L12;
            long r5 = this.pos;
            long r7 = r3;
            ByteBuffer r8 = slice(r5, r5 + r7);
            this.pos += r7;
            return ByteString.wrap(r8);
        }

        @Override // androidx.datastore.preferences.protobuf.CodedInputStream
        public double readDouble() throws IOException {
            return Double.longBitsToDouble(readRawLittleEndian64());
        }

        @Override // androidx.datastore.preferences.protobuf.CodedInputStream
        public int readEnum() throws IOException {
            return readRawVarint32();
        }

        @Override // androidx.datastore.preferences.protobuf.CodedInputStream
        public int readFixed32() throws IOException {
            return readRawLittleEndian32();
        }

        @Override // androidx.datastore.preferences.protobuf.CodedInputStream
        public long readFixed64() throws IOException {
            return readRawLittleEndian64();
        }

        @Override // androidx.datastore.preferences.protobuf.CodedInputStream
        public float readFloat() throws IOException {
            return Float.intBitsToFloat(readRawLittleEndian32());
        }

        @Override // androidx.datastore.preferences.protobuf.CodedInputStream
        public void readGroup(int r3, MessageLite.Builder r4, ExtensionRegistryLite r5) throws IOException {
            checkRecursionLimit();
            this.recursionDepth++;
            r4.mergeFrom(this, r5);
            checkLastTagWas(WireFormat.makeTag(r3, 4));
            this.recursionDepth--;
        }

        @Override // androidx.datastore.preferences.protobuf.CodedInputStream
        public int readInt32() throws IOException {
            return readRawVarint32();
        }

        @Override // androidx.datastore.preferences.protobuf.CodedInputStream
        public long readInt64() throws IOException {
            return readRawVarint64();
        }

        @Override // androidx.datastore.preferences.protobuf.CodedInputStream
        public void readMessage(MessageLite.Builder r3, ExtensionRegistryLite r4) throws IOException {
            int r5 = readRawVarint32();
            checkRecursionLimit();
            int r6 = pushLimit(r5);
            this.recursionDepth++;
            r3.mergeFrom(this, r4);
            checkLastTagWas(0);
            this.recursionDepth--;
            if (getBytesUntilLimit() != 0) goto L7;
            popLimit(r6);
            return;
        L7:
            throw InvalidProtocolBufferException.truncatedMessage();
        }

        @Override // androidx.datastore.preferences.protobuf.CodedInputStream
        public byte readRawByte() throws IOException {
            long r3 = this.pos;
            if (r3 == this.limit) goto L7;
            this.pos = 1 + r3;
            return UnsafeUtil.getByte(r3);
        L7:
            throw InvalidProtocolBufferException.truncatedMessage();
        }

        @Override // androidx.datastore.preferences.protobuf.CodedInputStream
        public byte[] readRawBytes(int r8) throws IOException {
            if (r8 >= 0) goto L4;
        L7:
            if (r8 > 0) goto L14;
            if (r8 != 0) goto L12;
            return Internal.EMPTY_BYTE_ARRAY;
        L12:
            throw InvalidProtocolBufferException.negativeSize();
        L14:
            throw InvalidProtocolBufferException.truncatedMessage();
        L4:
            if (r8 > remaining()) goto L7;
            byte[] r3 = new byte[r8];
            long r4 = this.pos;
            long r5 = r8;
            slice(r4, r4 + r5).get(r3);
            this.pos += r5;
            return r3;
        }

        @Override // androidx.datastore.preferences.protobuf.CodedInputStream
        public int readRawLittleEndian32() throws IOException {
            long r3 = this.pos;
            if ((this.limit - r3) < 4) goto L7;
            this.pos = 4 + r3;
            int r4 = ((UnsafeUtil.getByte(r3) & AdConfig.NETWORK_LOAD_LIMIT_DISABLED) | ((UnsafeUtil.getByte(1 + r3) & AdConfig.NETWORK_LOAD_LIMIT_DISABLED) << 8)) | ((UnsafeUtil.getByte(2 + r3) & AdConfig.NETWORK_LOAD_LIMIT_DISABLED) << 16);
            return ((UnsafeUtil.getByte(r3 + 3) & AdConfig.NETWORK_LOAD_LIMIT_DISABLED) << 24) | r4;
        L7:
            throw InvalidProtocolBufferException.truncatedMessage();
        }

        @Override // androidx.datastore.preferences.protobuf.CodedInputStream
        public long readRawLittleEndian64() throws IOException {
            long r3 = this.pos;
            if ((this.limit - r3) < 8) goto L7;
            this.pos = 8 + r3;
            long r4 = ((((((((long) UnsafeUtil.getByte(r3)) & 255) | ((((long) UnsafeUtil.getByte(1 + r3)) & 255) << 8)) | ((((long) UnsafeUtil.getByte(2 + r3)) & 255) << 16)) | ((((long) UnsafeUtil.getByte(3 + r3)) & 255) << 24)) | ((((long) UnsafeUtil.getByte(4 + r3)) & 255) << 32)) | ((((long) UnsafeUtil.getByte(5 + r3)) & 255) << 40)) | ((((long) UnsafeUtil.getByte(6 + r3)) & 255) << 48);
            return ((((long) UnsafeUtil.getByte(r3 + 7)) & 255) << 56) | r4;
        L7:
            throw InvalidProtocolBufferException.truncatedMessage();
        }

        @Override // androidx.datastore.preferences.protobuf.CodedInputStream
        public int readRawVarint32() throws IOException {
            long r3 = this.pos;
            if (this.limit == r3) goto L35;
            long r4 = 1 + r3;
            byte r5 = UnsafeUtil.getByte(r3);
            if (r5 < 0) goto L10;
            this.pos = r4;
            return r5;
        L10:
            if ((this.limit - r4) < 9) goto L35;
            long r6 = 2 + r3;
            int r7 = (UnsafeUtil.getByte(r4) << 7) ^ r5;
            if (r7 >= 0) goto L15;
            int r8 = r7 ^ (-128);
        L38:
            this.pos = r6;
            return r8;
        L15:
            long r9 = 3 + r3;
            int r10 = r7 ^ (UnsafeUtil.getByte(r6) << 14);
            if (r10 < 0) goto L19;
            r8 = r10 ^ 16256;
        L18:
            r6 = r9;
            goto L38
        L19:
            r6 = 4 + r3;
            int r11 = r10 ^ (UnsafeUtil.getByte(r9) << 21);
            if (r11 >= 0) goto L22;
            r8 = (-2080896) ^ r11;
            goto L38
        L22:
            r9 = 5 + r3;
            byte r12 = UnsafeUtil.getByte(r6);
            int r13 = (r11 ^ (r12 << 28)) ^ 266354560;
            if (r12 >= 0) goto L37;
            r6 = 6 + r3;
            if (UnsafeUtil.getByte(r9) >= 0) goto L36;
            r9 = 7 + r3;
            if (UnsafeUtil.getByte(r6) >= 0) goto L37;
            r6 = 8 + r3;
            if (UnsafeUtil.getByte(r9) >= 0) goto L36;
            r9 = r3 + 9;
            if (UnsafeUtil.getByte(r6) >= 0) goto L37;
            r6 = 10 + r3;
            if (UnsafeUtil.getByte(r9) < 0) goto L35;
        L36:
            r8 = r13;
        L37:
            r8 = r13;
        L35:
            return (int) readRawVarint64SlowPath();
        }

        @Override // androidx.datastore.preferences.protobuf.CodedInputStream
        public long readRawVarint64() throws IOException {
            long r3 = this.pos;
            if (this.limit == r3) goto L41;
            long r4 = 1 + r3;
            byte r5 = UnsafeUtil.getByte(r3);
            if (r5 < 0) goto L10;
            this.pos = r4;
            return r5;
        L10:
            if ((this.limit - r4) < 9) goto L41;
            long r6 = 2 + r3;
            int r7 = (UnsafeUtil.getByte(r4) << 7) ^ r5;
            if (r7 >= 0) goto L16;
            int r8 = r7 ^ (-128);
        L15:
            long r9 = r8;
        L44:
            this.pos = r6;
            return r9;
        L16:
            long r10 = 3 + r3;
            int r11 = r7 ^ (UnsafeUtil.getByte(r6) << 14);
            if (r11 < 0) goto L19;
            r9 = r11 ^ 16256;
            r6 = r10;
            goto L44
        L19:
            r6 = 4 + r3;
            int r12 = r11 ^ (UnsafeUtil.getByte(r10) << 21);
            if (r12 >= 0) goto L22;
            r8 = (-2080896) ^ r12;
            goto L15
        L22:
            long r13 = 5 + r3;
            long r14 = ((long) r12) ^ (((long) UnsafeUtil.getByte(r6)) << 28);
            if (r14 < 0) goto L26;
            long r15 = 266354560;
        L25:
            r9 = r15 ^ r14;
            r6 = r13;
            goto L44
        L26:
            long r16 = 6 + r3;
            long r17 = r14 ^ (((long) UnsafeUtil.getByte(r13)) << 35);
            if (r17 >= 0) goto L30;
            long r18 = -34093383808L;
        L29:
            r9 = r18 ^ r17;
            r6 = r16;
            goto L44
        L30:
            r13 = 7 + r3;
            r14 = r17 ^ (((long) UnsafeUtil.getByte(r16)) << 42);
            if (r14 < 0) goto L33;
            r15 = 4363953127296L;
            goto L25
        L33:
            r16 = 8 + r3;
            r17 = r14 ^ (((long) UnsafeUtil.getByte(r13)) << 49);
            if (r17 >= 0) goto L36;
            r18 = -558586000294016L;
            goto L29
        L36:
            long r19 = r3 + 9;
            long r20 = (r17 ^ (((long) UnsafeUtil.getByte(r16)) << 56)) ^ 71499008037633920L;
            if (r20 >= 0) goto L43;
            long r21 = r3 + 10;
            if (UnsafeUtil.getByte(r19) < 0) goto L41;
            r6 = r21;
            r9 = r20;
            goto L44
        L43:
            r9 = r20;
            r6 = r19;
        L41:
            return readRawVarint64SlowPath();
        }

        @Override // androidx.datastore.preferences.protobuf.CodedInputStream
        long readRawVarint64SlowPath() throws IOException {
            long r3 = 0;
            int r4 = 0;
        L4:
            if (r4 >= 64) goto L10;
            byte r5 = readRawByte();
            r3 = r3 | (((long) (r5 & 127)) << r4);
            if ((r5 & 128) == 0) goto L7;
            r4 = r4 + 7;
            goto L4
        L7:
            return r3;
        L10:
            throw InvalidProtocolBufferException.malformedVarint();
        }

        @Override // androidx.datastore.preferences.protobuf.CodedInputStream
        public int readSFixed32() throws IOException {
            return readRawLittleEndian32();
        }

        @Override // androidx.datastore.preferences.protobuf.CodedInputStream
        public long readSFixed64() throws IOException {
            return readRawLittleEndian64();
        }

        @Override // androidx.datastore.preferences.protobuf.CodedInputStream
        public int readSInt32() throws IOException {
            return CodedInputStream.decodeZigZag32(readRawVarint32());
        }

        @Override // androidx.datastore.preferences.protobuf.CodedInputStream
        public long readSInt64() throws IOException {
            return CodedInputStream.decodeZigZag64(readRawVarint64());
        }

        @Override // androidx.datastore.preferences.protobuf.CodedInputStream
        public String readString() throws IOException {
            int r3 = readRawVarint32();
            if (r3 > 0) goto L5;
        L8:
            if (r3 != 0) goto L11;
            return "";
        L11:
            if (r3 >= 0) goto L15;
            throw InvalidProtocolBufferException.negativeSize();
        L15:
            throw InvalidProtocolBufferException.truncatedMessage();
        L5:
            if (r3 > remaining()) goto L8;
            byte[] r4 = new byte[r3];
            long r7 = r3;
            UnsafeUtil.copyMemory(this.pos, r4, 0, r7);
            String r5 = new String(r4, Internal.UTF_8);
            this.pos += r7;
            return r5;
        }

        @Override // androidx.datastore.preferences.protobuf.CodedInputStream
        public String readStringRequireUtf8() throws IOException {
            int r3 = readRawVarint32();
            if (r3 > 0) goto L5;
        L8:
            if (r3 != 0) goto L11;
            return "";
        L11:
            if (r3 > 0) goto L15;
            throw InvalidProtocolBufferException.negativeSize();
        L15:
            throw InvalidProtocolBufferException.truncatedMessage();
        L5:
            if (r3 > remaining()) goto L8;
            String r4 = Utf8.decodeUtf8(this.buffer, bufferPos(this.pos), r3);
            this.pos += (long) r3;
            return r4;
        }

        @Override // androidx.datastore.preferences.protobuf.CodedInputStream
        public int readTag() throws IOException {
            if (isAtEnd() == false) goto L6;
            this.lastTag = 0;
            return 0;
        L6:
            int r3 = readRawVarint32();
            this.lastTag = r3;
            if (WireFormat.getTagFieldNumber(r3) == 0) goto L11;
            return this.lastTag;
        L11:
            throw InvalidProtocolBufferException.invalidTag();
        }

        @Override // androidx.datastore.preferences.protobuf.CodedInputStream
        public int readUInt32() throws IOException {
            return readRawVarint32();
        }

        @Override // androidx.datastore.preferences.protobuf.CodedInputStream
        public long readUInt64() throws IOException {
            return readRawVarint64();
        }

        @Override // androidx.datastore.preferences.protobuf.CodedInputStream
        @Deprecated
        public void readUnknownGroup(int r3, MessageLite.Builder r4) throws IOException {
            readGroup(r3, r4, ExtensionRegistryLite.getEmptyRegistry());
        }

        @Override // androidx.datastore.preferences.protobuf.CodedInputStream
        public void resetSizeCounter() {
            this.startPos = this.pos;
        }

        @Override // androidx.datastore.preferences.protobuf.CodedInputStream
        public boolean skipField(int r5) throws IOException {
            int r3 = WireFormat.getTagWireType(r5);
            if (r3 == 0) goto L24;
            if (r3 != 1) goto L6;
            skipRawBytes(8);
            return true;
        L6:
            if (r3 != 2) goto L8;
            skipRawBytes(readRawVarint32());
            return true;
        L8:
            if (r3 == 3) goto L18;
            if (r3 != 4) goto L11;
            return false;
        L11:
            if (r3 != 5) goto L15;
            skipRawBytes(4);
            return true;
        L15:
            throw InvalidProtocolBufferException.invalidWireType();
        L18:
            skipMessage();
            checkLastTagWas(WireFormat.makeTag(WireFormat.getTagFieldNumber(r5), 4));
            return true;
        L24:
            skipRawVarint();
            return true;
        }

        @Override // androidx.datastore.preferences.protobuf.CodedInputStream
        public void skipRawBytes(int r5) throws IOException {
            if (r5 >= 0) goto L4;
        L7:
            if (r5 >= 0) goto L11;
            throw InvalidProtocolBufferException.negativeSize();
        L11:
            throw InvalidProtocolBufferException.truncatedMessage();
        L4:
            if (r5 > remaining()) goto L7;
            this.pos += (long) r5;
        }

        private UnsafeDirectNioDecoder(ByteBuffer r5, boolean r6) {
            super(null);
            this.currentLimit = Integer.MAX_VALUE;
            this.buffer = r5;
            long r3 = UnsafeUtil.addressOffset(r5);
            this.address = r3;
            this.limit = ((long) r5.limit()) + r3;
            long r4 = r3 + ((long) r5.position());
            this.pos = r4;
            this.startPos = r4;
            this.immutable = r6;
        }

        @Override // androidx.datastore.preferences.protobuf.CodedInputStream
        public <T extends MessageLite> T readGroup(int r3, Parser<T> r4, ExtensionRegistryLite r5) throws IOException {
            checkRecursionLimit();
            this.recursionDepth++;
            T r6 = r4.parsePartialFrom(this, r5);
            checkLastTagWas(WireFormat.makeTag(r3, 4));
            this.recursionDepth--;
            return r6;
        }

        @Override // androidx.datastore.preferences.protobuf.CodedInputStream
        public boolean skipField(int r5, CodedOutputStream r6) throws IOException {
            int r3 = WireFormat.getTagWireType(r5);
            if (r3 == 0) goto L24;
            if (r3 != 1) goto L6;
            long r4 = readRawLittleEndian64();
            r6.writeUInt32NoTag(r5);
            r6.writeFixed64NoTag(r4);
            return true;
        L6:
            if (r3 != 2) goto L8;
            ByteString r7 = readBytes();
            r6.writeUInt32NoTag(r5);
            r6.writeBytesNoTag(r7);
            return true;
        L8:
            if (r3 == 3) goto L18;
            if (r3 != 4) goto L11;
            return false;
        L11:
            if (r3 != 5) goto L15;
            int r8 = readRawLittleEndian32();
            r6.writeUInt32NoTag(r5);
            r6.writeFixed32NoTag(r8);
            return true;
        L15:
            throw InvalidProtocolBufferException.invalidWireType();
        L18:
            r6.writeUInt32NoTag(r5);
            skipMessage(r6);
            int r9 = WireFormat.makeTag(WireFormat.getTagFieldNumber(r5), 4);
            checkLastTagWas(r9);
            r6.writeUInt32NoTag(r9);
            return true;
        L24:
            long r10 = readInt64();
            r6.writeUInt32NoTag(r5);
            r6.writeUInt64NoTag(r10);
            return true;
        }

        @Override // androidx.datastore.preferences.protobuf.CodedInputStream
        public <T extends MessageLite> T readMessage(Parser<T> r3, ExtensionRegistryLite r4) throws IOException {
            int r5 = readRawVarint32();
            checkRecursionLimit();
            int r6 = pushLimit(r5);
            this.recursionDepth++;
            T r7 = r3.parsePartialFrom(this, r4);
            checkLastTagWas(0);
            this.recursionDepth--;
            if (getBytesUntilLimit() != 0) goto L7;
            popLimit(r6);
            return r7;
        L7:
            throw InvalidProtocolBufferException.truncatedMessage();
        }
    }

    static {
    }

    /* synthetic */ CodedInputStream(AnonymousClass1 r3) {
        this();
    }

    public static int decodeZigZag32(int r3) {
        int r4 = r3 >>> 1;
        return (-(r3 & 1)) ^ r4;
    }

    public static long decodeZigZag64(long r4) {
        long r3 = r4 >>> 1;
        return (-(r4 & 1)) ^ r3;
    }

    public static CodedInputStream newInstance(InputStream r3) {
        return newInstance(r3, 4096);
    }

    public static int readRawVarint32(int r3, InputStream r4) throws IOException {
        if ((r3 & 128) != 0) goto L5;
        return r3;
    L5:
        int r5 = r3 & 127;
        int r6 = 7;
    L7:
        if (r6 >= 32) goto L17;
        int r7 = r4.read();
        if (r7 == (-1)) goto L15;
        r5 = r5 | ((r7 & 127) << r6);
        if ((r7 & 128) == 0) goto L12;
        r6 = r6 + 7;
        goto L7
    L12:
        return r5;
    L15:
        throw InvalidProtocolBufferException.truncatedMessage();
    L17:
        if (r6 >= 64) goto L27;
        int r8 = r4.read();
        if (r8 == (-1)) goto L25;
        if ((r8 & 128) == 0) goto L22;
        r6 = r6 + 7;
        goto L17
    L22:
        return r5;
    L25:
        throw InvalidProtocolBufferException.truncatedMessage();
    L27:
        throw InvalidProtocolBufferException.malformedVarint();
    }

    public abstract void checkLastTagWas(int r3) throws InvalidProtocolBufferException;

    public void checkRecursionLimit() throws InvalidProtocolBufferException {
        if (this.recursionDepth >= this.recursionLimit) goto L6;
        return;
    L6:
        throw InvalidProtocolBufferException.recursionLimitExceeded();
    }

    final void discardUnknownFields() {
        this.shouldDiscardUnknownFields = true;
    }

    public abstract void enableAliasing(boolean r3);

    public abstract int getBytesUntilLimit();

    public abstract int getLastTag();

    public abstract int getTotalBytesRead();

    public abstract boolean isAtEnd() throws IOException;

    public abstract void popLimit(int r3);

    public abstract int pushLimit(int r3) throws InvalidProtocolBufferException;

    public abstract boolean readBool() throws IOException;

    public abstract byte[] readByteArray() throws IOException;

    public abstract ByteBuffer readByteBuffer() throws IOException;

    public abstract ByteString readBytes() throws IOException;

    public abstract double readDouble() throws IOException;

    public abstract int readEnum() throws IOException;

    public abstract int readFixed32() throws IOException;

    public abstract long readFixed64() throws IOException;

    public abstract float readFloat() throws IOException;

    public abstract <T extends MessageLite> T readGroup(int r3, Parser<T> r4, ExtensionRegistryLite r5) throws IOException;

    public abstract void readGroup(int r3, MessageLite.Builder r4, ExtensionRegistryLite r5) throws IOException;

    public abstract int readInt32() throws IOException;

    public abstract long readInt64() throws IOException;

    public abstract <T extends MessageLite> T readMessage(Parser<T> r3, ExtensionRegistryLite r4) throws IOException;

    public abstract void readMessage(MessageLite.Builder r3, ExtensionRegistryLite r4) throws IOException;

    public abstract byte readRawByte() throws IOException;

    public abstract byte[] readRawBytes(int r3) throws IOException;

    public abstract int readRawLittleEndian32() throws IOException;

    public abstract long readRawLittleEndian64() throws IOException;

    public abstract int readRawVarint32() throws IOException;

    public abstract long readRawVarint64() throws IOException;

    abstract long readRawVarint64SlowPath() throws IOException;

    public abstract int readSFixed32() throws IOException;

    public abstract long readSFixed64() throws IOException;

    public abstract int readSInt32() throws IOException;

    public abstract long readSInt64() throws IOException;

    public abstract String readString() throws IOException;

    public abstract String readStringRequireUtf8() throws IOException;

    public abstract int readTag() throws IOException;

    public abstract int readUInt32() throws IOException;

    public abstract long readUInt64() throws IOException;

    @Deprecated
    public abstract void readUnknownGroup(int r3, MessageLite.Builder r4) throws IOException;

    public abstract void resetSizeCounter();

    public final int setRecursionLimit(int r4) {
        if (r4 < 0) goto L6;
        int r3 = this.recursionLimit;
        this.recursionLimit = r4;
        return r3;
    L6:
        throw new IllegalArgumentException("Recursion limit cannot be negative: " + r4);
    }

    public final int setSizeLimit(int r4) {
        if (r4 < 0) goto L6;
        int r3 = this.sizeLimit;
        this.sizeLimit = r4;
        return r3;
    L6:
        throw new IllegalArgumentException("Size limit cannot be negative: " + r4);
    }

    final boolean shouldDiscardUnknownFields() {
        return this.shouldDiscardUnknownFields;
    }

    public abstract boolean skipField(int r3) throws IOException;

    @Deprecated
    public abstract boolean skipField(int r3, CodedOutputStream r4) throws IOException;

    public void skipMessage() throws IOException {
    L2:
        int r3 = readTag();
        if (r3 == 0) goto L7;
        checkRecursionLimit();
        this.recursionDepth++;
        boolean r4 = skipField(r3);
        this.recursionDepth--;
        if (r4 == true) goto L2;
        return;
    }

    public abstract void skipRawBytes(int r3) throws IOException;

    final void unsetDiscardUnknownFields() {
        this.shouldDiscardUnknownFields = false;
    }

    private CodedInputStream() {
        this.recursionLimit = defaultRecursionLimit;
        this.sizeLimit = Integer.MAX_VALUE;
        this.shouldDiscardUnknownFields = false;
    }

    public static CodedInputStream newInstance(InputStream r3, int r4) {
        if (r4 <= 0) goto L9;
        if (r3 != null) goto L7;
        return newInstance(Internal.EMPTY_BYTE_ARRAY);
    L7:
        return new StreamDecoder(r3, r4, null);
    L9:
        throw new IllegalArgumentException("bufferSize must be > 0");
    }

    public static CodedInputStream newInstance(Iterable<ByteBuffer> r3) {
        if (UnsafeDirectNioDecoder.isSupported() == true) goto L7;
        return newInstance(new IterableByteBufferInputStream(r3));
    L7:
        return newInstance(r3, false);
    }

    static int readRawVarint32(InputStream r3) throws IOException {
        int r4 = r3.read();
        if (r4 == (-1)) goto L7;
        return readRawVarint32(r4, r3);
    L7:
        throw InvalidProtocolBufferException.truncatedMessage();
    }

    public void skipMessage(CodedOutputStream r3) throws IOException {
    L2:
        int r4 = readTag();
        if (r4 == 0) goto L7;
        checkRecursionLimit();
        this.recursionDepth++;
        boolean r5 = skipField(r4, r3);
        this.recursionDepth--;
        if (r5 == true) goto L2;
        return;
    }

    static CodedInputStream newInstance(Iterable<ByteBuffer> r5, boolean r6) {
        Iterator<ByteBuffer> r3 = r5.iterator();
        int r4 = 0;
        int r7 = 0;
    L4:
        if (r3.hasNext() == false) goto L13;
        ByteBuffer r8 = r3.next();
        r7 = r7 + r8.remaining();
        if (r8.hasArray() == true) goto L7;
        if (r8.isDirect() == true) goto L10;
        r4 = r4 | 4;
        goto L4
    L10:
        r4 = r4 | 2;
        goto L4
    L7:
        r4 = r4 | 1;
        goto L4
    L13:
        if (r4 != 2) goto L17;
        return new IterableDirectByteBufferDecoder(r5, r7, r6, null);
    L17:
        return newInstance(new IterableByteBufferInputStream(r5));
    }

    public static CodedInputStream newInstance(byte[] r3) {
        return newInstance(r3, 0, r3.length);
    }

    public static CodedInputStream newInstance(byte[] r3, int r4, int r5) {
        return newInstance(r3, r4, r5, false);
    }

    static CodedInputStream newInstance(byte[] r6, int r7, int r8, boolean r9) {
        ArrayDecoder r3 = new ArrayDecoder(r6, r7, r8, r9, null);
        r3.pushLimit(r8);     // Catch: InvalidProtocolBufferException -> L5
        return r3;
    L5:
        e = move-exception;
        throw new IllegalArgumentException(e);
    }

    public static CodedInputStream newInstance(ByteBuffer r3) {
        return newInstance(r3, false);
    }

    static CodedInputStream newInstance(ByteBuffer r3, boolean r4) {
        if (r3.hasArray() == false) goto L7;
        return newInstance(r3.array(), r3.arrayOffset() + r3.position(), r3.remaining(), r4);
    L7:
        if (r3.isDirect() == true) goto L9;
    L12:
        int r5 = r3.remaining();
        byte[] r6 = new byte[r5];
        r3.duplicate().get(r6);
        return newInstance(r6, 0, r5, true);
    L9:
        if (UnsafeDirectNioDecoder.isSupported() == false) goto L12;
        return new UnsafeDirectNioDecoder(r3, r4, null);
    }
}
