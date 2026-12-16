package com.fasterxml.jackson.core.sym;

import ads_mobile_sdk.dh4;
import com.fasterxml.jackson.core.util.InternCache;
import java.util.Arrays;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: loaded from: classes3.dex */
public final class BytesToNameCanonicalizer {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    protected final BytesToNameCanonicalizer f31994a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    protected final AtomicReference f31995b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final int f31996c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    protected final boolean f31997d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    protected int f31998e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    protected int f31999f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    protected int f32000g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    protected int[] f32001h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    protected Name[] f32002i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    protected Bucket[] f32003j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    protected int f32004k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    protected int f32005l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private transient boolean f32006m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private boolean f32007n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private boolean f32008o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private boolean f32009p;

    static final class Bucket {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        protected final Name f32010a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        protected final Bucket f32011b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private final int f32012c;

        Bucket(Name r3, Bucket r4) {
            this.f32010a = r3;
            this.f32011b = r4;
            int r5 = 1;
            if (r4 == null) goto L6;
            r5 = 1 + r4.f32012c;
        L6:
            this.f32012c = r5;
        }

        public Name a(int r4, int r5, int r6) {
            if (this.f32010a.hashCode() == r4) goto L5;
        L8:
            Bucket r3 = this.f32011b;
        L9:
            if (r3 == null) goto L16;
            Name r7 = r3.f32010a;
            if (r7.hashCode() != r4) goto L15;
            if (r7.b(r5, r6) == false) goto L15;
            return r7;
        L15:
            r3 = r3.f32011b;
            goto L9
        L16:
            return null;
        L5:
            if (this.f32010a.b(r5, r6) == false) goto L8;
            return this.f32010a;
        }

        public Name b(int r4, int[] r5, int r6) {
            if (this.f32010a.hashCode() == r4) goto L5;
        L8:
            Bucket r3 = this.f32011b;
        L9:
            if (r3 == null) goto L16;
            Name r7 = r3.f32010a;
            if (r7.hashCode() != r4) goto L15;
            if (r7.c(r5, r6) == false) goto L15;
            return r7;
        L15:
            r3 = r3.f32011b;
            goto L9
        L16:
            return null;
        L5:
            if (this.f32010a.c(r5, r6) == false) goto L8;
            return this.f32010a;
        }

        public int c() {
            return this.f32012c;
        }
    }

    private static final class TableInfo {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final int f32013a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final int f32014b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final int[] f32015c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final Name[] f32016d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public final Bucket[] f32017e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public final int f32018f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        public final int f32019g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        public final int f32020h;

        public TableInfo(int r3, int r4, int[] r5, Name[] r6, Bucket[] r7, int r8, int r9, int r10) {
            this.f32013a = r3;
            this.f32014b = r4;
            this.f32015c = r5;
            this.f32016d = r6;
            this.f32017e = r7;
            this.f32018f = r8;
            this.f32019g = r9;
            this.f32020h = r10;
        }

        public TableInfo(BytesToNameCanonicalizer r3) {
            this.f32013a = r3.f31998e;
            this.f32014b = r3.f32000g;
            this.f32015c = r3.f32001h;
            this.f32016d = r3.f32002i;
            this.f32017e = r3.f32003j;
            this.f32018f = r3.f32004k;
            this.f32019g = r3.f32005l;
            this.f32020h = r3.f31999f;
        }
    }

    private BytesToNameCanonicalizer(int r3, boolean r4, int r5) {
        this.f31994a = null;
        this.f31996c = r5;
        this.f31997d = r4;
        int r6 = 16;
        if (r3 >= 16) goto L6;
    L4:
        r3 = r6;
    L9:
        this.f31995b = new AtomicReference(o(r3));
        return;
    L6:
        if (((r3 - 1) & r3) == 0) goto L9;
    L7:
        if (r6 >= r3) goto L4;
        r6 = r6 + r6;
        goto L7
    }

    private void a(int r6, Name r7) {
        if (this.f32007n == false) goto L6;
        x();
    L6:
        if (this.f32006m == false) goto L8;
        t();
    L8:
        this.f31998e++;
        int r3 = this.f32000g & r6;
        if (this.f32002i[r3] != null) goto L15;
        this.f32001h[r3] = r6 << 8;
        if (this.f32008o == false) goto L13;
        y();
    L13:
        this.f32002i[r3] = r7;
    L30:
        int r8 = this.f32001h.length;
        int r9 = this.f31998e;
        if (r9 <= (r8 >> 1)) goto L40;
        int r4 = r8 >> 2;
        if (r9 <= (r8 - r4)) goto L37;
        this.f32006m = true;
        return;
    L37:
        if (this.f32004k < r4) goto L41;
        this.f32006m = true;
        return;
    L41:
        return;
    L40:
        return;
    L15:
        if (this.f32009p == false) goto L17;
        w();
    L17:
        this.f32004k++;
        int r10 = this.f32001h[r3];
        int r5 = r10 & 255;
        if (r5 != 0) goto L26;
        int r11 = this.f32005l;
        if (r11 > 254) goto L24;
        this.f32005l = r11 + 1;
        if (r11 < this.f32003j.length) goto L25;
        i();
    L25:
        this.f32001h[r3] = (r10 & (-256)) | (r11 + 1);
    L27:
        Bucket r12 = new Bucket(r7, this.f32003j[r11]);
        this.f32003j[r11] = r12;
        int r13 = Math.max(r12.c(), this.f31999f);
        this.f31999f = r13;
        if (r13 <= 255) goto L30;
        v(255);
        goto L30
    L24:
        r11 = j();
        goto L25
    L26:
        r11 = r5 - 1;
        goto L27
    }

    private static Name f(int r10, String r11, int[] r12, int r13) {
        int r3 = 0;
        if (r13 >= 4) goto L17;
        if (r13 == 1) goto L16;
        if (r13 == 2) goto L14;
        if (r13 != 3) goto L17;
        return new Name3(r11, r10, r12[0], r12[1], r12[2]);
    L14:
        return new Name2(r11, r10, r12[0], r12[1]);
    L16:
        return new Name1(r11, r10, r12[0]);
    L17:
        int[] r14 = new int[r13];
    L18:
        if (r3 >= r13) goto L21;
        r14[r3] = r12[r3];
        r3 = r3 + 1;
        goto L18
    L21:
        return new NameN(r11, r10, r14, r13);
    }

    public static BytesToNameCanonicalizer g() {
        long r3 = System.currentTimeMillis();
        return h((((int) r3) + ((int) (r3 >>> 32))) | 1);
    }

    protected static BytesToNameCanonicalizer h(int r3) {
        return new BytesToNameCanonicalizer(64, true, r3);
    }

    private void i() {
        Bucket[] r3 = this.f32003j;
        int r4 = r3.length;
        Bucket[] r5 = new Bucket[r4 + r4];
        this.f32003j = r5;
        System.arraycopy(r3, 0, r5, 0, r4);
    }

    private int j() {
        Bucket[] r3 = this.f32003j;
        int r4 = this.f32005l;
        int r5 = Integer.MAX_VALUE;
        int r6 = -1;
        int r7 = 0;
    L3:
        if (r7 >= r4) goto L11;
        int r8 = r3[r7].c();
        if (r8 >= r5) goto L10;
        if (r8 == 1) goto L8;
        r6 = r7;
        r5 = r8;
        goto L10
    L8:
        return r7;
    L10:
        r7 = r7 + 1;
        goto L3
    L11:
        return r6;
    }

    public static Name n() {
        return Name1.e();
    }

    private TableInfo o(int r10) {
        return new TableInfo(0, r10 - 1, new int[r10], new Name[r10], null, 0, 0, 0);
    }

    private void r(TableInfo r4) {
        int r3 = r4.f32013a;
        TableInfo r5 = (TableInfo) this.f31995b.get();
        if (r3 > r5.f32013a) goto L6;
        return;
    L6:
        if (r3 <= 6000) goto L8;
    L9:
        r4 = o(64);
    L10:
        dh4.a(this.f31995b, r5, r4);
        return;
    L8:
        if (r4.f32020h <= 63) goto L10;
        goto L9
    }

    private void s() {
        this.f31998e = 0;
        this.f31999f = 0;
        Arrays.fill(this.f32001h, 0);
        Arrays.fill(this.f32002i, null);
        Arrays.fill(this.f32003j, null);
        this.f32004k = 0;
        this.f32005l = 0;
    }

    private void t() {
        int r3 = 0;
        this.f32006m = false;
        this.f32008o = false;
        int r4 = this.f32001h.length;
        int r5 = r4 + r4;
        if (r5 <= 65536) goto L6;
        s();
        return;
    L6:
        this.f32001h = new int[r5];
        this.f32000g = r5 - 1;
        Name[] r6 = this.f32002i;
        this.f32002i = new Name[r5];
        int r7 = 0;
        int r8 = 0;
    L7:
        if (r7 >= r4) goto L12;
        Name r9 = r6[r7];
        if (r9 == null) goto L11;
        r8 = r8 + 1;
        int r10 = r9.hashCode();
        int r11 = this.f32000g & r10;
        this.f32002i[r11] = r9;
        this.f32001h[r11] = r10 << 8;
    L11:
        r7 = r7 + 1;
        goto L7
    L12:
        int r12 = this.f32005l;
        if (r12 != 0) goto L16;
        this.f31999f = 0;
        return;
    L16:
        this.f32004k = 0;
        this.f32005l = 0;
        this.f32009p = false;
        Bucket[] r13 = this.f32003j;
        this.f32003j = new Bucket[r13.length];
        int r14 = 0;
    L17:
        if (r3 >= r12) goto L36;
        Bucket r15 = r13[r3];
    L19:
        if (r15 == null) goto L35;
        r8 = r8 + 1;
        Name r16 = r15.f32010a;
        int r17 = r16.hashCode();
        int r18 = this.f32000g & r17;
        int[] r19 = this.f32001h;
        int r110 = r19[r18];
        Name[] r111 = this.f32002i;
        if (r111[r18] != null) goto L23;
        r19[r18] = r17 << 8;
        r111[r18] = r16;
    L34:
        r15 = r15.f32011b;
        goto L19
    L23:
        this.f32004k++;
        int r20 = r110 & 255;
        if (r20 != 0) goto L32;
        int r21 = this.f32005l;
        if (r21 > 254) goto L30;
        this.f32005l = r21 + 1;
        if (r21 < this.f32003j.length) goto L31;
        i();
    L31:
        this.f32001h[r18] = (r110 & (-256)) | (r21 + 1);
    L33:
        Bucket r22 = new Bucket(r16, this.f32003j[r21]);
        this.f32003j[r21] = r22;
        r14 = Math.max(r14, r22.c());
        goto L34
    L30:
        r21 = j();
        goto L31
    L32:
        r21 = r20 - 1;
        goto L33
    L35:
        r3 = r3 + 1;
        goto L17
    L36:
        this.f31999f = r14;
        if (r8 != this.f31998e) goto L40;
        return;
    L40:
        throw new RuntimeException("Internal error: count after rehash " + r8 + "; should be " + this.f31998e);
    }

    private void w() {
        Bucket[] r3 = this.f32003j;
        if (r3 != null) goto L5;
        this.f32003j = new Bucket[32];
    L6:
        this.f32009p = false;
        return;
    L5:
        int r4 = r3.length;
        Bucket[] r5 = new Bucket[r4];
        this.f32003j = r5;
        System.arraycopy(r3, 0, r5, 0, r4);
        goto L6
    }

    private void x() {
        int[] r3 = this.f32001h;
        int r4 = r3.length;
        int[] r5 = new int[r4];
        this.f32001h = r5;
        System.arraycopy(r3, 0, r5, 0, r4);
        this.f32007n = false;
    }

    private void y() {
        Name[] r3 = this.f32002i;
        int r4 = r3.length;
        Name[] r5 = new Name[r4];
        this.f32002i = r5;
        System.arraycopy(r3, 0, r5, 0, r4);
        this.f32008o = false;
    }

    public Name b(String r3, int[] r4, int r5) {
        if (this.f31997d == false) goto L6;
        r3 = InternCache.f32078a.b(r3);
    L6:
        if (r5 < 3) goto L8;
        int r6 = e(r4, r5);
    L12:
        Name r7 = f(r6, r3, r4, r5);
        a(r6, r7);
        return r7;
    L8:
        if (r5 != 1) goto L10;
        r6 = c(r4[0]);
        goto L12
    L10:
        r6 = d(r4[0], r4[1]);
        goto L12
    }

    public int c(int r3) {
        int r4 = r3 ^ this.f31996c;
        int r5 = r4 + (r4 >>> 15);
        return r5 ^ (r5 >>> 9);
    }

    public int d(int r3, int r4) {
        int r5 = ((r3 ^ (r3 >>> 15)) + (r4 * 33)) ^ this.f31996c;
        return r5 + (r5 >>> 7);
    }

    public int e(int[] r4, int r5) {
        int r3 = 3;
        if (r5 < 3) goto L10;
        int r6 = r4[0] ^ this.f31996c;
        int r7 = (((r6 + (r6 >>> 9)) * 33) + r4[1]) * 65599;
        int r8 = (r7 + (r7 >>> 15)) ^ r4[2];
        int r9 = r8 + (r8 >>> 17);
    L5:
        if (r3 >= r5) goto L7;
        int r10 = (r9 * 31) ^ r4[r3];
        int r11 = r10 + (r10 >>> 3);
        r9 = r11 ^ (r11 << 7);
        r3 = r3 + 1;
        goto L5
    L7:
        int r12 = r9 + (r9 >>> 15);
        return (r12 << 9) ^ r12;
    L10:
        throw new IllegalArgumentException();
    }

    public Name k(int r6) {
        int r3 = c(r6);
        int r4 = this.f32000g & r3;
        int r5 = this.f32001h[r4];
        if ((((r5 >> 8) ^ r3) << 8) != 0) goto L10;
        Name r7 = this.f32002i[r4];
        if (r7 != null) goto L8;
        return null;
    L8:
        if (r7.a(r6) == false) goto L12;
        return r7;
    L12:
        int r8 = r5 & 255;
        if (r8 <= 0) goto L18;
        Bucket r9 = this.f32003j[r8 - 1];
        if (r9 == null) goto L18;
        return r9.a(r3, r6, 0);
    L18:
        return null;
    L10:
        if (r5 != 0) goto L12;
        return null;
    }

    public Name l(int r6, int r7) {
        if (r7 != 0) goto L4;
        int r3 = c(r6);
    L5:
        int r4 = this.f32000g & r3;
        int r5 = this.f32001h[r4];
        if ((((r5 >> 8) ^ r3) << 8) != 0) goto L13;
        Name r8 = this.f32002i[r4];
        if (r8 != null) goto L11;
        return null;
    L11:
        if (r8.b(r6, r7) == false) goto L15;
        return r8;
    L15:
        int r9 = r5 & 255;
        if (r9 <= 0) goto L21;
        Bucket r10 = this.f32003j[r9 - 1];
        if (r10 == null) goto L21;
        return r10.a(r3, r6, r7);
    L21:
        return null;
    L13:
        if (r5 != 0) goto L15;
        return null;
    L4:
        r3 = d(r6, r7);
        goto L5
    }

    public Name m(int[] r6, int r7) {
        if (r7 >= 3) goto L10;
        int r3 = 0;
        int r4 = r6[0];
        if (r7 < 2) goto L9;
        r3 = r6[1];
    L9:
        return l(r4, r3);
    L10:
        int r5 = e(r6, r7);
        int r8 = this.f32000g & r5;
        int r9 = this.f32001h[r8];
        if ((((r9 >> 8) ^ r5) << 8) != 0) goto L17;
        Name r10 = this.f32002i[r8];
        if (r10 != null) goto L15;
    L16:
        return r10;
    L15:
        if (r10.c(r6, r7) == true) goto L16;
    L19:
        int r11 = r9 & 255;
        if (r11 <= 0) goto L25;
        Bucket r12 = this.f32003j[r11 - 1];
        if (r12 == null) goto L25;
        return r12.b(r5, r6, r7);
    L25:
        return null;
    L17:
        if (r9 != 0) goto L19;
        return null;
    }

    public BytesToNameCanonicalizer p(boolean r3, boolean r4) {
        return new BytesToNameCanonicalizer(this, r4, this.f31996c, (TableInfo) this.f31995b.get());
    }

    public boolean q() {
        return !this.f32007n;
    }

    public void u() {
        if (this.f31994a != null) goto L5;
        return;
    L5:
        if (q() == false) goto L9;
        this.f31994a.r(new TableInfo(this));
        this.f32007n = true;
        this.f32008o = true;
        this.f32009p = true;
        return;
    }

    protected void v(int r4) {
        throw new IllegalStateException("Longest collision chain in symbol table (of size " + this.f31998e + ") now exceeds maximum, " + r4 + " -- suspect a DoS attack based on hash collisions");
    }

    private BytesToNameCanonicalizer(BytesToNameCanonicalizer r3, boolean r4, int r5, TableInfo r6) {
        this.f31994a = r3;
        this.f31996c = r5;
        this.f31997d = r4;
        this.f31995b = null;
        this.f31998e = r6.f32013a;
        this.f32000g = r6.f32014b;
        this.f32001h = r6.f32015c;
        this.f32002i = r6.f32016d;
        this.f32003j = r6.f32017e;
        this.f32004k = r6.f32018f;
        this.f32005l = r6.f32019g;
        this.f31999f = r6.f32020h;
        this.f32006m = false;
        this.f32007n = true;
        this.f32008o = true;
        this.f32009p = true;
    }
}
