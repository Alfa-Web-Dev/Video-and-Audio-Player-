package com.google.api.client.http;

import com.google.api.client.util.IOUtils;
import com.google.api.client.util.LoggingStreamingContent;
import com.google.api.client.util.ObjectParser;
import com.google.api.client.util.Preconditions;
import com.google.api.client.util.Sleeper;
import com.google.api.client.util.StreamingContent;
import com.google.api.client.util.StringUtils;
import cz.msebera.android.httpclient.message.TokenParser;
import java.io.IOException;
import java.io.InputStream;
import java.util.concurrent.Callable;
import java.util.logging.Level;
import java.util.logging.Logger;

/* JADX INFO: loaded from: classes4.dex */
public final class HttpRequest {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private HttpExecuteInterceptor f35205a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private HttpHeaders f35206b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private HttpHeaders f35207c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private int f35208d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private int f35209e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private boolean f35210f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private boolean f35211g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private HttpContent f35212h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private final HttpTransport f35213i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private String f35214j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private GenericUrl f35215k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private int f35216l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private int f35217m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private HttpUnsuccessfulResponseHandler f35218n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private HttpIOExceptionHandler f35219o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private HttpResponseInterceptor f35220p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private ObjectParser f35221q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private HttpEncoding f35222r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private BackOffPolicy f35223s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    private boolean f35224t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private boolean f35225u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private boolean f35226v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    private boolean f35227w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    private Sleeper f35228x;

    /* JADX INFO: renamed from: com.google.api.client.http.HttpRequest$1, reason: invalid class name */
    class AnonymousClass1 implements Callable<HttpResponse> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ HttpRequest f35229a;

        public HttpResponse a() {
            return this.f35229a.a();
        }

        @Override // java.util.concurrent.Callable
        public /* bridge */ /* synthetic */ HttpResponse call() {
            return a();
        }
    }

    HttpRequest(HttpTransport r3, String r4) {
        this.f35206b = new HttpHeaders();
        this.f35207c = new HttpHeaders();
        this.f35208d = 10;
        this.f35209e = 16384;
        this.f35210f = true;
        this.f35211g = true;
        this.f35216l = 20000;
        this.f35217m = 20000;
        this.f35224t = true;
        this.f35225u = true;
        this.f35226v = false;
        this.f35228x = Sleeper.f35606a;
        this.f35213i = r3;
        w(r4);
    }

    public HttpRequest A(GenericUrl r3) {
        this.f35215k = (GenericUrl) Preconditions.d(r3);
        return this;
    }

    public HttpResponse a() {
        int r3 = 1;
        if (this.f35208d < 0) goto L5;
        boolean r4 = true;
    L6:
        Preconditions.a(r4);
        int r5 = this.f35208d;
        BackOffPolicy r6 = this.f35223s;
        if (r6 == null) goto L9;
        r6.reset();
    L9:
        Preconditions.d(this.f35214j);
        Preconditions.d(this.f35215k);
        int r7 = r5;
        HttpResponse r8 = null;
    L10:
        if (r8 == null) goto L12;
        r8.k();
    L12:
        HttpExecuteInterceptor r9 = this.f35205a;
        if (r9 == null) goto L15;
        r9.a(this);
    L15:
        String r10 = this.f35215k.f();
        LowLevelHttpRequest r11 = this.f35213i.b(this.f35214j, r10);
        Logger r12 = HttpTransport.f35252a;
        if (this.f35210f == true) goto L18;
    L20:
        int r13 = 0;
    L21:
        if (r13 == 0) goto L28;
        StringBuilder r14 = new StringBuilder();
        r14.append("-------------- REQUEST  --------------");
        String r15 = StringUtils.f35607a;
        r14.append(r15);
        r14.append(this.f35214j);
        r14.append(TokenParser.SP);
        r14.append(r10);
        r14.append(r15);
        if (this.f35211g == false) goto L27;
        StringBuilder r16 = new StringBuilder("curl -v --compressed");
        if (this.f35214j.equals("GET") == true) goto L29;
        r16.append(" -X ");
        r16.append(this.f35214j);
    L29:
        String r17 = this.f35206b.r();
        if (this.f35227w == false) goto L32;
    L35:
        HttpHeaders.u(this.f35206b, r14, r16, r12, r11);
        if (this.f35227w == true) goto L38;
        this.f35206b.P(r17);
    L38:
        HttpContent r18 = this.f35212h;
        if (r18 != null) goto L41;
    L44:
        int r19 = r3;
    L46:
        if (r18 == null) goto L86;
        String r20 = this.f35212h.getType();
        if (r13 == 0) goto L50;
        long r110 = -1;
        StreamingContent r111 = new LoggingStreamingContent(r18, r12, Level.CONFIG, this.f35209e);
    L51:
        HttpEncoding r21 = this.f35222r;
        if (r21 != null) goto L54;
        long r112 = this.f35212h.getLength();
        String r22 = null;
        StreamingContent r113 = r111;
    L59:
        if (r13 != 0) goto L61;
        int r23 = r7;
        r13 = r13;
        r19 = r19;
    L83:
        if (r16 == null) goto L85;
        r16.append(" -d '@-'");
    L85:
        r11.i(r20);
        r11.g(r22);
        r11.h(r112);
        r11.j(r113);
        StreamingContent r114 = r113;
    L87:
        if (r13 == 0) goto L94;
        r12.config(r14.toString());
        if (r16 == null) goto L94;
        r16.append(" -- '");
        r16.append(r10.replaceAll("'", "'\"'\"'"));
        r16.append("'");
        if (r114 == null) goto L93;
        r16.append(" << $$$");
    L93:
        r12.config(r16.toString());
    L94:
        if (r19 == 0) goto L97;
        if (r23 <= 0) goto L97;
        boolean r24 = true;
    L98:
        r11.k(this.f35216l, this.f35217m);
        LowLevelHttpResponse r25 = r11.b();     // Catch: IOException -> L106
        HttpResponse r26 = new HttpResponse(this, r25);     // Catch: Throwable -> L102
        e = null;
    L118:
        if (r26 != null) goto L173;
    L147:
        if (r26 != null) goto L149;
        boolean r27 = true;
    L150:
        boolean r28 = r24 & r27;
    L151:
        r7 = r23 - 1;
        if (r28 == false) goto L153;
        r8 = r26;
        r3 = 1;
        goto L10
    L153:
        if (r26 == null) goto L168;
        HttpResponseInterceptor r29 = this.f35220p;
        if (r29 == null) goto L158;
        r29.a(r26);
    L158:
        if (this.f35225u == true) goto L160;
    L167:
        return r26;
    L160:
        if (r26.l() == true) goto L167;
    L164:
        th = move-exception;
        r26.a();
        throw th;
    L163:
        throw new HttpResponseException(r26);     // Catch: Throwable -> L164
    L168:
        throw e;
    L149:
        r27 = false;
        goto L150
    L173:
        if (r26.l() == true) goto L147;
        HttpUnsuccessfulResponseHandler r30 = this.f35218n;     // Catch: Throwable -> L124
        if (r30 == null) goto L126;
        boolean r31 = r30.c(this, r26, r24);     // Catch: Throwable -> L124
    L127:
        if (r31 == false) goto L129;
    L141:
        r28 = r24 & r31;
        if (r28 == false) goto L151;
        r26.k();     // Catch: Throwable -> L124
        goto L151
    L129:
        if (p(r26.h(), r26.f()) == false) goto L131;
    L130:
        r31 = true;
        goto L141
    L131:
        if (r24 == false) goto L141;
        BackOffPolicy r32 = this.f35223s;     // Catch: Throwable -> L124
        if (r32 == null) goto L141;
        if (r32.b(r26.h()) == false) goto L141;
        long r33 = this.f35223s.a();     // Catch: Throwable -> L124
        if (r33 == r110) goto L141;
        this.f35228x.sleep(r33);     // Catch: Throwable -> L124 InterruptedException -> L170
        goto L130
    L126:
        r31 = false;
    L124:
        th = move-exception;
        r26.a();
        throw th;
    L102:
        th = move-exception;
        InputStream r34 = r25.b();     // Catch: IOException -> L106
        if (r34 == null) goto L108;
        r34.close();     // Catch: IOException -> L106
    L108:
        throw th;     // Catch: IOException -> L106
    L106:
        e = e;
        if (this.f35226v == true) goto L117;
        HttpIOExceptionHandler r35 = this.f35219o;
        if (r35 == null) goto L116;
        if (r35.a(this, r24) == true) goto L117;
    L116:
        throw e;
    L117:
        r12.log(Level.WARNING, "exception thrown while executing request", e);
        r26 = null;
    L97:
        r24 = false;
        goto L98
    L61:
        if (r20 == null) goto L70;
        r23 = r7;
        if (r20.length() == 0) goto L65;
        String r36 = "Content-Type: ".concat(r20);
    L66:
        r14.append(r36);
        r14.append(StringUtils.f35607a);
        if (r16 == null) goto L71;
        String r37 = String.valueOf(r36);
        StringBuilder r38 = new StringBuilder(r37.length() + 6);
        r38.append(" -H '");
        r38.append(r37);
        r38.append("'");
        r16.append(r38.toString());
    L71:
        if (r22 == null) goto L80;
        if (r22.length() == 0) goto L75;
        String r39 = "Content-Encoding: ".concat(r22);
    L76:
        r14.append(r39);
        r14.append(StringUtils.f35607a);
        if (r16 == null) goto L80;
        String r40 = String.valueOf(r39);
        StringBuilder r41 = new StringBuilder(r40.length() + 6);
        r41.append(" -H '");
        r41.append(r40);
        r41.append("'");
        r16.append(r41.toString());
        goto L80
    L75:
        r39 = new String("Content-Encoding: ");
    L80:
        if (r112 < 0) goto L83;
        StringBuilder r42 = new StringBuilder(36);
        r42.append("Content-Length: ");
        r42.append(r112);
        r14.append(r42.toString());
        r14.append(StringUtils.f35607a);
        goto L83
    L65:
        r36 = new String("Content-Type: ");
        goto L66
    L70:
        r23 = r7;
        r13 = r13;
        goto L71
    L54:
        r22 = r21.getName();
        HttpEncodingStreamingContent r43 = new HttpEncodingStreamingContent(r111, this.f35222r);
        if (r19 == 0) goto L57;
        r112 = IOUtils.a(r43);
    L58:
        r113 = r43;
        goto L59
    L57:
        r112 = r110;
        goto L58
    L50:
        r110 = -1;
        r111 = r18;
        goto L51
    L86:
        r23 = r7;
        r13 = r13;
        r19 = r19;
        r110 = -1;
        r114 = r18;
        goto L87
    L41:
        if (r18.a() == true) goto L44;
        r19 = 0;
        goto L46
    L32:
        if (r17 != null) goto L34;
        this.f35206b.P("Google-HTTP-Java-Client/1.23.0 (gzip)");
        goto L35
    L34:
        HttpHeaders r115 = this.f35206b;
        StringBuilder r116 = new StringBuilder((r17.length() + r3) + "Google-HTTP-Java-Client/1.23.0 (gzip)".length());
        r116.append(r17);
        r116.append(" ");
        r116.append("Google-HTTP-Java-Client/1.23.0 (gzip)");
        r115.P(r116.toString());
    L27:
        r16 = null;
        goto L29
    L28:
        r14 = null;
        goto L27
    L18:
        if (r12.isLoggable(Level.CONFIG) == false) goto L20;
        r13 = r3;
        goto L21
    L5:
        r4 = false;
        goto L6
    }

    public HttpContent b() {
        return this.f35212h;
    }

    public int c() {
        return this.f35209e;
    }

    public boolean d() {
        return this.f35224t;
    }

    public HttpHeaders e() {
        return this.f35206b;
    }

    public HttpIOExceptionHandler f() {
        return this.f35219o;
    }

    public HttpExecuteInterceptor g() {
        return this.f35205a;
    }

    public final ObjectParser h() {
        return this.f35221q;
    }

    public String i() {
        return this.f35214j;
    }

    public HttpHeaders j() {
        return this.f35207c;
    }

    public HttpResponseInterceptor k() {
        return this.f35220p;
    }

    public boolean l() {
        return this.f35225u;
    }

    public HttpTransport m() {
        return this.f35213i;
    }

    public HttpUnsuccessfulResponseHandler n() {
        return this.f35218n;
    }

    public GenericUrl o() {
        return this.f35215k;
    }

    public boolean p(int r3, HttpHeaders r4) {
        String r5 = r4.getLocation();
        if (d() == true) goto L5;
        return false;
    L5:
        if (HttpStatusCodes.a(r3) == false) goto L14;
        if (r5 == null) goto L15;
        A(new GenericUrl(this.f35215k.A(r5)));
        if (r3 != 303) goto L10;
        w("GET");
        r(null);
    L10:
        this.f35206b.z(null);
        this.f35206b.G(null);
        this.f35206b.L(null);
        this.f35206b.K(null);
        this.f35206b.N(null);
        this.f35206b.M(null);
        return true;
    L15:
        return false;
    L14:
        return false;
    }

    public boolean q() {
        return this.f35210f;
    }

    public HttpRequest r(HttpContent r3) {
        this.f35212h = r3;
        return this;
    }

    public HttpRequest s(HttpEncoding r3) {
        this.f35222r = r3;
        return this;
    }

    public HttpRequest t(HttpIOExceptionHandler r3) {
        this.f35219o = r3;
        return this;
    }

    public HttpRequest u(HttpExecuteInterceptor r3) {
        this.f35205a = r3;
        return this;
    }

    public HttpRequest v(ObjectParser r3) {
        this.f35221q = r3;
        return this;
    }

    public HttpRequest w(String r3) {
        if (r3 != null) goto L4;
    L7:
        boolean r4 = true;
    L8:
        Preconditions.a(r4);
        this.f35214j = r3;
        return this;
    L4:
        if (HttpMediaType.i(r3) == true) goto L7;
        r4 = false;
        goto L8
    }

    public HttpRequest x(HttpResponseInterceptor r3) {
        this.f35220p = r3;
        return this;
    }

    public HttpRequest y(boolean r3) {
        this.f35225u = r3;
        return this;
    }

    public HttpRequest z(HttpUnsuccessfulResponseHandler r3) {
        this.f35218n = r3;
        return this;
    }
}
