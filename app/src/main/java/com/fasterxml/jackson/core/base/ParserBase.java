package com.fasterxml.jackson.core.base;

import com.fasterxml.jackson.core.JsonLocation;
import com.fasterxml.jackson.core.JsonToken;
import com.fasterxml.jackson.core.io.IOContext;
import com.fasterxml.jackson.core.io.NumberInput;
import com.fasterxml.jackson.core.json.JsonReadContext;
import com.fasterxml.jackson.core.util.ByteArrayBuilder;
import com.fasterxml.jackson.core.util.TextBuffer;
import java.math.BigDecimal;
import java.math.BigInteger;

/* JADX INFO: loaded from: classes3.dex */
public abstract class ParserBase extends ParserMinimalBase {
    static final BigInteger D = null;
    static final BigInteger E = null;
    static final BigInteger F = null;
    static final BigInteger G = null;
    static final BigDecimal H = null;
    static final BigDecimal I = null;
    static final BigDecimal J = null;
    static final BigDecimal K = null;
    protected int A;
    protected int B;
    protected int C;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    protected final IOContext f31850c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    protected boolean f31851d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    protected int f31852e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    protected int f31853f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    protected long f31854g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    protected int f31855h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    protected int f31856i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    protected long f31857j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    protected int f31858k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    protected int f31859l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    protected JsonReadContext f31860m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    protected JsonToken f31861n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    protected final TextBuffer f31862o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    protected char[] f31863p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    protected boolean f31864q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    protected ByteArrayBuilder f31865r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    protected byte[] f31866s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    protected int f31867t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    protected int f31868u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    protected long f31869v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    protected double f31870w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    protected BigInteger f31871x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    protected BigDecimal f31872y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    protected boolean f31873z;

    static {
        BigInteger r3 = BigInteger.valueOf(-2147483648L);
        D = r3;
        BigInteger r4 = BigInteger.valueOf(2147483647L);
        E = r4;
        BigInteger r5 = BigInteger.valueOf(Long.MIN_VALUE);
        F = r5;
        BigInteger r6 = BigInteger.valueOf(Long.MAX_VALUE);
        G = r6;
        H = new BigDecimal(r5);
        I = new BigDecimal(r6);
        J = new BigDecimal(r3);
        K = new BigDecimal(r4);
    }

    protected ParserBase(IOContext r5, int r6) {
        this.f31852e = 0;
        this.f31853f = 0;
        this.f31854g = 0;
        this.f31855h = 1;
        this.f31856i = 0;
        this.f31857j = 0;
        this.f31858k = 1;
        this.f31859l = 0;
        this.f31863p = null;
        this.f31864q = false;
        this.f31865r = null;
        this.f31867t = 0;
        this.f31797a = r6;
        this.f31850c = r5;
        this.f31862o = r5.e();
        this.f31860m = JsonReadContext.i();
    }

    private void E0(int r3) {
        if (r3 != 16) goto L8;
        this.f31872y = this.f31862o.h();     // Catch: NumberFormatException -> L6
        this.f31867t = 16;     // Catch: NumberFormatException -> L6
        return;
    L8:
        this.f31870w = this.f31862o.i();     // Catch: NumberFormatException -> L6
        this.f31867t = 8;     // Catch: NumberFormatException -> L6
        return;
    L6:
        e = move-exception;
        B0("Malformed numeric value '" + this.f31862o.j() + "'", e);
    }

    private void F0(int r3, char[] r4, int r5, int r6) {
        String r7 = this.f31862o.j();
    L7:
        e = move-exception;
        B0("Malformed numeric value '" + r7 + "'", e);
        return;
    L4:
        if (NumberInput.a(r4, r5, r6, this.f31873z) == false) goto L9;
        this.f31869v = Long.parseLong(r7);     // Catch: NumberFormatException -> L7
        this.f31867t = 2;     // Catch: NumberFormatException -> L7
        return;
    L9:
        this.f31871x = new BigInteger(r7);     // Catch: NumberFormatException -> L7
        this.f31867t = 4;     // Catch: NumberFormatException -> L7
    }

    protected abstract void C0();

    protected void D0(int r6) {
        JsonToken r3 = this.f31874b;
        if (r3 != JsonToken.f31827l) goto L35;
        char[] r4 = this.f31862o.r();
        int r5 = this.f31862o.s();
        int r7 = this.A;
        if (this.f31873z == false) goto L8;
        r5 = r5 + 1;
    L8:
        if (r7 > 9) goto L15;
        int r8 = NumberInput.c(r4, r5, r7);
        if (this.f31873z == false) goto L12;
        r8 = -r8;
    L12:
        this.f31868u = r8;
        this.f31867t = 1;
        return;
    L15:
        if (r7 > 18) goto L32;
        long r9 = NumberInput.d(r4, r5, r7);
        boolean r10 = this.f31873z;
        if (r10 == false) goto L20;
        r9 = -r9;
    L20:
        if (r7 != 10) goto L30;
        if (r10 == false) goto L27;
        if (r9 < (-2147483648L)) goto L30;
        this.f31868u = (int) r9;
        this.f31867t = 1;
        return;
    L27:
        if (r9 > 2147483647L) goto L30;
        this.f31868u = (int) r9;
        this.f31867t = 1;
        return;
    L30:
        this.f31869v = r9;
        this.f31867t = 2;
        return;
    L32:
        F0(r6, r4, r5, r7);
        return;
    L35:
        if (r3 != JsonToken.f31828m) goto L38;
        E0(r6);
        return;
    L38:
        U("Current token (" + this.f31874b + ") not numeric, can not use numeric value accessors");
    }

    protected void K0() {
        this.f31862o.t();
        char[] r3 = this.f31863p;
        if (r3 == null) goto L6;
        this.f31863p = null;
        this.f31850c.j(r3);
        return;
    }

    @Override // com.fasterxml.jackson.core.base.ParserMinimalBase
    protected void M() {
        if (this.f31860m.f() == true) goto L6;
        X(": expected close marker for " + this.f31860m.c() + " (from " + this.f31860m.m(this.f31850c.g()) + ")");
        return;
    }

    protected void M0(int r4, char r5) {
        U("Unexpected close marker '" + ((char) r4) + "': expected '" + r5 + "' (for " + this.f31860m.c() + " starting at " + ("" + this.f31860m.m(this.f31850c.g())) + ")");
    }

    protected void O0() {
        int r3 = this.f31867t;
        if ((r3 & 8) == 0) goto L6;
        this.f31872y = new BigDecimal(B());
    L15:
        this.f31867t |= 16;
        return;
    L6:
        if ((r3 & 4) == 0) goto L9;
        this.f31872y = new BigDecimal(this.f31871x);
        goto L15
    L9:
        if ((r3 & 2) == 0) goto L12;
        this.f31872y = BigDecimal.valueOf(this.f31869v);
        goto L15
    L12:
        if ((r3 & 1) == 0) goto L14;
        this.f31872y = BigDecimal.valueOf(this.f31868u);
        goto L15
    L14:
        i0();
        goto L15
    }

    protected void P0() {
        int r3 = this.f31867t;
        if ((r3 & 16) == 0) goto L6;
        this.f31871x = this.f31872y.toBigInteger();
    L15:
        this.f31867t |= 4;
        return;
    L6:
        if ((r3 & 2) == 0) goto L9;
        this.f31871x = BigInteger.valueOf(this.f31869v);
        goto L15
    L9:
        if ((r3 & 1) == 0) goto L12;
        this.f31871x = BigInteger.valueOf(this.f31868u);
        goto L15
    L12:
        if ((r3 & 8) == 0) goto L14;
        this.f31871x = BigDecimal.valueOf(this.f31870w).toBigInteger();
        goto L15
    L14:
        i0();
        goto L15
    }

    protected void R0() {
        int r3 = this.f31867t;
        if ((r3 & 16) == 0) goto L6;
        this.f31870w = this.f31872y.doubleValue();
    L15:
        this.f31867t |= 8;
        return;
    L6:
        if ((r3 & 4) == 0) goto L9;
        this.f31870w = this.f31871x.doubleValue();
        goto L15
    L9:
        if ((r3 & 2) == 0) goto L12;
        this.f31870w = this.f31869v;
        goto L15
    L12:
        if ((r3 & 1) == 0) goto L14;
        this.f31870w = this.f31868u;
        goto L15
    L14:
        i0();
        goto L15
    }

    protected void U0() {
        int r3 = this.f31867t;
        if ((r3 & 2) == 0) goto L9;
        long r4 = this.f31869v;
        int r5 = (int) r4;
        if (r5 == r4) goto L7;
        U("Numeric value (" + B() + ") out of range of int");
    L7:
        this.f31868u = r5;
    L33:
        this.f31867t |= 1;
        return;
    L9:
        if ((r3 & 4) == 0) goto L17;
        if (D.compareTo(this.f31871x) <= 0) goto L13;
    L14:
        c1();
    L15:
        this.f31868u = this.f31871x.intValue();
        goto L33
    L13:
        if (E.compareTo(this.f31871x) >= 0) goto L15;
    L17:
        if ((r3 & 8) == 0) goto L25;
        double r6 = this.f31870w;
        if (r6 >= (-2.147483648E9d)) goto L21;
    L22:
        c1();
    L23:
        this.f31868u = (int) this.f31870w;
        goto L33
    L21:
        if (r6 <= 2.147483647E9d) goto L23;
    L25:
        if ((r3 & 16) != 0) goto L27;
        i0();
        goto L33
    L27:
        if (J.compareTo(this.f31872y) <= 0) goto L29;
    L30:
        c1();
    L31:
        this.f31868u = this.f31872y.intValue();
        goto L33
    L29:
        if (K.compareTo(this.f31872y) >= 0) goto L31;
        goto L30
    }

    protected void Y0() {
        int r3 = this.f31867t;
        if ((r3 & 1) == 0) goto L6;
        this.f31869v = this.f31868u;
    L30:
        this.f31867t |= 2;
        return;
    L6:
        if ((r3 & 4) == 0) goto L14;
        if (F.compareTo(this.f31871x) <= 0) goto L10;
    L11:
        d1();
    L12:
        this.f31869v = this.f31871x.longValue();
        goto L30
    L10:
        if (G.compareTo(this.f31871x) >= 0) goto L12;
    L14:
        if ((r3 & 8) == 0) goto L22;
        double r4 = this.f31870w;
        if (r4 >= (-9.223372036854776E18d)) goto L18;
    L19:
        d1();
    L20:
        this.f31869v = (long) this.f31870w;
        goto L30
    L18:
        if (r4 <= 9.223372036854776E18d) goto L20;
    L22:
        if ((r3 & 16) != 0) goto L24;
        i0();
        goto L30
    L24:
        if (H.compareTo(this.f31872y) <= 0) goto L26;
    L27:
        d1();
    L28:
        this.f31869v = this.f31872y.longValue();
        goto L30
    L26:
        if (I.compareTo(this.f31872y) >= 0) goto L28;
        goto L27
    }

    protected abstract boolean Z0();

    protected final void a1() {
        if (Z0() == true) goto L6;
        V();
        return;
    }

    protected void b1(String r3) {
        U("Invalid numeric value: " + r3);
    }

    protected void c1() {
        U("Numeric value (" + B() + ") out of range of int (-2147483648 - 2147483647)");
    }

    @Override // com.fasterxml.jackson.core.JsonParser, java.io.Closeable, java.lang.AutoCloseable
    public void close() {
        if (this.f31851d == true) goto L11;
        this.f31851d = true;
        C0();     // Catch: Throwable -> L8
        K0();
        return;
    L8:
        th = move-exception;
        K0();
        throw th;
    }

    @Override // com.fasterxml.jackson.core.JsonParser
    public BigInteger d() {
        int r3 = this.f31867t;
        if ((r3 & 4) != 0) goto L11;
        if (r3 != 0) goto L8;
        D0(4);
    L8:
        if ((this.f31867t & 4) != 0) goto L11;
        P0();
    L11:
        return this.f31871x;
    }

    protected void d1() {
        U("Numeric value (" + B() + ") out of range of long (-9223372036854775808 - 9223372036854775807)");
    }

    protected void e1(int r3, String r4) {
        String r5 = "Unexpected character (" + ParserMinimalBase.K(r3) + ") in numeric value";
        if (r4 == null) goto L5;
        r5 = r5 + ": " + r4;
    L5:
        U(r5);
    }

    protected final JsonToken f1(boolean r3, int r4, int r5, int r6) {
        if (r5 >= 1) goto L8;
        if (r6 >= 1) goto L8;
        return i1(r3, r4);
    L8:
        return h1(r3, r4, r5, r6);
    }

    protected final JsonToken g1(String r3, double r4) {
        this.f31862o.x(r3);
        this.f31870w = r4;
        this.f31867t = 8;
        return JsonToken.f31828m;
    }

    protected final JsonToken h1(boolean r3, int r4, int r5, int r6) {
        this.f31873z = r3;
        this.A = r4;
        this.B = r5;
        this.C = r6;
        this.f31867t = 0;
        return JsonToken.f31828m;
    }

    protected final JsonToken i1(boolean r3, int r4) {
        this.f31873z = r3;
        this.A = r4;
        this.B = 0;
        this.C = 0;
        this.f31867t = 0;
        return JsonToken.f31827l;
    }

    @Override // com.fasterxml.jackson.core.JsonParser
    public JsonLocation k() {
        int r6 = (this.f31852e - this.f31856i) + 1;
        return new JsonLocation(this.f31850c.g(), (this.f31854g + ((long) this.f31852e)) - 1, this.f31855h, r6);
    }

    @Override // com.fasterxml.jackson.core.JsonParser
    public String l() {
        JsonToken r3 = this.f31874b;
        if (r3 == JsonToken.f31820e) goto L10;
        if (r3 == JsonToken.f31822g) goto L10;
        return this.f31860m.k();
    L10:
        return this.f31860m.l().k();
    }

    @Override // com.fasterxml.jackson.core.JsonParser
    public BigDecimal n() {
        int r3 = this.f31867t;
        if ((r3 & 16) != 0) goto L11;
        if (r3 != 0) goto L8;
        D0(16);
    L8:
        if ((this.f31867t & 16) != 0) goto L11;
        O0();
    L11:
        return this.f31872y;
    }

    @Override // com.fasterxml.jackson.core.JsonParser
    public double p() {
        int r3 = this.f31867t;
        if ((r3 & 8) != 0) goto L11;
        if (r3 != 0) goto L8;
        D0(8);
    L8:
        if ((this.f31867t & 8) != 0) goto L11;
        R0();
    L11:
        return this.f31870w;
    }

    @Override // com.fasterxml.jackson.core.JsonParser
    public float q() {
        return (float) p();
    }

    @Override // com.fasterxml.jackson.core.JsonParser
    public int r() {
        int r3 = this.f31867t;
        if ((r3 & 1) != 0) goto L11;
        if (r3 != 0) goto L8;
        D0(1);
    L8:
        if ((this.f31867t & 1) != 0) goto L11;
        U0();
    L11:
        return this.f31868u;
    }

    @Override // com.fasterxml.jackson.core.JsonParser
    public long t() {
        int r3 = this.f31867t;
        if ((r3 & 2) != 0) goto L11;
        if (r3 != 0) goto L8;
        D0(2);
    L8:
        if ((this.f31867t & 2) != 0) goto L11;
        Y0();
    L11:
        return this.f31869v;
    }
}
