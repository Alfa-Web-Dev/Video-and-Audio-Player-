package com.google.crypto.tink.shaded.protobuf;

import com.inmobi.media.core.config.models.AdConfig;
import java.io.IOException;
import java.io.InputStream;
import java.io.InvalidObjectException;
import java.io.ObjectInputStream;
import java.io.OutputStream;
import java.io.Serializable;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.nio.InvalidMarkException;
import java.nio.charset.Charset;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.Comparator;
import java.util.Iterator;
import java.util.Locale;

/* JADX INFO: loaded from: classes4.dex */
@CheckReturnValue
public abstract class ByteString implements Iterable<Byte>, Serializable {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final ByteString f40052b = null;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final ByteArrayCopier f40053c = null;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static final Comparator f40054d = null;
    private static final long serialVersionUID = 1;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private int f40055a;

    static abstract class AbstractByteIterator implements ByteIterator {
        AbstractByteIterator() {
        }

        public final Byte b() {
            return Byte.valueOf(nextByte());
        }

        @Override // java.util.Iterator
        public /* bridge */ /* synthetic */ Byte next() {
            return b();
        }

        @Override // java.util.Iterator
        public final void remove() {
            throw new UnsupportedOperationException();
        }
    }

    private static final class ArraysByteArrayCopier implements ByteArrayCopier {
        /* synthetic */ ArraysByteArrayCopier(d r3) {
            this();
        }

        @Override // com.google.crypto.tink.shaded.protobuf.ByteString.ByteArrayCopier
        public byte[] copyFrom(byte[] r3, int r4, int r5) {
            return Arrays.copyOfRange(r3, r4, r5 + r4);
        }

        private ArraysByteArrayCopier() {
        }
    }

    private static final class BoundedByteString extends LiteralByteString {
        private static final long serialVersionUID = 1;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private final int f40059f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        private final int f40060g;

        BoundedByteString(byte[] r3, int r4, int r5) {
            super(r3);
            ByteString.i(r4, r4 + r5, r3.length);
            this.f40059f = r4;
            this.f40060g = r5;
        }

        private void readObject(ObjectInputStream r3) throws IOException {
            throw new InvalidObjectException("BoundedByteStream instances are not to be serialized directly");
        }

        @Override // com.google.crypto.tink.shaded.protobuf.ByteString.LiteralByteString, com.google.crypto.tink.shaded.protobuf.ByteString
        byte A(int r3) {
            return this.f40063e[this.f40059f + r3];
        }

        @Override // com.google.crypto.tink.shaded.protobuf.ByteString.LiteralByteString
        protected int f0() {
            return this.f40059f;
        }

        @Override // com.google.crypto.tink.shaded.protobuf.ByteString.LiteralByteString, com.google.crypto.tink.shaded.protobuf.ByteString
        public byte g(int r3) {
            ByteString.h(r3, size());
            return this.f40063e[this.f40059f + r3];
        }

        @Override // com.google.crypto.tink.shaded.protobuf.ByteString.LiteralByteString, com.google.crypto.tink.shaded.protobuf.ByteString
        public int size() {
            return this.f40060g;
        }

        Object writeReplace() {
            return ByteString.Z(Q());
        }

        @Override // com.google.crypto.tink.shaded.protobuf.ByteString.LiteralByteString, com.google.crypto.tink.shaded.protobuf.ByteString
        protected void y(byte[] r3, int r4, int r5, int r6) {
            System.arraycopy(this.f40063e, f0() + r4, r3, r5, r6);
        }
    }

    private interface ByteArrayCopier {
        byte[] copyFrom(byte[] r3, int r4, int r5);
    }

    public interface ByteIterator extends Iterator<Byte> {
        byte nextByte();
    }

    static final class CodedBuilder {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final CodedOutputStream f40061a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final byte[] f40062b;

        /* synthetic */ CodedBuilder(int r3, d r4) {
            this(r3);
        }

        public ByteString a() {
            this.f40061a.k();
            return new LiteralByteString(this.f40062b);
        }

        public CodedOutputStream b() {
            return this.f40061a;
        }

        private CodedBuilder(int r3) {
            byte[] r4 = new byte[r3];
            this.f40062b = r4;
            this.f40061a = CodedOutputStream.f0(r4);
        }
    }

    static abstract class LeafByteString extends ByteString {
        private static final long serialVersionUID = 1;

        /* synthetic */ LeafByteString(d r3) {
            this();
        }

        @Override // com.google.crypto.tink.shaded.protobuf.ByteString
        protected final boolean C() {
            return true;
        }

        @Override // com.google.crypto.tink.shaded.protobuf.ByteString
        void d0(ByteOutput r3) {
            c0(r3);
        }

        abstract boolean e0(ByteString r3, int r4, int r5);

        @Override // com.google.crypto.tink.shaded.protobuf.ByteString, java.lang.Iterable
        public /* bridge */ /* synthetic */ Iterator<Byte> iterator() {
            return super.F();
        }

        @Override // com.google.crypto.tink.shaded.protobuf.ByteString
        protected final int z() {
            return 0;
        }

        private LeafByteString() {
        }
    }

    private static class LiteralByteString extends LeafByteString {
        private static final long serialVersionUID = 1;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        protected final byte[] f40063e;

        LiteralByteString(byte[] r3) {
            super(null);
            r3.getClass();
            this.f40063e = r3;
        }

        @Override // com.google.crypto.tink.shaded.protobuf.ByteString
        byte A(int r3) {
            return this.f40063e[r3];
        }

        @Override // com.google.crypto.tink.shaded.protobuf.ByteString
        public final boolean E() {
            int r3 = f0();
            return Utf8.u(this.f40063e, r3, size() + r3);
        }

        @Override // com.google.crypto.tink.shaded.protobuf.ByteString
        public final CodedInputStream H() {
            return CodedInputStream.n(this.f40063e, f0(), size(), true);
        }

        @Override // com.google.crypto.tink.shaded.protobuf.ByteString
        protected final int I(int r3, int r4, int r5) {
            return Internal.i(r3, this.f40063e, f0() + r4, r5);
        }

        @Override // com.google.crypto.tink.shaded.protobuf.ByteString
        protected final int J(int r3, int r4, int r5) {
            int r6 = f0() + r4;
            return Utf8.w(r3, this.f40063e, r6, r5 + r6);
        }

        @Override // com.google.crypto.tink.shaded.protobuf.ByteString
        public final ByteString P(int r4, int r5) {
            int r6 = ByteString.i(r4, r5, size());
            if (r6 != 0) goto L7;
            return ByteString.f40052b;
        L7:
            return new BoundedByteString(this.f40063e, f0() + r4, r6);
        }

        @Override // com.google.crypto.tink.shaded.protobuf.ByteString
        protected final String T(Charset r5) {
            return new String(this.f40063e, f0(), size(), r5);
        }

        @Override // com.google.crypto.tink.shaded.protobuf.ByteString
        final void c0(ByteOutput r4) {
            r4.i(this.f40063e, f0(), size());
        }

        @Override // com.google.crypto.tink.shaded.protobuf.ByteString
        public final ByteBuffer d() {
            return ByteBuffer.wrap(this.f40063e, f0(), size()).asReadOnlyBuffer();
        }

        @Override // com.google.crypto.tink.shaded.protobuf.ByteString.LeafByteString
        final boolean e0(ByteString r6, int r7, int r8) {
            if (r8 > r6.size()) goto L21;
            int r3 = r7 + r8;
            if (r3 > r6.size()) goto L19;
            if ((r6 instanceof LiteralByteString) == false) goto L17;
            LiteralByteString r9 = (LiteralByteString) r6;
            byte[] r4 = this.f40063e;
            byte[] r5 = r9.f40063e;
            int r10 = f0() + r8;
            int r11 = f0();
            int r12 = r9.f0() + r7;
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
            return r6.P(r7, r3).equals(P(0, r8));
        L19:
            throw new IllegalArgumentException("Ran off end of other: " + r7 + ", " + r8 + ", " + r6.size());
        L21:
            throw new IllegalArgumentException("Length too large: " + r8 + size());
        }

        @Override // com.google.crypto.tink.shaded.protobuf.ByteString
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
            int r3 = L();
            int r4 = r6.L();
            if (r3 == 0) goto L22;
            if (r4 == 0) goto L22;
            if (r3 == r4) goto L22;
            return false;
        L22:
            return e0(r6, 0, size());
        L24:
            return r5.equals(this);
        }

        protected int f0() {
            return 0;
        }

        @Override // com.google.crypto.tink.shaded.protobuf.ByteString
        public byte g(int r3) {
            return this.f40063e[r3];
        }

        @Override // com.google.crypto.tink.shaded.protobuf.ByteString
        public int size() {
            return this.f40063e.length;
        }

        @Override // com.google.crypto.tink.shaded.protobuf.ByteString
        protected void y(byte[] r3, int r4, int r5, int r6) {
            System.arraycopy(this.f40063e, r4, r3, r5, r6);
        }
    }

    private static final class NioByteString extends LeafByteString {

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private final ByteBuffer f40064e;

        /* JADX INFO: renamed from: com.google.crypto.tink.shaded.protobuf.ByteString$NioByteString$1, reason: invalid class name */
        class AnonymousClass1 extends InputStream {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            private final ByteBuffer f40065a;

            @Override // java.io.InputStream
            public int available() {
                return this.f40065a.remaining();
            }

            @Override // java.io.InputStream
            public void mark(int r3) {
                Java8Compatibility.b(this.f40065a);
            }

            @Override // java.io.InputStream
            public boolean markSupported() {
                return true;
            }

            @Override // java.io.InputStream
            public int read() {
                if (this.f40065a.hasRemaining() == true) goto L7;
                return -1;
            L7:
                return this.f40065a.get() & AdConfig.NETWORK_LOAD_LIMIT_DISABLED;
            }

            @Override // java.io.InputStream
            public void reset() {
                Java8Compatibility.d(this.f40065a);     // Catch: InvalidMarkException -> L4
                return;
            L4:
                e = move-exception;
                throw new IOException(e);
            }

            @Override // java.io.InputStream
            public int read(byte[] r3, int r4, int r5) {
                if (this.f40065a.hasRemaining() == true) goto L6;
                return -1;
            L6:
                int r6 = Math.min(r5, this.f40065a.remaining());
                this.f40065a.get(r3, r4, r6);
                return r6;
            }
        }

        NioByteString(ByteBuffer r3) {
            super(null);
            Internal.b(r3, "buffer");
            this.f40064e = r3.slice().order(ByteOrder.nativeOrder());
        }

        private ByteBuffer f0(int r3, int r4) {
            if (r3 < this.f40064e.position()) goto L10;
            if (r4 > this.f40064e.limit()) goto L10;
            if (r3 > r4) goto L10;
            ByteBuffer r5 = this.f40064e.slice();
            Java8Compatibility.c(r5, r3 - this.f40064e.position());
            Java8Compatibility.a(r5, r4 - this.f40064e.position());
            return r5;
        L10:
            throw new IllegalArgumentException(String.format("Invalid indices [%d, %d]", new Object[]{Integer.valueOf(r3), Integer.valueOf(r4)}));
        }

        private void readObject(ObjectInputStream r3) throws IOException {
            throw new InvalidObjectException("NioByteString instances are not to be serialized directly");
        }

        private Object writeReplace() {
            return ByteString.p(this.f40064e.slice());
        }

        @Override // com.google.crypto.tink.shaded.protobuf.ByteString
        public byte A(int r3) {
            return g(r3);
        }

        @Override // com.google.crypto.tink.shaded.protobuf.ByteString
        public boolean E() {
            return Utf8.s(this.f40064e);
        }

        @Override // com.google.crypto.tink.shaded.protobuf.ByteString
        public CodedInputStream H() {
            return CodedInputStream.k(this.f40064e, true);
        }

        @Override // com.google.crypto.tink.shaded.protobuf.ByteString
        protected int I(int r3, int r4, int r5) {
            int r6 = r4;
        L4:
            if (r6 >= (r4 + r5)) goto L6;
            r3 = (r3 * 31) + this.f40064e.get(r6);
            r6 = r6 + 1;
            goto L4
        L6:
            return r3;
        }

        @Override // com.google.crypto.tink.shaded.protobuf.ByteString
        protected int J(int r3, int r4, int r5) {
            return Utf8.v(r3, this.f40064e, r4, r5 + r4);
        }

        @Override // com.google.crypto.tink.shaded.protobuf.ByteString
        public ByteString P(int r3, int r4) {
            return new NioByteString(f0(r3, r4));
        L6:
            e = move-exception;
            throw e;
        L4:
            e = move-exception;
            throw new ArrayIndexOutOfBoundsException(e.getMessage());
        }

        @Override // com.google.crypto.tink.shaded.protobuf.ByteString
        protected String T(Charset r5) {
            if (this.f40064e.hasArray() == false) goto L5;
            byte[] r3 = this.f40064e.array();
            int r4 = this.f40064e.arrayOffset() + this.f40064e.position();
            int r6 = this.f40064e.remaining();
        L7:
            return new String(r3, r4, r6, r5);
        L5:
            r3 = Q();
            r6 = r3.length;
            r4 = 0;
            goto L7
        }

        @Override // com.google.crypto.tink.shaded.protobuf.ByteString
        void c0(ByteOutput r3) {
            r3.h(this.f40064e.slice());
        }

        @Override // com.google.crypto.tink.shaded.protobuf.ByteString
        public ByteBuffer d() {
            return this.f40064e.asReadOnlyBuffer();
        }

        @Override // com.google.crypto.tink.shaded.protobuf.ByteString.LeafByteString
        boolean e0(ByteString r3, int r4, int r5) {
            return P(0, r5).equals(r3.P(r4, r5 + r4));
        }

        @Override // com.google.crypto.tink.shaded.protobuf.ByteString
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
            return this.f40064e.equals(((NioByteString) r6).f40064e);
        L19:
            if ((r6 instanceof RopeByteString) == false) goto L23;
            return r6.equals(this);
        L23:
            return this.f40064e.equals(r3.d());
        }

        @Override // com.google.crypto.tink.shaded.protobuf.ByteString
        public byte g(int r3) {
            return this.f40064e.get(r3);
        L6:
            e = move-exception;
            throw e;
        L4:
            e = move-exception;
            throw new ArrayIndexOutOfBoundsException(e.getMessage());
        }

        @Override // com.google.crypto.tink.shaded.protobuf.ByteString
        public int size() {
            return this.f40064e.remaining();
        }

        @Override // com.google.crypto.tink.shaded.protobuf.ByteString
        protected void y(byte[] r3, int r4, int r5, int r6) {
            ByteBuffer r7 = this.f40064e.slice();
            Java8Compatibility.c(r7, r4);
            r7.get(r3, r5, r6);
        }
    }

    public static final class Output extends OutputStream {

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private static final byte[] f40066f = null;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final int f40067a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final ArrayList f40068b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private int f40069c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private byte[] f40070d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private int f40071e;

        static {
            f40066f = new byte[0];
        }

        private void a(int r4) {
            this.f40068b.add(new LiteralByteString(this.f40070d));
            int r3 = this.f40069c + this.f40070d.length;
            this.f40069c = r3;
            this.f40070d = new byte[Math.max(this.f40067a, Math.max(r4, r3 >>> 1))];
            this.f40071e = 0;
        }

        public synchronized int d() {
            monitor-enter(this);
            int r3 = this.f40069c + this.f40071e;
            monitor-exit(this);
            return r3;
        L7:
            th = move-exception;
            throw th;
        }

        public String toString() {
            return String.format("<ByteString.Output@%s size=%d>", new Object[]{Integer.toHexString(System.identityHashCode(this)), Integer.valueOf(d())});
        }

        @Override // java.io.OutputStream
        public synchronized void write(int r4) {
            monitor-enter(this);
        L6:
            th = move-exception;
            throw th;
        L4:
            if (this.f40071e != this.f40070d.length) goto L8;
            a(1);     // Catch: Throwable -> L6
        L8:
            byte[] r3 = this.f40070d;     // Catch: Throwable -> L6
            int r5 = this.f40071e;     // Catch: Throwable -> L6
            this.f40071e = r5 + 1;     // Catch: Throwable -> L6
            r3[r5] = (byte) r4;     // Catch: Throwable -> L6
            monitor-exit(this);
        }

        @Override // java.io.OutputStream
        public synchronized void write(byte[] r4, int r5, int r6) {
            monitor-enter(this);
            byte[] r3 = this.f40070d;     // Catch: Throwable -> L6
            int r7 = r3.length;     // Catch: Throwable -> L6
            int r8 = this.f40071e;     // Catch: Throwable -> L6
            if (r6 > (r7 - r8)) goto L8;
            System.arraycopy(r4, r5, r3, r8, r6);     // Catch: Throwable -> L6
            this.f40071e += r6;     // Catch: Throwable -> L6
        L9:
            monitor-exit(this);
            return;
        L8:
            int r9 = r3.length - r8;     // Catch: Throwable -> L6
            System.arraycopy(r4, r5, r3, r8, r9);     // Catch: Throwable -> L6
            int r10 = r6 - r9;     // Catch: Throwable -> L6
            a(r10);     // Catch: Throwable -> L6
            System.arraycopy(r4, r5 + r9, this.f40070d, 0, r10);     // Catch: Throwable -> L6
            this.f40071e = r10;     // Catch: Throwable -> L6
        L6:
            th = move-exception;
            throw th;
        }
    }

    private static final class SystemByteArrayCopier implements ByteArrayCopier {
        /* synthetic */ SystemByteArrayCopier(d r3) {
            this();
        }

        @Override // com.google.crypto.tink.shaded.protobuf.ByteString.ByteArrayCopier
        public byte[] copyFrom(byte[] r3, int r4, int r5) {
            byte[] r6 = new byte[r5];
            System.arraycopy(r3, r4, r6, 0, r5);
            return r6;
        }

        private SystemByteArrayCopier() {
        }
    }

    static {
        f40052b = new LiteralByteString(Internal.f40486c);
        d r3 = null;
        if (Android.c() == false) goto L5;
        ByteArrayCopier r4 = new SystemByteArrayCopier(r3);
    L6:
        f40053c = r4;
        f40054d = new AnonymousClass2();
        return;
    L5:
        r4 = new ArraysByteArrayCopier(r3);
        goto L6
    }

    ByteString() {
        this.f40055a = 0;
    }

    static CodedBuilder G(int r3) {
        return new CodedBuilder(r3, null);
    }

    private static int R(byte r3) {
        return r3 & AdConfig.NETWORK_LOAD_LIMIT_DISABLED;
    }

    private String X() {
        if (size() > 50) goto L7;
        return TextFormatEscaper.a(this);
    L7:
        return TextFormatEscaper.a(P(0, 47)) + "...";
    }

    static ByteString Y(ByteBuffer r3) {
        if (r3.hasArray() == false) goto L7;
        int r4 = r3.arrayOffset();
        return b0(r3.array(), r4 + r3.position(), r3.remaining());
    L7:
        return new NioByteString(r3);
    }

    static ByteString Z(byte[] r3) {
        return new LiteralByteString(r3);
    }

    static /* bridge */ /* synthetic */ int a(byte r3) {
        return R(r3);
    }

    static ByteString b0(byte[] r3, int r4, int r5) {
        return new BoundedByteString(r3, r4, r5);
    }

    private static ByteString f(Iterator r3, int r4) {
        if (r4 < 1) goto L10;
        if (r4 == 1) goto L6;
        int r5 = r4 >>> 1;
        return f(r3, r5).k(f(r3, r4 - r5));
    L6:
        return (ByteString) r3.next();
    L10:
        throw new IllegalArgumentException(String.format("length (%s) must be >= 1", new Object[]{Integer.valueOf(r4)}));
    }

    static void h(int r3, int r4) {
        if (((r4 - (r3 + 1)) | r3) >= 0) goto L9;
        if (r3 >= 0) goto L8;
        throw new ArrayIndexOutOfBoundsException("Index < 0: " + r3);
    L8:
        throw new ArrayIndexOutOfBoundsException("Index > length: " + r3 + ", " + r4);
    }

    static int i(int r3, int r4, int r5) {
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

    public static ByteString o(Iterable r3) {
        if ((r3 instanceof Collection) == true) goto L8;
        Iterator r4 = r3.iterator();
        int r5 = 0;
    L6:
        if (r4.hasNext() == false) goto L9;
        r4.next();
        r5 = r5 + 1;
    L9:
        if (r5 != 0) goto L13;
        return f40052b;
    L13:
        return f(r3.iterator(), r5);
    L8:
        r5 = ((Collection) r3).size();
        goto L9
    }

    public static ByteString p(ByteBuffer r3) {
        return s(r3, r3.remaining());
    }

    public static ByteString s(ByteBuffer r3, int r4) {
        i(0, r4, r3.remaining());
        byte[] r5 = new byte[r4];
        r3.get(r5);
        return new LiteralByteString(r5);
    }

    public static ByteString u(byte[] r3) {
        return v(r3, 0, r3.length);
    }

    public static ByteString v(byte[] r3, int r4, int r5) {
        i(r4, r4 + r5, r3.length);
        return new LiteralByteString(f40053c.copyFrom(r3, r4, r5));
    }

    public static ByteString w(String r3) {
        return new LiteralByteString(r3.getBytes(Internal.f40484a));
    }

    abstract byte A(int r3);

    protected abstract boolean C();

    public abstract boolean E();

    public ByteIterator F() {
        return new AnonymousClass1(this);
    }

    public abstract CodedInputStream H();

    protected abstract int I(int r3, int r4, int r5);

    protected abstract int J(int r3, int r4, int r5);

    protected final int L() {
        return this.f40055a;
    }

    public final ByteString N(int r3) {
        return P(r3, size());
    }

    public abstract ByteString P(int r3, int r4);

    public final byte[] Q() {
        int r3 = size();
        if (r3 == 0) goto L5;
        byte[] r4 = new byte[r3];
        y(r4, 0, 0, r3);
        return r4;
    L5:
        return Internal.f40486c;
    }

    public final String S(Charset r3) {
        if (size() != 0) goto L7;
        return "";
    L7:
        return T(r3);
    }

    protected abstract String T(Charset r3);

    public final String W() {
        return S(Internal.f40484a);
    }

    abstract void c0(ByteOutput r3);

    public abstract ByteBuffer d();

    abstract void d0(ByteOutput r3);

    public abstract boolean equals(Object r3);

    public abstract byte g(int r3);

    public final int hashCode() {
        int r3 = this.f40055a;
        if (r3 != 0) goto L8;
        int r4 = size();
        r3 = I(r4, 0, r4);
        if (r3 != 0) goto L7;
        r3 = 1;
    L7:
        this.f40055a = r3;
    L8:
        return r3;
    }

    public final boolean isEmpty() {
        if (size() != 0) goto L6;
        return true;
    L6:
        return false;
    }

    @Override // java.lang.Iterable
    public /* bridge */ /* synthetic */ Iterator<Byte> iterator() {
        return F();
    }

    public final ByteString k(ByteString r5) {
        if ((Integer.MAX_VALUE - size()) < r5.size()) goto L7;
        return RopeByteString.j0(this, r5);
    L7:
        throw new IllegalArgumentException("ByteString would be too long: " + size() + "+" + r5.size());
    }

    public abstract int size();

    public final String toString() {
        return String.format(Locale.ROOT, "<ByteString@%s size=%d contents=\"%s\">", new Object[]{Integer.toHexString(System.identityHashCode(this)), Integer.valueOf(size()), X()});
    }

    public final void x(byte[] r3, int r4, int r5, int r6) {
        i(r4, r4 + r6, size());
        i(r5, r5 + r6, r3.length);
        if (r6 <= 0) goto L6;
        y(r3, r4, r5, r6);
        return;
    }

    protected abstract void y(byte[] r3, int r4, int r5, int r6);

    protected abstract int z();
}
