package kotlin.reflect.jvm.internal.impl.protobuf;

import java.util.Iterator;
import java.util.NoSuchElementException;

/* JADX INFO: loaded from: classes7.dex */
class BoundedByteString extends LiteralByteString {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final int f89391d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final int f89392e;

    /* JADX INFO: renamed from: kotlin.reflect.jvm.internal.impl.protobuf.BoundedByteString$1, reason: invalid class name */
    static /* synthetic */ class AnonymousClass1 {
    }

    private class BoundedByteIterator implements ByteString.ByteIterator {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private int f89393a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final int f89394b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ BoundedByteString f89395c;

        /* synthetic */ BoundedByteIterator(BoundedByteString r3, AnonymousClass1 r4) {
            this(r3);
        }

        public Byte b() {
            return Byte.valueOf(nextByte());
        }

        @Override // java.util.Iterator
        public boolean hasNext() {
            if (this.f89393a >= this.f89394b) goto L6;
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
            int r3 = this.f89393a;
            if (r3 >= this.f89394b) goto L7;
            byte[] r4 = this.f89395c.f89464b;
            this.f89393a = r3 + 1;
            return r4[r3];
        L7:
            throw new NoSuchElementException();
        }

        @Override // java.util.Iterator
        public void remove() {
            throw new UnsupportedOperationException();
        }

        private BoundedByteIterator(BoundedByteString r3) {
            this.f89395c = r3;
            int r4 = r3.I();
            this.f89393a = r4;
            this.f89394b = r4 + r3.size();
        }
    }

    BoundedByteString(byte[] r5, int r6, int r7) {
        super(r5);
        if (r6 < 0) goto L13;
        if (r7 >= 0) goto L6;
        StringBuilder r8 = new StringBuilder(29);
        r8.append("Length too small: ");
        r8.append(r6);
        throw new IllegalArgumentException(r8.toString());
    L6:
        if ((((long) r6) + ((long) r7)) > r5.length) goto L9;
        this.f89391d = r6;
        this.f89392e = r7;
        return;
    L9:
        StringBuilder r3 = new StringBuilder(48);
        r3.append("Offset+Length too large: ");
        r3.append(r6);
        r3.append("+");
        r3.append(r7);
        throw new IllegalArgumentException(r3.toString());
    L13:
        StringBuilder r9 = new StringBuilder(29);
        r9.append("Offset too small: ");
        r9.append(r6);
        throw new IllegalArgumentException(r9.toString());
    }

    @Override // kotlin.reflect.jvm.internal.impl.protobuf.LiteralByteString
    public byte G(int r5) {
        if (r5 >= 0) goto L4;
        StringBuilder r3 = new StringBuilder(28);
        r3.append("Index too small: ");
        r3.append(r5);
        throw new ArrayIndexOutOfBoundsException(r3.toString());
    L4:
        if (r5 < size()) goto L6;
        int r4 = size();
        StringBuilder r6 = new StringBuilder(41);
        r6.append("Index too large: ");
        r6.append(r5);
        r6.append(", ");
        r6.append(r4);
        throw new ArrayIndexOutOfBoundsException(r6.toString());
    L6:
        return this.f89464b[this.f89391d + r5];
    }

    @Override // kotlin.reflect.jvm.internal.impl.protobuf.LiteralByteString
    protected int I() {
        return this.f89391d;
    }

    @Override // kotlin.reflect.jvm.internal.impl.protobuf.LiteralByteString, kotlin.reflect.jvm.internal.impl.protobuf.ByteString, java.lang.Iterable
    public /* bridge */ /* synthetic */ Iterator<Byte> iterator() {
        return s();
    }

    @Override // kotlin.reflect.jvm.internal.impl.protobuf.LiteralByteString, kotlin.reflect.jvm.internal.impl.protobuf.ByteString
    protected void k(byte[] r3, int r4, int r5, int r6) {
        System.arraycopy(this.f89464b, I() + r4, r3, r5, r6);
    }

    @Override // kotlin.reflect.jvm.internal.impl.protobuf.LiteralByteString, kotlin.reflect.jvm.internal.impl.protobuf.ByteString
    public ByteString.ByteIterator s() {
        return new BoundedByteIterator(this, null);
    }

    @Override // kotlin.reflect.jvm.internal.impl.protobuf.LiteralByteString, kotlin.reflect.jvm.internal.impl.protobuf.ByteString
    public int size() {
        return this.f89392e;
    }
}
