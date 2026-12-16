package androidx.datastore.preferences.protobuf;

import com.inmobi.media.core.config.models.AdConfig;
import java.io.ByteArrayInputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.InvalidObjectException;
import java.io.ObjectInputStream;
import java.io.OutputStream;
import java.io.Serializable;
import java.io.UnsupportedEncodingException;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.nio.charset.Charset;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.Collections;
import java.util.Comparator;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;

/* JADX INFO: loaded from: classes.dex */
@CheckReturnValue
public abstract class ByteString implements Iterable<Byte>, Serializable {
    static final int CONCATENATE_BY_COPY_SIZE = 128;
    public static final ByteString EMPTY = null;
    static final int MAX_READ_FROM_CHUNK_SIZE = 8192;
    static final int MIN_READ_FROM_CHUNK_SIZE = 256;
    private static final int UNSIGNED_BYTE_MASK = 255;
    private static final Comparator<ByteString> UNSIGNED_LEXICOGRAPHICAL_COMPARATOR = null;
    private static final ByteArrayCopier byteArrayCopier = null;
    private static final long serialVersionUID = 1;
    private int hash;

    static abstract class AbstractByteIterator implements ByteIterator {
        AbstractByteIterator() {
        }

        @Override // java.util.Iterator
        public /* bridge */ /* synthetic */ Byte next() {
            return next();
        }

        @Override // java.util.Iterator
        public final void remove() {
            throw new UnsupportedOperationException();
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // java.util.Iterator
        public final Byte next() {
            return Byte.valueOf(nextByte());
        }
    }

    private static final class ArraysByteArrayCopier implements ByteArrayCopier {
        private ArraysByteArrayCopier() {
        }

        @Override // androidx.datastore.preferences.protobuf.ByteString.ByteArrayCopier
        public byte[] copyFrom(byte[] r3, int r4, int r5) {
            return Arrays.copyOfRange(r3, r4, r5 + r4);
        }

        /* synthetic */ ArraysByteArrayCopier(AnonymousClass1 r3) {
            this();
        }
    }

    private static final class BoundedByteString extends LiteralByteString {
        private static final long serialVersionUID = 1;
        private final int bytesLength;
        private final int bytesOffset;

        BoundedByteString(byte[] r3, int r4, int r5) {
            super(r3);
            ByteString.checkRange(r4, r4 + r5, r3.length);
            this.bytesOffset = r4;
            this.bytesLength = r5;
        }

        private void readObject(ObjectInputStream r3) throws IOException {
            throw new InvalidObjectException("BoundedByteStream instances are not to be serialized directly");
        }

        @Override // androidx.datastore.preferences.protobuf.ByteString.LiteralByteString, androidx.datastore.preferences.protobuf.ByteString
        public byte byteAt(int r3) {
            ByteString.checkIndex(r3, size());
            return this.bytes[this.bytesOffset + r3];
        }

        @Override // androidx.datastore.preferences.protobuf.ByteString.LiteralByteString, androidx.datastore.preferences.protobuf.ByteString
        protected void copyToInternal(byte[] r3, int r4, int r5, int r6) {
            System.arraycopy(this.bytes, getOffsetIntoBytes() + r4, r3, r5, r6);
        }

        @Override // androidx.datastore.preferences.protobuf.ByteString.LiteralByteString
        protected int getOffsetIntoBytes() {
            return this.bytesOffset;
        }

        @Override // androidx.datastore.preferences.protobuf.ByteString.LiteralByteString, androidx.datastore.preferences.protobuf.ByteString
        byte internalByteAt(int r3) {
            return this.bytes[this.bytesOffset + r3];
        }

        @Override // androidx.datastore.preferences.protobuf.ByteString.LiteralByteString, androidx.datastore.preferences.protobuf.ByteString
        public int size() {
            return this.bytesLength;
        }

        Object writeReplace() {
            return ByteString.wrap(toByteArray());
        }
    }

    private interface ByteArrayCopier {
        byte[] copyFrom(byte[] r3, int r4, int r5);
    }

    public interface ByteIterator extends Iterator<Byte> {
        byte nextByte();
    }

    static final class CodedBuilder {
        private final byte[] buffer;
        private final CodedOutputStream output;

        /* synthetic */ CodedBuilder(int r3, AnonymousClass1 r4) {
            this(r3);
        }

        public ByteString build() {
            this.output.checkNoSpaceLeft();
            return new LiteralByteString(this.buffer);
        }

        public CodedOutputStream getCodedOutput() {
            return this.output;
        }

        private CodedBuilder(int r3) {
            byte[] r4 = new byte[r3];
            this.buffer = r4;
            this.output = CodedOutputStream.newInstance(r4);
        }
    }

    static abstract class LeafByteString extends ByteString {
        private static final long serialVersionUID = 1;

        /* synthetic */ LeafByteString(AnonymousClass1 r3) {
            this();
        }

        abstract boolean equalsRange(ByteString r3, int r4, int r5);

        @Override // androidx.datastore.preferences.protobuf.ByteString
        protected final int getTreeDepth() {
            return 0;
        }

        @Override // androidx.datastore.preferences.protobuf.ByteString
        protected final boolean isBalanced() {
            return true;
        }

        @Override // androidx.datastore.preferences.protobuf.ByteString, java.lang.Iterable
        public /* bridge */ /* synthetic */ Iterator<Byte> iterator() {
            return super.iterator();
        }

        @Override // androidx.datastore.preferences.protobuf.ByteString
        void writeToReverse(ByteOutput r3) throws IOException {
            writeTo(r3);
        }

        private LeafByteString() {
        }
    }

    private static class LiteralByteString extends LeafByteString {
        private static final long serialVersionUID = 1;
        protected final byte[] bytes;

        LiteralByteString(byte[] r3) {
            super(null);
            r3.getClass();
            this.bytes = r3;
        }

        @Override // androidx.datastore.preferences.protobuf.ByteString
        public final ByteBuffer asReadOnlyByteBuffer() {
            return ByteBuffer.wrap(this.bytes, getOffsetIntoBytes(), size()).asReadOnlyBuffer();
        }

        @Override // androidx.datastore.preferences.protobuf.ByteString
        public final List<ByteBuffer> asReadOnlyByteBufferList() {
            return Collections.singletonList(asReadOnlyByteBuffer());
        }

        @Override // androidx.datastore.preferences.protobuf.ByteString
        public byte byteAt(int r3) {
            return this.bytes[r3];
        }

        @Override // androidx.datastore.preferences.protobuf.ByteString
        public final void copyTo(ByteBuffer r4) {
            r4.put(this.bytes, getOffsetIntoBytes(), size());
        }

        @Override // androidx.datastore.preferences.protobuf.ByteString
        protected void copyToInternal(byte[] r3, int r4, int r5, int r6) {
            System.arraycopy(this.bytes, r4, r3, r5, r6);
        }

        @Override // androidx.datastore.preferences.protobuf.ByteString
        public final boolean equals(Object r5) {
            if (r5 != this) goto L6;
            return true;
        L6:
            if ((r5 instanceof ByteString) == true) goto L9;
            return false;
        L9:
            if (size() == ((ByteString) r5).size()) goto L12;
            return false;
        L12:
            if (size() != 0) goto L15;
            return true;
        L15:
            if ((r5 instanceof LiteralByteString) == false) goto L24;
            LiteralByteString r6 = (LiteralByteString) r5;
            int r3 = peekCachedHashCode();
            int r4 = r6.peekCachedHashCode();
            if (r3 == 0) goto L22;
            if (r4 == 0) goto L22;
            if (r3 == r4) goto L22;
            return false;
        L22:
            return equalsRange(r6, 0, size());
        L24:
            return r5.equals(this);
        }

        @Override // androidx.datastore.preferences.protobuf.ByteString.LeafByteString
        final boolean equalsRange(ByteString r6, int r7, int r8) {
            if (r8 > r6.size()) goto L21;
            int r3 = r7 + r8;
            if (r3 > r6.size()) goto L19;
            if ((r6 instanceof LiteralByteString) == false) goto L17;
            LiteralByteString r9 = (LiteralByteString) r6;
            byte[] r4 = this.bytes;
            byte[] r5 = r9.bytes;
            int r10 = getOffsetIntoBytes() + r8;
            int r11 = getOffsetIntoBytes();
            int r12 = r9.getOffsetIntoBytes() + r7;
        L9:
            if (r11 >= r10) goto L14;
            if (r4[r11] != r5[r12]) goto L12;
            r11 = r11 + 1;
            r12 = r12 + 1;
            goto L9
        L12:
            return false;
        L14:
            return true;
        L17:
            return r6.substring(r7, r3).equals(substring(0, r8));
        L19:
            throw new IllegalArgumentException("Ran off end of other: " + r7 + ", " + r8 + ", " + r6.size());
        L21:
            throw new IllegalArgumentException("Length too large: " + r8 + size());
        }

        protected int getOffsetIntoBytes() {
            return 0;
        }

        @Override // androidx.datastore.preferences.protobuf.ByteString
        byte internalByteAt(int r3) {
            return this.bytes[r3];
        }

        @Override // androidx.datastore.preferences.protobuf.ByteString
        public final boolean isValidUtf8() {
            int r3 = getOffsetIntoBytes();
            return Utf8.isValidUtf8(this.bytes, r3, size() + r3);
        }

        @Override // androidx.datastore.preferences.protobuf.ByteString
        public final CodedInputStream newCodedInput() {
            return CodedInputStream.newInstance(this.bytes, getOffsetIntoBytes(), size(), true);
        }

        @Override // androidx.datastore.preferences.protobuf.ByteString
        public final InputStream newInput() {
            return new ByteArrayInputStream(this.bytes, getOffsetIntoBytes(), size());
        }

        @Override // androidx.datastore.preferences.protobuf.ByteString
        protected final int partialHash(int r3, int r4, int r5) {
            return Internal.partialHash(r3, this.bytes, getOffsetIntoBytes() + r4, r5);
        }

        @Override // androidx.datastore.preferences.protobuf.ByteString
        protected final int partialIsValidUtf8(int r3, int r4, int r5) {
            int r6 = getOffsetIntoBytes() + r4;
            return Utf8.partialIsValidUtf8(r3, this.bytes, r6, r5 + r6);
        }

        @Override // androidx.datastore.preferences.protobuf.ByteString
        public int size() {
            return this.bytes.length;
        }

        @Override // androidx.datastore.preferences.protobuf.ByteString
        public final ByteString substring(int r4, int r5) {
            int r6 = ByteString.checkRange(r4, r5, size());
            if (r6 != 0) goto L7;
            return ByteString.EMPTY;
        L7:
            return new BoundedByteString(this.bytes, getOffsetIntoBytes() + r4, r6);
        }

        @Override // androidx.datastore.preferences.protobuf.ByteString
        protected final String toStringInternal(Charset r5) {
            return new String(this.bytes, getOffsetIntoBytes(), size(), r5);
        }

        @Override // androidx.datastore.preferences.protobuf.ByteString
        public final void writeTo(OutputStream r3) throws IOException {
            r3.write(toByteArray());
        }

        @Override // androidx.datastore.preferences.protobuf.ByteString
        final void writeToInternal(OutputStream r3, int r4, int r5) throws IOException {
            r3.write(this.bytes, getOffsetIntoBytes() + r4, r5);
        }

        @Override // androidx.datastore.preferences.protobuf.ByteString
        final void writeTo(ByteOutput r4) throws IOException {
            r4.writeLazy(this.bytes, getOffsetIntoBytes(), size());
        }
    }

    private static final class NioByteString extends LeafByteString {
        private final ByteBuffer buffer;

        NioByteString(ByteBuffer r3) {
            super(null);
            Internal.checkNotNull(r3, "buffer");
            this.buffer = r3.slice().order(ByteOrder.nativeOrder());
        }

        static /* synthetic */ ByteBuffer access$500(NioByteString r3) {
            return r3.buffer;
        }

        private void readObject(ObjectInputStream r3) throws IOException {
            throw new InvalidObjectException("NioByteString instances are not to be serialized directly");
        }

        private ByteBuffer slice(int r3, int r4) {
            if (r3 < this.buffer.position()) goto L10;
            if (r4 > this.buffer.limit()) goto L10;
            if (r3 > r4) goto L10;
            ByteBuffer r5 = this.buffer.slice();
            Java8Compatibility.position(r5, r3 - this.buffer.position());
            Java8Compatibility.limit(r5, r4 - this.buffer.position());
            return r5;
        L10:
            throw new IllegalArgumentException(String.format("Invalid indices [%d, %d]", new Object[]{Integer.valueOf(r3), Integer.valueOf(r4)}));
        }

        private Object writeReplace() {
            return ByteString.copyFrom(this.buffer.slice());
        }

        @Override // androidx.datastore.preferences.protobuf.ByteString
        public ByteBuffer asReadOnlyByteBuffer() {
            return this.buffer.asReadOnlyBuffer();
        }

        @Override // androidx.datastore.preferences.protobuf.ByteString
        public List<ByteBuffer> asReadOnlyByteBufferList() {
            return Collections.singletonList(asReadOnlyByteBuffer());
        }

        @Override // androidx.datastore.preferences.protobuf.ByteString
        public byte byteAt(int r3) {
            return this.buffer.get(r3);
        L6:
            e = move-exception;
            throw e;
        L4:
            e = move-exception;
            throw new ArrayIndexOutOfBoundsException(e.getMessage());
        }

        @Override // androidx.datastore.preferences.protobuf.ByteString
        public void copyTo(ByteBuffer r3) {
            r3.put(this.buffer.slice());
        }

        @Override // androidx.datastore.preferences.protobuf.ByteString
        protected void copyToInternal(byte[] r3, int r4, int r5, int r6) {
            ByteBuffer r7 = this.buffer.slice();
            Java8Compatibility.position(r7, r4);
            r7.get(r3, r5, r6);
        }

        @Override // androidx.datastore.preferences.protobuf.ByteString
        public boolean equals(Object r6) {
            if (r6 != this) goto L6;
            return true;
        L6:
            if ((r6 instanceof ByteString) == true) goto L8;
            return false;
        L8:
            ByteString r3 = (ByteString) r6;
            if (size() == r3.size()) goto L12;
            return false;
        L12:
            if (size() != 0) goto L15;
            return true;
        L15:
            if ((r6 instanceof NioByteString) == false) goto L19;
            return this.buffer.equals(((NioByteString) r6).buffer);
        L19:
            if ((r6 instanceof RopeByteString) == false) goto L23;
            return r6.equals(this);
        L23:
            return this.buffer.equals(r3.asReadOnlyByteBuffer());
        }

        @Override // androidx.datastore.preferences.protobuf.ByteString.LeafByteString
        boolean equalsRange(ByteString r3, int r4, int r5) {
            return substring(0, r5).equals(r3.substring(r4, r5 + r4));
        }

        @Override // androidx.datastore.preferences.protobuf.ByteString
        public byte internalByteAt(int r3) {
            return byteAt(r3);
        }

        @Override // androidx.datastore.preferences.protobuf.ByteString
        public boolean isValidUtf8() {
            return Utf8.isValidUtf8(this.buffer);
        }

        @Override // androidx.datastore.preferences.protobuf.ByteString
        public CodedInputStream newCodedInput() {
            return CodedInputStream.newInstance(this.buffer, true);
        }

        @Override // androidx.datastore.preferences.protobuf.ByteString
        public InputStream newInput() {
            return new AnonymousClass1(this);
        }

        @Override // androidx.datastore.preferences.protobuf.ByteString
        protected int partialHash(int r3, int r4, int r5) {
            int r6 = r4;
        L4:
            if (r6 >= (r4 + r5)) goto L6;
            r3 = (r3 * 31) + this.buffer.get(r6);
            r6 = r6 + 1;
            goto L4
        L6:
            return r3;
        }

        @Override // androidx.datastore.preferences.protobuf.ByteString
        protected int partialIsValidUtf8(int r3, int r4, int r5) {
            return Utf8.partialIsValidUtf8(r3, this.buffer, r4, r5 + r4);
        }

        @Override // androidx.datastore.preferences.protobuf.ByteString
        public int size() {
            return this.buffer.remaining();
        }

        @Override // androidx.datastore.preferences.protobuf.ByteString
        public ByteString substring(int r3, int r4) {
            return new NioByteString(slice(r3, r4));
        L6:
            e = move-exception;
            throw e;
        L4:
            e = move-exception;
            throw new ArrayIndexOutOfBoundsException(e.getMessage());
        }

        @Override // androidx.datastore.preferences.protobuf.ByteString
        protected String toStringInternal(Charset r5) {
            if (this.buffer.hasArray() == false) goto L5;
            byte[] r3 = this.buffer.array();
            int r4 = this.buffer.arrayOffset() + this.buffer.position();
            int r6 = this.buffer.remaining();
        L7:
            return new String(r3, r4, r6, r5);
        L5:
            r3 = toByteArray();
            r6 = r3.length;
            r4 = 0;
            goto L7
        }

        @Override // androidx.datastore.preferences.protobuf.ByteString
        public void writeTo(OutputStream r3) throws IOException {
            r3.write(toByteArray());
        }

        @Override // androidx.datastore.preferences.protobuf.ByteString
        void writeToInternal(OutputStream r3, int r4, int r5) throws IOException {
            if (this.buffer.hasArray() == false) goto L6;
            int r6 = (this.buffer.arrayOffset() + this.buffer.position()) + r4;
            r3.write(this.buffer.array(), r6, r5);
            return;
        L6:
            ByteBufferWriter.write(slice(r4, r5 + r4), r3);
        }

        @Override // androidx.datastore.preferences.protobuf.ByteString
        void writeTo(ByteOutput r3) throws IOException {
            r3.writeLazy(this.buffer.slice());
        }
    }

    public static final class Output extends OutputStream {
        private static final byte[] EMPTY_BYTE_ARRAY = null;
        private byte[] buffer;
        private int bufferPos;
        private final ArrayList<ByteString> flushedBuffers;
        private int flushedBuffersTotalBytes;
        private final int initialCapacity;

        static {
            EMPTY_BYTE_ARRAY = new byte[0];
        }

        Output(int r3) {
            if (r3 < 0) goto L7;
            this.initialCapacity = r3;
            this.flushedBuffers = new ArrayList();
            this.buffer = new byte[r3];
            return;
        L7:
            throw new IllegalArgumentException("Buffer size < 0");
        }

        private void flushFullBuffer(int r4) {
            this.flushedBuffers.add(new LiteralByteString(this.buffer));
            int r3 = this.flushedBuffersTotalBytes + this.buffer.length;
            this.flushedBuffersTotalBytes = r3;
            this.buffer = new byte[Math.max(this.initialCapacity, Math.max(r4, r3 >>> 1))];
            this.bufferPos = 0;
        }

        private void flushLastBuffer() {
            int r3 = this.bufferPos;
            byte[] r4 = this.buffer;
            if (r3 >= r4.length) goto L6;
            if (r3 <= 0) goto L7;
            this.flushedBuffers.add(new LiteralByteString(Arrays.copyOf(r4, r3)));
        L7:
            this.flushedBuffersTotalBytes += this.bufferPos;
            this.bufferPos = 0;
            return;
        L6:
            this.flushedBuffers.add(new LiteralByteString(this.buffer));
            this.buffer = EMPTY_BYTE_ARRAY;
            goto L7
        }

        public synchronized void reset() {
            monitor-enter(this);
            this.flushedBuffers.clear();     // Catch: Throwable -> L6
            this.flushedBuffersTotalBytes = 0;     // Catch: Throwable -> L6
            this.bufferPos = 0;     // Catch: Throwable -> L6
            monitor-exit(this);
            return;
        L6:
            th = move-exception;
            throw th;
        }

        public synchronized int size() {
            monitor-enter(this);
            int r3 = this.flushedBuffersTotalBytes + this.bufferPos;
            monitor-exit(this);
            return r3;
        L7:
            th = move-exception;
            throw th;
        }

        public synchronized ByteString toByteString() {
            monitor-enter(this);
            flushLastBuffer();     // Catch: Throwable -> L6
            ByteString r3 = ByteString.copyFrom(this.flushedBuffers);     // Catch: Throwable -> L6
            monitor-exit(this);
            return r3;
        L6:
            th = move-exception;
            throw th;
        }

        public String toString() {
            return String.format("<ByteString.Output@%s size=%d>", new Object[]{Integer.toHexString(System.identityHashCode(this)), Integer.valueOf(size())});
        }

        @Override // java.io.OutputStream
        public synchronized void write(int r4) {
            monitor-enter(this);
        L6:
            th = move-exception;
            throw th;
        L4:
            if (this.bufferPos != this.buffer.length) goto L8;
            flushFullBuffer(1);     // Catch: Throwable -> L6
        L8:
            byte[] r3 = this.buffer;     // Catch: Throwable -> L6
            int r5 = this.bufferPos;     // Catch: Throwable -> L6
            this.bufferPos = r5 + 1;     // Catch: Throwable -> L6
            r3[r5] = (byte) r4;     // Catch: Throwable -> L6
            monitor-exit(this);
        }

        public void writeTo(OutputStream r7) throws IOException {
            monitor-enter(this);
            int r3 = 0;
            ByteString[] r4 = (ByteString[]) this.flushedBuffers.toArray(new ByteString[0]);     // Catch: Throwable -> L10
            byte[] r5 = this.buffer;     // Catch: Throwable -> L10
            int r6 = this.bufferPos;     // Catch: Throwable -> L10
            monitor-exit(this);     // Catch: Throwable -> L10
            int r8 = r4.length;
        L6:
            if (r3 >= r8) goto L8;
            r4[r3].writeTo(r7);
            r3 = r3 + 1;
            goto L6
        L8:
            r7.write(Arrays.copyOf(r5, r6));
            return;
        L10:
            th = move-exception;
            throw th;
        }

        @Override // java.io.OutputStream
        public synchronized void write(byte[] r4, int r5, int r6) {
            monitor-enter(this);
            byte[] r3 = this.buffer;     // Catch: Throwable -> L6
            int r7 = r3.length;     // Catch: Throwable -> L6
            int r8 = this.bufferPos;     // Catch: Throwable -> L6
            if (r6 > (r7 - r8)) goto L8;
            System.arraycopy(r4, r5, r3, r8, r6);     // Catch: Throwable -> L6
            this.bufferPos += r6;     // Catch: Throwable -> L6
        L9:
            monitor-exit(this);
            return;
        L8:
            int r9 = r3.length - r8;     // Catch: Throwable -> L6
            System.arraycopy(r4, r5, r3, r8, r9);     // Catch: Throwable -> L6
            int r10 = r6 - r9;     // Catch: Throwable -> L6
            flushFullBuffer(r10);     // Catch: Throwable -> L6
            System.arraycopy(r4, r5 + r9, this.buffer, 0, r10);     // Catch: Throwable -> L6
            this.bufferPos = r10;     // Catch: Throwable -> L6
        L6:
            th = move-exception;
            throw th;
        }
    }

    private static final class SystemByteArrayCopier implements ByteArrayCopier {
        private SystemByteArrayCopier() {
        }

        @Override // androidx.datastore.preferences.protobuf.ByteString.ByteArrayCopier
        public byte[] copyFrom(byte[] r3, int r4, int r5) {
            byte[] r6 = new byte[r5];
            System.arraycopy(r3, r4, r6, 0, r5);
            return r6;
        }

        /* synthetic */ SystemByteArrayCopier(AnonymousClass1 r3) {
            this();
        }
    }

    static {
        EMPTY = new LiteralByteString(Internal.EMPTY_BYTE_ARRAY);
        AnonymousClass1 r3 = null;
        if (Android.isOnAndroidDevice() == false) goto L5;
        ByteArrayCopier r4 = new SystemByteArrayCopier(r3);
    L6:
        byteArrayCopier = r4;
        UNSIGNED_LEXICOGRAPHICAL_COMPARATOR = new AnonymousClass2();
        return;
    L5:
        r4 = new ArraysByteArrayCopier(r3);
        goto L6
    }

    ByteString() {
        this.hash = 0;
    }

    static /* synthetic */ int access$200(byte r3) {
        return toInt(r3);
    }

    private static ByteString balancedConcat(Iterator<ByteString> r3, int r4) {
        if (r4 < 1) goto L10;
        if (r4 == 1) goto L6;
        int r5 = r4 >>> 1;
        return balancedConcat(r3, r5).concat(balancedConcat(r3, r4 - r5));
    L6:
        return r3.next();
    L10:
        throw new IllegalArgumentException(String.format("length (%s) must be >= 1", new Object[]{Integer.valueOf(r4)}));
    }

    static void checkIndex(int r3, int r4) {
        if (((r4 - (r3 + 1)) | r3) >= 0) goto L9;
        if (r3 >= 0) goto L8;
        throw new ArrayIndexOutOfBoundsException("Index < 0: " + r3);
    L8:
        throw new ArrayIndexOutOfBoundsException("Index > length: " + r3 + ", " + r4);
    }

    @CanIgnoreReturnValue
    static int checkRange(int r3, int r4, int r5) {
        int r6 = r4 - r3;
        if ((((r3 | r4) | r6) | (r5 - r4)) >= 0) goto L12;
        if (r3 < 0) goto L11;
        if (r4 >= r3) goto L9;
        throw new IndexOutOfBoundsException("Beginning index larger than ending index: " + r3 + ", " + r4);
    L9:
        throw new IndexOutOfBoundsException("End index: " + r4 + " >= " + r5);
    L11:
        throw new IndexOutOfBoundsException("Beginning index: " + r3 + " < 0");
    L12:
        return r6;
    }

    public static ByteString copyFrom(byte[] r3, int r4, int r5) {
        checkRange(r4, r4 + r5, r3.length);
        return new LiteralByteString(byteArrayCopier.copyFrom(r3, r4, r5));
    }

    public static ByteString copyFromUtf8(String r3) {
        return new LiteralByteString(r3.getBytes(Internal.UTF_8));
    }

    public static final ByteString empty() {
        return EMPTY;
    }

    private static int extractHexDigit(String r3, int r4) {
        int r5 = hexDigit(r3.charAt(r4));
        if (r5 == (-1)) goto L6;
        return r5;
    L6:
        throw new NumberFormatException("Invalid hexString " + r3 + " must only contain [0-9a-fA-F] but contained " + r3.charAt(r4) + " at index " + r4);
    }

    public static ByteString fromHex(@CompileTimeConstant String r5) {
        if ((r5.length() % 2) != 0) goto L10;
        int r3 = r5.length() / 2;
        byte[] r4 = new byte[r3];
        int r6 = 0;
    L5:
        if (r6 >= r3) goto L8;
        int r7 = r6 * 2;
        r4[r6] = (byte) (extractHexDigit(r5, r7 + 1) | (extractHexDigit(r5, r7) << 4));
        r6 = r6 + 1;
        goto L5
    L8:
        return new LiteralByteString(r4);
    L10:
        throw new NumberFormatException("Invalid hexString " + r5 + " of length " + r5.length() + " must be even.");
    }

    private static int hexDigit(char r3) {
        if (r3 < '0') goto L9;
        if (r3 > '9') goto L9;
        return r3 - '0';
    L9:
        if (r3 < 'A') goto L15;
        if (r3 > 'F') goto L15;
        return r3 - '7';
    L15:
        if (r3 >= 'a') goto L17;
        return -1;
    L17:
        if (r3 <= 'f') goto L19;
        return -1;
    L19:
        return r3 - 'W';
    }

    static CodedBuilder newCodedBuilder(int r3) {
        return new CodedBuilder(r3, null);
    }

    public static Output newOutput(int r3) {
        return new Output(r3);
    }

    static ByteString nioByteString(ByteBuffer r3) {
        return new NioByteString(r3);
    }

    private static ByteString readChunk(InputStream r5, int r6) throws IOException {
        byte[] r3 = new byte[r6];
        int r4 = 0;
    L3:
        if (r4 >= r6) goto L8;
        int r7 = r5.read(r3, r4, r6 - r4);
        if (r7 == (-1)) goto L8;
        r4 = r4 + r7;
    L8:
        if (r4 != 0) goto L12;
        return null;
    L12:
        return copyFrom(r3, 0, r4);
    }

    public static ByteString readFrom(InputStream r3) throws IOException {
        return readFrom(r3, 256, 8192);
    }

    private static int toInt(byte r3) {
        return r3 & AdConfig.NETWORK_LOAD_LIMIT_DISABLED;
    }

    private String truncateAndEscapeForDisplay() {
        if (size() > 50) goto L7;
        return TextFormatEscaper.escapeBytes(this);
    L7:
        return TextFormatEscaper.escapeBytes(substring(0, 47)) + "...";
    }

    public static Comparator<ByteString> unsignedLexicographicalComparator() {
        return UNSIGNED_LEXICOGRAPHICAL_COMPARATOR;
    }

    static ByteString wrap(ByteBuffer r3) {
        if (r3.hasArray() == false) goto L7;
        int r4 = r3.arrayOffset();
        return wrap(r3.array(), r4 + r3.position(), r3.remaining());
    L7:
        return new NioByteString(r3);
    }

    public abstract ByteBuffer asReadOnlyByteBuffer();

    public abstract List<ByteBuffer> asReadOnlyByteBufferList();

    public abstract byte byteAt(int r3);

    public final ByteString concat(ByteString r4) {
        if ((Integer.MAX_VALUE - size()) < r4.size()) goto L7;
        return RopeByteString.concatenate(this, r4);
    L7:
        throw new IllegalArgumentException("ByteString would be too long: " + size() + "+" + r4.size());
    }

    public abstract void copyTo(ByteBuffer r3);

    public void copyTo(byte[] r3, int r4) {
        copyTo(r3, 0, r4, size());
    }

    protected abstract void copyToInternal(byte[] r3, int r4, int r5, int r6);

    public final boolean endsWith(ByteString r3) {
        if (size() >= r3.size()) goto L5;
        return false;
    L5:
        if (substring(size() - r3.size()).equals(r3) == false) goto L10;
        return true;
    L10:
        return false;
    }

    public abstract boolean equals(Object r3);

    protected abstract int getTreeDepth();

    public final int hashCode() {
        int r3 = this.hash;
        if (r3 != 0) goto L8;
        int r4 = size();
        r3 = partialHash(r4, 0, r4);
        if (r3 != 0) goto L7;
        r3 = 1;
    L7:
        this.hash = r3;
    L8:
        return r3;
    }

    abstract byte internalByteAt(int r3);

    protected abstract boolean isBalanced();

    public final boolean isEmpty() {
        if (size() != 0) goto L6;
        return true;
    L6:
        return false;
    }

    public abstract boolean isValidUtf8();

    @Override // java.lang.Iterable
    /* JADX INFO: renamed from: iterator, reason: avoid collision after fix types in other method */
    public /* bridge */ /* synthetic */ Iterator<Byte> iterator2() {
        return iterator();
    }

    public abstract CodedInputStream newCodedInput();

    public abstract InputStream newInput();

    protected abstract int partialHash(int r3, int r4, int r5);

    protected abstract int partialIsValidUtf8(int r3, int r4, int r5);

    protected final int peekCachedHashCode() {
        return this.hash;
    }

    public abstract int size();

    public final boolean startsWith(ByteString r4) {
        if (size() >= r4.size()) goto L5;
    L8:
        return false;
    L5:
        if (substring(0, r4.size()).equals(r4) == false) goto L8;
        return true;
    }

    public final ByteString substring(int r3) {
        return substring(r3, size());
    }

    public abstract ByteString substring(int r3, int r4);

    public final byte[] toByteArray() {
        int r3 = size();
        if (r3 == 0) goto L5;
        byte[] r4 = new byte[r3];
        copyToInternal(r4, 0, 0, r3);
        return r4;
    L5:
        return Internal.EMPTY_BYTE_ARRAY;
    }

    public final String toString(String r3) throws UnsupportedEncodingException {
        return toString(Charset.forName(r3));
    L4:
        e = move-exception;
        UnsupportedEncodingException r4 = new UnsupportedEncodingException(r3);
        r4.initCause(e);
        throw r4;
    }

    protected abstract String toStringInternal(Charset r3);

    public final String toStringUtf8() {
        return toString(Internal.UTF_8);
    }

    abstract void writeTo(ByteOutput r3) throws IOException;

    public abstract void writeTo(OutputStream r3) throws IOException;

    final void writeTo(OutputStream r3, int r4, int r5) throws IOException {
        checkRange(r4, r4 + r5, size());
        if (r5 <= 0) goto L6;
        writeToInternal(r3, r4, r5);
        return;
    }

    abstract void writeToInternal(OutputStream r3, int r4, int r5) throws IOException;

    abstract void writeToReverse(ByteOutput r3) throws IOException;

    public static Output newOutput() {
        return new Output(128);
    }

    public static ByteString readFrom(InputStream r3, int r4) throws IOException {
        return readFrom(r3, r4, r4);
    }

    @Deprecated
    public final void copyTo(byte[] r3, int r4, int r5, int r6) {
        checkRange(r4, r4 + r6, size());
        checkRange(r5, r5 + r6, r3.length);
        if (r6 <= 0) goto L6;
        copyToInternal(r3, r4, r5, r6);
        return;
    }

    @Override // java.lang.Iterable
    public Iterator<Byte> iterator() {
        return new AnonymousClass1(this);
    }

    public static ByteString copyFrom(byte[] r3) {
        return copyFrom(r3, 0, r3.length);
    }

    public static ByteString readFrom(InputStream r3, int r4, int r5) throws IOException {
        ArrayList r6 = new ArrayList();
    L3:
        ByteString r7 = readChunk(r3, r4);
        if (r7 == null) goto L6;
        r6.add(r7);
        r4 = Math.min(r4 * 2, r5);
        goto L3
    L6:
        return copyFrom(r6);
    }

    public static ByteString copyFrom(ByteBuffer r3, int r4) {
        checkRange(0, r4, r3.remaining());
        byte[] r5 = new byte[r4];
        r3.get(r5);
        return new LiteralByteString(r5);
    }

    static ByteString wrap(byte[] r3) {
        return new LiteralByteString(r3);
    }

    public final String toString(Charset r3) {
        if (size() != 0) goto L7;
        return "";
    L7:
        return toStringInternal(r3);
    }

    static ByteString wrap(byte[] r3, int r4, int r5) {
        return new BoundedByteString(r3, r4, r5);
    }

    public final String toString() {
        return String.format(Locale.ROOT, "<ByteString@%s size=%d contents=\"%s\">", new Object[]{Integer.toHexString(System.identityHashCode(this)), Integer.valueOf(size()), truncateAndEscapeForDisplay()});
    }

    public static ByteString copyFrom(ByteBuffer r3) {
        return copyFrom(r3, r3.remaining());
    }

    public static ByteString copyFrom(String r3, String r4) throws UnsupportedEncodingException {
        return new LiteralByteString(r3.getBytes(r4));
    }

    public static ByteString copyFrom(String r3, Charset r4) {
        return new LiteralByteString(r3.getBytes(r4));
    }

    public static ByteString copyFrom(Iterable<ByteString> r3) {
        if ((r3 instanceof Collection) == true) goto L8;
        Iterator<ByteString> r4 = r3.iterator();
        int r5 = 0;
    L6:
        if (r4.hasNext() == false) goto L9;
        r4.next();
        r5 = r5 + 1;
    L9:
        if (r5 != 0) goto L13;
        return EMPTY;
    L13:
        return balancedConcat(r3.iterator(), r5);
    L8:
        r5 = ((Collection) r3).size();
        goto L9
    }
}
