package ads_mobile_sdk;

import androidx.constraintlayout.core.motion.utils.TypedValues;
import java.io.IOException;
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
final class ld3 extends ev {

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    static final int[] f9310k = null;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final int f9311f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final ev f9312g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final ev f9313h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private final int f9314i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private final int f9315j;

    public class a extends ev.b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final c f9316a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        ev.g f9317b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ ld3 f9318c;

        public a(ld3 r3) {
            this.f9318c = r3;
            this.f9316a = new c(r3, null);
            this.f9317b = c();
        }

        private ev.g c() {
            if (this.f9316a.hasNext() == true) goto L5;
            return null;
        L5:
            return this.f9316a.c().f();
        }

        @Override // ads_mobile_sdk.ev.g
        public byte a() {
            ev.g r3 = this.f9317b;
            if (r3 == null) goto L9;
            byte r4 = r3.a();
            if (this.f9317b.hasNext() == true) goto L7;
            this.f9317b = c();
        L7:
            return r4;
        L9:
            throw new NoSuchElementException();
        }

        @Override // java.util.Iterator
        public boolean hasNext() {
            if (this.f9317b == null) goto L6;
            return true;
        L6:
            return false;
        }
    }

    public static class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final ArrayDeque<ev> f9319a;

        /* synthetic */ b(kj4 r3) {
            this();
        }

        static /* bridge */ /* synthetic */ ev a(b r3, ev r4, ev r5) {
            return r3.a(r4, r5);
        }

        private void b(ev r6) {
            int r3 = a(r6.size());
            int r4 = ld3.f(r3 + 1);
            if (this.f9319a.isEmpty() == false) goto L5;
        L21:
            this.f9319a.push(r6);
            return;
        L5:
            if (this.f9319a.peek().size() >= r4) goto L21;
            int r5 = ld3.f(r3);
            ev r7 = this.f9319a.pop();
        L8:
            kj4 r8 = null;
            if (this.f9319a.isEmpty() == true) goto L13;
            if (this.f9319a.peek().size() >= r5) goto L13;
            r7 = new ld3(this.f9319a.pop(), r7, r8);
        L13:
            ld3 r9 = new ld3(r7, r6, r8);
        L15:
            if (this.f9319a.isEmpty() == true) goto L19;
            int r10 = ld3.f(a(r9.size()) + 1);
            if (this.f9319a.peek().size() >= r10) goto L19;
            r9 = new ld3(this.f9319a.pop(), r9, r8);
        L19:
            this.f9319a.push(r9);
        }

        private b() {
            this.f9319a = new ArrayDeque();
        }

        private ev a(ev r3, ev r4) {
            a(r3);
            a(r4);
            ev r5 = this.f9319a.pop();
        L4:
            if (this.f9319a.isEmpty() == true) goto L6;
            r5 = new ld3(this.f9319a.pop(), r5, null);
            goto L4
        L6:
            return r5;
        }

        private void a(ev r4) {
            if (r4.e() == false) goto L7;
            b(r4);
            return;
        L7:
            if ((r4 instanceof ld3) == false) goto L11;
            ld3 r5 = (ld3) r4;
            a(ld3.k(r5));
            a(ld3.o(r5));
            return;
        L11:
            throw new IllegalArgumentException("Has a new type of ByteString been created? Found " + String.valueOf(r4.getClass()));
        }

        private int a(int r3) {
            int r4 = Arrays.binarySearch(ld3.f9310k, r3);
            if (r4 < 0) goto L5;
            return r4;
        L5:
            return (-(r4 + 1)) - 1;
        }
    }

    public static final class c implements Iterator<ev.j> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final ArrayDeque<ld3> f9320a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private ev.j f9321b;

        /* synthetic */ c(ev r3, kj4 r4) {
            this(r3);
        }

        private ev.j a(ev r3) {
        L3:
            if ((r3 instanceof ld3) == false) goto L6;
            ld3 r4 = (ld3) r3;
            this.f9320a.push(r4);
            r3 = ld3.k(r4);
            goto L3
        L6:
            return (ev.j) r3;
        }

        private ev.j b() {
        L2:
            ArrayDeque<ld3> r3 = this.f9320a;
            if (r3 == null) goto L10;
            if (r3.isEmpty() == true) goto L16;
            ev.j r4 = a(ld3.o(this.f9320a.pop()));
            if (r4.isEmpty() == true) goto L2;
            return r4;
        L16:
            return null;
        L10:
            return null;
        }

        public ev.j c() {
            ev.j r3 = this.f9321b;
            if (r3 == null) goto L7;
            this.f9321b = b();
            return r3;
        L7:
            throw new NoSuchElementException();
        }

        @Override // java.util.Iterator
        public boolean hasNext() {
            if (this.f9321b == null) goto L6;
            return true;
        L6:
            return false;
        }

        @Override // java.util.Iterator
        public /* bridge */ /* synthetic */ ev.j next() {
            return c();
        }

        @Override // java.util.Iterator
        public void remove() {
            throw new UnsupportedOperationException();
        }

        private c(ev r3) {
            if ((r3 instanceof ld3) == false) goto L6;
            ld3 r4 = (ld3) r3;
            ArrayDeque<ld3> r5 = new ArrayDeque(r4.d());
            this.f9320a = r5;
            r5.push(r4);
            this.f9321b = a(ld3.k(r4));
            return;
        L6:
            this.f9320a = null;
            this.f9321b = (ev.j) r3;
        }
    }

    static {
        f9310k = new int[]{1, 1, 2, 3, 5, 8, 13, 21, 34, 55, 89, IjkMediaMeta.FF_PROFILE_H264_HIGH_444, 233, 377, TypedValues.MotionType.TYPE_QUANTIZE_MOTIONSTEPS, 987, 1597, 2584, 4181, 6765, 10946, 17711, 28657, 46368, 75025, 121393, 196418, 317811, 514229, 832040, 1346269, 2178309, 3524578, 5702887, 9227465, 14930352, 24157817, 39088169, 63245986, 102334155, 165580141, 267914296, 433494437, 701408733, 1134903170, 1836311903, Integer.MAX_VALUE};
    }

    /* synthetic */ ld3(ev r3, ev r4, kj4 r5) {
        this(r3, r4);
    }

    public static ev a(ev r5, ev r6) {
        if (r6.size() != 0) goto L6;
        return r5;
    L6:
        if (r5.size() != 0) goto L8;
        return r6;
    L8:
        int r3 = r5.size();
        int r4 = r6.size() + r3;
        if (r4 >= 128) goto L13;
        return b(r5, r6);
    L13:
        if ((r5 instanceof ld3) == false) goto L25;
        ld3 r7 = (ld3) r5;
        int r8 = r7.f9313h.size();
        if ((r6.size() + r8) >= 128) goto L19;
        ev r9 = b(r7.f9313h, r6);
        return new ld3(r7.f9312g, r9);
    L19:
        if (r7.f9312g.d() <= r7.f9313h.d()) goto L25;
        if (r7.d() <= r6.d()) goto L25;
        ld3 r10 = new ld3(r7.f9313h, r6);
        return new ld3(r7.f9312g, r10);
    L25:
        if (r4 < f(Math.max(r5.d(), r6.d()) + 1)) goto L29;
        return new ld3(r5, r6);
    L29:
        return b.a(new b(null), r5, r6);
    }

    private static ev b(ev r4, ev r5) {
        int r3 = r4.size();
        int r6 = r5.size();
        byte[] r7 = new byte[r3 + r6];
        r4.a(r7, 0, 0, r3);
        r5.a(r7, 0, r3, r6);
        return ev.b(r7);
    }

    public static int f(int r3) {
        int[] r4 = f9310k;
        if (r3 < r4.length) goto L7;
        return Integer.MAX_VALUE;
    L7:
        return r4[r3];
    }

    static /* bridge */ /* synthetic */ ev k(ld3 r3) {
        return r3.f9312g;
    }

    static /* bridge */ /* synthetic */ ev o(ld3 r3) {
        return r3.f9313h;
    }

    @Override // ads_mobile_sdk.ev
    public int d() {
        return this.f9315j;
    }

    @Override // ads_mobile_sdk.ev
    public boolean e() {
        if (this.f9311f < f(this.f9315j)) goto L6;
        return true;
    L6:
        return false;
    }

    @Override // ads_mobile_sdk.ev
    public c00 g() {
        return c00.a(k(), true);
    }

    @Override // java.lang.Iterable
    public /* bridge */ /* synthetic */ Iterator<Byte> iterator() {
        return f();
    }

    @Override // ads_mobile_sdk.ev
    public int size() {
        return this.f9311f;
    }

    private ld3(ev r3, ev r4) {
        this.f9312g = r3;
        this.f9313h = r4;
        int r5 = r3.size();
        this.f9314i = r5;
        this.f9311f = r4.size() + r5;
        this.f9315j = Math.max(r3.d(), r4.d()) + 1;
    }

    public List<ByteBuffer> k() {
        ArrayList r3 = new ArrayList();
        c r4 = new c(this, null);
    L4:
        if (r4.hasNext() == false) goto L6;
        r3.add(r4.c().c());
        goto L4
    L6:
        return r3;
    }

    @Override // ads_mobile_sdk.ev
    public ev.g f() {
        return new a(this);
    }

    @Override // ads_mobile_sdk.ev
    public void b(byte[] r3, int r4, int r5, int r6) {
        int r7 = r4 + r6;
        int r8 = this.f9314i;
        if (r7 > r8) goto L6;
        this.f9312g.b(r3, r4, r5, r6);
        return;
    L6:
        if (r4 < r8) goto L9;
        this.f9313h.b(r3, r4 - r8, r5, r6);
        return;
    L9:
        int r9 = r8 - r4;
        this.f9312g.b(r3, r4, r5, r9);
        this.f9313h.b(r3, 0, r5 + r9, r6 - r9);
    }

    @Override // ads_mobile_sdk.ev
    public boolean b(ev r12) {
        kj4 r3 = null;
        c r4 = new c(this, r3);
        ev.j r5 = r4.next();
        c r6 = new c(r12, r3);
        ev.j r13 = r6.next();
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
        int r16 = this.f9311f;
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

    @Override // ads_mobile_sdk.ev
    public ev a(int r3, int r4) {
        return b(r3, r4);
    }

    @Override // ads_mobile_sdk.ev
    public void a(dv r3) throws IOException {
        this.f9312g.a(r3);
        this.f9313h.a(r3);
    }

    @Override // ads_mobile_sdk.ev
    public int b(int r3, int r4, int r5) {
        int r6 = r4 + r5;
        int r7 = this.f9314i;
        if (r6 <= r7) goto L5;
        if (r4 >= r7) goto L8;
        int r8 = r7 - r4;
        int r9 = this.f9312g.b(r3, r4, r8);
        return this.f9313h.b(r9, 0, r5 - r8);
    L8:
        return this.f9313h.b(r3, r4 - r7, r5);
    L5:
        return this.f9312g.b(r3, r4, r5);
    }

    @Override // ads_mobile_sdk.ev
    public ev b(int r3, int r4) {
        int r5 = ev.a(r3, r4, this.f9311f);
        if (r5 != 0) goto L7;
        return ev.f4099b;
    L7:
        if (r5 != this.f9311f) goto L9;
        return this;
    L9:
        int r6 = this.f9314i;
        if (r4 <= r6) goto L12;
        if (r3 < r6) goto L17;
        return this.f9313h.a(r3 - r6, r4 - r6);
    L17:
        return new ld3(this.f9312g.e(r3), this.f9313h.a(0, r4 - this.f9314i));
    L12:
        return this.f9312g.a(r3, r4);
    }

    @Override // ads_mobile_sdk.ev
    public String b(Charset r3) {
        return new String(i(), r3);
    }
}
