package com.google.common.collect;

import androidx.media3.muxer.MuxerUtil;
import com.google.common.annotations.GwtCompatible;
import com.google.common.base.Objects;
import com.google.common.base.Preconditions;
import java.util.Arrays;

/* JADX INFO: loaded from: classes4.dex */
@GwtCompatible
@ElementTypesAreNonnullByDefault
class ObjectCountHashMap<K> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    transient Object[] f36915a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    transient int[] f36916b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    transient int f36917c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    transient int f36918d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private transient int[] f36919e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    transient long[] f36920f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private transient float f36921g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private transient int f36922h;

    class MapEntry extends Multisets.AbstractEntry<K> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final Object f36923a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        int f36924b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ ObjectCountHashMap f36925c;

        MapEntry(ObjectCountHashMap r3, int r4) {
            this.f36925c = r3;
            this.f36923a = r3.f36915a[r4];
            this.f36924b = r4;
        }

        void d() {
            int r3 = this.f36924b;
            if (r3 != (-1)) goto L5;
        L10:
            this.f36924b = this.f36925c.m(this.f36923a);
            return;
        L5:
            if (r3 >= this.f36925c.C()) goto L10;
            if (Objects.a(this.f36923a, this.f36925c.f36915a[this.f36924b]) == false) goto L10;
        }

        @Override // com.google.common.collect.Multiset.Entry
        public int getCount() {
            d();
            int r3 = this.f36924b;
            if (r3 != (-1)) goto L7;
            return 0;
        L7:
            return this.f36925c.f36916b[r3];
        }

        @Override // com.google.common.collect.Multiset.Entry
        public Object i() {
            return this.f36923a;
        }
    }

    ObjectCountHashMap() {
        n(3, 1.0f);
    }

    private void A(int r12) {
        if (this.f36919e.length < 1073741824) goto L6;
        this.f36922h = Integer.MAX_VALUE;
        return;
    L6:
        int r3 = ((int) (r12 * this.f36921g)) + 1;
        int[] r13 = r(r12);
        long[] r4 = this.f36920f;
        int r5 = r13.length - 1;
        int r6 = 0;
    L8:
        if (r6 >= this.f36917c) goto L10;
        int r7 = h(r4[r6]);
        int r8 = r7 & r5;
        int r9 = r13[r8];
        r13[r8] = r6;
        r4[r6] = (((long) r7) << 32) | (((long) r9) & MuxerUtil.UNSIGNED_INT_MAX_VALUE);
        r6 = r6 + 1;
        goto L8
    L10:
        this.f36922h = r3;
        this.f36919e = r13;
    }

    private static long D(long r4, int r6) {
        return (r4 & (-4294967296L)) | (MuxerUtil.UNSIGNED_INT_MAX_VALUE & ((long) r6));
    }

    static ObjectCountHashMap b() {
        return new ObjectCountHashMap();
    }

    static ObjectCountHashMap c(int r3) {
        return new ObjectCountHashMap(r3);
    }

    private static int h(long r3) {
        return (int) (r3 >>> 32);
    }

    private static int j(long r3) {
        return (int) r3;
    }

    private int l() {
        return this.f36919e.length - 1;
    }

    private static long[] q(int r3) {
        long[] r4 = new long[r3];
        Arrays.fill(r4, -1);
        return r4;
    }

    private static int[] r(int r3) {
        int[] r4 = new int[r3];
        Arrays.fill(r4, -1);
        return r4;
    }

    private int w(Object r10, int r11) {
        int r3 = l() & r11;
        int r4 = this.f36919e[r3];
        if (r4 != (-1)) goto L5;
        return 0;
    L5:
        int r5 = -1;
    L7:
        if (h(this.f36920f[r4]) == r11) goto L9;
    L16:
        int r6 = j(this.f36920f[r4]);
        if (r6 == (-1)) goto L18;
        r5 = r4;
        r4 = r6;
        goto L7
    L18:
        return 0;
    L9:
        if (Objects.a(r10, this.f36915a[r4]) == false) goto L16;
        int r12 = this.f36916b[r4];
        if (r5 != (-1)) goto L13;
        this.f36919e[r3] = j(this.f36920f[r4]);
    L14:
        p(r4);
        this.f36917c--;
        this.f36918d++;
        return r12;
    L13:
        long[] r13 = this.f36920f;
        r13[r5] = D(r13[r5], j(r13[r4]));
        goto L14
    }

    private void z(int r3) {
        int r4 = this.f36920f.length;
        if (r3 <= r4) goto L10;
        int r5 = Math.max(1, r4 >>> 1) + r4;
        if (r5 >= 0) goto L7;
        r5 = Integer.MAX_VALUE;
    L7:
        if (r5 == r4) goto L11;
        y(r5);
        return;
    L11:
        return;
    }

    void B(int r3, int r4) {
        Preconditions.r(r3, this.f36917c);
        this.f36916b[r3] = r4;
    }

    int C() {
        return this.f36917c;
    }

    public void a() {
        this.f36918d++;
        Arrays.fill(this.f36915a, 0, this.f36917c, null);
        Arrays.fill(this.f36916b, 0, this.f36917c, 0);
        Arrays.fill(this.f36919e, -1);
        Arrays.fill(this.f36920f, -1);
        this.f36917c = 0;
    }

    void d(int r3) {
        if (r3 <= this.f36920f.length) goto L6;
        y(r3);
    L6:
        if (r3 < this.f36922h) goto L9;
        A(Math.max(2, Integer.highestOneBit(r3 - 1) << 1));
        return;
    }

    int e() {
        if (this.f36917c != 0) goto L6;
        return -1;
    L6:
        return 0;
    }

    public int f(Object r3) {
        int r4 = m(r3);
        if (r4 != (-1)) goto L7;
        return 0;
    L7:
        return this.f36916b[r4];
    }

    Multiset.Entry g(int r3) {
        Preconditions.r(r3, this.f36917c);
        return new MapEntry(this, r3);
    }

    Object i(int r3) {
        Preconditions.r(r3, this.f36917c);
        return this.f36915a[r3];
    }

    int k(int r3) {
        Preconditions.r(r3, this.f36917c);
        return this.f36916b[r3];
    }

    int m(Object r6) {
        int r3 = Hashing.d(r6);
        int r4 = this.f36919e[l() & r3];
    L4:
        if (r4 == (-1)) goto L11;
        long r5 = this.f36920f[r4];
        if (h(r5) != r3) goto L10;
        if (Objects.a(r6, this.f36915a[r4]) == false) goto L10;
        return r4;
    L10:
        r4 = j(r5);
        goto L4
    L11:
        return -1;
    }

    void n(int r5, float r6) {
        boolean r3 = false;
        if (r5 < 0) goto L5;
        boolean r4 = true;
    L6:
        Preconditions.e(r4, "Initial capacity must be non-negative");
        if (r6 <= 0.0f) goto L9;
        r3 = true;
    L9:
        Preconditions.e(r3, "Illegal load factor");
        int r7 = Hashing.a(r5, r6);
        this.f36919e = r(r7);
        this.f36921g = r6;
        this.f36915a = new Object[r5];
        this.f36916b = new int[r5];
        this.f36920f = q(r5);
        this.f36922h = Math.max(1, (int) (r7 * r6));
        return;
    L5:
        r4 = false;
        goto L6
    }

    void o(int r6, Object r7, int r8, int r9) {
        this.f36920f[r6] = (((long) r9) << 32) | MuxerUtil.UNSIGNED_INT_MAX_VALUE;
        this.f36915a[r6] = r7;
        this.f36916b[r6] = r8;
    }

    void p(int r9) {
        int r3 = C() - 1;
        if (r9 >= r3) goto L13;
        Object[] r5 = this.f36915a;
        r5[r9] = r5[r3];
        int[] r6 = this.f36916b;
        r6[r9] = r6[r3];
        r5[r3] = null;
        r6[r3] = 0;
        long[] r4 = this.f36920f;
        long r7 = r4[r3];
        r4[r9] = r7;
        r4[r3] = -1;
        int r8 = h(r7) & l();
        int[] r10 = this.f36919e;
        int r11 = r10[r8];
        if (r11 != r3) goto L8;
        r10[r8] = r9;
        return;
    L8:
        long r12 = this.f36920f[r11];
        int r13 = j(r12);
        if (r13 == r3) goto L10;
        r11 = r13;
        goto L8
    L10:
        this.f36920f[r11] = D(r12, r9);
        return;
    L13:
        this.f36915a[r9] = null;
        this.f36916b[r9] = 0;
        this.f36920f[r9] = -1;
    }

    int s(int r3) {
        int r4 = r3 + 1;
        if (r4 >= this.f36917c) goto L5;
        return r4;
    L5:
        return -1;
    }

    int t(int r3, int r4) {
        return r3 - 1;
    }

    public int u(Object r12, int r13) {
        CollectPreconditions.d(r13, "count");
        long[] r3 = this.f36920f;
        Object[] r4 = this.f36915a;
        int[] r5 = this.f36916b;
        int r6 = Hashing.d(r12);
        int r7 = l() & r6;
        int r8 = this.f36917c;
        int[] r9 = this.f36919e;
        int r10 = r9[r7];
        if (r10 != (-1)) goto L5;
        r9[r7] = r8;
    L15:
        if (r8 == Integer.MAX_VALUE) goto L22;
        int r11 = r8 + 1;
        z(r11);
        o(r8, r12, r13, r6);
        this.f36917c = r11;
        if (r8 < this.f36922h) goto L19;
        A(this.f36919e.length * 2);
    L19:
        this.f36918d++;
        return 0;
    L22:
        throw new IllegalStateException("Cannot contain more than Integer.MAX_VALUE elements!");
    L5:
        long r14 = r3[r10];
        if (h(r14) == r6) goto L8;
    L11:
        int r15 = j(r14);
        if (r15 == (-1)) goto L13;
        r10 = r15;
        goto L5
    L13:
        r3[r10] = D(r14, r8);
        goto L15
    L8:
        if (Objects.a(r12, r4[r10]) == false) goto L11;
        int r16 = r5[r10];
        r5[r10] = r13;
        return r16;
    }

    public int v(Object r3) {
        return w(r3, Hashing.d(r3));
    }

    int x(int r5) {
        return w(this.f36915a[r5], h(this.f36920f[r5]));
    }

    void y(int r5) {
        this.f36915a = Arrays.copyOf(this.f36915a, r5);
        this.f36916b = Arrays.copyOf(this.f36916b, r5);
        long[] r3 = this.f36920f;
        int r4 = r3.length;
        long[] r6 = Arrays.copyOf(r3, r5);
        if (r5 <= r4) goto L5;
        Arrays.fill(r6, r4, r5, -1);
    L5:
        this.f36920f = r6;
    }

    ObjectCountHashMap(ObjectCountHashMap r4) {
        n(r4.C(), 1.0f);
        int r3 = r4.e();
    L4:
        if (r3 == (-1)) goto L6;
        u(r4.i(r3), r4.k(r3));
        r3 = r4.s(r3);
        goto L4
    }

    ObjectCountHashMap(int r3) {
        this(r3, 1.0f);
    }

    ObjectCountHashMap(int r3, float r4) {
        n(r3, r4);
    }
}
