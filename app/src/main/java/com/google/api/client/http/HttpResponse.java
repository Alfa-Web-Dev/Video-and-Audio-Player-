package com.google.api.client.http;

import com.google.api.client.util.Charsets;
import com.google.api.client.util.IOUtils;
import com.google.api.client.util.LoggingInputStream;
import com.google.api.client.util.StringUtils;
import com.loopj.android.http.AsyncHttpClient;
import cz.msebera.android.httpclient.message.TokenParser;
import java.io.ByteArrayOutputStream;
import java.io.EOFException;
import java.io.InputStream;
import java.io.OutputStream;
import java.nio.charset.Charset;
import java.util.logging.Level;
import java.util.logging.Logger;
import java.util.zip.GZIPInputStream;

/* JADX INFO: loaded from: classes4.dex */
public final class HttpResponse {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private InputStream f35232a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final String f35233b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final String f35234c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final HttpMediaType f35235d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    LowLevelHttpResponse f35236e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final int f35237f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final String f35238g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final HttpRequest f35239h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private int f35240i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private boolean f35241j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private boolean f35242k;

    HttpResponse(HttpRequest r9, LowLevelHttpResponse r10) {
        this.f35239h = r9;
        this.f35240i = r9.c();
        this.f35241j = r9.q();
        this.f35236e = r10;
        this.f35233b = r10.c();
        int r3 = r10.i();
        boolean r4 = false;
        if (r3 >= 0) goto L5;
        r3 = 0;
    L5:
        this.f35237f = r3;
        String r5 = r10.h();
        this.f35238g = r5;
        Logger r6 = HttpTransport.f35252a;
        if (this.f35241j == true) goto L8;
    L10:
        HttpMediaType r7 = null;
        if (r4 == false) goto L19;
        StringBuilder r8 = new StringBuilder();
        r8.append("-------------- RESPONSE --------------");
        String r11 = StringUtils.f35607a;
        r8.append(r11);
        String r12 = r10.j();
        if (r12 == null) goto L15;
        r8.append(r12);
    L18:
        r8.append(r11);
    L20:
        HttpHeaders r13 = r9.j();
        if (r4 == false) goto L23;
        StringBuilder r14 = r8;
    L24:
        r13.f(r10, r14);
        String r15 = r10.d();
        if (r15 != null) goto L27;
        r15 = r9.j().n();
    L27:
        this.f35234c = r15;
        if (r15 == null) goto L31;
        r7 = new HttpMediaType(r15);
    L31:
        this.f35235d = r7;
        if (r4 == false) goto L35;
        r6.config(r8.toString());
        return;
    L35:
        return;
    L23:
        r14 = null;
        goto L24
    L15:
        r8.append(r3);
        if (r5 == null) goto L18;
        r8.append(TokenParser.SP);
        r8.append(r5);
        goto L18
    L19:
        r8 = null;
        goto L20
    L8:
        if (r6.isLoggable(Level.CONFIG) == false) goto L10;
        r4 = true;
        goto L10
    }

    private boolean j() {
        int r3 = h();
        if (g().i().equals("HEAD") == false) goto L5;
    L12:
        k();
        return false;
    L5:
        if ((r3 / 100) == 1) goto L12;
        if (r3 == 204) goto L12;
        if (r3 == 304) goto L12;
        return true;
    }

    public void a() {
        k();
        this.f35236e.a();
    }

    public void b(OutputStream r3) {
        IOUtils.b(c(), r3);
    }

    public InputStream c() {
        if (this.f35242k == true) goto L25;
        InputStream r3 = this.f35236e.b();
        if (r3 != null) goto L26;
    L23:
        this.f35242k = true;
        goto L25
    L26:
        String r4 = this.f35233b;     // Catch: Throwable -> L11 EOFException -> L22
        if (r4 != null) goto L9;
    L13:
        Logger r5 = HttpTransport.f35252a;     // Catch: Throwable -> L11 EOFException -> L22
        if (this.f35241j == false) goto L18;
        Level r6 = Level.CONFIG;     // Catch: Throwable -> L11 EOFException -> L22
        if (r5.isLoggable(r6) == false) goto L18;
        r3 = new LoggingInputStream(r3, r5, r6, this.f35240i);     // Catch: Throwable -> L11 EOFException -> L22
    L18:
        this.f35232a = r3;     // Catch: Throwable -> L11 EOFException -> L22
    L9:
        if (r4.contains(AsyncHttpClient.ENCODING_GZIP) == false) goto L13;
        r3 = new GZIPInputStream(r3);     // Catch: Throwable -> L11 EOFException -> L22
    L22:
        r3.close();
    L11:
        th = move-exception;
        r3.close();
        throw th;
    L25:
        return this.f35232a;
    }

    public Charset d() {
        HttpMediaType r3 = this.f35235d;
        if (r3 == null) goto L10;
        if (r3.e() == null) goto L10;
        return this.f35235d.e();
    L10:
        return Charsets.f35526b;
    }

    public String e() {
        return this.f35234c;
    }

    public HttpHeaders f() {
        return this.f35239h.j();
    }

    public HttpRequest g() {
        return this.f35239h;
    }

    public int h() {
        return this.f35237f;
    }

    public String i() {
        return this.f35238g;
    }

    public void k() {
        InputStream r3 = c();
        if (r3 == null) goto L6;
        r3.close();
        return;
    }

    public boolean l() {
        return HttpStatusCodes.b(this.f35237f);
    }

    public Object m(Class r4) {
        if (j() == true) goto L7;
        return null;
    L7:
        return this.f35239h.h().a(c(), d(), r4);
    }

    public String n() {
        InputStream r3 = c();
        if (r3 != null) goto L6;
        return "";
    L6:
        ByteArrayOutputStream r4 = new ByteArrayOutputStream();
        IOUtils.b(r3, r4);
        return r4.toString(d().name());
    }
}
