package androidx.datastore.preferences.protobuf;

import androidx.constraintlayout.core.motion.utils.TypedValues;
import com.inmobi.media.core.config.models.AdConfig;
import java.io.IOException;
import java.io.InputStream;
import java.io.InvalidObjectException;
import java.io.ObjectInputStream;
import java.io.OutputStream;
import java.nio.ByteBuffer;
import java.nio.charset.Charset;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;
import java.util.NoSuchElementException;
import tv.danmaku.ijk.media.player.IjkMediaMeta;

/* JADX INFO: loaded from: classes.dex */
final class RopeByteString extends ByteString {
    static final int[] minLengthByDepth = null;
    private static final long serialVersionUID = 1;
    private final ByteString left;
    private final int leftLength;
    private final ByteString right;
    private final int totalLength;
    private final int treeDepth;

    private static class Balancer {
        private final ArrayDeque<ByteString> prefixesStack;

        private Balancer() {
            this.prefixesStack = new ArrayDeque();
        }

        static /* synthetic */ ByteString access$100(Balancer r3, ByteString r4, ByteString r5) {
            return r3.balance(r4, r5);
        }

        private ByteString balance(ByteString r3, ByteString r4) {
            doBalance(r3);
            doBalance(r4);
            ByteString r5 = this.prefixesStack.pop();
        L4:
            if (this.prefixesStack.isEmpty() == true) goto L6;
            r5 = new RopeByteString(this.prefixesStack.pop(), r5, null);
            goto L4
        L6:
            return r5;
        }

        private void doBalance(ByteString r4) {
            if (r4.isBalanced() == false) goto L7;
            insert(r4);
            return;
        L7:
            if ((r4 instanceof RopeByteString) == false) goto L11;
            RopeByteString r5 = (RopeByteString) r4;
            doBalance(RopeByteString.access$400(r5));
            doBalance(RopeByteString.access$500(r5));
            return;
        L11:
            throw new IllegalArgumentException("Has a new type of ByteString been created? Found " + r4.getClass());
        }

        private int getDepthBinForLength(int r3) {
            int r4 = Arrays.binarySearch(RopeByteString.minLengthByDepth, r3);
            if (r4 < 0) goto L5;
            return r4;
        L5:
            return (-(r4 + 1)) - 1;
        }

        private void insert(ByteString r6) {
            int r3 = getDepthBinForLength(r6.size());
            int r4 = RopeByteString.minLength(r3 + 1);
            if (this.prefixesStack.isEmpty() == false) goto L5;
        L21:
            this.prefixesStack.push(r6);
            return;
        L5:
            if (this.prefixesStack.peek().size() >= r4) goto L21;
            int r5 = RopeByteString.minLength(r3);
            ByteString r7 = this.prefixesStack.pop();
        L8:
            AnonymousClass1 r8 = null;
            if (this.prefixesStack.isEmpty() == true) goto L13;
            if (this.prefixesStack.peek().size() >= r5) goto L13;
            r7 = new RopeByteString(this.prefixesStack.pop(), r7, r8);
        L13:
            RopeByteString r9 = new RopeByteString(r7, r6, r8);
        L15:
            if (this.prefixesStack.isEmpty() == true) goto L19;
            int r10 = RopeByteString.minLength(getDepthBinForLength(r9.size()) + 1);
            if (this.prefixesStack.peek().size() >= r10) goto L19;
            r9 = new RopeByteString(this.prefixesStack.pop(), r9, r8);
        L19:
            this.prefixesStack.push(r9);
        }

        /* synthetic */ Balancer(AnonymousClass1 r3) {
            this();
        }
    }

    private static final class PieceIterator implements Iterator<ByteString.LeafByteString> {
        private final ArrayDeque<RopeByteString> breadCrumbs;
        private ByteString.LeafByteString next;

        /* synthetic */ PieceIterator(ByteString r3, AnonymousClass1 r4) {
            this(r3);
        }

        private ByteString.LeafByteString getLeafByLeft(ByteString r3) {
        L3:
            if ((r3 instanceof RopeByteString) == false) goto L6;
            RopeByteString r4 = (RopeByteString) r3;
            this.breadCrumbs.push(r4);
            r3 = RopeByteString.access$400(r4);
            goto L3
        L6:
            return (ByteString.LeafByteString) r3;
        }

        private ByteString.LeafByteString getNextNonEmptyLeaf() {
        L2:
            ArrayDeque<RopeByteString> r3 = this.breadCrumbs;
            if (r3 == null) goto L10;
            if (r3.isEmpty() == true) goto L16;
            ByteString.LeafByteString r4 = getLeafByLeft(RopeByteString.access$500(this.breadCrumbs.pop()));
            if (r4.isEmpty() == true) goto L2;
            return r4;
        L16:
            return null;
        L10:
            return null;
        }

        @Override // java.util.Iterator
        public boolean hasNext() {
            if (this.next == null) goto L6;
            return true;
        L6:
            return false;
        }

        @Override // java.util.Iterator
        public /* bridge */ /* synthetic */ ByteString.LeafByteString next() {
            return next();
        }

        @Override // java.util.Iterator
        public void remove() {
            throw new UnsupportedOperationException();
        }

        private PieceIterator(ByteString r3) {
            if ((r3 instanceof RopeByteString) == false) goto L6;
            RopeByteString r4 = (RopeByteString) r3;
            ArrayDeque<RopeByteString> r5 = new ArrayDeque(r4.getTreeDepth());
            this.breadCrumbs = r5;
            r5.push(r4);
            this.next = getLeafByLeft(RopeByteString.access$400(r4));
            return;
        L6:
            this.breadCrumbs = null;
            this.next = (ByteString.LeafByteString) r3;
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // java.util.Iterator
        public ByteString.LeafByteString next() {
            ByteString.LeafByteString r3 = this.next;
            if (r3 == null) goto L7;
            this.next = getNextNonEmptyLeaf();
            return r3;
        L7:
            throw new NoSuchElementException();
        }
    }

    private class RopeInputStream extends InputStream {
        private ByteString.LeafByteString currentPiece;
        private int currentPieceIndex;
        private int currentPieceOffsetInRope;
        private int currentPieceSize;
        private int mark;
        private PieceIterator pieceIterator;
        final /* synthetic */ RopeByteString this$0;

        public RopeInputStream(RopeByteString r3) {
            this.this$0 = r3;
            initialize();
        }

        private void advanceIfCurrentPieceFullyRead() {
            if (this.currentPiece == null) goto L12;
            int r3 = this.currentPieceIndex;
            int r4 = this.currentPieceSize;
            if (r3 != r4) goto L13;
            this.currentPieceOffsetInRope += r4;
            this.currentPieceIndex = 0;
            if (this.pieceIterator.hasNext() == false) goto L10;
            ByteString.LeafByteString r5 = this.pieceIterator.next();
            this.currentPiece = r5;
            this.currentPieceSize = r5.size();
            return;
        L10:
            this.currentPiece = null;
            this.currentPieceSize = 0;
            return;
        L13:
            return;
        }

        private int availableInternal() {
            int r3 = this.currentPieceOffsetInRope + this.currentPieceIndex;
            return this.this$0.size() - r3;
        }

        private void initialize() {
            PieceIterator r3 = new PieceIterator(this.this$0, null);
            this.pieceIterator = r3;
            ByteString.LeafByteString r4 = r3.next();
            this.currentPiece = r4;
            this.currentPieceSize = r4.size();
            this.currentPieceIndex = 0;
            this.currentPieceOffsetInRope = 0;
        }

        private int readSkipInternal(byte[] r5, int r6, int r7) {
            int r3 = r7;
        L3:
            if (r3 <= 0) goto L12;
            advanceIfCurrentPieceFullyRead();
            if (this.currentPiece == null) goto L12;
            int r4 = Math.min(this.currentPieceSize - this.currentPieceIndex, r3);
            if (r5 == null) goto L10;
            this.currentPiece.copyTo(r5, this.currentPieceIndex, r6, r4);
            r6 = r6 + r4;
        L10:
            this.currentPieceIndex += r4;
            r3 = r3 - r4;
        L12:
            return r7 - r3;
        }

        @Override // java.io.InputStream
        public int available() throws IOException {
            return availableInternal();
        }

        @Override // java.io.InputStream
        public void mark(int r3) {
            this.mark = this.currentPieceOffsetInRope + this.currentPieceIndex;
        }

        @Override // java.io.InputStream
        public boolean markSupported() {
            return true;
        }

        @Override // java.io.InputStream
        public int read(byte[] r3, int r4, int r5) {
            r3.getClass();
            if (r4 < 0) goto L15;
            if (r5 < 0) goto L15;
            if (r5 > (r3.length - r4)) goto L15;
            int r6 = readSkipInternal(r3, r4, r5);
            if (r6 != 0) goto L16;
            if (r5 <= 0) goto L11;
        L12:
            return -1;
        L11:
            if (availableInternal() == 0) goto L12;
            return r6;
        L16:
            return r6;
        L15:
            throw new IndexOutOfBoundsException();
        }

        @Override // java.io.InputStream
        public synchronized void reset() {
            monitor-enter(this);
            initialize();     // Catch: Throwable -> L6
            readSkipInternal(null, 0, this.mark);     // Catch: Throwable -> L6
            monitor-exit(this);
            return;
        L6:
            th = move-exception;
            throw th;
        }

        @Override // java.io.InputStream
        public long skip(long r4) {
            if (r4 < 0) goto L10;
            if (r4 <= 2147483647L) goto L8;
            r4 = 2147483647L;
        L8:
            return readSkipInternal(null, 0, (int) r4);
        L10:
            throw new IndexOutOfBoundsException();
        }

        @Override // java.io.InputStream
        public int read() throws IOException {
            advanceIfCurrentPieceFullyRead();
            ByteString.LeafByteString r3 = this.currentPiece;
            if (r3 != null) goto L6;
            return -1;
        L6:
            int r4 = this.currentPieceIndex;
            this.currentPieceIndex = r4 + 1;
            return r3.byteAt(r4) & AdConfig.NETWORK_LOAD_LIMIT_DISABLED;
        }
    }

    static {
        minLengthByDepth = new int[]{1, 1, 2, 3, 5, 8, 13, 21, 34, 55, 89, IjkMediaMeta.FF_PROFILE_H264_HIGH_444, 233, 377, TypedValues.MotionType.TYPE_QUANTIZE_MOTIONSTEPS, 987, 1597, 2584, 4181, 6765, 10946, 17711, 28657, 46368, 75025, 121393, 196418, 317811, 514229, 832040, 1346269, 2178309, 3524578, 5702887, 9227465, 14930352, 24157817, 39088169, 63245986, 102334155, 165580141, 267914296, 433494437, 701408733, 1134903170, 1836311903, Integer.MAX_VALUE};
    }

    /* synthetic */ RopeByteString(ByteString r3, ByteString r4, AnonymousClass1 r5) {
        this(r3, r4);
    }

    static /* synthetic */ ByteString access$400(RopeByteString r3) {
        return r3.left;
    }

    static /* synthetic */ ByteString access$500(RopeByteString r3) {
        return r3.right;
    }

    static ByteString concatenate(ByteString r5, ByteString r6) {
        if (r6.size() != 0) goto L6;
        return r5;
    L6:
        if (r5.size() != 0) goto L8;
        return r6;
    L8:
        int r3 = r5.size() + r6.size();
        if (r3 >= 128) goto L13;
        return concatenateBytes(r5, r6);
    L13:
        if ((r5 instanceof RopeByteString) == false) goto L25;
        RopeByteString r4 = (RopeByteString) r5;
        if ((r4.right.size() + r6.size()) >= 128) goto L19;
        ByteString r7 = concatenateBytes(r4.right, r6);
        return new RopeByteString(r4.left, r7);
    L19:
        if (r4.left.getTreeDepth() <= r4.right.getTreeDepth()) goto L25;
        if (r4.getTreeDepth() <= r6.getTreeDepth()) goto L25;
        RopeByteString r8 = new RopeByteString(r4.right, r6);
        return new RopeByteString(r4.left, r8);
    L25:
        if (r3 < minLength(Math.max(r5.getTreeDepth(), r6.getTreeDepth()) + 1)) goto L29;
        return new RopeByteString(r5, r6);
    L29:
        return Balancer.access$100(new Balancer(null), r5, r6);
    }

    private static ByteString concatenateBytes(ByteString r4, ByteString r5) {
        int r3 = r4.size();
        int r6 = r5.size();
        byte[] r7 = new byte[r3 + r6];
        r4.copyTo(r7, 0, 0, r3);
        r5.copyTo(r7, 0, r3, r6);
        return ByteString.wrap(r7);
    }

    private boolean equalsFragments(ByteString r12) {
        AnonymousClass1 r3 = null;
        PieceIterator r4 = new PieceIterator(this, r3);
        ByteString.LeafByteString r5 = r4.next();
        PieceIterator r6 = new PieceIterator(r12, r3);
        ByteString.LeafByteString r13 = r6.next();
        int r7 = 0;
        int r8 = 0;
        int r9 = 0;
    L3:
        int r10 = r5.size() - r7;
        int r11 = r13.size() - r8;
        int r14 = Math.min(r10, r11);
        if (r7 != 0) goto L6;
        boolean r15 = r5.equalsRange(r13, r8, r14);
    L7:
        if (r15 == false) goto L8;
        r9 = r9 + r14;
        int r16 = this.totalLength;
        if (r9 >= r16) goto L11;
        if (r14 != r10) goto L18;
        r7 = 0;
        r5 = r4.next();
    L19:
        if (r14 == r11) goto L20;
        r8 = r8 + r14;
        goto L3
    L20:
        r13 = r6.next();
        r8 = 0;
        goto L3
    L18:
        r7 = r7 + r14;
        r5 = r5;
        goto L19
    L11:
        if (r9 != r16) goto L15;
        return true;
    L15:
        throw new IllegalStateException();
    L8:
        return false;
    L6:
        r15 = r13.equalsRange(r5, r7, r14);
        goto L7
    }

    static int minLength(int r3) {
        int[] r4 = minLengthByDepth;
        if (r3 < r4.length) goto L7;
        return Integer.MAX_VALUE;
    L7:
        return r4[r3];
    }

    static RopeByteString newInstanceForTest(ByteString r3, ByteString r4) {
        return new RopeByteString(r3, r4);
    }

    private void readObject(ObjectInputStream r3) throws IOException {
        throw new InvalidObjectException("RopeByteStream instances are not to be serialized directly");
    }

    @Override // androidx.datastore.preferences.protobuf.ByteString
    public ByteBuffer asReadOnlyByteBuffer() {
        return ByteBuffer.wrap(toByteArray()).asReadOnlyBuffer();
    }

    @Override // androidx.datastore.preferences.protobuf.ByteString
    public List<ByteBuffer> asReadOnlyByteBufferList() {
        ArrayList r3 = new ArrayList();
        PieceIterator r4 = new PieceIterator(this, null);
    L4:
        if (r4.hasNext() == false) goto L6;
        r3.add(r4.next().asReadOnlyByteBuffer());
        goto L4
    L6:
        return r3;
    }

    @Override // androidx.datastore.preferences.protobuf.ByteString
    public byte byteAt(int r3) {
        ByteString.checkIndex(r3, this.totalLength);
        return internalByteAt(r3);
    }

    @Override // androidx.datastore.preferences.protobuf.ByteString
    public void copyTo(ByteBuffer r3) {
        this.left.copyTo(r3);
        this.right.copyTo(r3);
    }

    @Override // androidx.datastore.preferences.protobuf.ByteString
    protected void copyToInternal(byte[] r3, int r4, int r5, int r6) {
        int r7 = r4 + r6;
        int r8 = this.leftLength;
        if (r7 > r8) goto L6;
        this.left.copyToInternal(r3, r4, r5, r6);
        return;
    L6:
        if (r4 < r8) goto L9;
        this.right.copyToInternal(r3, r4 - r8, r5, r6);
        return;
    L9:
        int r9 = r8 - r4;
        this.left.copyToInternal(r3, r4, r5, r9);
        this.right.copyToInternal(r3, 0, r5 + r9, r6 - r9);
    }

    @Override // androidx.datastore.preferences.protobuf.ByteString
    public boolean equals(Object r5) {
        if (r5 != this) goto L6;
        return true;
    L6:
        if ((r5 instanceof ByteString) == true) goto L8;
        return false;
    L8:
        ByteString r6 = (ByteString) r5;
        if (this.totalLength == r6.size()) goto L12;
        return false;
    L12:
        if (this.totalLength != 0) goto L14;
        return true;
    L14:
        int r3 = peekCachedHashCode();
        int r4 = r6.peekCachedHashCode();
        if (r3 == 0) goto L20;
        if (r4 == 0) goto L20;
        if (r3 == r4) goto L20;
        return false;
    L20:
        return equalsFragments(r6);
    }

    @Override // androidx.datastore.preferences.protobuf.ByteString
    protected int getTreeDepth() {
        return this.treeDepth;
    }

    @Override // androidx.datastore.preferences.protobuf.ByteString
    byte internalByteAt(int r3) {
        int r4 = this.leftLength;
        if (r3 >= r4) goto L7;
        return this.left.internalByteAt(r3);
    L7:
        return this.right.internalByteAt(r3 - r4);
    }

    @Override // androidx.datastore.preferences.protobuf.ByteString
    protected boolean isBalanced() {
        if (this.totalLength < minLength(this.treeDepth)) goto L6;
        return true;
    L6:
        return false;
    }

    @Override // androidx.datastore.preferences.protobuf.ByteString
    public boolean isValidUtf8() {
        int r3 = this.left.partialIsValidUtf8(0, 0, this.leftLength);
        ByteString r4 = this.right;
        if (r4.partialIsValidUtf8(r3, 0, r4.size()) != 0) goto L6;
        return true;
    L6:
        return false;
    }

    @Override // androidx.datastore.preferences.protobuf.ByteString, java.lang.Iterable
    /* JADX INFO: renamed from: iterator, reason: avoid collision after fix types in other method */
    public /* bridge */ /* synthetic */ Iterator<Byte> iterator2() {
        return iterator();
    }

    @Override // androidx.datastore.preferences.protobuf.ByteString
    public CodedInputStream newCodedInput() {
        return CodedInputStream.newInstance(asReadOnlyByteBufferList(), true);
    }

    @Override // androidx.datastore.preferences.protobuf.ByteString
    public InputStream newInput() {
        return new RopeInputStream(this);
    }

    @Override // androidx.datastore.preferences.protobuf.ByteString
    protected int partialHash(int r3, int r4, int r5) {
        int r6 = r4 + r5;
        int r7 = this.leftLength;
        if (r6 <= r7) goto L5;
        if (r4 >= r7) goto L8;
        int r8 = r7 - r4;
        int r9 = this.left.partialHash(r3, r4, r8);
        return this.right.partialHash(r9, 0, r5 - r8);
    L8:
        return this.right.partialHash(r3, r4 - r7, r5);
    L5:
        return this.left.partialHash(r3, r4, r5);
    }

    @Override // androidx.datastore.preferences.protobuf.ByteString
    protected int partialIsValidUtf8(int r3, int r4, int r5) {
        int r6 = r4 + r5;
        int r7 = this.leftLength;
        if (r6 <= r7) goto L5;
        if (r4 >= r7) goto L8;
        int r8 = r7 - r4;
        int r9 = this.left.partialIsValidUtf8(r3, r4, r8);
        return this.right.partialIsValidUtf8(r9, 0, r5 - r8);
    L8:
        return this.right.partialIsValidUtf8(r3, r4 - r7, r5);
    L5:
        return this.left.partialIsValidUtf8(r3, r4, r5);
    }

    @Override // androidx.datastore.preferences.protobuf.ByteString
    public int size() {
        return this.totalLength;
    }

    @Override // androidx.datastore.preferences.protobuf.ByteString
    public ByteString substring(int r3, int r4) {
        int r5 = ByteString.checkRange(r3, r4, this.totalLength);
        if (r5 != 0) goto L7;
        return ByteString.EMPTY;
    L7:
        if (r5 != this.totalLength) goto L9;
        return this;
    L9:
        int r6 = this.leftLength;
        if (r4 <= r6) goto L12;
        if (r3 < r6) goto L17;
        return this.right.substring(r3 - r6, r4 - r6);
    L17:
        return new RopeByteString(this.left.substring(r3), this.right.substring(0, r4 - this.leftLength));
    L12:
        return this.left.substring(r3, r4);
    }

    @Override // androidx.datastore.preferences.protobuf.ByteString
    protected String toStringInternal(Charset r3) {
        return new String(toByteArray(), r3);
    }

    Object writeReplace() {
        return ByteString.wrap(toByteArray());
    }

    @Override // androidx.datastore.preferences.protobuf.ByteString
    public void writeTo(OutputStream r3) throws IOException {
        this.left.writeTo(r3);
        this.right.writeTo(r3);
    }

    @Override // androidx.datastore.preferences.protobuf.ByteString
    void writeToInternal(OutputStream r3, int r4, int r5) throws IOException {
        int r6 = r4 + r5;
        int r7 = this.leftLength;
        if (r6 > r7) goto L6;
        this.left.writeToInternal(r3, r4, r5);
        return;
    L6:
        if (r4 < r7) goto L9;
        this.right.writeToInternal(r3, r4 - r7, r5);
        return;
    L9:
        int r8 = r7 - r4;
        this.left.writeToInternal(r3, r4, r8);
        this.right.writeToInternal(r3, 0, r5 - r8);
    }

    @Override // androidx.datastore.preferences.protobuf.ByteString
    void writeToReverse(ByteOutput r3) throws IOException {
        this.right.writeToReverse(r3);
        this.left.writeToReverse(r3);
    }

    private RopeByteString(ByteString r3, ByteString r4) {
        this.left = r3;
        this.right = r4;
        int r5 = r3.size();
        this.leftLength = r5;
        this.totalLength = r5 + r4.size();
        this.treeDepth = Math.max(r3.getTreeDepth(), r4.getTreeDepth()) + 1;
    }

    @Override // androidx.datastore.preferences.protobuf.ByteString, java.lang.Iterable
    public Iterator<Byte> iterator() {
        return new AnonymousClass1(this);
    }

    @Override // androidx.datastore.preferences.protobuf.ByteString
    void writeTo(ByteOutput r3) throws IOException {
        this.left.writeTo(r3);
        this.right.writeTo(r3);
    }
}
