package com.fasterxml.jackson.core.sym;

import com.fasterxml.jackson.core.util.InternCache;
import java.util.Arrays;

/* JADX INFO: loaded from: classes3.dex */
public final class CharsToNameCanonicalizer {

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    static final CharsToNameCanonicalizer f32021l = null;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    protected CharsToNameCanonicalizer f32022a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final int f32023b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    protected final boolean f32024c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    protected final boolean f32025d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    protected String[] f32026e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    protected Bucket[] f32027f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    protected int f32028g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    protected int f32029h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    protected int f32030i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    protected int f32031j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    protected boolean f32032k;

    static final class Bucket {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final String f32033a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final Bucket f32034b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private final int f32035c;

        public Bucket(String r3, Bucket r4) {
            this.f32033a = r3;
            this.f32034b = r4;
            int r5 = 1;
            if (r4 == null) goto L6;
            r5 = 1 + r4.f32035c;
        L6:
            this.f32035c = r5;
        }

        public String a(char[] r6, int r7, int r8) {
            String r3 = this.f32033a;
            Bucket r4 = this.f32034b;
        L4:
            if (r3.length() != r8) goto L13;
            int r5 = 0;
        L7:
            if (r3.charAt(r5) != r6[r7 + r5]) goto L11;
            r5 = r5 + 1;
            if (r5 < r8) goto L7;
        L11:
            if (r5 != r8) goto L13;
            return r3;
        L13:
            if (r4 == null) goto L14;
            r3 = r4.c();
            r4 = r4.b();
            goto L4
        L14:
            return null;
        }

        public Bucket b() {
            return this.f32034b;
        }

        public String c() {
            return this.f32033a;
        }

        public int d() {
            return this.f32035c;
        }
    }

    static {
        f32021l = new CharsToNameCanonicalizer();
    }

    private CharsToNameCanonicalizer() {
        this.f32025d = true;
        this.f32024c = true;
        this.f32032k = true;
        this.f32023b = 0;
        this.f32031j = 0;
        j(64);
    }

    private static int b(int r3) {
        return r3 - (r3 >> 2);
    }

    private void e() {
        String[] r3 = this.f32026e;
        int r4 = r3.length;
        String[] r5 = new String[r4];
        this.f32026e = r5;
        System.arraycopy(r3, 0, r5, 0, r4);
        Bucket[] r6 = this.f32027f;
        int r7 = r6.length;
        Bucket[] r8 = new Bucket[r7];
        this.f32027f = r8;
        System.arraycopy(r6, 0, r8, 0, r7);
    }

    public static CharsToNameCanonicalizer f() {
        long r3 = System.currentTimeMillis();
        return g((((int) r3) + ((int) (r3 >>> 32))) | 1);
    }

    protected static CharsToNameCanonicalizer g(int r3) {
        return f32021l.l(r3);
    }

    private void j(int r3) {
        this.f32026e = new String[r3];
        this.f32027f = new Bucket[r3 >> 1];
        this.f32030i = r3 - 1;
        this.f32028g = 0;
        this.f32031j = 0;
        this.f32029h = b(r3);
    }

    private CharsToNameCanonicalizer l(int r10) {
        return new CharsToNameCanonicalizer(null, true, true, this.f32026e, this.f32027f, this.f32028g, r10, this.f32031j);
    }

    private void n(CharsToNameCanonicalizer r4) {
        if (r4.r() <= 12000) goto L5;
    L17:
        monitor-enter(this);
        j(64);     // Catch: Throwable -> L22
        this.f32032k = false;     // Catch: Throwable -> L22
        monitor-exit(this);     // Catch: Throwable -> L22
        return;
    L22:
        th = move-exception;
        throw th;
    L5:
        if (r4.f32031j > 63) goto L17;
        if (r4.r() > r()) goto L10;
        return;
    L10:
        monitor-enter(this);
        this.f32026e = r4.f32026e;     // Catch: Throwable -> L14
        this.f32027f = r4.f32027f;     // Catch: Throwable -> L14
        this.f32028g = r4.f32028g;     // Catch: Throwable -> L14
        this.f32029h = r4.f32029h;     // Catch: Throwable -> L14
        this.f32030i = r4.f32030i;     // Catch: Throwable -> L14
        this.f32031j = r4.f32031j;     // Catch: Throwable -> L14
        this.f32032k = false;     // Catch: Throwable -> L14
        monitor-exit(this);     // Catch: Throwable -> L14
        return;
    L14:
        th = move-exception;
        throw th;
    }

    private void o() {
        String[] r3 = this.f32026e;
        int r4 = r3.length;
        int r5 = r4 + r4;
        int r6 = 0;
        if (r5 <= 65536) goto L6;
        this.f32028g = 0;
        Arrays.fill(r3, null);
        Arrays.fill(this.f32027f, null);
        this.f32032k = true;
        return;
    L6:
        Bucket[] r7 = this.f32027f;
        this.f32026e = new String[r5];
        this.f32027f = new Bucket[r5 >> 1];
        this.f32030i = r5 - 1;
        this.f32029h = b(r5);
        int r8 = 0;
        int r9 = 0;
        int r10 = 0;
    L7:
        if (r8 >= r4) goto L15;
        String r11 = r3[r8];
        if (r11 == null) goto L14;
        r9 = r9 + 1;
        int r12 = a(c(r11));
        String[] r13 = this.f32026e;
        if (r13[r12] != null) goto L13;
        r13[r12] = r11;
        goto L14
    L13:
        int r14 = r12 >> 1;
        Bucket r15 = new Bucket(r11, this.f32027f[r14]);
        this.f32027f[r14] = r15;
        r10 = Math.max(r10, r15.d());
    L14:
        r8 = r8 + 1;
        goto L7
    L15:
        int r16 = r4 >> 1;
    L16:
        if (r6 >= r16) goto L25;
        Bucket r17 = r7[r6];
    L18:
        if (r17 == null) goto L24;
        r9 = r9 + 1;
        String r18 = r17.c();
        int r19 = a(c(r18));
        String[] r20 = this.f32026e;
        if (r20[r19] != null) goto L22;
        r20[r19] = r18;
    L23:
        r17 = r17.b();
        goto L18
    L22:
        int r21 = r19 >> 1;
        Bucket r22 = new Bucket(r18, this.f32027f[r21]);
        this.f32027f[r21] = r22;
        r10 = Math.max(r10, r22.d());
        goto L23
    L24:
        r6 = r6 + 1;
        goto L16
    L25:
        this.f32031j = r10;
        if (r9 != this.f32028g) goto L29;
        return;
    L29:
        throw new Error("Internal error on SymbolTable.rehash(): had " + this.f32028g + " entries; now have " + r9 + ".");
    }

    public int a(int r3) {
        return (r3 + (r3 >>> 15)) & this.f32030i;
    }

    public int c(String r5) {
        int r3 = r5.length();
        int r4 = this.f32023b;
        int r6 = 0;
    L3:
        if (r6 >= r3) goto L5;
        r4 = (r4 * 33) + r5.charAt(r6);
        r6 = r6 + 1;
        goto L3
    L5:
        if (r4 != 0) goto L8;
        return 1;
    L8:
        return r4;
    }

    public int d(char[] r3, int r4, int r5) {
        int r6 = this.f32023b;
        int r7 = 0;
    L3:
        if (r7 >= r5) goto L5;
        r6 = (r6 * 33) + r3[r7];
        r7 = r7 + 1;
        goto L3
    L5:
        if (r6 != 0) goto L8;
        return 1;
    L8:
        return r6;
    }

    public String h(char[] r6, int r7, int r8, int r9) {
        if (r8 >= 1) goto L7;
        return "";
    L7:
        if (this.f32025d == false) goto L9;
        int r10 = a(r9);
        String r3 = this.f32026e[r10];
        if (r3 == null) goto L28;
        if (r3.length() != r8) goto L22;
        int r4 = 0;
    L16:
        if (r3.charAt(r4) != r6[r7 + r4]) goto L20;
        r4 = r4 + 1;
        if (r4 < r8) goto L16;
    L20:
        if (r4 != r8) goto L22;
        return r3;
    L22:
        Bucket r5 = this.f32027f[r10 >> 1];
        if (r5 == null) goto L28;
        String r11 = r5.a(r6, r7, r8);
        if (r11 == null) goto L28;
        return r11;
    L28:
        if (this.f32032k == true) goto L31;
        e();
        this.f32032k = true;
    L33:
        String r12 = new String(r6, r7, r8);
        if (this.f32024c == false) goto L36;
        r12 = InternCache.f32078a.b(r12);
    L36:
        this.f32028g++;
        String[] r13 = this.f32026e;
        if (r13[r10] != null) goto L40;
        r13[r10] = r12;
        return r12;
    L40:
        int r14 = r10 >> 1;
        Bucket r15 = new Bucket(r12, this.f32027f[r14]);
        this.f32027f[r14] = r15;
        int r16 = Math.max(r15.d(), this.f32031j);
        this.f32031j = r16;
        if (r16 <= 255) goto L43;
        q(255);
    L43:
        return r12;
    L31:
        if (this.f32028g < this.f32029h) goto L33;
        o();
        r10 = a(d(r6, r7, r8));
        goto L33
    L9:
        return new String(r6, r7, r8);
    }

    public int i() {
        return this.f32023b;
    }

    public CharsToNameCanonicalizer k(boolean r10, boolean r11) {
        monitor-enter(this);
        String[] r4 = this.f32026e;     // Catch: Throwable -> L7
        Bucket[] r5 = this.f32027f;     // Catch: Throwable -> L7
        int r6 = this.f32028g;     // Catch: Throwable -> L7
        int r7 = this.f32023b;     // Catch: Throwable -> L7
        int r8 = this.f32031j;     // Catch: Throwable -> L7
        monitor-exit(this);     // Catch: Throwable -> L7
        return new CharsToNameCanonicalizer(this, r10, r11, r4, r5, r6, r7, r8);
    L7:
        th = th;
    L16:
        throw th;
    L12:
        th = th;
        goto L16
    }

    public boolean m() {
        return this.f32032k;
    }

    public void p() {
        if (m() == false) goto L10;
        CharsToNameCanonicalizer r3 = this.f32022a;
        if (r3 == null) goto L9;
        r3.n(this);
        this.f32032k = false;
        return;
    L9:
        return;
    }

    protected void q(int r4) {
        throw new IllegalStateException("Longest collision chain in symbol table (of size " + this.f32028g + ") now exceeds maximum, " + r4 + " -- suspect a DoS attack based on hash collisions");
    }

    public int r() {
        return this.f32028g;
    }

    private CharsToNameCanonicalizer(CharsToNameCanonicalizer r3, boolean r4, boolean r5, String[] r6, Bucket[] r7, int r8, int r9, int r10) {
        this.f32022a = r3;
        this.f32025d = r4;
        this.f32024c = r5;
        this.f32026e = r6;
        this.f32027f = r7;
        this.f32028g = r8;
        this.f32023b = r9;
        int r11 = r6.length;
        this.f32029h = b(r11);
        this.f32030i = r11 - 1;
        this.f32031j = r10;
        this.f32032k = false;
    }
}
