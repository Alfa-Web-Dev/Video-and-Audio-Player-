package kotlin.reflect.jvm.internal.impl.protobuf;

import java.io.OutputStream;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;

/* JADX INFO: loaded from: classes7.dex */
public abstract class ByteString implements Iterable<Byte> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final ByteString f89396a = null;

    public interface ByteIterator extends Iterator<Byte> {
        byte nextByte();
    }

    public static final class Output extends OutputStream {

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private static final byte[] f89397f = null;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final int f89398a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final ArrayList f89399b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private int f89400c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private byte[] f89401d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private int f89402e;

        static {
            f89397f = new byte[0];
        }

        Output(int r3) {
            if (r3 < 0) goto L7;
            this.f89398a = r3;
            this.f89399b = new ArrayList();
            this.f89401d = new byte[r3];
            return;
        L7:
            throw new IllegalArgumentException("Buffer size < 0");
        }

        private byte[] a(byte[] r3, int r4) {
            byte[] r5 = new byte[r4];
            System.arraycopy(r3, 0, r5, 0, Math.min(r3.length, r4));
            return r5;
        }

        private void b(int r4) {
            this.f89399b.add(new LiteralByteString(this.f89401d));
            int r3 = this.f89400c + this.f89401d.length;
            this.f89400c = r3;
            this.f89401d = new byte[Math.max(this.f89398a, Math.max(r4, r3 >>> 1))];
            this.f89402e = 0;
        }

        private void d() {
            int r3 = this.f89402e;
            byte[] r4 = this.f89401d;
            if (r3 >= r4.length) goto L6;
            if (r3 <= 0) goto L7;
            this.f89399b.add(new LiteralByteString(a(r4, r3)));
        L7:
            this.f89400c += this.f89402e;
            this.f89402e = 0;
            return;
        L6:
            this.f89399b.add(new LiteralByteString(this.f89401d));
            this.f89401d = f89397f;
            goto L7
        }

        public synchronized int h() {
            monitor-enter(this);
            int r3 = this.f89400c + this.f89402e;
            monitor-exit(this);
            return r3;
        L7:
            th = move-exception;
            throw th;
        }

        public synchronized ByteString k() {
            monitor-enter(this);
            d();     // Catch: Throwable -> L6
            ByteString r3 = ByteString.e(this.f89399b);     // Catch: Throwable -> L6
            monitor-exit(this);
            return r3;
        L6:
            th = move-exception;
            throw th;
        }

        public String toString() {
            return String.format("<ByteString.Output@%s size=%d>", new Object[]{Integer.toHexString(System.identityHashCode(this)), Integer.valueOf(h())});
        }

        @Override // java.io.OutputStream
        public synchronized void write(int r4) {
            monitor-enter(this);
        L6:
            th = move-exception;
            throw th;
        L4:
            if (this.f89402e != this.f89401d.length) goto L8;
            b(1);     // Catch: Throwable -> L6
        L8:
            byte[] r3 = this.f89401d;     // Catch: Throwable -> L6
            int r5 = this.f89402e;     // Catch: Throwable -> L6
            this.f89402e = r5 + 1;     // Catch: Throwable -> L6
            r3[r5] = (byte) r4;     // Catch: Throwable -> L6
            monitor-exit(this);
        }

        @Override // java.io.OutputStream
        public synchronized void write(byte[] r4, int r5, int r6) {
            monitor-enter(this);
            byte[] r3 = this.f89401d;     // Catch: Throwable -> L6
            int r7 = r3.length;     // Catch: Throwable -> L6
            int r8 = this.f89402e;     // Catch: Throwable -> L6
            if (r6 > (r7 - r8)) goto L8;
            System.arraycopy(r4, r5, r3, r8, r6);     // Catch: Throwable -> L6
            this.f89402e += r6;     // Catch: Throwable -> L6
        L9:
            monitor-exit(this);
            return;
        L8:
            int r9 = r3.length - r8;     // Catch: Throwable -> L6
            System.arraycopy(r4, r5, r3, r8, r9);     // Catch: Throwable -> L6
            int r10 = r6 - r9;     // Catch: Throwable -> L6
            b(r10);     // Catch: Throwable -> L6
            System.arraycopy(r4, r5 + r9, this.f89401d, 0, r10);     // Catch: Throwable -> L6
            this.f89402e = r10;     // Catch: Throwable -> L6
        L6:
            th = move-exception;
            throw th;
        }
    }

    static {
        f89396a = new LiteralByteString(new byte[0]);
    }

    ByteString() {
    }

    private static ByteString a(Iterator r3, int r4) {
        if (r4 == 1) goto L5;
        int r5 = r4 >>> 1;
        return a(r3, r5).d(a(r3, r4 - r5));
    L5:
        return (ByteString) r3.next();
    }

    public static ByteString e(Iterable r3) {
        if ((r3 instanceof Collection) == true) goto L8;
        Collection r4 = new ArrayList();
        Iterator r5 = r3.iterator();
    L6:
        if (r5.hasNext() == false) goto L10;
        r4.add((ByteString) r5.next());
    L10:
        if (r4.isEmpty() == false) goto L14;
        return f89396a;
    L14:
        return a(r4.iterator(), r4.size());
    L8:
        r4 = (Collection) r3;
        goto L10
    }

    public static ByteString f(byte[] r3) {
        return g(r3, 0, r3.length);
    }

    public static ByteString g(byte[] r3, int r4, int r5) {
        byte[] r6 = new byte[r5];
        System.arraycopy(r3, r4, r6, 0, r5);
        return new LiteralByteString(r6);
    }

    public static ByteString h(String r3) {
        return new LiteralByteString(r3.getBytes("UTF-8"));
    L4:
        e = move-exception;
        throw new RuntimeException("UTF-8 not supported?", e);
    }

    public static Output v() {
        return new Output(128);
    }

    public abstract String A(String r3);

    public String C() {
        return A("UTF-8");
    L4:
        e = move-exception;
        throw new RuntimeException("UTF-8 not supported?", e);
    }

    void E(OutputStream r3, int r4, int r5) {
        if (r4 < 0) goto L13;
        if (r5 < 0) goto L11;
        int r6 = r4 + r5;
        if (r6 > size()) goto L9;
        if (r5 <= 0) goto L15;
        F(r3, r4, r5);
        return;
    L15:
        return;
    L9:
        StringBuilder r7 = new StringBuilder(39);
        r7.append("Source end offset exceeded: ");
        r7.append(r6);
        throw new IndexOutOfBoundsException(r7.toString());
    L11:
        StringBuilder r8 = new StringBuilder(23);
        r8.append("Length < 0: ");
        r8.append(r5);
        throw new IndexOutOfBoundsException(r8.toString());
    L13:
        StringBuilder r9 = new StringBuilder(30);
        r9.append("Source offset < 0: ");
        r9.append(r4);
        throw new IndexOutOfBoundsException(r9.toString());
    }

    abstract void F(OutputStream r3, int r4, int r5);

    public ByteString d(ByteString r7) {
        int r3 = size();
        int r4 = r7.size();
        if ((((long) r3) + ((long) r4)) < 2147483647L) goto L5;
        StringBuilder r5 = new StringBuilder(53);
        r5.append("ByteString would be too long: ");
        r5.append(r3);
        r5.append("+");
        r5.append(r4);
        throw new IllegalArgumentException(r5.toString());
    L5:
        return RopeByteString.J(this, r7);
    }

    public void i(byte[] r4, int r5, int r6, int r7) {
        if (r5 < 0) goto L21;
        if (r6 < 0) goto L19;
        if (r7 < 0) goto L17;
        int r3 = r5 + r7;
        if (r3 > size()) goto L15;
        int r8 = r6 + r7;
        if (r8 > r4.length) goto L13;
        if (r7 <= 0) goto L23;
        k(r4, r5, r6, r7);
        return;
    L23:
        return;
    L13:
        StringBuilder r9 = new StringBuilder(34);
        r9.append("Target end offset < 0: ");
        r9.append(r8);
        throw new IndexOutOfBoundsException(r9.toString());
    L15:
        StringBuilder r10 = new StringBuilder(34);
        r10.append("Source end offset < 0: ");
        r10.append(r3);
        throw new IndexOutOfBoundsException(r10.toString());
    L17:
        StringBuilder r11 = new StringBuilder(23);
        r11.append("Length < 0: ");
        r11.append(r7);
        throw new IndexOutOfBoundsException(r11.toString());
    L19:
        StringBuilder r12 = new StringBuilder(30);
        r12.append("Target offset < 0: ");
        r12.append(r6);
        throw new IndexOutOfBoundsException(r12.toString());
    L21:
        StringBuilder r13 = new StringBuilder(30);
        r13.append("Source offset < 0: ");
        r13.append(r5);
        throw new IndexOutOfBoundsException(r13.toString());
    }

    public boolean isEmpty() {
        if (size() != 0) goto L6;
        return true;
    L6:
        return false;
    }

    @Override // java.lang.Iterable
    public /* bridge */ /* synthetic */ Iterator<Byte> iterator() {
        return s();
    }

    protected abstract void k(byte[] r3, int r4, int r5, int r6);

    protected abstract int l();

    protected abstract boolean o();

    public abstract boolean p();

    public abstract ByteIterator s();

    public abstract int size();

    public String toString() {
        return String.format("<ByteString@%s size=%d>", new Object[]{Integer.toHexString(System.identityHashCode(this)), Integer.valueOf(size())});
    }

    public abstract CodedInputStream u();

    protected abstract int w(int r3, int r4, int r5);

    protected abstract int x(int r3, int r4, int r5);

    protected abstract int y();

    public byte[] z() {
        int r3 = size();
        if (r3 == 0) goto L5;
        byte[] r4 = new byte[r3];
        k(r4, 0, 0, r3);
        return r4;
    L5:
        return Internal.f89452a;
    }
}
