package com.google.crypto.tink.shaded.protobuf;

import androidx.constraintlayout.core.motion.utils.TypedValues;
import com.inmobi.media.core.config.models.AdConfig;
import java.io.IOException;
import java.io.InputStream;
import java.io.InvalidObjectException;
import java.io.ObjectInputStream;
import java.nio.ByteBuffer;
import java.nio.charset.Charset;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;
import java.util.NoSuchElementException;
import tv.danmaku.ijk.media.player.IjkMediaMeta;

/* JADX INFO: loaded from: classes4.dex */
final class RopeByteString extends ByteString {

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    static final int[] f40633j = null;
    private static final long serialVersionUID = 1;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final int f40634e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final ByteString f40635f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final ByteString f40636g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final int f40637h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private final int f40638i;

    private static class Balancer {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final ArrayDeque f40642a;

        /* synthetic */ Balancer(y r3) {
            this();
        }

        static /* bridge */ /* synthetic */ ByteString a(Balancer r3, ByteString r4, ByteString r5) {
            return r3.b(r4, r5);
        }

        private ByteString b(ByteString r3, ByteString r4) {
            c(r3);
            c(r4);
            ByteString r5 = (ByteString) this.f40642a.pop();
        L4:
            if (this.f40642a.isEmpty() == true) goto L6;
            r5 = new RopeByteString((ByteString) this.f40642a.pop(), r5, null);
            goto L4
        L6:
            return r5;
        }

        private void c(ByteString r4) {
            if (r4.C() == false) goto L7;
            e(r4);
            return;
        L7:
            if ((r4 instanceof RopeByteString) == false) goto L11;
            RopeByteString r5 = (RopeByteString) r4;
            c(RopeByteString.e0(r5));
            c(RopeByteString.f0(r5));
            return;
        L11:
            throw new IllegalArgumentException("Has a new type of ByteString been created? Found " + String.valueOf(r4.getClass()));
        }

        private int d(int r3) {
            int r4 = Arrays.binarySearch(RopeByteString.f40633j, r3);
            if (r4 < 0) goto L5;
            return r4;
        L5:
            return (-(r4 + 1)) - 1;
        }

        private void e(ByteString r6) {
            int r3 = d(r6.size());
            int r4 = RopeByteString.m0(r3 + 1);
            if (this.f40642a.isEmpty() == false) goto L5;
        L21:
            this.f40642a.push(r6);
            return;
        L5:
            if (((ByteString) this.f40642a.peek()).size() >= r4) goto L21;
            int r5 = RopeByteString.m0(r3);
            ByteString r7 = (ByteString) this.f40642a.pop();
        L8:
            y r8 = null;
            if (this.f40642a.isEmpty() == true) goto L13;
            if (((ByteString) this.f40642a.peek()).size() >= r5) goto L13;
            r7 = new RopeByteString((ByteString) this.f40642a.pop(), r7, r8);
        L13:
            RopeByteString r9 = new RopeByteString(r7, r6, r8);
        L15:
            if (this.f40642a.isEmpty() == true) goto L19;
            int r10 = RopeByteString.m0(d(r9.size()) + 1);
            if (((ByteString) this.f40642a.peek()).size() >= r10) goto L19;
            r9 = new RopeByteString((ByteString) this.f40642a.pop(), r9, r8);
        L19:
            this.f40642a.push(r9);
        }

        private Balancer() {
            this.f40642a = new ArrayDeque();
        }
    }

    private static final class PieceIterator implements Iterator<ByteString.LeafByteString> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final ArrayDeque f40643a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private ByteString.LeafByteString f40644b;

        /* synthetic */ PieceIterator(ByteString r3, y r4) {
            this(r3);
        }

        private ByteString.LeafByteString a(ByteString r3) {
        L3:
            if ((r3 instanceof RopeByteString) == false) goto L6;
            RopeByteString r4 = (RopeByteString) r3;
            this.f40643a.push(r4);
            r3 = RopeByteString.e0(r4);
            goto L3
        L6:
            return (ByteString.LeafByteString) r3;
        }

        private ByteString.LeafByteString b() {
        L2:
            ArrayDeque r3 = this.f40643a;
            if (r3 == null) goto L10;
            if (r3.isEmpty() == true) goto L16;
            ByteString.LeafByteString r4 = a(RopeByteString.f0((RopeByteString) this.f40643a.pop()));
            if (r4.isEmpty() == true) goto L2;
            return r4;
        L16:
            return null;
        L10:
            return null;
        }

        public ByteString.LeafByteString c() {
            ByteString.LeafByteString r3 = this.f40644b;
            if (r3 == null) goto L7;
            this.f40644b = b();
            return r3;
        L7:
            throw new NoSuchElementException();
        }

        @Override // java.util.Iterator
        public boolean hasNext() {
            if (this.f40644b == null) goto L6;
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
            ArrayDeque r5 = new ArrayDeque(r4.z());
            this.f40643a = r5;
            r5.push(r4);
            this.f40644b = a(RopeByteString.e0(r4));
            return;
        L6:
            this.f40643a = null;
            this.f40644b = (ByteString.LeafByteString) r3;
        }
    }

    private class RopeInputStream extends InputStream {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private PieceIterator f40645a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private ByteString.LeafByteString f40646b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private int f40647c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private int f40648d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private int f40649e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private int f40650f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        final /* synthetic */ RopeByteString f40651g;

        private void d() {
            if (this.f40646b == null) goto L12;
            int r3 = this.f40648d;
            int r4 = this.f40647c;
            if (r3 != r4) goto L13;
            this.f40649e += r4;
            this.f40648d = 0;
            if (this.f40645a.hasNext() == false) goto L10;
            ByteString.LeafByteString r5 = this.f40645a.c();
            this.f40646b = r5;
            this.f40647c = r5.size();
            return;
        L10:
            this.f40646b = null;
            this.f40647c = 0;
            return;
        L13:
            return;
        }

        private int h() {
            int r3 = this.f40649e + this.f40648d;
            return this.f40651g.size() - r3;
        }

        private void k() {
            PieceIterator r3 = new PieceIterator(this.f40651g, null);
            this.f40645a = r3;
            ByteString.LeafByteString r4 = r3.c();
            this.f40646b = r4;
            this.f40647c = r4.size();
            this.f40648d = 0;
            this.f40649e = 0;
        }

        private int l(byte[] r5, int r6, int r7) {
            int r3 = r7;
        L3:
            if (r3 <= 0) goto L12;
            d();
            if (this.f40646b == null) goto L12;
            int r4 = Math.min(this.f40647c - this.f40648d, r3);
            if (r5 == null) goto L10;
            this.f40646b.x(r5, this.f40648d, r6, r4);
            r6 = r6 + r4;
        L10:
            this.f40648d += r4;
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
            this.f40650f = this.f40649e + this.f40648d;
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
            l(null, 0, this.f40650f);     // Catch: Throwable -> L6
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
            ByteString.LeafByteString r3 = this.f40646b;
            if (r3 != null) goto L6;
            return -1;
        L6:
            int r4 = this.f40648d;
            this.f40648d = r4 + 1;
            return r3.g(r4) & AdConfig.NETWORK_LOAD_LIMIT_DISABLED;
        }
    }

    static {
        f40633j = new int[]{1, 1, 2, 3, 5, 8, 13, 21, 34, 55, 89, IjkMediaMeta.FF_PROFILE_H264_HIGH_444, 233, 377, TypedValues.MotionType.TYPE_QUANTIZE_MOTIONSTEPS, 987, 1597, 2584, 4181, 6765, 10946, 17711, 28657, 46368, 75025, 121393, 196418, 317811, 514229, 832040, 1346269, 2178309, 3524578, 5702887, 9227465, 14930352, 24157817, 39088169, 63245986, 102334155, 165580141, 267914296, 433494437, 701408733, 1134903170, 1836311903, Integer.MAX_VALUE};
    }

    /* synthetic */ RopeByteString(ByteString r3, ByteString r4, y r5) {
        this(r3, r4);
    }

    static /* bridge */ /* synthetic */ ByteString e0(RopeByteString r3) {
        return r3.f40635f;
    }

    static /* bridge */ /* synthetic */ ByteString f0(RopeByteString r3) {
        return r3.f40636g;
    }

    static ByteString j0(ByteString r5, ByteString r6) {
        if (r6.size() != 0) goto L6;
        return r5;
    L6:
        if (r5.size() != 0) goto L8;
        return r6;
    L8:
        int r3 = r5.size() + r6.size();
        if (r3 >= 128) goto L13;
        return k0(r5, r6);
    L13:
        if ((r5 instanceof RopeByteString) == false) goto L25;
        RopeByteString r4 = (RopeByteString) r5;
        if ((r4.f40636g.size() + r6.size()) >= 128) goto L19;
        ByteString r7 = k0(r4.f40636g, r6);
        return new RopeByteString(r4.f40635f, r7);
    L19:
        if (r4.f40635f.z() <= r4.f40636g.z()) goto L25;
        if (r4.z() <= r6.z()) goto L25;
        RopeByteString r8 = new RopeByteString(r4.f40636g, r6);
        return new RopeByteString(r4.f40635f, r8);
    L25:
        if (r3 < m0(Math.max(r5.z(), r6.z()) + 1)) goto L29;
        return new RopeByteString(r5, r6);
    L29:
        return Balancer.a(new Balancer(null), r5, r6);
    }

    private static ByteString k0(ByteString r4, ByteString r5) {
        int r3 = r4.size();
        int r6 = r5.size();
        byte[] r7 = new byte[r3 + r6];
        r4.x(r7, 0, 0, r3);
        r5.x(r7, 0, r3, r6);
        return ByteString.Z(r7);
    }

    private boolean l0(ByteString r12) {
        y r3 = null;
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
        boolean r15 = r5.e0(r13, r8, r14);
    L7:
        if (r15 == false) goto L8;
        r9 = r9 + r14;
        int r16 = this.f40634e;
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
        r15 = r13.e0(r5, r7, r14);
        goto L7
    }

    static int m0(int r3) {
        int[] r4 = f40633j;
        if (r3 < r4.length) goto L7;
        return Integer.MAX_VALUE;
    L7:
        return r4[r3];
    }

    private void readObject(ObjectInputStream r3) throws IOException {
        throw new InvalidObjectException("RopeByteStream instances are not to be serialized directly");
    }

    @Override // com.google.crypto.tink.shaded.protobuf.ByteString
    byte A(int r3) {
        int r4 = this.f40637h;
        if (r3 >= r4) goto L7;
        return this.f40635f.A(r3);
    L7:
        return this.f40636g.A(r3 - r4);
    }

    @Override // com.google.crypto.tink.shaded.protobuf.ByteString
    protected boolean C() {
        if (this.f40634e < m0(this.f40638i)) goto L6;
        return true;
    L6:
        return false;
    }

    @Override // com.google.crypto.tink.shaded.protobuf.ByteString
    public boolean E() {
        int r3 = this.f40635f.J(0, 0, this.f40637h);
        ByteString r4 = this.f40636g;
        if (r4.J(r3, 0, r4.size()) != 0) goto L6;
        return true;
    L6:
        return false;
    }

    @Override // com.google.crypto.tink.shaded.protobuf.ByteString
    public ByteString.ByteIterator F() {
        return new AnonymousClass1(this);
    }

    @Override // com.google.crypto.tink.shaded.protobuf.ByteString
    public CodedInputStream H() {
        return CodedInputStream.j(g0(), true);
    }

    @Override // com.google.crypto.tink.shaded.protobuf.ByteString
    protected int I(int r3, int r4, int r5) {
        int r6 = r4 + r5;
        int r7 = this.f40637h;
        if (r6 <= r7) goto L5;
        if (r4 >= r7) goto L8;
        int r8 = r7 - r4;
        int r9 = this.f40635f.I(r3, r4, r8);
        return this.f40636g.I(r9, 0, r5 - r8);
    L8:
        return this.f40636g.I(r3, r4 - r7, r5);
    L5:
        return this.f40635f.I(r3, r4, r5);
    }

    @Override // com.google.crypto.tink.shaded.protobuf.ByteString
    protected int J(int r3, int r4, int r5) {
        int r6 = r4 + r5;
        int r7 = this.f40637h;
        if (r6 <= r7) goto L5;
        if (r4 >= r7) goto L8;
        int r8 = r7 - r4;
        int r9 = this.f40635f.J(r3, r4, r8);
        return this.f40636g.J(r9, 0, r5 - r8);
    L8:
        return this.f40636g.J(r3, r4 - r7, r5);
    L5:
        return this.f40635f.J(r3, r4, r5);
    }

    @Override // com.google.crypto.tink.shaded.protobuf.ByteString
    public ByteString P(int r3, int r4) {
        int r5 = ByteString.i(r3, r4, this.f40634e);
        if (r5 != 0) goto L7;
        return ByteString.f40052b;
    L7:
        if (r5 != this.f40634e) goto L9;
        return this;
    L9:
        int r6 = this.f40637h;
        if (r4 <= r6) goto L12;
        if (r3 < r6) goto L17;
        return this.f40636g.P(r3 - r6, r4 - r6);
    L17:
        return new RopeByteString(this.f40635f.N(r3), this.f40636g.P(0, r4 - this.f40637h));
    L12:
        return this.f40635f.P(r3, r4);
    }

    @Override // com.google.crypto.tink.shaded.protobuf.ByteString
    protected String T(Charset r3) {
        return new String(Q(), r3);
    }

    @Override // com.google.crypto.tink.shaded.protobuf.ByteString
    void c0(ByteOutput r3) {
        this.f40635f.c0(r3);
        this.f40636g.c0(r3);
    }

    @Override // com.google.crypto.tink.shaded.protobuf.ByteString
    public ByteBuffer d() {
        return ByteBuffer.wrap(Q()).asReadOnlyBuffer();
    }

    @Override // com.google.crypto.tink.shaded.protobuf.ByteString
    void d0(ByteOutput r3) {
        this.f40636g.d0(r3);
        this.f40635f.d0(r3);
    }

    @Override // com.google.crypto.tink.shaded.protobuf.ByteString
    public boolean equals(Object r5) {
        if (r5 != this) goto L6;
        return true;
    L6:
        if ((r5 instanceof ByteString) == true) goto L8;
        return false;
    L8:
        ByteString r6 = (ByteString) r5;
        if (this.f40634e == r6.size()) goto L12;
        return false;
    L12:
        if (this.f40634e != 0) goto L14;
        return true;
    L14:
        int r3 = L();
        int r4 = r6.L();
        if (r3 == 0) goto L20;
        if (r4 == 0) goto L20;
        if (r3 == r4) goto L20;
        return false;
    L20:
        return l0(r6);
    }

    @Override // com.google.crypto.tink.shaded.protobuf.ByteString
    public byte g(int r3) {
        ByteString.h(r3, this.f40634e);
        return A(r3);
    }

    public List g0() {
        ArrayList r3 = new ArrayList();
        PieceIterator r4 = new PieceIterator(this, null);
    L4:
        if (r4.hasNext() == false) goto L6;
        r3.add(r4.c().d());
        goto L4
    L6:
        return r3;
    }

    @Override // com.google.crypto.tink.shaded.protobuf.ByteString, java.lang.Iterable
    public /* bridge */ /* synthetic */ Iterator<Byte> iterator() {
        return F();
    }

    @Override // com.google.crypto.tink.shaded.protobuf.ByteString
    public int size() {
        return this.f40634e;
    }

    Object writeReplace() {
        return ByteString.Z(Q());
    }

    @Override // com.google.crypto.tink.shaded.protobuf.ByteString
    protected void y(byte[] r3, int r4, int r5, int r6) {
        int r7 = r4 + r6;
        int r8 = this.f40637h;
        if (r7 > r8) goto L6;
        this.f40635f.y(r3, r4, r5, r6);
        return;
    L6:
        if (r4 < r8) goto L9;
        this.f40636g.y(r3, r4 - r8, r5, r6);
        return;
    L9:
        int r9 = r8 - r4;
        this.f40635f.y(r3, r4, r5, r9);
        this.f40636g.y(r3, 0, r5 + r9, r6 - r9);
    }

    @Override // com.google.crypto.tink.shaded.protobuf.ByteString
    protected int z() {
        return this.f40638i;
    }

    private RopeByteString(ByteString r3, ByteString r4) {
        this.f40635f = r3;
        this.f40636g = r4;
        int r5 = r3.size();
        this.f40637h = r5;
        this.f40634e = r5 + r4.size();
        this.f40638i = Math.max(r3.z(), r4.z()) + 1;
    }
}
