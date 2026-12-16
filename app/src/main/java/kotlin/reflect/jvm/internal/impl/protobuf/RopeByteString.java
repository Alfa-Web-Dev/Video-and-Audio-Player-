package kotlin.reflect.jvm.internal.impl.protobuf;

import com.inmobi.media.core.config.models.AdConfig;
import java.io.InputStream;
import java.io.OutputStream;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.NoSuchElementException;
import java.util.Stack;

/* JADX INFO: loaded from: classes7.dex */
class RopeByteString extends ByteString {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private static final int[] f89469h = null;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final int f89470b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final ByteString f89471c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final ByteString f89472d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final int f89473e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final int f89474f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private int f89475g;

    /* JADX INFO: renamed from: kotlin.reflect.jvm.internal.impl.protobuf.RopeByteString$1, reason: invalid class name */
    static /* synthetic */ class AnonymousClass1 {
    }

    private static class Balancer {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final Stack f89476a;

        private Balancer() {
            this.f89476a = new Stack();
        }

        static /* synthetic */ ByteString a(Balancer r3, ByteString r4, ByteString r5) {
            return r3.b(r4, r5);
        }

        private ByteString b(ByteString r3, ByteString r4) {
            c(r3);
            c(r4);
            ByteString r5 = (ByteString) this.f89476a.pop();
        L4:
            if (this.f89476a.isEmpty() == true) goto L6;
            r5 = new RopeByteString((ByteString) this.f89476a.pop(), r5, null);
            goto L4
        L6:
            return r5;
        }

        private void c(ByteString r4) {
            if (r4.o() == false) goto L7;
            e(r4);
            return;
        L7:
            if ((r4 instanceof RopeByteString) == false) goto L10;
            RopeByteString r5 = (RopeByteString) r4;
            c(RopeByteString.G(r5));
            c(RopeByteString.H(r5));
            return;
        L10:
            String r6 = String.valueOf(r4.getClass());
            StringBuilder r3 = new StringBuilder(r6.length() + 49);
            r3.append("Has a new type of ByteString been created? Found ");
            r3.append(r6);
            throw new IllegalArgumentException(r3.toString());
        }

        private int d(int r3) {
            int r4 = Arrays.binarySearch(RopeByteString.I(), r3);
            if (r4 < 0) goto L5;
            return r4;
        L5:
            return (-(r4 + 1)) - 1;
        }

        private void e(ByteString r6) {
            int r3 = d(r6.size());
            int r4 = RopeByteString.I()[r3 + 1];
            if (this.f89476a.isEmpty() == false) goto L5;
        L21:
            this.f89476a.push(r6);
            return;
        L5:
            if (((ByteString) this.f89476a.peek()).size() >= r4) goto L21;
            int r5 = RopeByteString.I()[r3];
            ByteString r7 = (ByteString) this.f89476a.pop();
        L8:
            AnonymousClass1 r8 = null;
            if (this.f89476a.isEmpty() == true) goto L13;
            if (((ByteString) this.f89476a.peek()).size() >= r5) goto L13;
            r7 = new RopeByteString((ByteString) this.f89476a.pop(), r7, r8);
        L13:
            RopeByteString r9 = new RopeByteString(r7, r6, r8);
        L15:
            if (this.f89476a.isEmpty() == true) goto L19;
            int r10 = d(r9.size());
            int r11 = RopeByteString.I()[r10 + 1];
            if (((ByteString) this.f89476a.peek()).size() >= r11) goto L19;
            r9 = new RopeByteString((ByteString) this.f89476a.pop(), r9, r8);
        L19:
            this.f89476a.push(r9);
        }

        /* synthetic */ Balancer(AnonymousClass1 r3) {
            this();
        }
    }

    private static class PieceIterator implements Iterator<LiteralByteString> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final Stack f89477a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private LiteralByteString f89478b;

        /* synthetic */ PieceIterator(ByteString r3, AnonymousClass1 r4) {
            this(r3);
        }

        private LiteralByteString a(ByteString r3) {
        L3:
            if ((r3 instanceof RopeByteString) == false) goto L6;
            RopeByteString r4 = (RopeByteString) r3;
            this.f89477a.push(r4);
            r3 = RopeByteString.G(r4);
            goto L3
        L6:
            return (LiteralByteString) r3;
        }

        private LiteralByteString b() {
        L3:
            if (this.f89477a.isEmpty() == true) goto L4;
            LiteralByteString r3 = a(RopeByteString.H((RopeByteString) this.f89477a.pop()));
            if (r3.isEmpty() == true) goto L3;
            return r3;
        L4:
            return null;
        }

        public LiteralByteString c() {
            LiteralByteString r3 = this.f89478b;
            if (r3 == null) goto L7;
            this.f89478b = b();
            return r3;
        L7:
            throw new NoSuchElementException();
        }

        @Override // java.util.Iterator
        public boolean hasNext() {
            if (this.f89478b == null) goto L6;
            return true;
        L6:
            return false;
        }

        @Override // java.util.Iterator
        public /* bridge */ /* synthetic */ LiteralByteString next() {
            return c();
        }

        @Override // java.util.Iterator
        public void remove() {
            throw new UnsupportedOperationException();
        }

        private PieceIterator(ByteString r3) {
            this.f89477a = new Stack();
            this.f89478b = a(r3);
        }
    }

    private class RopeByteIterator implements ByteString.ByteIterator {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final PieceIterator f89479a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private ByteString.ByteIterator f89480b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        int f89481c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final /* synthetic */ RopeByteString f89482d;

        /* synthetic */ RopeByteIterator(RopeByteString r3, AnonymousClass1 r4) {
            this(r3);
        }

        public Byte b() {
            return Byte.valueOf(nextByte());
        }

        @Override // java.util.Iterator
        public boolean hasNext() {
            if (this.f89481c <= 0) goto L6;
            return true;
        L6:
            return false;
        }

        @Override // java.util.Iterator
        public /* bridge */ /* synthetic */ Byte next() {
            return b();
        }

        @Override // kotlin.reflect.jvm.internal.impl.protobuf.ByteString.ByteIterator
        public byte nextByte() {
            if (this.f89480b.hasNext() == true) goto L5;
            this.f89480b = this.f89479a.c().s();
        L5:
            this.f89481c--;
            return this.f89480b.nextByte();
        }

        @Override // java.util.Iterator
        public void remove() {
            throw new UnsupportedOperationException();
        }

        private RopeByteIterator(RopeByteString r3) {
            this.f89482d = r3;
            PieceIterator r4 = new PieceIterator(r3, null);
            this.f89479a = r4;
            this.f89480b = r4.c().s();
            this.f89481c = r3.size();
        }
    }

    private class RopeInputStream extends InputStream {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private PieceIterator f89483a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private LiteralByteString f89484b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private int f89485c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private int f89486d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private int f89487e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private int f89488f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        final /* synthetic */ RopeByteString f89489g;

        public RopeInputStream(RopeByteString r3) {
            this.f89489g = r3;
            h();
        }

        private void d() {
            if (this.f89484b == null) goto L12;
            int r3 = this.f89486d;
            int r4 = this.f89485c;
            if (r3 != r4) goto L13;
            this.f89487e += r4;
            this.f89486d = 0;
            if (this.f89483a.hasNext() == false) goto L10;
            LiteralByteString r5 = this.f89483a.c();
            this.f89484b = r5;
            this.f89485c = r5.size();
            return;
        L10:
            this.f89484b = null;
            this.f89485c = 0;
            return;
        L13:
            return;
        }

        private void h() {
            PieceIterator r3 = new PieceIterator(this.f89489g, null);
            this.f89483a = r3;
            LiteralByteString r4 = r3.c();
            this.f89484b = r4;
            this.f89485c = r4.size();
            this.f89486d = 0;
            this.f89487e = 0;
        }

        private int j(byte[] r5, int r6, int r7) {
            int r3 = r7;
        L3:
            if (r3 <= 0) goto L14;
            d();
            if (this.f89484b == null) goto L6;
            int r4 = Math.min(this.f89485c - this.f89486d, r3);
            if (r5 == null) goto L12;
            this.f89484b.i(r5, this.f89486d, r6, r4);
            r6 = r6 + r4;
        L12:
            this.f89486d += r4;
            r3 = r3 - r4;
            goto L3
        L6:
            if (r3 != r7) goto L14;
            return -1;
        L14:
            return r7 - r3;
        }

        @Override // java.io.InputStream
        public int available() {
            int r3 = this.f89487e + this.f89486d;
            return this.f89489g.size() - r3;
        }

        @Override // java.io.InputStream
        public void mark(int r3) {
            this.f89488f = this.f89487e + this.f89486d;
        }

        @Override // java.io.InputStream
        public boolean markSupported() {
            return true;
        }

        @Override // java.io.InputStream
        public int read(byte[] r3, int r4, int r5) {
            r3.getClass();
            if (r4 < 0) goto L10;
            if (r5 < 0) goto L10;
            if (r5 > (r3.length - r4)) goto L10;
            return j(r3, r4, r5);
        L10:
            throw new IndexOutOfBoundsException();
        }

        @Override // java.io.InputStream
        public synchronized void reset() {
            monitor-enter(this);
            h();     // Catch: Throwable -> L6
            j(null, 0, this.f89488f);     // Catch: Throwable -> L6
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
            return j(null, 0, (int) r4);
        L10:
            throw new IndexOutOfBoundsException();
        }

        @Override // java.io.InputStream
        public int read() {
            d();
            LiteralByteString r3 = this.f89484b;
            if (r3 != null) goto L6;
            return -1;
        L6:
            int r4 = this.f89486d;
            this.f89486d = r4 + 1;
            return r3.G(r4) & AdConfig.NETWORK_LOAD_LIMIT_DISABLED;
        }
    }

    static {
        ArrayList r3 = new ArrayList();
        int r4 = 1;
        int r5 = 1;
    L3:
        if (r4 <= 0) goto L5;
        r3.add(Integer.valueOf(r4));
        int r6 = r5 + r4;
        r5 = r4;
        r4 = r6;
        goto L3
    L5:
        r3.add(Integer.MAX_VALUE);
        f89469h = new int[r3.size()];
        int r7 = 0;
    L6:
        int[] r8 = f89469h;
        if (r7 >= r8.length) goto L9;
        r8[r7] = ((Integer) r3.get(r7)).intValue();
        r7 = r7 + 1;
        goto L6
    }

    /* synthetic */ RopeByteString(ByteString r3, ByteString r4, AnonymousClass1 r5) {
        this(r3, r4);
    }

    static /* synthetic */ ByteString G(RopeByteString r3) {
        return r3.f89471c;
    }

    static /* synthetic */ ByteString H(RopeByteString r3) {
        return r3.f89472d;
    }

    static /* synthetic */ int[] I() {
        return f89469h;
    }

    static ByteString J(ByteString r6, ByteString r7) {
        AnonymousClass1 r3 = null;
        if ((r6 instanceof RopeByteString) == false) goto L5;
        RopeByteString r4 = (RopeByteString) r6;
    L7:
        if (r7.size() != 0) goto L10;
        return r6;
    L10:
        if (r6.size() != 0) goto L12;
        return r7;
    L12:
        int r5 = r6.size() + r7.size();
        if (r5 < 128) goto L15;
        if (r4 != null) goto L18;
    L21:
        if (r4 == null) goto L29;
        if (r4.f89471c.l() <= r4.f89472d.l()) goto L29;
        if (r4.l() <= r7.l()) goto L29;
        return new RopeByteString(r4.f89471c, new RopeByteString(r4.f89472d, r7));
    L29:
        if (r5 < f89469h[Math.max(r6.l(), r7.l()) + 1]) goto L33;
        return new RopeByteString(r6, r7);
    L33:
        return Balancer.a(new Balancer(r3), r6, r7);
    L18:
        if ((r4.f89472d.size() + r7.size()) >= 128) goto L21;
        return new RopeByteString(r4.f89471c, L(r4.f89472d, r7));
    L15:
        return L(r6, r7);
    L5:
        r4 = null;
        goto L7
    }

    private static LiteralByteString L(ByteString r4, ByteString r5) {
        int r3 = r4.size();
        int r6 = r5.size();
        byte[] r7 = new byte[r3 + r6];
        r4.i(r7, 0, 0, r3);
        r5.i(r7, 0, r3, r6);
        return new LiteralByteString(r7);
    }

    private boolean N(ByteString r12) {
        AnonymousClass1 r3 = null;
        PieceIterator r4 = new PieceIterator(this, r3);
        LiteralByteString r5 = r4.next();
        PieceIterator r6 = new PieceIterator(r12, r3);
        LiteralByteString r13 = r6.next();
        int r7 = 0;
        int r8 = 0;
        int r9 = 0;
    L3:
        int r10 = r5.size() - r7;
        int r11 = r13.size() - r8;
        int r14 = Math.min(r10, r11);
        if (r7 != 0) goto L6;
        boolean r15 = r5.H(r13, r8, r14);
    L7:
        if (r15 == false) goto L8;
        r9 = r9 + r14;
        int r16 = this.f89470b;
        if (r9 >= r16) goto L11;
        if (r14 != r10) goto L18;
        r5 = r4.next();
        r7 = 0;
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
        goto L19
    L11:
        if (r9 != r16) goto L15;
        return true;
    L15:
        throw new IllegalStateException();
    L8:
        return false;
    L6:
        r15 = r13.H(r5, r7, r14);
        goto L7
    }

    @Override // kotlin.reflect.jvm.internal.impl.protobuf.ByteString
    public String A(String r3) {
        return new String(z(), r3);
    }

    @Override // kotlin.reflect.jvm.internal.impl.protobuf.ByteString
    void F(OutputStream r3, int r4, int r5) {
        int r6 = r4 + r5;
        int r7 = this.f89473e;
        if (r6 > r7) goto L6;
        this.f89471c.F(r3, r4, r5);
        return;
    L6:
        if (r4 < r7) goto L9;
        this.f89472d.F(r3, r4 - r7, r5);
        return;
    L9:
        int r8 = r7 - r4;
        this.f89471c.F(r3, r4, r8);
        this.f89472d.F(r3, 0, r5 - r8);
    }

    public boolean equals(Object r5) {
        if (r5 != this) goto L6;
        return true;
    L6:
        if ((r5 instanceof ByteString) == true) goto L8;
        return false;
    L8:
        ByteString r6 = (ByteString) r5;
        if (this.f89470b == r6.size()) goto L12;
        return false;
    L12:
        if (this.f89470b != 0) goto L15;
        return true;
    L15:
        if (this.f89475g == 0) goto L22;
        int r3 = r6.y();
        if (r3 == 0) goto L22;
        if (this.f89475g == r3) goto L22;
        return false;
    L22:
        return N(r6);
    }

    public int hashCode() {
        int r3 = this.f89475g;
        if (r3 != 0) goto L8;
        int r4 = this.f89470b;
        r3 = w(r4, 0, r4);
        if (r3 != 0) goto L7;
        r3 = 1;
    L7:
        this.f89475g = r3;
    L8:
        return r3;
    }

    @Override // kotlin.reflect.jvm.internal.impl.protobuf.ByteString, java.lang.Iterable
    public /* bridge */ /* synthetic */ Iterator<Byte> iterator() {
        return s();
    }

    @Override // kotlin.reflect.jvm.internal.impl.protobuf.ByteString
    protected void k(byte[] r3, int r4, int r5, int r6) {
        int r7 = r4 + r6;
        int r8 = this.f89473e;
        if (r7 > r8) goto L6;
        this.f89471c.k(r3, r4, r5, r6);
        return;
    L6:
        if (r4 < r8) goto L9;
        this.f89472d.k(r3, r4 - r8, r5, r6);
        return;
    L9:
        int r9 = r8 - r4;
        this.f89471c.k(r3, r4, r5, r9);
        this.f89472d.k(r3, 0, r5 + r9, r6 - r9);
    }

    @Override // kotlin.reflect.jvm.internal.impl.protobuf.ByteString
    protected int l() {
        return this.f89474f;
    }

    @Override // kotlin.reflect.jvm.internal.impl.protobuf.ByteString
    protected boolean o() {
        if (this.f89470b < f89469h[this.f89474f]) goto L6;
        return true;
    L6:
        return false;
    }

    @Override // kotlin.reflect.jvm.internal.impl.protobuf.ByteString
    public boolean p() {
        int r3 = this.f89471c.x(0, 0, this.f89473e);
        ByteString r4 = this.f89472d;
        if (r4.x(r3, 0, r4.size()) != 0) goto L6;
        return true;
    L6:
        return false;
    }

    @Override // kotlin.reflect.jvm.internal.impl.protobuf.ByteString
    public ByteString.ByteIterator s() {
        return new RopeByteIterator(this, null);
    }

    @Override // kotlin.reflect.jvm.internal.impl.protobuf.ByteString
    public int size() {
        return this.f89470b;
    }

    @Override // kotlin.reflect.jvm.internal.impl.protobuf.ByteString
    public CodedInputStream u() {
        return CodedInputStream.g(new RopeInputStream(this));
    }

    @Override // kotlin.reflect.jvm.internal.impl.protobuf.ByteString
    protected int w(int r3, int r4, int r5) {
        int r6 = r4 + r5;
        int r7 = this.f89473e;
        if (r6 <= r7) goto L5;
        if (r4 >= r7) goto L8;
        int r8 = r7 - r4;
        int r9 = this.f89471c.w(r3, r4, r8);
        return this.f89472d.w(r9, 0, r5 - r8);
    L8:
        return this.f89472d.w(r3, r4 - r7, r5);
    L5:
        return this.f89471c.w(r3, r4, r5);
    }

    @Override // kotlin.reflect.jvm.internal.impl.protobuf.ByteString
    protected int x(int r3, int r4, int r5) {
        int r6 = r4 + r5;
        int r7 = this.f89473e;
        if (r6 <= r7) goto L5;
        if (r4 >= r7) goto L8;
        int r8 = r7 - r4;
        int r9 = this.f89471c.x(r3, r4, r8);
        return this.f89472d.x(r9, 0, r5 - r8);
    L8:
        return this.f89472d.x(r3, r4 - r7, r5);
    L5:
        return this.f89471c.x(r3, r4, r5);
    }

    @Override // kotlin.reflect.jvm.internal.impl.protobuf.ByteString
    protected int y() {
        return this.f89475g;
    }

    private RopeByteString(ByteString r3, ByteString r4) {
        this.f89475g = 0;
        this.f89471c = r3;
        this.f89472d = r4;
        int r5 = r3.size();
        this.f89473e = r5;
        this.f89470b = r5 + r4.size();
        this.f89474f = Math.max(r3.l(), r4.l()) + 1;
    }
}
