package com.google.protobuf;

import com.inmobi.media.core.config.models.AdConfig;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.nio.ByteBuffer;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: classes5.dex */
public abstract class CodedInputStream {
    private static final int DEFAULT_BUFFER_SIZE = 4096;
    private static final int DEFAULT_SIZE_LIMIT = Integer.MAX_VALUE;
    private static volatile int defaultRecursionLimit = 100;
    int recursionDepth;
    int recursionLimit;
    private boolean shouldDiscardUnknownFields;
    int sizeLimit;
    CodedInputStreamReader wrapper;

    /* JADX INFO: renamed from: com.google.protobuf.CodedInputStream$1, reason: invalid class name */
    static /* synthetic */ class AnonymousClass1 {
    }

    private static final class ArrayDecoder extends CodedInputStream {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final byte[] f45144a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final boolean f45145b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private int f45146c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private int f45147d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private int f45148e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private int f45149f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        private int f45150g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        private boolean f45151h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        private int f45152i;

        /* synthetic */ ArrayDecoder(byte[] r3, int r4, int r5, boolean r6, AnonymousClass1 r7) {
            this(r3, r4, r5, r6);
        }

        private void a() {
            int r3 = this.f45146c + this.f45147d;
            this.f45146c = r3;
            int r4 = r3 - this.f45149f;
            int r5 = this.f45152i;
            if (r4 <= r5) goto L6;
            int r6 = r4 - r5;
            this.f45147d = r6;
            this.f45146c = r3 - r6;
            return;
        L6:
            this.f45147d = 0;
        }

        private void b() {
            if ((this.f45146c - this.f45148e) < 10) goto L6;
            c();
            return;
        L6:
            d();
        }

        private void c() {
            int r3 = 0;
        L4:
            if (r3 >= 10) goto L10;
            byte[] r4 = this.f45144a;
            int r5 = this.f45148e;
            this.f45148e = r5 + 1;
            if (r4[r5] >= 0) goto L7;
            r3 = r3 + 1;
            goto L4
        L7:
            return;
        L10:
            throw InvalidProtocolBufferException.malformedVarint();
        }

        private void d() {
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

        @Override // com.google.protobuf.CodedInputStream
        public void checkLastTagWas(int r3) {
            if (this.f45150g != r3) goto L6;
            return;
        L6:
            throw InvalidProtocolBufferException.invalidEndTag();
        }

        @Override // com.google.protobuf.CodedInputStream
        public void enableAliasing(boolean r3) {
            this.f45151h = r3;
        }

        @Override // com.google.protobuf.CodedInputStream
        public int getBytesUntilLimit() {
            int r3 = this.f45152i;
            if (r3 != Integer.MAX_VALUE) goto L7;
            return -1;
        L7:
            return r3 - getTotalBytesRead();
        }

        @Override // com.google.protobuf.CodedInputStream
        public int getLastTag() {
            return this.f45150g;
        }

        @Override // com.google.protobuf.CodedInputStream
        public int getTotalBytesRead() {
            return this.f45148e - this.f45149f;
        }

        @Override // com.google.protobuf.CodedInputStream
        public boolean isAtEnd() {
            if (this.f45148e != this.f45146c) goto L6;
            return true;
        L6:
            return false;
        }

        @Override // com.google.protobuf.CodedInputStream
        public void popLimit(int r3) {
            this.f45152i = r3;
            a();
        }

        @Override // com.google.protobuf.CodedInputStream
        public int pushLimit(int r3) {
            if (r3 < 0) goto L14;
            int r4 = r3 + getTotalBytesRead();
            if (r4 < 0) goto L12;
            int r5 = this.f45152i;
            if (r4 > r5) goto L10;
            this.f45152i = r4;
            a();
            return r5;
        L10:
            throw InvalidProtocolBufferException.truncatedMessage();
        L12:
            throw InvalidProtocolBufferException.parseFailure();
        L14:
            throw InvalidProtocolBufferException.negativeSize();
        }

        @Override // com.google.protobuf.CodedInputStream
        public boolean readBool() {
            if (readRawVarint64() == 0) goto L6;
            return true;
        L6:
            return false;
        }

        @Override // com.google.protobuf.CodedInputStream
        public byte[] readByteArray() {
            return readRawBytes(readRawVarint32());
        }

        @Override // com.google.protobuf.CodedInputStream
        public ByteBuffer readByteBuffer() {
            int r3 = readRawVarint32();
            if (r3 <= 0) goto L14;
            int r4 = this.f45146c;
            int r5 = this.f45148e;
            if (r3 > (r4 - r5)) goto L14;
            if (this.f45145b == false) goto L9;
        L11:
            ByteBuffer r6 = ByteBuffer.wrap(Arrays.copyOfRange(this.f45144a, r5, r5 + r3));
        L12:
            this.f45148e += r3;
            return r6;
        L9:
            if (this.f45151h == false) goto L11;
            r6 = ByteBuffer.wrap(this.f45144a, r5, r3).slice();
        L14:
            if (r3 == 0) goto L16;
            if (r3 >= 0) goto L21;
            throw InvalidProtocolBufferException.negativeSize();
        L21:
            throw InvalidProtocolBufferException.truncatedMessage();
        L16:
            return Internal.EMPTY_BYTE_BUFFER;
        }

        @Override // com.google.protobuf.CodedInputStream
        public ByteString readBytes() {
            int r3 = readRawVarint32();
            if (r3 <= 0) goto L14;
            int r4 = this.f45146c;
            int r5 = this.f45148e;
            if (r3 > (r4 - r5)) goto L14;
            if (this.f45145b == true) goto L9;
        L11:
            ByteString r6 = ByteString.copyFrom(this.f45144a, r5, r3);
        L12:
            this.f45148e += r3;
            return r6;
        L9:
            if (this.f45151h == false) goto L11;
            r6 = ByteString.wrap(this.f45144a, r5, r3);
        L14:
            if (r3 != 0) goto L18;
            return ByteString.EMPTY;
        L18:
            return ByteString.wrap(readRawBytes(r3));
        }

        @Override // com.google.protobuf.CodedInputStream
        public double readDouble() {
            return Double.longBitsToDouble(readRawLittleEndian64());
        }

        @Override // com.google.protobuf.CodedInputStream
        public int readEnum() {
            return readRawVarint32();
        }

        @Override // com.google.protobuf.CodedInputStream
        public int readFixed32() {
            return readRawLittleEndian32();
        }

        @Override // com.google.protobuf.CodedInputStream
        public long readFixed64() {
            return readRawLittleEndian64();
        }

        @Override // com.google.protobuf.CodedInputStream
        public float readFloat() {
            return Float.intBitsToFloat(readRawLittleEndian32());
        }

        @Override // com.google.protobuf.CodedInputStream
        public void readGroup(int r3, MessageLite.Builder r4, ExtensionRegistryLite r5) {
            checkRecursionLimit();
            this.recursionDepth++;
            r4.mergeFrom(this, r5);
            checkLastTagWas(WireFormat.makeTag(r3, 4));
            this.recursionDepth--;
        }

        @Override // com.google.protobuf.CodedInputStream
        public int readInt32() {
            return readRawVarint32();
        }

        @Override // com.google.protobuf.CodedInputStream
        public long readInt64() {
            return readRawVarint64();
        }

        @Override // com.google.protobuf.CodedInputStream
        public void readMessage(MessageLite.Builder r3, ExtensionRegistryLite r4) {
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

        @Override // com.google.protobuf.CodedInputStream
        public byte readRawByte() {
            int r3 = this.f45148e;
            if (r3 == this.f45146c) goto L7;
            byte[] r4 = this.f45144a;
            this.f45148e = r3 + 1;
            return r4[r3];
        L7:
            throw InvalidProtocolBufferException.truncatedMessage();
        }

        @Override // com.google.protobuf.CodedInputStream
        public byte[] readRawBytes(int r3) {
            if (r3 <= 0) goto L7;
            int r4 = this.f45146c;
            int r5 = this.f45148e;
            if (r3 > (r4 - r5)) goto L7;
            int r6 = r3 + r5;
            this.f45148e = r6;
            return Arrays.copyOfRange(this.f45144a, r5, r6);
        L7:
            if (r3 > 0) goto L14;
            if (r3 != 0) goto L12;
            return Internal.EMPTY_BYTE_ARRAY;
        L12:
            throw InvalidProtocolBufferException.negativeSize();
        L14:
            throw InvalidProtocolBufferException.truncatedMessage();
        }

        @Override // com.google.protobuf.CodedInputStream
        public int readRawLittleEndian32() {
            int r3 = this.f45148e;
            if ((this.f45146c - r3) < 4) goto L7;
            byte[] r4 = this.f45144a;
            this.f45148e = r3 + 4;
            int r5 = ((r4[r3] & AdConfig.NETWORK_LOAD_LIMIT_DISABLED) | ((r4[r3 + 1] & AdConfig.NETWORK_LOAD_LIMIT_DISABLED) << 8)) | ((r4[r3 + 2] & AdConfig.NETWORK_LOAD_LIMIT_DISABLED) << 16);
            return ((r4[r3 + 3] & AdConfig.NETWORK_LOAD_LIMIT_DISABLED) << 24) | r5;
        L7:
            throw InvalidProtocolBufferException.truncatedMessage();
        }

        @Override // com.google.protobuf.CodedInputStream
        public long readRawLittleEndian64() {
            int r3 = this.f45148e;
            if ((this.f45146c - r3) < 8) goto L7;
            byte[] r4 = this.f45144a;
            this.f45148e = r3 + 8;
            long r5 = ((((((((long) r4[r3]) & 255) | ((((long) r4[r3 + 1]) & 255) << 8)) | ((((long) r4[r3 + 2]) & 255) << 16)) | ((((long) r4[r3 + 3]) & 255) << 24)) | ((((long) r4[r3 + 4]) & 255) << 32)) | ((((long) r4[r3 + 5]) & 255) << 40)) | ((((long) r4[r3 + 6]) & 255) << 48);
            return ((((long) r4[r3 + 7]) & 255) << 56) | r5;
        L7:
            throw InvalidProtocolBufferException.truncatedMessage();
        }

        @Override // com.google.protobuf.CodedInputStream
        public int readRawVarint32() {
            int r3 = this.f45148e;
            int r4 = this.f45146c;
            if (r4 == r3) goto L36;
            byte[] r5 = this.f45144a;
            int r6 = r3 + 1;
            byte r7 = r5[r3];
            if (r7 < 0) goto L10;
            this.f45148e = r6;
            return r7;
        L10:
            if ((r4 - r6) < 9) goto L36;
            int r8 = r3 + 2;
            int r9 = (r5[r6] << 7) ^ r7;
            if (r9 >= 0) goto L15;
            int r10 = r9 ^ (-128);
        L40:
            this.f45148e = r8;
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

        @Override // com.google.protobuf.CodedInputStream
        public long readRawVarint64() {
            int r3 = this.f45148e;
            int r4 = this.f45146c;
            if (r4 == r3) goto L40;
            byte[] r5 = this.f45144a;
            int r6 = r3 + 1;
            byte r7 = r5[r3];
            if (r7 < 0) goto L10;
            this.f45148e = r6;
            return r7;
        L10:
            if ((r4 - r6) < 9) goto L40;
            int r8 = r3 + 2;
            int r9 = (r5[r6] << 7) ^ r7;
            if (r9 >= 0) goto L15;
            long r10 = r9 ^ (-128);
        L43:
            this.f45148e = r8;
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

        @Override // com.google.protobuf.CodedInputStream
        long readRawVarint64SlowPath() {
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

        @Override // com.google.protobuf.CodedInputStream
        public int readSFixed32() {
            return readRawLittleEndian32();
        }

        @Override // com.google.protobuf.CodedInputStream
        public long readSFixed64() {
            return readRawLittleEndian64();
        }

        @Override // com.google.protobuf.CodedInputStream
        public int readSInt32() {
            return CodedInputStream.decodeZigZag32(readRawVarint32());
        }

        @Override // com.google.protobuf.CodedInputStream
        public long readSInt64() {
            return CodedInputStream.decodeZigZag64(readRawVarint64());
        }

        @Override // com.google.protobuf.CodedInputStream
        public String readString() {
            int r3 = readRawVarint32();
            if (r3 <= 0) goto L8;
            int r4 = this.f45146c;
            int r5 = this.f45148e;
            if (r3 > (r4 - r5)) goto L8;
            String r6 = new String(this.f45144a, r5, r3, Internal.UTF_8);
            this.f45148e += r3;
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

        @Override // com.google.protobuf.CodedInputStream
        public String readStringRequireUtf8() {
            int r3 = readRawVarint32();
            if (r3 <= 0) goto L8;
            int r4 = this.f45146c;
            int r5 = this.f45148e;
            if (r3 > (r4 - r5)) goto L8;
            String r6 = Utf8.h(this.f45144a, r5, r3);
            this.f45148e += r3;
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

        @Override // com.google.protobuf.CodedInputStream
        public int readTag() {
            if (isAtEnd() == false) goto L6;
            this.f45150g = 0;
            return 0;
        L6:
            int r3 = readRawVarint32();
            this.f45150g = r3;
            if (WireFormat.getTagFieldNumber(r3) == 0) goto L11;
            return this.f45150g;
        L11:
            throw InvalidProtocolBufferException.invalidTag();
        }

        @Override // com.google.protobuf.CodedInputStream
        public int readUInt32() {
            return readRawVarint32();
        }

        @Override // com.google.protobuf.CodedInputStream
        public long readUInt64() {
            return readRawVarint64();
        }

        @Override // com.google.protobuf.CodedInputStream
        public void readUnknownGroup(int r3, MessageLite.Builder r4) {
            readGroup(r3, r4, ExtensionRegistryLite.getEmptyRegistry());
        }

        @Override // com.google.protobuf.CodedInputStream
        public void resetSizeCounter() {
            this.f45149f = this.f45148e;
        }

        @Override // com.google.protobuf.CodedInputStream
        public boolean skipField(int r5) {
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
            b();
            return true;
        }

        @Override // com.google.protobuf.CodedInputStream
        public void skipRawBytes(int r3) {
            if (r3 < 0) goto L7;
            int r4 = this.f45146c;
            int r5 = this.f45148e;
            if (r3 > (r4 - r5)) goto L7;
            this.f45148e = r5 + r3;
            return;
        L7:
            if (r3 >= 0) goto L11;
            throw InvalidProtocolBufferException.negativeSize();
        L11:
            throw InvalidProtocolBufferException.truncatedMessage();
        }

        private ArrayDecoder(byte[] r3, int r4, int r5, boolean r6) {
            super(null);
            this.f45152i = Integer.MAX_VALUE;
            this.f45144a = r3;
            this.f45146c = r5 + r4;
            this.f45148e = r4;
            this.f45149f = r4;
            this.f45145b = r6;
        }

        @Override // com.google.protobuf.CodedInputStream
        public MessageLite readGroup(int r3, Parser r4, ExtensionRegistryLite r5) {
            checkRecursionLimit();
            this.recursionDepth++;
            MessageLite r6 = (MessageLite) r4.parsePartialFrom(this, r5);
            checkLastTagWas(WireFormat.makeTag(r3, 4));
            this.recursionDepth--;
            return r6;
        }

        @Override // com.google.protobuf.CodedInputStream
        public boolean skipField(int r5, CodedOutputStream r6) {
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

        @Override // com.google.protobuf.CodedInputStream
        public MessageLite readMessage(Parser r3, ExtensionRegistryLite r4) {
            int r5 = readRawVarint32();
            checkRecursionLimit();
            int r6 = pushLimit(r5);
            this.recursionDepth++;
            MessageLite r7 = (MessageLite) r3.parsePartialFrom(this, r4);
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

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final Iterable f45153a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final Iterator f45154b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private ByteBuffer f45155c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private final boolean f45156d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private boolean f45157e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private int f45158f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        private int f45159g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        private int f45160h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        private int f45161i;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        private int f45162j;

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        private int f45163k;

        /* JADX INFO: renamed from: l, reason: collision with root package name */
        private long f45164l;

        /* JADX INFO: renamed from: m, reason: collision with root package name */
        private long f45165m;

        /* JADX INFO: renamed from: n, reason: collision with root package name */
        private long f45166n;

        /* JADX INFO: renamed from: o, reason: collision with root package name */
        private long f45167o;

        /* synthetic */ IterableDirectByteBufferDecoder(Iterable r3, int r4, boolean r5, AnonymousClass1 r6) {
            this(r3, r4, r5);
        }

        private long a() {
            return this.f45167o - this.f45164l;
        }

        private void b() {
            if (this.f45154b.hasNext() == false) goto L7;
            h();
            return;
        L7:
            throw InvalidProtocolBufferException.truncatedMessage();
        }

        private void c(byte[] r10, int r11, int r12) {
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
            if (r12 > e()) goto L11;
            int r3 = r12;
        L6:
            if (r3 <= 0) goto L21;
            if (a() != 0) goto L10;
            b();
        L10:
            int r4 = Math.min(r3, (int) a());
            long r7 = r4;
            UnsafeUtil.p(this.f45164l, r10, (r12 - r3) + r11, r7);
            r3 = r3 - r4;
            this.f45164l += r7;
            goto L6
        }

        private void d() {
            int r3 = this.f45158f + this.f45159g;
            this.f45158f = r3;
            int r4 = r3 - this.f45163k;
            int r5 = this.f45160h;
            if (r4 <= r5) goto L6;
            int r6 = r4 - r5;
            this.f45159g = r6;
            this.f45158f = r3 - r6;
            return;
        L6:
            this.f45159g = 0;
        }

        private int e() {
            return (int) ((((long) (this.f45158f - this.f45162j)) - this.f45164l) + this.f45165m);
        }

        private void f() {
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

        private ByteBuffer g(int r4, int r5) {
            int r3 = this.f45155c.position();
            int r6 = this.f45155c.limit();
            ByteBuffer r7 = this.f45155c;
            r7.position(r4);     // Catch: Throwable -> L6 IllegalArgumentException -> L8
            r7.limit(r5);     // Catch: Throwable -> L6 IllegalArgumentException -> L8
            ByteBuffer r8 = this.f45155c.slice();     // Catch: Throwable -> L6 IllegalArgumentException -> L8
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

        private void h() {
            ByteBuffer r3 = (ByteBuffer) this.f45154b.next();
            this.f45155c = r3;
            this.f45162j += (int) (this.f45164l - this.f45165m);
            long r4 = r3.position();
            this.f45164l = r4;
            this.f45165m = r4;
            this.f45167o = this.f45155c.limit();
            long r5 = UnsafeUtil.k(this.f45155c);
            this.f45166n = r5;
            this.f45164l += r5;
            this.f45165m += r5;
            this.f45167o += r5;
        }

        @Override // com.google.protobuf.CodedInputStream
        public void checkLastTagWas(int r3) {
            if (this.f45161i != r3) goto L6;
            return;
        L6:
            throw InvalidProtocolBufferException.invalidEndTag();
        }

        @Override // com.google.protobuf.CodedInputStream
        public void enableAliasing(boolean r3) {
            this.f45157e = r3;
        }

        @Override // com.google.protobuf.CodedInputStream
        public int getBytesUntilLimit() {
            int r3 = this.f45160h;
            if (r3 != Integer.MAX_VALUE) goto L7;
            return -1;
        L7:
            return r3 - getTotalBytesRead();
        }

        @Override // com.google.protobuf.CodedInputStream
        public int getLastTag() {
            return this.f45161i;
        }

        @Override // com.google.protobuf.CodedInputStream
        public int getTotalBytesRead() {
            return (int) ((((long) (this.f45162j - this.f45163k)) + this.f45164l) - this.f45165m);
        }

        @Override // com.google.protobuf.CodedInputStream
        public boolean isAtEnd() {
            if (((((long) this.f45162j) + this.f45164l) - this.f45165m) != this.f45158f) goto L6;
            return true;
        L6:
            return false;
        }

        @Override // com.google.protobuf.CodedInputStream
        public void popLimit(int r3) {
            this.f45160h = r3;
            d();
        }

        @Override // com.google.protobuf.CodedInputStream
        public int pushLimit(int r3) {
            if (r3 < 0) goto L10;
            int r4 = r3 + getTotalBytesRead();
            int r5 = this.f45160h;
            if (r4 > r5) goto L8;
            this.f45160h = r4;
            d();
            return r5;
        L8:
            throw InvalidProtocolBufferException.truncatedMessage();
        L10:
            throw InvalidProtocolBufferException.negativeSize();
        }

        @Override // com.google.protobuf.CodedInputStream
        public boolean readBool() {
            if (readRawVarint64() == 0) goto L6;
            return true;
        L6:
            return false;
        }

        @Override // com.google.protobuf.CodedInputStream
        public byte[] readByteArray() {
            return readRawBytes(readRawVarint32());
        }

        @Override // com.google.protobuf.CodedInputStream
        public ByteBuffer readByteBuffer() {
            int r3 = readRawVarint32();
            if (r3 <= 0) goto L14;
            long r6 = r3;
            if (r6 > a()) goto L14;
            if (this.f45156d == false) goto L9;
        L12:
            byte[] r4 = new byte[r3];
            UnsafeUtil.p(this.f45164l, r4, 0, r6);
            this.f45164l += r6;
            return ByteBuffer.wrap(r4);
        L9:
            if (this.f45157e == false) goto L12;
            long r5 = this.f45164l + r6;
            this.f45164l = r5;
            long r7 = this.f45166n;
            return g((int) ((r5 - r7) - r6), (int) (r5 - r7));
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
            if (r3 > e()) goto L19;
            byte[] r8 = new byte[r3];
            c(r8, 0, r3);
            return ByteBuffer.wrap(r8);
        }

        @Override // com.google.protobuf.CodedInputStream
        public ByteString readBytes() {
            int r3 = readRawVarint32();
            if (r3 <= 0) goto L14;
            long r6 = r3;
            long r4 = this.f45167o;
            long r5 = this.f45164l;
            if (r6 > (r4 - r5)) goto L14;
            if (this.f45156d == true) goto L9;
        L12:
            byte[] r7 = new byte[r3];
            UnsafeUtil.p(r5, r7, 0, r6);
            this.f45164l += r6;
            return ByteString.wrap(r7);
        L9:
            if (this.f45157e == false) goto L12;
            int r8 = (int) (r5 - this.f45166n);
            ByteString r9 = ByteString.wrap(g(r8, r3 + r8));
            this.f45164l += r6;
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
            if (r3 > e()) goto L31;
            if (this.f45156d == true) goto L20;
        L29:
            byte[] r10 = new byte[r3];
            c(r10, 0, r3);
            return ByteString.wrap(r10);
        L20:
            if (this.f45157e == false) goto L29;
            ArrayList r11 = new ArrayList();
        L22:
            if (r3 <= 0) goto L28;
            if (a() != 0) goto L26;
            b();
        L26:
            int r12 = Math.min(r3, (int) a());
            int r13 = (int) (this.f45164l - this.f45166n);
            r11.add(ByteString.wrap(g(r13, r13 + r12)));
            r3 = r3 - r12;
            this.f45164l += (long) r12;
            goto L22
        L28:
            return ByteString.copyFrom(r11);
        }

        @Override // com.google.protobuf.CodedInputStream
        public double readDouble() {
            return Double.longBitsToDouble(readRawLittleEndian64());
        }

        @Override // com.google.protobuf.CodedInputStream
        public int readEnum() {
            return readRawVarint32();
        }

        @Override // com.google.protobuf.CodedInputStream
        public int readFixed32() {
            return readRawLittleEndian32();
        }

        @Override // com.google.protobuf.CodedInputStream
        public long readFixed64() {
            return readRawLittleEndian64();
        }

        @Override // com.google.protobuf.CodedInputStream
        public float readFloat() {
            return Float.intBitsToFloat(readRawLittleEndian32());
        }

        @Override // com.google.protobuf.CodedInputStream
        public void readGroup(int r3, MessageLite.Builder r4, ExtensionRegistryLite r5) {
            checkRecursionLimit();
            this.recursionDepth++;
            r4.mergeFrom(this, r5);
            checkLastTagWas(WireFormat.makeTag(r3, 4));
            this.recursionDepth--;
        }

        @Override // com.google.protobuf.CodedInputStream
        public int readInt32() {
            return readRawVarint32();
        }

        @Override // com.google.protobuf.CodedInputStream
        public long readInt64() {
            return readRawVarint64();
        }

        @Override // com.google.protobuf.CodedInputStream
        public void readMessage(MessageLite.Builder r3, ExtensionRegistryLite r4) {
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

        @Override // com.google.protobuf.CodedInputStream
        public byte readRawByte() {
            if (a() != 0) goto L5;
            b();
        L5:
            long r3 = this.f45164l;
            this.f45164l = 1 + r3;
            return UnsafeUtil.x(r3);
        }

        @Override // com.google.protobuf.CodedInputStream
        public byte[] readRawBytes(int r8) {
            if (r8 < 0) goto L7;
            long r5 = r8;
            if (r5 > a()) goto L7;
            byte[] r3 = new byte[r8];
            UnsafeUtil.p(this.f45164l, r3, 0, r5);
            this.f45164l += r5;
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
            if (r8 > e()) goto L12;
            byte[] r4 = new byte[r8];
            c(r4, 0, r8);
            return r4;
        }

        @Override // com.google.protobuf.CodedInputStream
        public int readRawLittleEndian32() {
            if (a() < 4) goto L7;
            long r3 = this.f45164l;
            this.f45164l = 4 + r3;
            int r4 = ((UnsafeUtil.x(r3) & AdConfig.NETWORK_LOAD_LIMIT_DISABLED) | ((UnsafeUtil.x(1 + r3) & AdConfig.NETWORK_LOAD_LIMIT_DISABLED) << 8)) | ((UnsafeUtil.x(2 + r3) & AdConfig.NETWORK_LOAD_LIMIT_DISABLED) << 16);
            return ((UnsafeUtil.x(r3 + 3) & AdConfig.NETWORK_LOAD_LIMIT_DISABLED) << 24) | r4;
        L7:
            return (((readRawByte() & AdConfig.NETWORK_LOAD_LIMIT_DISABLED) | ((readRawByte() & AdConfig.NETWORK_LOAD_LIMIT_DISABLED) << 8)) | ((readRawByte() & AdConfig.NETWORK_LOAD_LIMIT_DISABLED) << 16)) | ((readRawByte() & AdConfig.NETWORK_LOAD_LIMIT_DISABLED) << 24);
        }

        @Override // com.google.protobuf.CodedInputStream
        public long readRawLittleEndian64() {
            if (a() < 8) goto L7;
            long r13 = this.f45164l;
            this.f45164l = 8 + r13;
            long r3 = ((long) UnsafeUtil.x(r13)) & 255;
            byte r4 = UnsafeUtil.x(1 + r13);
            char r15 = '8';
            long r5 = (((((r3 | ((((long) r4) & 255) << 8)) | ((((long) UnsafeUtil.x(2 + r13)) & 255) << 16)) | ((((long) UnsafeUtil.x(3 + r13)) & 255) << 24)) | ((((long) UnsafeUtil.x(4 + r13)) & 255) << 32)) | ((((long) UnsafeUtil.x(5 + r13)) & 255) << 40)) | ((((long) UnsafeUtil.x(6 + r13)) & 255) << 48);
            byte r6 = UnsafeUtil.x(r13 + 7);
        L6:
            return r5 | ((((long) r6) & 255) << r15);
        L7:
            r15 = '8';
            r5 = ((((((((long) readRawByte()) & 255) | ((((long) readRawByte()) & 255) << 8)) | ((((long) readRawByte()) & 255) << 16)) | ((((long) readRawByte()) & 255) << 24)) | ((((long) readRawByte()) & 255) << 32)) | ((((long) readRawByte()) & 255) << 40)) | ((((long) readRawByte()) & 255) << 48);
            r6 = readRawByte();
            goto L6
        }

        @Override // com.google.protobuf.CodedInputStream
        public int readRawVarint32() {
            long r3 = this.f45164l;
            if (this.f45167o == r3) goto L36;
            long r4 = r3 + 1;
            byte r6 = UnsafeUtil.x(r3);
            if (r6 < 0) goto L10;
            this.f45164l++;
            return r6;
        L10:
            if ((this.f45167o - this.f45164l) < 10) goto L36;
            long r5 = 2 + r3;
            int r7 = (UnsafeUtil.x(r4) << 7) ^ r6;
            if (r7 >= 0) goto L15;
            int r8 = r7 ^ (-128);
        L40:
            this.f45164l = r5;
            return r8;
        L15:
            long r9 = 3 + r3;
            int r10 = (UnsafeUtil.x(r5) << 14) ^ r7;
            if (r10 < 0) goto L19;
            r8 = r10 ^ 16256;
        L18:
            r5 = r9;
            goto L40
        L19:
            long r11 = 4 + r3;
            int r12 = r10 ^ (UnsafeUtil.x(r9) << 21);
            if (r12 >= 0) goto L23;
            r8 = (-2080896) ^ r12;
        L22:
            r5 = r11;
            goto L40
        L23:
            r9 = 5 + r3;
            byte r13 = UnsafeUtil.x(r11);
            int r14 = (r12 ^ (r13 << 28)) ^ 266354560;
            if (r13 >= 0) goto L38;
            r11 = 6 + r3;
            if (UnsafeUtil.x(r9) >= 0) goto L39;
            r9 = 7 + r3;
            if (UnsafeUtil.x(r11) >= 0) goto L38;
            r11 = 8 + r3;
            if (UnsafeUtil.x(r9) >= 0) goto L39;
            r9 = 9 + r3;
            if (UnsafeUtil.x(r11) >= 0) goto L38;
            long r15 = r3 + 10;
            if (UnsafeUtil.x(r9) < 0) goto L36;
            r8 = r14;
            r5 = r15;
        L39:
            r8 = r14;
        L38:
            r8 = r14;
        L36:
            return (int) readRawVarint64SlowPath();
        }

        @Override // com.google.protobuf.CodedInputStream
        public long readRawVarint64() {
            long r3 = this.f45164l;
            if (this.f45167o == r3) goto L41;
            long r4 = r3 + 1;
            byte r6 = UnsafeUtil.x(r3);
            if (r6 < 0) goto L10;
            this.f45164l++;
            return r6;
        L10:
            if ((this.f45167o - this.f45164l) < 10) goto L41;
            long r5 = 2 + r3;
            int r7 = (UnsafeUtil.x(r4) << 7) ^ r6;
            if (r7 >= 0) goto L15;
            long r8 = r7 ^ (-128);
        L44:
            this.f45164l = r5;
            return r8;
        L15:
            long r9 = 3 + r3;
            int r10 = (UnsafeUtil.x(r5) << 14) ^ r7;
            if (r10 < 0) goto L18;
            r8 = r10 ^ 16256;
            r5 = r9;
            goto L44
        L18:
            long r11 = 4 + r3;
            int r12 = r10 ^ (UnsafeUtil.x(r9) << 21);
            if (r12 >= 0) goto L21;
            r8 = (-2080896) ^ r12;
            r5 = r11;
            goto L44
        L21:
            long r13 = 5 + r3;
            long r14 = (((long) UnsafeUtil.x(r11)) << 28) ^ r12;
            if (r14 < 0) goto L26;
            long r15 = 266354560;
        L24:
            r8 = r15 ^ r14;
        L25:
            r5 = r13;
            goto L44
        L26:
            long r16 = 6 + r3;
            long r17 = r14 ^ (((long) UnsafeUtil.x(r13)) << 35);
            if (r17 >= 0) goto L30;
            long r18 = -34093383808L;
        L29:
            r8 = r18 ^ r17;
            r5 = r16;
            goto L44
        L30:
            r13 = 7 + r3;
            r14 = r17 ^ (((long) UnsafeUtil.x(r16)) << 42);
            if (r14 < 0) goto L33;
            r15 = 4363953127296L;
            goto L24
        L33:
            r16 = 8 + r3;
            r17 = r14 ^ (((long) UnsafeUtil.x(r13)) << 49);
            if (r17 >= 0) goto L36;
            r18 = -558586000294016L;
            goto L29
        L36:
            r13 = 9 + r3;
            long r19 = (r17 ^ (((long) UnsafeUtil.x(r16)) << 56)) ^ 71499008037633920L;
            if (r19 >= 0) goto L43;
            long r20 = r3 + 10;
            if (UnsafeUtil.x(r13) < 0) goto L41;
            r5 = r20;
            r8 = r19;
            goto L44
        L43:
            r8 = r19;
        L41:
            return readRawVarint64SlowPath();
        }

        @Override // com.google.protobuf.CodedInputStream
        long readRawVarint64SlowPath() {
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

        @Override // com.google.protobuf.CodedInputStream
        public int readSFixed32() {
            return readRawLittleEndian32();
        }

        @Override // com.google.protobuf.CodedInputStream
        public long readSFixed64() {
            return readRawLittleEndian64();
        }

        @Override // com.google.protobuf.CodedInputStream
        public int readSInt32() {
            return CodedInputStream.decodeZigZag32(readRawVarint32());
        }

        @Override // com.google.protobuf.CodedInputStream
        public long readSInt64() {
            return CodedInputStream.decodeZigZag64(readRawVarint64());
        }

        @Override // com.google.protobuf.CodedInputStream
        public String readString() {
            int r3 = readRawVarint32();
            if (r3 <= 0) goto L8;
            long r6 = r3;
            long r4 = this.f45167o;
            long r5 = this.f45164l;
            if (r6 > (r4 - r5)) goto L8;
            byte[] r7 = new byte[r3];
            UnsafeUtil.p(r5, r7, 0, r6);
            String r8 = new String(r7, Internal.UTF_8);
            this.f45164l += r6;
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
            if (r3 > e()) goto L13;
            byte[] r9 = new byte[r3];
            c(r9, 0, r3);
            return new String(r9, Internal.UTF_8);
        }

        @Override // com.google.protobuf.CodedInputStream
        public String readStringRequireUtf8() {
            int r3 = readRawVarint32();
            if (r3 <= 0) goto L8;
            long r4 = r3;
            long r5 = this.f45167o;
            long r6 = this.f45164l;
            if (r4 > (r5 - r6)) goto L8;
            String r7 = Utf8.g(this.f45155c, (int) (r6 - this.f45165m), r3);
            this.f45164l += r4;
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
            if (r3 > e()) goto L13;
            byte[] r8 = new byte[r3];
            c(r8, 0, r3);
            return Utf8.h(r8, 0, r3);
        }

        @Override // com.google.protobuf.CodedInputStream
        public int readTag() {
            if (isAtEnd() == false) goto L6;
            this.f45161i = 0;
            return 0;
        L6:
            int r3 = readRawVarint32();
            this.f45161i = r3;
            if (WireFormat.getTagFieldNumber(r3) == 0) goto L11;
            return this.f45161i;
        L11:
            throw InvalidProtocolBufferException.invalidTag();
        }

        @Override // com.google.protobuf.CodedInputStream
        public int readUInt32() {
            return readRawVarint32();
        }

        @Override // com.google.protobuf.CodedInputStream
        public long readUInt64() {
            return readRawVarint64();
        }

        @Override // com.google.protobuf.CodedInputStream
        public void readUnknownGroup(int r3, MessageLite.Builder r4) {
            readGroup(r3, r4, ExtensionRegistryLite.getEmptyRegistry());
        }

        @Override // com.google.protobuf.CodedInputStream
        public void resetSizeCounter() {
            this.f45163k = (int) ((((long) this.f45162j) + this.f45164l) - this.f45165m);
        }

        @Override // com.google.protobuf.CodedInputStream
        public boolean skipField(int r5) {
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
            f();
            return true;
        }

        @Override // com.google.protobuf.CodedInputStream
        public void skipRawBytes(int r7) {
            if (r7 >= 0) goto L4;
        L11:
            if (r7 >= 0) goto L15;
            throw InvalidProtocolBufferException.negativeSize();
        L15:
            throw InvalidProtocolBufferException.truncatedMessage();
        L4:
            if (r7 > ((((long) (this.f45158f - this.f45162j)) - this.f45164l) + this.f45165m)) goto L11;
        L5:
            if (r7 <= 0) goto L10;
            if (a() != 0) goto L9;
            b();
        L9:
            int r3 = Math.min(r7, (int) a());
            r7 = r7 - r3;
            this.f45164l += (long) r3;
            goto L5
        }

        private IterableDirectByteBufferDecoder(Iterable r3, int r4, boolean r5) {
            super(null);
            this.f45160h = Integer.MAX_VALUE;
            this.f45158f = r4;
            this.f45153a = r3;
            this.f45154b = r3.iterator();
            this.f45156d = r5;
            this.f45162j = 0;
            this.f45163k = 0;
            if (r4 != 0) goto L6;
            this.f45155c = Internal.EMPTY_BYTE_BUFFER;
            this.f45164l = 0;
            this.f45165m = 0;
            this.f45167o = 0;
            this.f45166n = 0;
            return;
        L6:
            h();
        }

        @Override // com.google.protobuf.CodedInputStream
        public MessageLite readGroup(int r3, Parser r4, ExtensionRegistryLite r5) {
            checkRecursionLimit();
            this.recursionDepth++;
            MessageLite r6 = (MessageLite) r4.parsePartialFrom(this, r5);
            checkLastTagWas(WireFormat.makeTag(r3, 4));
            this.recursionDepth--;
            return r6;
        }

        @Override // com.google.protobuf.CodedInputStream
        public boolean skipField(int r5, CodedOutputStream r6) {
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

        @Override // com.google.protobuf.CodedInputStream
        public MessageLite readMessage(Parser r3, ExtensionRegistryLite r4) {
            int r5 = readRawVarint32();
            checkRecursionLimit();
            int r6 = pushLimit(r5);
            this.recursionDepth++;
            MessageLite r7 = (MessageLite) r3.parsePartialFrom(this, r4);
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

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final InputStream f45168a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final byte[] f45169b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private int f45170c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private int f45171d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private int f45172e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private int f45173f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        private int f45174g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        private int f45175h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        private RefillCallback f45176i;

        private interface RefillCallback {
            void onRefill();
        }

        private class SkippedDataSink implements RefillCallback {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            private int f45177a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            private ByteArrayOutputStream f45178b;

            /* JADX INFO: renamed from: c, reason: collision with root package name */
            final /* synthetic */ StreamDecoder f45179c;

            @Override // com.google.protobuf.CodedInputStream.StreamDecoder.RefillCallback
            public void onRefill() {
                if (this.f45178b != null) goto L5;
                this.f45178b = new ByteArrayOutputStream();
            L5:
                this.f45178b.write(StreamDecoder.b(this.f45179c), this.f45177a, StreamDecoder.a(this.f45179c) - this.f45177a);
                this.f45177a = 0;
            }
        }

        /* synthetic */ StreamDecoder(InputStream r3, int r4, AnonymousClass1 r5) {
            this(r3, r4);
        }

        static /* synthetic */ int a(StreamDecoder r3) {
            return r3.f45172e;
        }

        static /* synthetic */ byte[] b(StreamDecoder r3) {
            return r3.f45169b;
        }

        private static int c(InputStream r3) {
            return r3.available();
        L4:
            e = move-exception;
            e.setThrownFromInputStream();
            throw e;
        }

        private static int d(InputStream r3, byte[] r4, int r5, int r6) {
            return r3.read(r4, r5, r6);
        L4:
            e = move-exception;
            e.setThrownFromInputStream();
            throw e;
        }

        private ByteString e(int r6) {
            byte[] r3 = g(r6);
            if (r3 != null) goto L5;
            int r4 = this.f45172e;
            int r5 = this.f45170c;
            int r7 = r5 - r4;
            this.f45174g += r5;
            this.f45172e = 0;
            this.f45170c = 0;
            List r8 = h(r6 - r7);
            byte[] r9 = new byte[r6];
            System.arraycopy(this.f45169b, r4, r9, 0, r7);
            Iterator r10 = r8.iterator();
        L8:
            if (r10.hasNext() == false) goto L11;
            byte[] r11 = (byte[]) r10.next();
            System.arraycopy(r11, 0, r9, r7, r11.length);
            r7 = r7 + r11.length;
            goto L8
        L11:
            return ByteString.wrap(r9);
        L5:
            return ByteString.copyFrom(r3);
        }

        private byte[] f(int r5, boolean r6) {
            byte[] r3 = g(r5);
            if (r3 == null) goto L8;
            if (r6 == true) goto L6;
            return r3;
        L6:
            return (byte[]) r3.clone();
        L8:
            int r7 = this.f45172e;
            int r4 = this.f45170c;
            int r8 = r4 - r7;
            this.f45174g += r4;
            this.f45172e = 0;
            this.f45170c = 0;
            List r9 = h(r5 - r8);
            byte[] r10 = new byte[r5];
            System.arraycopy(this.f45169b, r7, r10, 0, r8);
            Iterator r11 = r9.iterator();
        L10:
            if (r11.hasNext() == false) goto L12;
            byte[] r12 = (byte[]) r11.next();
            System.arraycopy(r12, 0, r10, r8, r12.length);
            r8 = r8 + r12.length;
            goto L10
        L12:
            return r10;
        }

        private byte[] g(int r6) {
            if (r6 == 0) goto L4;
            if (r6 < 0) goto L30;
            int r3 = this.f45174g;
            int r4 = this.f45172e;
            int r5 = (r3 + r4) + r6;
            if ((r5 - this.sizeLimit) > 0) goto L28;
            int r7 = this.f45175h;
            if (r5 > r7) goto L25;
            int r8 = this.f45170c - r4;
            int r9 = r6 - r8;
            if (r9 >= 4096) goto L13;
        L17:
            byte[] r10 = new byte[r6];
            System.arraycopy(this.f45169b, this.f45172e, r10, 0, r8);
            this.f45174g += this.f45170c;
            this.f45172e = 0;
            this.f45170c = 0;
        L18:
            if (r8 >= r6) goto L24;
            int r11 = d(this.f45168a, r10, r8, r6 - r8);
            if (r11 == (-1)) goto L23;
            this.f45174g += r11;
            r8 = r8 + r11;
            goto L18
        L23:
            throw InvalidProtocolBufferException.truncatedMessage();
        L24:
            return r10;
        L13:
            if (r9 <= c(this.f45168a)) goto L17;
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

        private List h(int r7) {
            ArrayList r3 = new ArrayList();
        L3:
            if (r7 <= 0) goto L12;
            int r4 = Math.min(r7, 4096);
            byte[] r5 = new byte[r4];
            int r6 = 0;
        L5:
            if (r6 >= r4) goto L11;
            int r8 = this.f45168a.read(r5, r6, r4 - r6);
            if (r8 == (-1)) goto L10;
            this.f45174g += r8;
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

        private void i() {
            int r3 = this.f45170c + this.f45171d;
            this.f45170c = r3;
            int r4 = this.f45174g + r3;
            int r5 = this.f45175h;
            if (r4 <= r5) goto L6;
            int r6 = r4 - r5;
            this.f45171d = r6;
            this.f45170c = r3 - r6;
            return;
        L6:
            this.f45171d = 0;
        }

        private void j(int r3) {
            if (p(r3) == false) goto L5;
            return;
        L5:
            if (r3 <= ((this.sizeLimit - this.f45174g) - this.f45172e)) goto L9;
            throw InvalidProtocolBufferException.sizeLimitExceeded();
        L9:
            throw InvalidProtocolBufferException.truncatedMessage();
        }

        private static long k(InputStream r3, long r4) {
            return r3.skip(r4);
        L4:
            e = move-exception;
            e.setThrownFromInputStream();
            throw e;
        }

        private void l(int r9) {
            if (r9 < 0) goto L33;
            int r3 = this.f45174g;
            int r4 = this.f45172e;
            int r5 = (r3 + r4) + r9;
            int r6 = this.f45175h;
            if (r5 > r6) goto L30;
            int r7 = 0;
            if (this.f45176i != null) goto L23;
            this.f45174g = r3 + r4;
            int r8 = this.f45170c - r4;
            this.f45170c = 0;
            this.f45172e = 0;
            r7 = r8;
        L8:
            if (r7 >= r9) goto L22;
            long r10 = r9 - r7;
            long r11 = k(this.f45168a, r10);     // Catch: Throwable -> L19
            if (r11 < 0) goto L18;
            if (r11 > r10) goto L18;
            if (r11 == 0) goto L22;
            r7 = r7 + ((int) r11);     // Catch: Throwable -> L19
        L18:
            throw new IllegalStateException(this.f45168a.getClass() + "#skip returned invalid result: " + r11 + "\nThe InputStream implementation is buggy.");     // Catch: Throwable -> L19
        L19:
            th = move-exception;
            this.f45174g += r7;
            i();
            throw th;
        L22:
            this.f45174g += r7;
            i();
        L23:
            if (r7 >= r9) goto L41;
            int r12 = this.f45170c;
            int r13 = r12 - this.f45172e;
            this.f45172e = r12;
            j(1);
        L25:
            int r14 = r9 - r13;
            int r15 = this.f45170c;
            if (r14 <= r15) goto L28;
            r13 = r13 + r15;
            this.f45172e = r15;
            j(1);
            goto L25
        L28:
            this.f45172e = r14;
            return;
        L41:
            return;
        L30:
            skipRawBytes((r6 - r3) - r4);
            throw InvalidProtocolBufferException.truncatedMessage();
        L33:
            throw InvalidProtocolBufferException.negativeSize();
        }

        private void m() {
            if ((this.f45170c - this.f45172e) < 10) goto L6;
            n();
            return;
        L6:
            o();
        }

        private void n() {
            int r3 = 0;
        L4:
            if (r3 >= 10) goto L10;
            byte[] r4 = this.f45169b;
            int r5 = this.f45172e;
            this.f45172e = r5 + 1;
            if (r4[r5] >= 0) goto L7;
            r3 = r3 + 1;
            goto L4
        L7:
            return;
        L10:
            throw InvalidProtocolBufferException.malformedVarint();
        }

        private void o() {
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

        private boolean p(int r8) {
            int r3 = this.f45172e;
            if ((r3 + r8) <= this.f45170c) goto L36;
            int r4 = this.sizeLimit;
            int r5 = this.f45174g;
            if (r8 <= ((r4 - r5) - r3)) goto L8;
            return false;
        L8:
            if (((r5 + r3) + r8) <= this.f45175h) goto L10;
            return false;
        L10:
            RefillCallback r6 = this.f45176i;
            if (r6 == null) goto L13;
            r6.onRefill();
        L13:
            int r7 = this.f45172e;
            if (r7 <= 0) goto L19;
            int r9 = this.f45170c;
            if (r9 <= r7) goto L18;
            byte[] r10 = this.f45169b;
            System.arraycopy(r10, r7, r10, 0, r9 - r7);
        L18:
            this.f45174g += r7;
            this.f45170c -= r7;
            this.f45172e = 0;
        L19:
            InputStream r11 = this.f45168a;
            byte[] r12 = this.f45169b;
            int r13 = this.f45170c;
            int r14 = d(r11, r12, r13, Math.min(r12.length - r13, (this.sizeLimit - this.f45174g) - r13));
            if (r14 == 0) goto L34;
            if (r14 < (-1)) goto L34;
            if (r14 > this.f45169b.length) goto L34;
            if (r14 <= 0) goto L32;
            this.f45170c += r14;
            i();
            if (this.f45170c < r8) goto L31;
            return true;
        L31:
            return p(r8);
        L32:
            return false;
        L34:
            throw new IllegalStateException(this.f45168a.getClass() + "#read(byte[]) returned invalid result: " + r14 + "\nThe InputStream implementation is buggy.");
        L36:
            throw new IllegalStateException("refillBuffer() called when " + r8 + " bytes were already available in buffer");
        }

        @Override // com.google.protobuf.CodedInputStream
        public void checkLastTagWas(int r3) {
            if (this.f45173f != r3) goto L6;
            return;
        L6:
            throw InvalidProtocolBufferException.invalidEndTag();
        }

        @Override // com.google.protobuf.CodedInputStream
        public void enableAliasing(boolean r3) {
        }

        @Override // com.google.protobuf.CodedInputStream
        public int getBytesUntilLimit() {
            int r3 = this.f45175h;
            if (r3 != Integer.MAX_VALUE) goto L7;
            return -1;
        L7:
            return r3 - (this.f45174g + this.f45172e);
        }

        @Override // com.google.protobuf.CodedInputStream
        public int getLastTag() {
            return this.f45173f;
        }

        @Override // com.google.protobuf.CodedInputStream
        public int getTotalBytesRead() {
            return this.f45174g + this.f45172e;
        }

        @Override // com.google.protobuf.CodedInputStream
        public boolean isAtEnd() {
            if (this.f45172e == this.f45170c) goto L5;
            return false;
        L5:
            if (p(1) == true) goto L9;
            return true;
        L9:
            return false;
        }

        @Override // com.google.protobuf.CodedInputStream
        public void popLimit(int r3) {
            this.f45175h = r3;
            i();
        }

        @Override // com.google.protobuf.CodedInputStream
        public int pushLimit(int r3) {
            if (r3 < 0) goto L10;
            int r4 = r3 + (this.f45174g + this.f45172e);
            int r5 = this.f45175h;
            if (r4 > r5) goto L8;
            this.f45175h = r4;
            i();
            return r5;
        L8:
            throw InvalidProtocolBufferException.truncatedMessage();
        L10:
            throw InvalidProtocolBufferException.negativeSize();
        }

        @Override // com.google.protobuf.CodedInputStream
        public boolean readBool() {
            if (readRawVarint64() == 0) goto L6;
            return true;
        L6:
            return false;
        }

        @Override // com.google.protobuf.CodedInputStream
        public byte[] readByteArray() {
            int r3 = readRawVarint32();
            int r4 = this.f45170c;
            int r5 = this.f45172e;
            if (r3 > (r4 - r5)) goto L7;
            if (r3 <= 0) goto L7;
            byte[] r6 = Arrays.copyOfRange(this.f45169b, r5, r5 + r3);
            this.f45172e += r3;
            return r6;
        L7:
            if (r3 < 0) goto L11;
            return f(r3, false);
        L11:
            throw InvalidProtocolBufferException.negativeSize();
        }

        @Override // com.google.protobuf.CodedInputStream
        public ByteBuffer readByteBuffer() {
            int r3 = readRawVarint32();
            int r4 = this.f45170c;
            int r5 = this.f45172e;
            if (r3 > (r4 - r5)) goto L7;
            if (r3 <= 0) goto L7;
            ByteBuffer r6 = ByteBuffer.wrap(Arrays.copyOfRange(this.f45169b, r5, r5 + r3));
            this.f45172e += r3;
            return r6;
        L7:
            if (r3 == 0) goto L9;
            if (r3 < 0) goto L14;
            return ByteBuffer.wrap(f(r3, true));
        L14:
            throw InvalidProtocolBufferException.negativeSize();
        L9:
            return Internal.EMPTY_BYTE_BUFFER;
        }

        @Override // com.google.protobuf.CodedInputStream
        public ByteString readBytes() {
            int r3 = readRawVarint32();
            int r4 = this.f45170c;
            int r5 = this.f45172e;
            if (r3 > (r4 - r5)) goto L7;
            if (r3 <= 0) goto L7;
            ByteString r6 = ByteString.copyFrom(this.f45169b, r5, r3);
            this.f45172e += r3;
            return r6;
        L7:
            if (r3 == 0) goto L9;
            if (r3 < 0) goto L14;
            return e(r3);
        L14:
            throw InvalidProtocolBufferException.negativeSize();
        L9:
            return ByteString.EMPTY;
        }

        @Override // com.google.protobuf.CodedInputStream
        public double readDouble() {
            return Double.longBitsToDouble(readRawLittleEndian64());
        }

        @Override // com.google.protobuf.CodedInputStream
        public int readEnum() {
            return readRawVarint32();
        }

        @Override // com.google.protobuf.CodedInputStream
        public int readFixed32() {
            return readRawLittleEndian32();
        }

        @Override // com.google.protobuf.CodedInputStream
        public long readFixed64() {
            return readRawLittleEndian64();
        }

        @Override // com.google.protobuf.CodedInputStream
        public float readFloat() {
            return Float.intBitsToFloat(readRawLittleEndian32());
        }

        @Override // com.google.protobuf.CodedInputStream
        public void readGroup(int r3, MessageLite.Builder r4, ExtensionRegistryLite r5) {
            checkRecursionLimit();
            this.recursionDepth++;
            r4.mergeFrom(this, r5);
            checkLastTagWas(WireFormat.makeTag(r3, 4));
            this.recursionDepth--;
        }

        @Override // com.google.protobuf.CodedInputStream
        public int readInt32() {
            return readRawVarint32();
        }

        @Override // com.google.protobuf.CodedInputStream
        public long readInt64() {
            return readRawVarint64();
        }

        @Override // com.google.protobuf.CodedInputStream
        public void readMessage(MessageLite.Builder r3, ExtensionRegistryLite r4) {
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

        @Override // com.google.protobuf.CodedInputStream
        public byte readRawByte() {
            if (this.f45172e != this.f45170c) goto L5;
            j(1);
        L5:
            byte[] r3 = this.f45169b;
            int r4 = this.f45172e;
            this.f45172e = r4 + 1;
            return r3[r4];
        }

        @Override // com.google.protobuf.CodedInputStream
        public byte[] readRawBytes(int r3) {
            int r4 = this.f45172e;
            if (r3 > (this.f45170c - r4)) goto L8;
            if (r3 <= 0) goto L8;
            int r5 = r3 + r4;
            this.f45172e = r5;
            return Arrays.copyOfRange(this.f45169b, r4, r5);
        L8:
            return f(r3, false);
        }

        @Override // com.google.protobuf.CodedInputStream
        public int readRawLittleEndian32() {
            int r3 = this.f45172e;
            if ((this.f45170c - r3) >= 4) goto L5;
            j(4);
            r3 = this.f45172e;
        L5:
            byte[] r4 = this.f45169b;
            this.f45172e = r3 + 4;
            int r5 = ((r4[r3] & AdConfig.NETWORK_LOAD_LIMIT_DISABLED) | ((r4[r3 + 1] & AdConfig.NETWORK_LOAD_LIMIT_DISABLED) << 8)) | ((r4[r3 + 2] & AdConfig.NETWORK_LOAD_LIMIT_DISABLED) << 16);
            return ((r4[r3 + 3] & AdConfig.NETWORK_LOAD_LIMIT_DISABLED) << 24) | r5;
        }

        @Override // com.google.protobuf.CodedInputStream
        public long readRawLittleEndian64() {
            int r3 = this.f45172e;
            if ((this.f45170c - r3) >= 8) goto L5;
            j(8);
            r3 = this.f45172e;
        L5:
            byte[] r4 = this.f45169b;
            this.f45172e = r3 + 8;
            long r5 = ((((((((long) r4[r3]) & 255) | ((((long) r4[r3 + 1]) & 255) << 8)) | ((((long) r4[r3 + 2]) & 255) << 16)) | ((((long) r4[r3 + 3]) & 255) << 24)) | ((((long) r4[r3 + 4]) & 255) << 32)) | ((((long) r4[r3 + 5]) & 255) << 40)) | ((((long) r4[r3 + 6]) & 255) << 48);
            return ((((long) r4[r3 + 7]) & 255) << 56) | r5;
        }

        @Override // com.google.protobuf.CodedInputStream
        public int readRawVarint32() {
            int r3 = this.f45172e;
            int r4 = this.f45170c;
            if (r4 == r3) goto L36;
            byte[] r5 = this.f45169b;
            int r6 = r3 + 1;
            byte r7 = r5[r3];
            if (r7 < 0) goto L10;
            this.f45172e = r6;
            return r7;
        L10:
            if ((r4 - r6) < 9) goto L36;
            int r8 = r3 + 2;
            int r9 = (r5[r6] << 7) ^ r7;
            if (r9 >= 0) goto L15;
            int r10 = r9 ^ (-128);
        L40:
            this.f45172e = r8;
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

        @Override // com.google.protobuf.CodedInputStream
        public long readRawVarint64() {
            int r3 = this.f45172e;
            int r4 = this.f45170c;
            if (r4 == r3) goto L40;
            byte[] r5 = this.f45169b;
            int r6 = r3 + 1;
            byte r7 = r5[r3];
            if (r7 < 0) goto L10;
            this.f45172e = r6;
            return r7;
        L10:
            if ((r4 - r6) < 9) goto L40;
            int r8 = r3 + 2;
            int r9 = (r5[r6] << 7) ^ r7;
            if (r9 >= 0) goto L15;
            long r10 = r9 ^ (-128);
        L43:
            this.f45172e = r8;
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

        @Override // com.google.protobuf.CodedInputStream
        long readRawVarint64SlowPath() {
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

        @Override // com.google.protobuf.CodedInputStream
        public int readSFixed32() {
            return readRawLittleEndian32();
        }

        @Override // com.google.protobuf.CodedInputStream
        public long readSFixed64() {
            return readRawLittleEndian64();
        }

        @Override // com.google.protobuf.CodedInputStream
        public int readSInt32() {
            return CodedInputStream.decodeZigZag32(readRawVarint32());
        }

        @Override // com.google.protobuf.CodedInputStream
        public long readSInt64() {
            return CodedInputStream.decodeZigZag64(readRawVarint64());
        }

        @Override // com.google.protobuf.CodedInputStream
        public String readString() {
            int r3 = readRawVarint32();
            if (r3 <= 0) goto L8;
            int r4 = this.f45170c;
            int r5 = this.f45172e;
            if (r3 > (r4 - r5)) goto L8;
            String r6 = new String(this.f45169b, r5, r3, Internal.UTF_8);
            this.f45172e += r3;
            return r6;
        L8:
            if (r3 != 0) goto L11;
            return "";
        L11:
            if (r3 < 0) goto L19;
            if (r3 > this.f45170c) goto L17;
            j(r3);
            String r7 = new String(this.f45169b, this.f45172e, r3, Internal.UTF_8);
            this.f45172e += r3;
            return r7;
        L17:
            return new String(f(r3, false), Internal.UTF_8);
        L19:
            throw InvalidProtocolBufferException.negativeSize();
        }

        @Override // com.google.protobuf.CodedInputStream
        public String readStringRequireUtf8() {
            int r3 = readRawVarint32();
            int r4 = this.f45172e;
            int r5 = this.f45170c;
            if (r3 > (r5 - r4)) goto L6;
            if (r3 <= 0) goto L6;
            byte[] r6 = this.f45169b;
            this.f45172e = r4 + r3;
        L15:
            return Utf8.h(r6, r4, r3);
        L6:
            if (r3 != 0) goto L9;
            return "";
        L9:
            if (r3 < 0) goto L17;
            r4 = 0;
            if (r3 > r5) goto L13;
            j(r3);
            r6 = this.f45169b;
            this.f45172e = r3;
            goto L15
        L13:
            r6 = f(r3, false);
            goto L15
        L17:
            throw InvalidProtocolBufferException.negativeSize();
        }

        @Override // com.google.protobuf.CodedInputStream
        public int readTag() {
            if (isAtEnd() == false) goto L6;
            this.f45173f = 0;
            return 0;
        L6:
            int r3 = readRawVarint32();
            this.f45173f = r3;
            if (WireFormat.getTagFieldNumber(r3) == 0) goto L11;
            return this.f45173f;
        L11:
            throw InvalidProtocolBufferException.invalidTag();
        }

        @Override // com.google.protobuf.CodedInputStream
        public int readUInt32() {
            return readRawVarint32();
        }

        @Override // com.google.protobuf.CodedInputStream
        public long readUInt64() {
            return readRawVarint64();
        }

        @Override // com.google.protobuf.CodedInputStream
        public void readUnknownGroup(int r3, MessageLite.Builder r4) {
            readGroup(r3, r4, ExtensionRegistryLite.getEmptyRegistry());
        }

        @Override // com.google.protobuf.CodedInputStream
        public void resetSizeCounter() {
            this.f45174g = -this.f45172e;
        }

        @Override // com.google.protobuf.CodedInputStream
        public boolean skipField(int r5) {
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
            m();
            return true;
        }

        @Override // com.google.protobuf.CodedInputStream
        public void skipRawBytes(int r3) {
            int r4 = this.f45170c;
            int r5 = this.f45172e;
            if (r3 > (r4 - r5)) goto L7;
            if (r3 < 0) goto L7;
            this.f45172e = r5 + r3;
            return;
        L7:
            l(r3);
        }

        private StreamDecoder(InputStream r3, int r4) {
            super(null);
            this.f45175h = Integer.MAX_VALUE;
            this.f45176i = null;
            Internal.checkNotNull(r3, "input");
            this.f45168a = r3;
            this.f45169b = new byte[r4];
            this.f45170c = 0;
            this.f45172e = 0;
            this.f45174g = 0;
        }

        @Override // com.google.protobuf.CodedInputStream
        public MessageLite readGroup(int r3, Parser r4, ExtensionRegistryLite r5) {
            checkRecursionLimit();
            this.recursionDepth++;
            MessageLite r6 = (MessageLite) r4.parsePartialFrom(this, r5);
            checkLastTagWas(WireFormat.makeTag(r3, 4));
            this.recursionDepth--;
            return r6;
        }

        @Override // com.google.protobuf.CodedInputStream
        public boolean skipField(int r5, CodedOutputStream r6) {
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

        @Override // com.google.protobuf.CodedInputStream
        public MessageLite readMessage(Parser r3, ExtensionRegistryLite r4) {
            int r5 = readRawVarint32();
            checkRecursionLimit();
            int r6 = pushLimit(r5);
            this.recursionDepth++;
            MessageLite r7 = (MessageLite) r3.parsePartialFrom(this, r4);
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

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final ByteBuffer f45180a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final boolean f45181b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private final long f45182c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private long f45183d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private long f45184e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private long f45185f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        private int f45186g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        private int f45187h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        private boolean f45188i;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        private int f45189j;

        /* synthetic */ UnsafeDirectNioDecoder(ByteBuffer r3, boolean r4, AnonymousClass1 r5) {
            this(r3, r4);
        }

        private int a(long r3) {
            return (int) (r3 - this.f45182c);
        }

        static boolean b() {
            return UnsafeUtil.K();
        }

        private void c() {
            long r3 = this.f45183d + ((long) this.f45186g);
            this.f45183d = r3;
            int r4 = (int) (r3 - this.f45185f);
            int r5 = this.f45189j;
            if (r4 <= r5) goto L6;
            int r6 = r4 - r5;
            this.f45186g = r6;
            this.f45183d = r3 - ((long) r6);
            return;
        L6:
            this.f45186g = 0;
        }

        private int d() {
            return (int) (this.f45183d - this.f45184e);
        }

        private void e() {
            if (d() < 10) goto L6;
            f();
            return;
        L6:
            g();
        }

        private void f() {
            int r3 = 0;
        L4:
            if (r3 >= 10) goto L10;
            long r4 = this.f45184e;
            this.f45184e = 1 + r4;
            if (UnsafeUtil.x(r4) >= 0) goto L7;
            r3 = r3 + 1;
            goto L4
        L7:
            return;
        L10:
            throw InvalidProtocolBufferException.malformedVarint();
        }

        private void g() {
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

        private ByteBuffer h(long r4, long r6) {
            int r3 = this.f45180a.position();
            int r5 = this.f45180a.limit();
            ByteBuffer r7 = this.f45180a;
            r7.position(a(r4));     // Catch: Throwable -> L6 IllegalArgumentException -> L8
            r7.limit(a(r6));     // Catch: Throwable -> L6 IllegalArgumentException -> L8
            ByteBuffer r8 = this.f45180a.slice();     // Catch: Throwable -> L6 IllegalArgumentException -> L8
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

        @Override // com.google.protobuf.CodedInputStream
        public void checkLastTagWas(int r3) {
            if (this.f45187h != r3) goto L6;
            return;
        L6:
            throw InvalidProtocolBufferException.invalidEndTag();
        }

        @Override // com.google.protobuf.CodedInputStream
        public void enableAliasing(boolean r3) {
            this.f45188i = r3;
        }

        @Override // com.google.protobuf.CodedInputStream
        public int getBytesUntilLimit() {
            int r3 = this.f45189j;
            if (r3 != Integer.MAX_VALUE) goto L7;
            return -1;
        L7:
            return r3 - getTotalBytesRead();
        }

        @Override // com.google.protobuf.CodedInputStream
        public int getLastTag() {
            return this.f45187h;
        }

        @Override // com.google.protobuf.CodedInputStream
        public int getTotalBytesRead() {
            return (int) (this.f45184e - this.f45185f);
        }

        @Override // com.google.protobuf.CodedInputStream
        public boolean isAtEnd() {
            if (this.f45184e != this.f45183d) goto L6;
            return true;
        L6:
            return false;
        }

        @Override // com.google.protobuf.CodedInputStream
        public void popLimit(int r3) {
            this.f45189j = r3;
            c();
        }

        @Override // com.google.protobuf.CodedInputStream
        public int pushLimit(int r3) {
            if (r3 < 0) goto L10;
            int r4 = r3 + getTotalBytesRead();
            int r5 = this.f45189j;
            if (r4 > r5) goto L8;
            this.f45189j = r4;
            c();
            return r5;
        L8:
            throw InvalidProtocolBufferException.truncatedMessage();
        L10:
            throw InvalidProtocolBufferException.negativeSize();
        }

        @Override // com.google.protobuf.CodedInputStream
        public boolean readBool() {
            if (readRawVarint64() == 0) goto L6;
            return true;
        L6:
            return false;
        }

        @Override // com.google.protobuf.CodedInputStream
        public byte[] readByteArray() {
            return readRawBytes(readRawVarint32());
        }

        @Override // com.google.protobuf.CodedInputStream
        public ByteBuffer readByteBuffer() {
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
            if (r3 > d()) goto L14;
            if (this.f45181b == false) goto L9;
        L12:
            byte[] r5 = new byte[r3];
            long r8 = r3;
            UnsafeUtil.p(this.f45184e, r5, 0, r8);
            this.f45184e += r8;
            return ByteBuffer.wrap(r5);
        L9:
            if (this.f45188i == false) goto L12;
            long r4 = this.f45184e;
            long r6 = r3;
            ByteBuffer r7 = h(r4, r4 + r6);
            this.f45184e += r6;
            return r7;
        }

        @Override // com.google.protobuf.CodedInputStream
        public ByteString readBytes() {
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
            if (r3 > d()) goto L14;
            if (this.f45181b == true) goto L9;
        L12:
            byte[] r4 = new byte[r3];
            long r6 = r3;
            UnsafeUtil.p(this.f45184e, r4, 0, r6);
            this.f45184e += r6;
            return ByteString.wrap(r4);
        L9:
            if (this.f45188i == false) goto L12;
            long r5 = this.f45184e;
            long r7 = r3;
            ByteBuffer r8 = h(r5, r5 + r7);
            this.f45184e += r7;
            return ByteString.wrap(r8);
        }

        @Override // com.google.protobuf.CodedInputStream
        public double readDouble() {
            return Double.longBitsToDouble(readRawLittleEndian64());
        }

        @Override // com.google.protobuf.CodedInputStream
        public int readEnum() {
            return readRawVarint32();
        }

        @Override // com.google.protobuf.CodedInputStream
        public int readFixed32() {
            return readRawLittleEndian32();
        }

        @Override // com.google.protobuf.CodedInputStream
        public long readFixed64() {
            return readRawLittleEndian64();
        }

        @Override // com.google.protobuf.CodedInputStream
        public float readFloat() {
            return Float.intBitsToFloat(readRawLittleEndian32());
        }

        @Override // com.google.protobuf.CodedInputStream
        public void readGroup(int r3, MessageLite.Builder r4, ExtensionRegistryLite r5) {
            checkRecursionLimit();
            this.recursionDepth++;
            r4.mergeFrom(this, r5);
            checkLastTagWas(WireFormat.makeTag(r3, 4));
            this.recursionDepth--;
        }

        @Override // com.google.protobuf.CodedInputStream
        public int readInt32() {
            return readRawVarint32();
        }

        @Override // com.google.protobuf.CodedInputStream
        public long readInt64() {
            return readRawVarint64();
        }

        @Override // com.google.protobuf.CodedInputStream
        public void readMessage(MessageLite.Builder r3, ExtensionRegistryLite r4) {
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

        @Override // com.google.protobuf.CodedInputStream
        public byte readRawByte() {
            long r3 = this.f45184e;
            if (r3 == this.f45183d) goto L7;
            this.f45184e = 1 + r3;
            return UnsafeUtil.x(r3);
        L7:
            throw InvalidProtocolBufferException.truncatedMessage();
        }

        @Override // com.google.protobuf.CodedInputStream
        public byte[] readRawBytes(int r8) {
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
            if (r8 > d()) goto L7;
            byte[] r3 = new byte[r8];
            long r4 = this.f45184e;
            long r5 = r8;
            h(r4, r4 + r5).get(r3);
            this.f45184e += r5;
            return r3;
        }

        @Override // com.google.protobuf.CodedInputStream
        public int readRawLittleEndian32() {
            long r3 = this.f45184e;
            if ((this.f45183d - r3) < 4) goto L7;
            this.f45184e = 4 + r3;
            int r4 = ((UnsafeUtil.x(r3) & AdConfig.NETWORK_LOAD_LIMIT_DISABLED) | ((UnsafeUtil.x(1 + r3) & AdConfig.NETWORK_LOAD_LIMIT_DISABLED) << 8)) | ((UnsafeUtil.x(2 + r3) & AdConfig.NETWORK_LOAD_LIMIT_DISABLED) << 16);
            return ((UnsafeUtil.x(r3 + 3) & AdConfig.NETWORK_LOAD_LIMIT_DISABLED) << 24) | r4;
        L7:
            throw InvalidProtocolBufferException.truncatedMessage();
        }

        @Override // com.google.protobuf.CodedInputStream
        public long readRawLittleEndian64() {
            long r3 = this.f45184e;
            if ((this.f45183d - r3) < 8) goto L7;
            this.f45184e = 8 + r3;
            long r4 = ((((((((long) UnsafeUtil.x(r3)) & 255) | ((((long) UnsafeUtil.x(1 + r3)) & 255) << 8)) | ((((long) UnsafeUtil.x(2 + r3)) & 255) << 16)) | ((((long) UnsafeUtil.x(3 + r3)) & 255) << 24)) | ((((long) UnsafeUtil.x(4 + r3)) & 255) << 32)) | ((((long) UnsafeUtil.x(5 + r3)) & 255) << 40)) | ((((long) UnsafeUtil.x(6 + r3)) & 255) << 48);
            return ((((long) UnsafeUtil.x(r3 + 7)) & 255) << 56) | r4;
        L7:
            throw InvalidProtocolBufferException.truncatedMessage();
        }

        @Override // com.google.protobuf.CodedInputStream
        public int readRawVarint32() {
            long r3 = this.f45184e;
            if (this.f45183d == r3) goto L35;
            long r4 = 1 + r3;
            byte r5 = UnsafeUtil.x(r3);
            if (r5 < 0) goto L10;
            this.f45184e = r4;
            return r5;
        L10:
            if ((this.f45183d - r4) < 9) goto L35;
            long r6 = 2 + r3;
            int r7 = (UnsafeUtil.x(r4) << 7) ^ r5;
            if (r7 >= 0) goto L15;
            int r8 = r7 ^ (-128);
        L38:
            this.f45184e = r6;
            return r8;
        L15:
            long r9 = 3 + r3;
            int r10 = r7 ^ (UnsafeUtil.x(r6) << 14);
            if (r10 < 0) goto L19;
            r8 = r10 ^ 16256;
        L18:
            r6 = r9;
            goto L38
        L19:
            r6 = 4 + r3;
            int r11 = r10 ^ (UnsafeUtil.x(r9) << 21);
            if (r11 >= 0) goto L22;
            r8 = (-2080896) ^ r11;
            goto L38
        L22:
            r9 = 5 + r3;
            byte r12 = UnsafeUtil.x(r6);
            int r13 = (r11 ^ (r12 << 28)) ^ 266354560;
            if (r12 >= 0) goto L37;
            r6 = 6 + r3;
            if (UnsafeUtil.x(r9) >= 0) goto L36;
            r9 = 7 + r3;
            if (UnsafeUtil.x(r6) >= 0) goto L37;
            r6 = 8 + r3;
            if (UnsafeUtil.x(r9) >= 0) goto L36;
            r9 = r3 + 9;
            if (UnsafeUtil.x(r6) >= 0) goto L37;
            r6 = 10 + r3;
            if (UnsafeUtil.x(r9) < 0) goto L35;
        L36:
            r8 = r13;
        L37:
            r8 = r13;
        L35:
            return (int) readRawVarint64SlowPath();
        }

        @Override // com.google.protobuf.CodedInputStream
        public long readRawVarint64() {
            long r3 = this.f45184e;
            if (this.f45183d == r3) goto L41;
            long r4 = 1 + r3;
            byte r5 = UnsafeUtil.x(r3);
            if (r5 < 0) goto L10;
            this.f45184e = r4;
            return r5;
        L10:
            if ((this.f45183d - r4) < 9) goto L41;
            long r6 = 2 + r3;
            int r7 = (UnsafeUtil.x(r4) << 7) ^ r5;
            if (r7 >= 0) goto L16;
            int r8 = r7 ^ (-128);
        L15:
            long r9 = r8;
        L44:
            this.f45184e = r6;
            return r9;
        L16:
            long r10 = 3 + r3;
            int r11 = r7 ^ (UnsafeUtil.x(r6) << 14);
            if (r11 < 0) goto L19;
            r9 = r11 ^ 16256;
            r6 = r10;
            goto L44
        L19:
            r6 = 4 + r3;
            int r12 = r11 ^ (UnsafeUtil.x(r10) << 21);
            if (r12 >= 0) goto L22;
            r8 = (-2080896) ^ r12;
            goto L15
        L22:
            long r13 = 5 + r3;
            long r14 = ((long) r12) ^ (((long) UnsafeUtil.x(r6)) << 28);
            if (r14 < 0) goto L26;
            long r15 = 266354560;
        L25:
            r9 = r15 ^ r14;
            r6 = r13;
            goto L44
        L26:
            long r16 = 6 + r3;
            long r17 = r14 ^ (((long) UnsafeUtil.x(r13)) << 35);
            if (r17 >= 0) goto L30;
            long r18 = -34093383808L;
        L29:
            r9 = r18 ^ r17;
            r6 = r16;
            goto L44
        L30:
            r13 = 7 + r3;
            r14 = r17 ^ (((long) UnsafeUtil.x(r16)) << 42);
            if (r14 < 0) goto L33;
            r15 = 4363953127296L;
            goto L25
        L33:
            r16 = 8 + r3;
            r17 = r14 ^ (((long) UnsafeUtil.x(r13)) << 49);
            if (r17 >= 0) goto L36;
            r18 = -558586000294016L;
            goto L29
        L36:
            long r19 = r3 + 9;
            long r20 = (r17 ^ (((long) UnsafeUtil.x(r16)) << 56)) ^ 71499008037633920L;
            if (r20 >= 0) goto L43;
            long r21 = r3 + 10;
            if (UnsafeUtil.x(r19) < 0) goto L41;
            r6 = r21;
            r9 = r20;
            goto L44
        L43:
            r9 = r20;
            r6 = r19;
        L41:
            return readRawVarint64SlowPath();
        }

        @Override // com.google.protobuf.CodedInputStream
        long readRawVarint64SlowPath() {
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

        @Override // com.google.protobuf.CodedInputStream
        public int readSFixed32() {
            return readRawLittleEndian32();
        }

        @Override // com.google.protobuf.CodedInputStream
        public long readSFixed64() {
            return readRawLittleEndian64();
        }

        @Override // com.google.protobuf.CodedInputStream
        public int readSInt32() {
            return CodedInputStream.decodeZigZag32(readRawVarint32());
        }

        @Override // com.google.protobuf.CodedInputStream
        public long readSInt64() {
            return CodedInputStream.decodeZigZag64(readRawVarint64());
        }

        @Override // com.google.protobuf.CodedInputStream
        public String readString() {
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
            if (r3 > d()) goto L8;
            byte[] r4 = new byte[r3];
            long r7 = r3;
            UnsafeUtil.p(this.f45184e, r4, 0, r7);
            String r5 = new String(r4, Internal.UTF_8);
            this.f45184e += r7;
            return r5;
        }

        @Override // com.google.protobuf.CodedInputStream
        public String readStringRequireUtf8() {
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
            if (r3 > d()) goto L8;
            String r4 = Utf8.g(this.f45180a, a(this.f45184e), r3);
            this.f45184e += (long) r3;
            return r4;
        }

        @Override // com.google.protobuf.CodedInputStream
        public int readTag() {
            if (isAtEnd() == false) goto L6;
            this.f45187h = 0;
            return 0;
        L6:
            int r3 = readRawVarint32();
            this.f45187h = r3;
            if (WireFormat.getTagFieldNumber(r3) == 0) goto L11;
            return this.f45187h;
        L11:
            throw InvalidProtocolBufferException.invalidTag();
        }

        @Override // com.google.protobuf.CodedInputStream
        public int readUInt32() {
            return readRawVarint32();
        }

        @Override // com.google.protobuf.CodedInputStream
        public long readUInt64() {
            return readRawVarint64();
        }

        @Override // com.google.protobuf.CodedInputStream
        public void readUnknownGroup(int r3, MessageLite.Builder r4) {
            readGroup(r3, r4, ExtensionRegistryLite.getEmptyRegistry());
        }

        @Override // com.google.protobuf.CodedInputStream
        public void resetSizeCounter() {
            this.f45185f = this.f45184e;
        }

        @Override // com.google.protobuf.CodedInputStream
        public boolean skipField(int r5) {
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
            e();
            return true;
        }

        @Override // com.google.protobuf.CodedInputStream
        public void skipRawBytes(int r5) {
            if (r5 >= 0) goto L4;
        L7:
            if (r5 >= 0) goto L11;
            throw InvalidProtocolBufferException.negativeSize();
        L11:
            throw InvalidProtocolBufferException.truncatedMessage();
        L4:
            if (r5 > d()) goto L7;
            this.f45184e += (long) r5;
        }

        private UnsafeDirectNioDecoder(ByteBuffer r5, boolean r6) {
            super(null);
            this.f45189j = Integer.MAX_VALUE;
            this.f45180a = r5;
            long r3 = UnsafeUtil.k(r5);
            this.f45182c = r3;
            this.f45183d = ((long) r5.limit()) + r3;
            long r4 = r3 + ((long) r5.position());
            this.f45184e = r4;
            this.f45185f = r4;
            this.f45181b = r6;
        }

        @Override // com.google.protobuf.CodedInputStream
        public MessageLite readGroup(int r3, Parser r4, ExtensionRegistryLite r5) {
            checkRecursionLimit();
            this.recursionDepth++;
            MessageLite r6 = (MessageLite) r4.parsePartialFrom(this, r5);
            checkLastTagWas(WireFormat.makeTag(r3, 4));
            this.recursionDepth--;
            return r6;
        }

        @Override // com.google.protobuf.CodedInputStream
        public boolean skipField(int r5, CodedOutputStream r6) {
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

        @Override // com.google.protobuf.CodedInputStream
        public MessageLite readMessage(Parser r3, ExtensionRegistryLite r4) {
            int r5 = readRawVarint32();
            checkRecursionLimit();
            int r6 = pushLimit(r5);
            this.recursionDepth++;
            MessageLite r7 = (MessageLite) r3.parsePartialFrom(this, r4);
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
        if (UnsafeDirectNioDecoder.b() == true) goto L7;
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
        if (UnsafeDirectNioDecoder.b() == false) goto L12;
        return new UnsafeDirectNioDecoder(r3, r4, null);
    }
}
