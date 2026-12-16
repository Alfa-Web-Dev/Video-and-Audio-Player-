package kotlin.reflect.jvm.internal.impl.protobuf;

import java.io.OutputStream;
import java.util.Iterator;
import java.util.NoSuchElementException;

/* JADX INFO: loaded from: classes7.dex */
class LiteralByteString extends ByteString {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    protected final byte[] f89464b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private int f89465c;

    /* JADX INFO: renamed from: kotlin.reflect.jvm.internal.impl.protobuf.LiteralByteString$1, reason: invalid class name */
    static /* synthetic */ class AnonymousClass1 {
    }

    private class LiteralByteIterator implements ByteString.ByteIterator {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private int f89466a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final int f89467b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ LiteralByteString f89468c;

        /* synthetic */ LiteralByteIterator(LiteralByteString r3, AnonymousClass1 r4) {
            this(r3);
        }

        public Byte b() {
            return Byte.valueOf(nextByte());
        }

        @Override // java.util.Iterator
        public boolean hasNext() {
            if (this.f89466a >= this.f89467b) goto L6;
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
            byte[] r3 = this.f89468c.f89464b;     // Catch: ArrayIndexOutOfBoundsException -> L4
            int r4 = this.f89466a;     // Catch: ArrayIndexOutOfBoundsException -> L4
            this.f89466a = r4 + 1;     // Catch: ArrayIndexOutOfBoundsException -> L4
            return r3[r4];
        L4:
            e = move-exception;
            throw new NoSuchElementException(e.getMessage());
        }

        @Override // java.util.Iterator
        public void remove() {
            throw new UnsupportedOperationException();
        }

        private LiteralByteIterator(LiteralByteString r3) {
            this.f89468c = r3;
            this.f89466a = 0;
            this.f89467b = r3.size();
        }
    }

    LiteralByteString(byte[] r3) {
        this.f89465c = 0;
        this.f89464b = r3;
    }

    static int J(int r3, byte[] r4, int r5, int r6) {
        int r7 = r5;
    L4:
        if (r7 >= (r5 + r6)) goto L6;
        r3 = (r3 * 31) + r4[r7];
        r7 = r7 + 1;
        goto L4
    L6:
        return r3;
    }

    @Override // kotlin.reflect.jvm.internal.impl.protobuf.ByteString
    public String A(String r5) {
        return new String(this.f89464b, I(), size(), r5);
    }

    @Override // kotlin.reflect.jvm.internal.impl.protobuf.ByteString
    void F(OutputStream r3, int r4, int r5) {
        r3.write(this.f89464b, I() + r4, r5);
    }

    public byte G(int r3) {
        return this.f89464b[r3];
    }

    boolean H(LiteralByteString r5, int r6, int r7) {
        if (r7 <= r5.size()) goto L5;
        int r8 = size();
        StringBuilder r3 = new StringBuilder(40);
        r3.append("Length too large: ");
        r3.append(r7);
        r3.append(r8);
        throw new IllegalArgumentException(r3.toString());
    L5:
        if ((r6 + r7) > r5.size()) goto L15;
        byte[] r4 = this.f89464b;
        byte[] r9 = r5.f89464b;
        int r10 = I() + r7;
        int r11 = I();
        int r12 = r5.I() + r6;
    L7:
        if (r11 >= r10) goto L13;
        if (r4[r11] != r9[r12]) goto L10;
        r11 = r11 + 1;
        r12 = r12 + 1;
        goto L7
    L10:
        return false;
    L13:
        return true;
    L15:
        int r13 = r5.size();
        StringBuilder r14 = new StringBuilder(59);
        r14.append("Ran off end of other: ");
        r14.append(r6);
        r14.append(", ");
        r14.append(r7);
        r14.append(", ");
        r14.append(r13);
        throw new IllegalArgumentException(r14.toString());
    }

    protected int I() {
        return 0;
    }

    public boolean equals(Object r5) {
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
        if ((r5 instanceof LiteralByteString) == false) goto L19;
        return H((LiteralByteString) r5, 0, size());
    L19:
        if ((r5 instanceof RopeByteString) == true) goto L21;
        String r6 = String.valueOf(r5.getClass());
        StringBuilder r3 = new StringBuilder(r6.length() + 49);
        r3.append("Has a new type of ByteString been created? Found ");
        r3.append(r6);
        throw new IllegalArgumentException(r3.toString());
    L21:
        return r5.equals(this);
    }

    public int hashCode() {
        int r3 = this.f89465c;
        if (r3 != 0) goto L8;
        int r4 = size();
        r3 = w(r4, 0, r4);
        if (r3 != 0) goto L7;
        r3 = 1;
    L7:
        this.f89465c = r3;
    L8:
        return r3;
    }

    @Override // kotlin.reflect.jvm.internal.impl.protobuf.ByteString, java.lang.Iterable
    public /* bridge */ /* synthetic */ Iterator<Byte> iterator() {
        return s();
    }

    @Override // kotlin.reflect.jvm.internal.impl.protobuf.ByteString
    protected void k(byte[] r3, int r4, int r5, int r6) {
        System.arraycopy(this.f89464b, r4, r3, r5, r6);
    }

    @Override // kotlin.reflect.jvm.internal.impl.protobuf.ByteString
    protected int l() {
        return 0;
    }

    @Override // kotlin.reflect.jvm.internal.impl.protobuf.ByteString
    protected boolean o() {
        return true;
    }

    @Override // kotlin.reflect.jvm.internal.impl.protobuf.ByteString
    public boolean p() {
        int r3 = I();
        return Utf8.f(this.f89464b, r3, size() + r3);
    }

    @Override // kotlin.reflect.jvm.internal.impl.protobuf.ByteString
    public ByteString.ByteIterator s() {
        return new LiteralByteIterator(this, null);
    }

    @Override // kotlin.reflect.jvm.internal.impl.protobuf.ByteString
    public int size() {
        return this.f89464b.length;
    }

    @Override // kotlin.reflect.jvm.internal.impl.protobuf.ByteString
    public CodedInputStream u() {
        return CodedInputStream.h(this);
    }

    @Override // kotlin.reflect.jvm.internal.impl.protobuf.ByteString
    protected int w(int r3, int r4, int r5) {
        return J(r3, this.f89464b, I() + r4, r5);
    }

    @Override // kotlin.reflect.jvm.internal.impl.protobuf.ByteString
    protected int x(int r3, int r4, int r5) {
        int r6 = I() + r4;
        return Utf8.g(r3, this.f89464b, r6, r5 + r6);
    }

    @Override // kotlin.reflect.jvm.internal.impl.protobuf.ByteString
    protected int y() {
        return this.f89465c;
    }
}
