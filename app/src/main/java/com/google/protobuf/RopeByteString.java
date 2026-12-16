package com.google.protobuf;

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

/* JADX INFO: loaded from: classes5.dex */
final class RopeByteString extends ByteString {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    static final int[] f45367f = null;
    private static final long serialVersionUID = 1;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final int f45368a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final ByteString f45369b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final ByteString f45370c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final int f45371d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final int f45372e;

    private static class Balancer {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final ArrayDeque f45376a;

        private Balancer() {
            this.f45376a = new ArrayDeque();
        }

        static /* synthetic */ ByteString a(Balancer r3, ByteString r4, ByteString r5) {
            return r3.b(r4, r5);
        }

        private ByteString b(ByteString r3, ByteString r4) {
            c(r3);
            c(r4);
            ByteString r5 = (ByteString) this.f45376a.pop();
        L4:
            if (this.f45376a.isEmpty() == true) goto L6;
            r5 = new RopeByteString((ByteString) this.f45376a.pop(), r5, null);
            goto L4
        L6:
            return r5;
        }

        private void c(ByteString r4) {
            if (r4.isBalanced() == false) goto L7;
            e(r4);
            return;
        L7:
            if ((r4 instanceof RopeByteString) == false) goto L11;
            RopeByteString r5 = (RopeByteString) r4;
            c(RopeByteString.a(r5));
            c(RopeByteString.d(r5));
            return;
        L11:
            throw new IllegalArgumentException("Has a new type of ByteString been created? Found " + r4.getClass());
        }

        private int d(int r3) {
            int r4 = Arrays.binarySearch(RopeByteString.f45367f, r3);
            if (r4 < 0) goto L5;
            return r4;
        L5:
            return (-(r4 + 1)) - 1;
        }

        private void e(ByteString r6) {
            int r3 = d(r6.size());
            int r4 = RopeByteString.i(r3 + 1);
            if (this.f45376a.isEmpty() == false) goto L5;
        L21:
            this.f45376a.push(r6);
            return;
        L5:
            if (((ByteString) this.f45376a.peek()).size() >= r4) goto L21;
            int r5 = RopeByteString.i(r3);
            ByteString r7 = (ByteString) this.f45376a.pop();
        L8:
            AnonymousClass1 r8 = null;
            if (this.f45376a.isEmpty() == true) goto L13;
            if (((ByteString) this.f45376a.peek()).size() >= r5) goto L13;
            r7 = new RopeByteString((ByteString) this.f45376a.pop(), r7, r8);
        L13:
            RopeByteString r9 = new RopeByteString(r7, r6, r8);
        L15:
            if (this.f45376a.isEmpty() == true) goto L19;
            int r10 = RopeByteString.i(d(r9.size()) + 1);
            if (((ByteString) this.f45376a.peek()).size() >= r10) goto L19;
            r9 = new RopeByteString((ByteString) this.f45376a.pop(), r9, r8);
        L19:
            this.f45376a.push(r9);
        }

        /* synthetic */ Balancer(AnonymousClass1 r3) {
            this();
        }
    }

    private static final class PieceIterator implements Iterator<ByteString.LeafByteString> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final ArrayDeque f45377a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private ByteString.LeafByteString f45378b;

        /* synthetic */ PieceIterator(ByteString r3, AnonymousClass1 r4) {
            this(r3);
        }

        private ByteString.LeafByteString a(ByteString r3) {
        L3:
            if ((r3 instanceof RopeByteString) == false) goto L6;
            RopeByteString r4 = (RopeByteString) r3;
            this.f45377a.push(r4);
            r3 = RopeByteString.a(r4);
            goto L3
        L6:
            return (ByteString.LeafByteString) r3;
        }

        private ByteString.LeafByteString b() {
        L2:
            ArrayDeque r3 = this.f45377a;
            if (r3 == null) goto L10;
            if (r3.isEmpty() == true) goto L16;
            ByteString.LeafByteString r4 = a(RopeByteString.d((RopeByteString) this.f45377a.pop()));
            if (r4.isEmpty() == true) goto L2;
            return r4;
        L16:
            return null;
        L10:
            return null;
        }

        public ByteString.LeafByteString c() {
            ByteString.LeafByteString r3 = this.f45378b;
            if (r3 == null) goto L7;
            this.f45378b = b();
            return r3;
        L7:
            throw new NoSuchElementException();
        }

        @Override // java.util.Iterator
        public boolean hasNext() {
            if (this.f45378b == null) goto L6;
            return true;
        L6:
            return false;
        }

        @Override // java.util.Iterator
        public /* bridge */ /* synthetic */ ByteString.LeafByteString next() {
            return c();
        }

        @Override // java.util.Iterator
        public void remove() {
            throw new UnsupportedOperationException();
        }

        private PieceIterator(ByteString r3) {
            if ((r3 instanceof RopeByteString) == false) goto L6;
            RopeByteString r4 = (RopeByteString) r3;
            ArrayDeque r5 = new ArrayDeque(r4.getTreeDepth());
            this.f45377a = r5;
            r5.push(r4);
            this.f45378b = a(RopeByteString.a(r4));
            return;
        L6:
            this.f45377a = null;
            this.f45378b = (ByteString.LeafByteString) r3;
        }
    }

    private class RopeInputStream extends InputStream {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private PieceIterator f45379a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private ByteString.LeafByteString f45380b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private int f45381c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private int f45382d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private int f45383e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private int f45384f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        final /* synthetic */ RopeByteString f45385g;

        public RopeInputStream(RopeByteString r3) {
            this.f45385g = r3;
            k();
        }

        private void d() {
            if (this.f45380b == null) goto L12;
            int r3 = this.f45382d;
            int r4 = this.f45381c;
            if (r3 != r4) goto L13;
            this.f45383e += r4;
            this.f45382d = 0;
            if (this.f45379a.hasNext() == false) goto L10;
            ByteString.LeafByteString r5 = this.f45379a.c();
            this.f45380b = r5;
            this.f45381c = r5.size();
            return;
        L10:
            this.f45380b = null;
            this.f45381c = 0;
            return;
        L13:
            return;
        }

        private int h() {
            int r3 = this.f45383e + this.f45382d;
            return this.f45385g.size() - r3;
        }

        private void k() {
            PieceIterator r3 = new PieceIterator(this.f45385g, null);
            this.f45379a = r3;
            ByteString.LeafByteString r4 = r3.c();
            this.f45380b = r4;
            this.f45381c = r4.size();
            this.f45382d = 0;
            this.f45383e = 0;
        }

        private int l(byte[] r5, int r6, int r7) {
            int r3 = r7;
        L3:
            if (r3 <= 0) goto L12;
            d();
            if (this.f45380b == null) goto L12;
            int r4 = Math.min(this.f45381c - this.f45382d, r3);
            if (r5 == null) goto L10;
            this.f45380b.copyTo(r5, this.f45382d, r6, r4);
            r6 = r6 + r4;
        L10:
            this.f45382d += r4;
            r3 = r3 - r4;
        L12:
            return r7 - r3;
        }

        @Override // java.io.InputStream
        public int available() {
            return h();
        }

        @Override // java.io.InputStream
        public void mark(int r3) {
            this.f45384f = this.f45383e + this.f45382d;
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
            int r6 = l(r3, r4, r5);
            if (r6 != 0) goto L16;
            if (r5 <= 0) goto L11;
        L12:
            return -1;
        L11:
            if (h() == 0) goto L12;
            return r6;
        L16:
            return r6;
        L15:
            throw new IndexOutOfBoundsException();
        }

        @Override // java.io.InputStream
        public synchronized void reset() {
            monitor-enter(this);
            k();     // Catch: Throwable -> L6
            l(null, 0, this.f45384f);     // Catch: Throwable -> L6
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
            return l(null, 0, (int) r4);
        L10:
            throw new IndexOutOfBoundsException();
        }

        @Override // java.io.InputStream
        public int read() {
            d();
            ByteString.LeafByteString r3 = this.f45380b;
            if (r3 != null) goto L6;
            return -1;
        L6:
            int r4 = this.f45382d;
            this.f45382d = r4 + 1;
            return r3.byteAt(r4) & AdConfig.NETWORK_LOAD_LIMIT_DISABLED;
        }
    }

    static {
        f45367f = new int[]{1, 1, 2, 3, 5, 8, 13, 21, 34, 55, 89, IjkMediaMeta.FF_PROFILE_H264_HIGH_444, 233, 377, TypedValues.MotionType.TYPE_QUANTIZE_MOTIONSTEPS, 987, 1597, 2584, 4181, 6765, 10946, 17711, 28657, 46368, 75025, 121393, 196418, 317811, 514229, 832040, 1346269, 2178309, 3524578, 5702887, 9227465, 14930352, 24157817, 39088169, 63245986, 102334155, 165580141, 267914296, 433494437, 701408733, 1134903170, 1836311903, Integer.MAX_VALUE};
    }

    /* synthetic */ RopeByteString(ByteString r3, ByteString r4, AnonymousClass1 r5) {
        this(r3, r4);
    }

    static /* synthetic */ ByteString a(RopeByteString r3) {
        return r3.f45369b;
    }

    static /* synthetic */ ByteString d(RopeByteString r3) {
        return r3.f45370c;
    }

    static ByteString f(ByteString r5, ByteString r6) {
        if (r6.size() != 0) goto L6;
        return r5;
    L6:
        if (r5.size() != 0) goto L8;
        return r6;
    L8:
        int r3 = r5.size() + r6.size();
        if (r3 >= 128) goto L13;
        return g(r5, r6);
    L13:
        if ((r5 instanceof RopeByteString) == false) goto L25;
        RopeByteString r4 = (RopeByteString) r5;
        if ((r4.f45370c.size() + r6.size()) >= 128) goto L19;
        ByteString r7 = g(r4.f45370c, r6);
        return new RopeByteString(r4.f45369b, r7);
    L19:
        if (r4.f45369b.getTreeDepth() <= r4.f45370c.getTreeDepth()) goto L25;
        if (r4.getTreeDepth() <= r6.getTreeDepth()) goto L25;
        RopeByteString r8 = new RopeByteString(r4.f45370c, r6);
        return new RopeByteString(r4.f45369b, r8);
    L25:
        if (r3 < i(Math.max(r5.getTreeDepth(), r6.getTreeDepth()) + 1)) goto L29;
        return new RopeByteString(r5, r6);
    L29:
        return Balancer.a(new Balancer(null), r5, r6);
    }

    private static ByteString g(ByteString r4, ByteString r5) {
        int r3 = r4.size();
        int r6 = r5.size();
        byte[] r7 = new byte[r3 + r6];
        r4.copyTo(r7, 0, 0, r3);
        r5.copyTo(r7, 0, r3, r6);
        return ByteString.wrap(r7);
    }

    private boolean h(ByteString r12) {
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
        boolean r15 = r5.a(r13, r8, r14);
    L7:
        if (r15 == false) goto L8;
        r9 = r9 + r14;
        int r16 = this.f45368a;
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
        r15 = r13.a(r5, r7, r14);
        goto L7
    }

    static int i(int r3) {
        int[] r4 = f45367f;
        if (r3 < r4.length) goto L7;
        return Integer.MAX_VALUE;
    L7:
        return r4[r3];
    }

    private void readObject(ObjectInputStream r3) throws IOException {
        throw new InvalidObjectException("RopeByteStream instances are not to be serialized directly");
    }

    @Override // com.google.protobuf.ByteString
    public ByteBuffer asReadOnlyByteBuffer() {
        return ByteBuffer.wrap(toByteArray()).asReadOnlyBuffer();
    }

    @Override // com.google.protobuf.ByteString
    public List asReadOnlyByteBufferList() {
        ArrayList r3 = new ArrayList();
        PieceIterator r4 = new PieceIterator(this, null);
    L4:
        if (r4.hasNext() == false) goto L6;
        r3.add(r4.c().asReadOnlyByteBuffer());
        goto L4
    L6:
        return r3;
    }

    @Override // com.google.protobuf.ByteString
    public byte byteAt(int r3) {
        ByteString.checkIndex(r3, this.f45368a);
        return internalByteAt(r3);
    }

    @Override // com.google.protobuf.ByteString
    public void copyTo(ByteBuffer r3) {
        this.f45369b.copyTo(r3);
        this.f45370c.copyTo(r3);
    }

    @Override // com.google.protobuf.ByteString
    protected void copyToInternal(byte[] r3, int r4, int r5, int r6) {
        int r7 = r4 + r6;
        int r8 = this.f45371d;
        if (r7 > r8) goto L6;
        this.f45369b.copyToInternal(r3, r4, r5, r6);
        return;
    L6:
        if (r4 < r8) goto L9;
        this.f45370c.copyToInternal(r3, r4 - r8, r5, r6);
        return;
    L9:
        int r9 = r8 - r4;
        this.f45369b.copyToInternal(r3, r4, r5, r9);
        this.f45370c.copyToInternal(r3, 0, r5 + r9, r6 - r9);
    }

    @Override // com.google.protobuf.ByteString
    public boolean equals(Object r5) {
        if (r5 != this) goto L6;
        return true;
    L6:
        if ((r5 instanceof ByteString) == true) goto L8;
        return false;
    L8:
        ByteString r6 = (ByteString) r5;
        if (this.f45368a == r6.size()) goto L12;
        return false;
    L12:
        if (this.f45368a != 0) goto L14;
        return true;
    L14:
        int r3 = peekCachedHashCode();
        int r4 = r6.peekCachedHashCode();
        if (r3 == 0) goto L20;
        if (r4 == 0) goto L20;
        if (r3 == r4) goto L20;
        return false;
    L20:
        return h(r6);
    }

    @Override // com.google.protobuf.ByteString
    protected int getTreeDepth() {
        return this.f45372e;
    }

    @Override // com.google.protobuf.ByteString
    byte internalByteAt(int r3) {
        int r4 = this.f45371d;
        if (r3 >= r4) goto L7;
        return this.f45369b.internalByteAt(r3);
    L7:
        return this.f45370c.internalByteAt(r3 - r4);
    }

    @Override // com.google.protobuf.ByteString
    protected boolean isBalanced() {
        if (this.f45368a < i(this.f45372e)) goto L6;
        return true;
    L6:
        return false;
    }

    @Override // com.google.protobuf.ByteString
    public boolean isValidUtf8() {
        int r3 = this.f45369b.partialIsValidUtf8(0, 0, this.f45371d);
        ByteString r4 = this.f45370c;
        if (r4.partialIsValidUtf8(r3, 0, r4.size()) != 0) goto L6;
        return true;
    L6:
        return false;
    }

    @Override // com.google.protobuf.ByteString, java.lang.Iterable
    /* JADX INFO: renamed from: iterator, reason: avoid collision after fix types in other method */
    public /* bridge */ /* synthetic */ Iterator<Byte> iterator2() {
        return iterator();
    }

    @Override // com.google.protobuf.ByteString
    public CodedInputStream newCodedInput() {
        return CodedInputStream.newInstance(asReadOnlyByteBufferList(), true);
    }

    @Override // com.google.protobuf.ByteString
    public InputStream newInput() {
        return new RopeInputStream(this);
    }

    @Override // com.google.protobuf.ByteString
    protected int partialHash(int r3, int r4, int r5) {
        int r6 = r4 + r5;
        int r7 = this.f45371d;
        if (r6 <= r7) goto L5;
        if (r4 >= r7) goto L8;
        int r8 = r7 - r4;
        int r9 = this.f45369b.partialHash(r3, r4, r8);
        return this.f45370c.partialHash(r9, 0, r5 - r8);
    L8:
        return this.f45370c.partialHash(r3, r4 - r7, r5);
    L5:
        return this.f45369b.partialHash(r3, r4, r5);
    }

    @Override // com.google.protobuf.ByteString
    protected int partialIsValidUtf8(int r3, int r4, int r5) {
        int r6 = r4 + r5;
        int r7 = this.f45371d;
        if (r6 <= r7) goto L5;
        if (r4 >= r7) goto L8;
        int r8 = r7 - r4;
        int r9 = this.f45369b.partialIsValidUtf8(r3, r4, r8);
        return this.f45370c.partialIsValidUtf8(r9, 0, r5 - r8);
    L8:
        return this.f45370c.partialIsValidUtf8(r3, r4 - r7, r5);
    L5:
        return this.f45369b.partialIsValidUtf8(r3, r4, r5);
    }

    @Override // com.google.protobuf.ByteString
    public int size() {
        return this.f45368a;
    }

    @Override // com.google.protobuf.ByteString
    public ByteString substring(int r3, int r4) {
        int r5 = ByteString.checkRange(r3, r4, this.f45368a);
        if (r5 != 0) goto L7;
        return ByteString.EMPTY;
    L7:
        if (r5 != this.f45368a) goto L9;
        return this;
    L9:
        int r6 = this.f45371d;
        if (r4 <= r6) goto L12;
        if (r3 < r6) goto L17;
        return this.f45370c.substring(r3 - r6, r4 - r6);
    L17:
        return new RopeByteString(this.f45369b.substring(r3), this.f45370c.substring(0, r4 - this.f45371d));
    L12:
        return this.f45369b.substring(r3, r4);
    }

    @Override // com.google.protobuf.ByteString
    protected String toStringInternal(Charset r3) {
        return new String(toByteArray(), r3);
    }

    Object writeReplace() {
        return ByteString.wrap(toByteArray());
    }

    @Override // com.google.protobuf.ByteString
    public void writeTo(OutputStream r3) {
        this.f45369b.writeTo(r3);
        this.f45370c.writeTo(r3);
    }

    @Override // com.google.protobuf.ByteString
    void writeToInternal(OutputStream r3, int r4, int r5) {
        int r6 = r4 + r5;
        int r7 = this.f45371d;
        if (r6 > r7) goto L6;
        this.f45369b.writeToInternal(r3, r4, r5);
        return;
    L6:
        if (r4 < r7) goto L9;
        this.f45370c.writeToInternal(r3, r4 - r7, r5);
        return;
    L9:
        int r8 = r7 - r4;
        this.f45369b.writeToInternal(r3, r4, r8);
        this.f45370c.writeToInternal(r3, 0, r5 - r8);
    }

    @Override // com.google.protobuf.ByteString
    void writeToReverse(ByteOutput r3) {
        this.f45370c.writeToReverse(r3);
        this.f45369b.writeToReverse(r3);
    }

    private RopeByteString(ByteString r3, ByteString r4) {
        this.f45369b = r3;
        this.f45370c = r4;
        int r5 = r3.size();
        this.f45371d = r5;
        this.f45368a = r5 + r4.size();
        this.f45372e = Math.max(r3.getTreeDepth(), r4.getTreeDepth()) + 1;
    }

    @Override // com.google.protobuf.ByteString, java.lang.Iterable
    public Iterator<Byte> iterator() {
        return new AnonymousClass1(this);
    }

    @Override // com.google.protobuf.ByteString
    void writeTo(ByteOutput r3) {
        this.f45369b.writeTo(r3);
        this.f45370c.writeTo(r3);
    }
}
