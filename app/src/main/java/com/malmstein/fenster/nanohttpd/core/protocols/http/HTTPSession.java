package com.malmstein.fenster.nanohttpd.core.protocols.http;

import androidx.webkit.ProxyConfig;
import com.loopj.android.http.AsyncHttpClient;
import com.malmstein.fenster.nanohttpd.core.protocols.http.content.CookieHandler;
import com.malmstein.fenster.nanohttpd.core.protocols.http.request.Method;
import com.malmstein.fenster.nanohttpd.core.protocols.http.response.Response;
import com.malmstein.fenster.nanohttpd.core.protocols.http.response.Status;
import com.malmstein.fenster.nanohttpd.core.protocols.http.tempfiles.ITempFileManager;
import java.io.BufferedInputStream;
import java.io.BufferedReader;
import java.io.ByteArrayInputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.io.OutputStream;
import java.net.InetAddress;
import java.net.SocketException;
import java.net.SocketTimeoutException;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.StringTokenizer;
import java.util.logging.Level;
import javax.net.ssl.SSLException;

/* JADX INFO: loaded from: classes5.dex */
public class HTTPSession implements IHTTPSession {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final NanoHTTPD f50626a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final ITempFileManager f50627b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final OutputStream f50628c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final BufferedInputStream f50629d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private int f50630e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private int f50631f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private String f50632g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private Method f50633h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private Map f50634i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private Map f50635j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private CookieHandler f50636k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private String f50637l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private String f50638m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private String f50639n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private String f50640o;

    public HTTPSession(NanoHTTPD r3, ITempFileManager r4, InputStream r5, OutputStream r6, InetAddress r7) {
        this.f50626a = r3;
        this.f50627b = r4;
        this.f50629d = new BufferedInputStream(r5, 8192);
        this.f50628c = r6;
        if (r7.isLoopbackAddress() == false) goto L5;
    L8:
        String r8 = "127.0.0.1";
    L9:
        this.f50638m = r8;
        if (r7.isLoopbackAddress() == false) goto L12;
    L15:
        String r9 = "localhost";
    L16:
        this.f50639n = r9;
        this.f50635j = new HashMap();
        return;
    L12:
        if (r7.isAnyLocalAddress() == true) goto L15;
        r9 = r7.getHostName().toString();
        goto L16
    L5:
        if (r7.isAnyLocalAddress() == true) goto L8;
        r8 = r7.getHostAddress().toString();
        goto L9
    }

    private void c(BufferedReader r6, Map r7, Map r8, Map r9) {
        String r3 = r6.readLine();     // Catch: IOException -> L12
        if (r3 != null) goto L5;
        return;
    L5:
        StringTokenizer r4 = new StringTokenizer(r3);     // Catch: IOException -> L12
        if (r4.hasMoreTokens() == false) goto L32;
        r7.put("method", r4.nextToken());     // Catch: IOException -> L12
        if (r4.hasMoreTokens() == false) goto L30;
        String r5 = r4.nextToken();     // Catch: IOException -> L12
        int r10 = r5.indexOf(63);     // Catch: IOException -> L12
        if (r10 < 0) goto L14;
        d(r5.substring(r10 + 1), r8);     // Catch: IOException -> L12
        String r11 = NanoHTTPD.c(r5.substring(0, r10));     // Catch: IOException -> L12
    L16:
        if (r4.hasMoreTokens() == false) goto L18;
        this.f50640o = r4.nextToken();     // Catch: IOException -> L12
    L19:
        String r12 = r6.readLine();     // Catch: IOException -> L12
    L20:
        if (r12 == null) goto L27;
        if (r12.trim().isEmpty() == true) goto L27;
        int r13 = r12.indexOf(58);     // Catch: IOException -> L12
        if (r13 < 0) goto L26;
        r9.put(r12.substring(0, r13).trim().toLowerCase(Locale.US), r12.substring(r13 + 1).trim());     // Catch: IOException -> L12
    L26:
        r12 = r6.readLine();     // Catch: IOException -> L12
    L27:
        r7.put("uri", r11);     // Catch: IOException -> L12
        return;
    L18:
        this.f50640o = "HTTP/1.1";     // Catch: IOException -> L12
        NanoHTTPD.f50644m.c(Level.FINE, "no protocol version specified, strange. Assuming HTTP/1.1.");     // Catch: IOException -> L12
        goto L19
    L14:
        r11 = NanoHTTPD.c(r5);     // Catch: IOException -> L12
        goto L16
    L30:
        throw new NanoHTTPD.ResponseException(Status.f50718o, "BAD REQUEST: Missing URI. Usage: GET /example/file.html");     // Catch: IOException -> L12
    L32:
        throw new NanoHTTPD.ResponseException(Status.f50718o, "BAD REQUEST: Syntax error. Usage: GET /example/file.html");     // Catch: IOException -> L12
    L12:
        e = move-exception;
        throw new NanoHTTPD.ResponseException(Status.E, "SERVER INTERNAL ERROR: IOException: " + e.getMessage(), e);
    }

    private void d(String r5, Map r6) {
        if (r5 != null) goto L6;
        this.f50637l = "";
        return;
    L6:
        this.f50637l = r5;
        StringTokenizer r3 = new StringTokenizer(r5, "&");
    L8:
        if (r3.hasMoreTokens() == false) goto L17;
        String r7 = r3.nextToken();
        int r4 = r7.indexOf(61);
        if (r4 < 0) goto L12;
        String r8 = NanoHTTPD.c(r7.substring(0, r4)).trim();
        String r9 = NanoHTTPD.c(r7.substring(r4 + 1));
    L13:
        List r10 = (List) r6.get(r8);
        if (r10 != null) goto L16;
        r10 = new ArrayList();
        r6.put(r8, r10);
    L16:
        r10.add(r9);
        goto L8
    L12:
        r8 = NanoHTTPD.c(r7).trim();
        r9 = "";
        goto L13
    }

    private int f(byte[] r9, int r10) {
        int r3 = 0;
    L3:
        int r4 = r3 + 1;
        if (r4 >= r10) goto L23;
        byte r5 = r9[r3];
        if (r5 == 13) goto L8;
    L17:
        if (r5 != 10) goto L22;
        if (r9[r4] != 10) goto L22;
        return r3 + 2;
    L22:
        r3 = r4;
        goto L3
    L8:
        if (r9[r4] != 10) goto L17;
        int r6 = r3 + 3;
        if (r6 >= r10) goto L17;
        if (r9[r3 + 2] != 13) goto L17;
        if (r9[r6] != 10) goto L17;
        return r3 + 4;
    L23:
        return 0;
    }

    @Override // com.malmstein.fenster.nanohttpd.core.protocols.http.IHTTPSession
    public final Map a() {
        return this.f50635j;
    }

    @Override // com.malmstein.fenster.nanohttpd.core.protocols.http.IHTTPSession
    public final Map b() {
        HashMap r3 = new HashMap();
        Iterator r4 = this.f50634i.keySet().iterator();
    L4:
        if (r4.hasNext() == false) goto L6;
        String r5 = (String) r4.next();
        r3.put(r5, (String) ((List) this.f50634i.get(r5)).get(0));
        goto L4
    L6:
        return r3;
    }

    public void e() {
        byte[] r5 = new byte[8192];     // Catch: Throwable -> L12 NanoHTTPD.ResponseException -> L14 IOException -> L16 SSLException -> L18 SocketTimeoutException -> L20 SocketException -> L22
        this.f50630e = 0;     // Catch: Throwable -> L12 NanoHTTPD.ResponseException -> L14 IOException -> L16 SSLException -> L18 SocketTimeoutException -> L20 SocketException -> L22
        this.f50631f = 0;     // Catch: Throwable -> L12 NanoHTTPD.ResponseException -> L14 IOException -> L16 SSLException -> L18 SocketTimeoutException -> L20 SocketException -> L22
        this.f50629d.mark(8192);     // Catch: Throwable -> L12 NanoHTTPD.ResponseException -> L14 IOException -> L16 SSLException -> L18 SocketTimeoutException -> L20 SocketException -> L22
        int r3 = this.f50629d.read(r5, 0, 8192);     // Catch: Throwable -> L12 NanoHTTPD.ResponseException -> L14 SSLException -> L64 IOException -> L66
    L6:
        if (r3 == (-1)) goto L62;
    L7:
        if (r3 <= 0) goto L25;
        int r7 = this.f50631f + r3;     // Catch: Throwable -> L12 NanoHTTPD.ResponseException -> L14 IOException -> L16 SSLException -> L18 SocketTimeoutException -> L20 SocketException -> L22
        this.f50631f = r7;     // Catch: Throwable -> L12 NanoHTTPD.ResponseException -> L14 IOException -> L16 SSLException -> L18 SocketTimeoutException -> L20 SocketException -> L22
        int r4 = f(r5, r7);     // Catch: Throwable -> L12 NanoHTTPD.ResponseException -> L14 IOException -> L16 SSLException -> L18 SocketTimeoutException -> L20 SocketException -> L22
        this.f50630e = r4;     // Catch: Throwable -> L12 NanoHTTPD.ResponseException -> L14 IOException -> L16 SSLException -> L18 SocketTimeoutException -> L20 SocketException -> L22
        if (r4 > 0) goto L25;
        BufferedInputStream r6 = this.f50629d;     // Catch: Throwable -> L12 NanoHTTPD.ResponseException -> L14 IOException -> L16 SSLException -> L18 SocketTimeoutException -> L20 SocketException -> L22
        int r8 = this.f50631f;     // Catch: Throwable -> L12 NanoHTTPD.ResponseException -> L14 IOException -> L16 SSLException -> L18 SocketTimeoutException -> L20 SocketException -> L22
        r3 = r6.read(r5, r8, 8192 - r8);     // Catch: Throwable -> L12 NanoHTTPD.ResponseException -> L14 IOException -> L16 SSLException -> L18 SocketTimeoutException -> L20 SocketException -> L22
    L25:
        if (this.f50630e >= this.f50631f) goto L27;
        this.f50629d.reset();     // Catch: Throwable -> L12 NanoHTTPD.ResponseException -> L14 IOException -> L16 SSLException -> L18 SocketTimeoutException -> L20 SocketException -> L22
        this.f50629d.skip(this.f50630e);     // Catch: Throwable -> L12 NanoHTTPD.ResponseException -> L14 IOException -> L16 SSLException -> L18 SocketTimeoutException -> L20 SocketException -> L22
    L27:
        this.f50634i = new HashMap();     // Catch: Throwable -> L12 NanoHTTPD.ResponseException -> L14 IOException -> L16 SSLException -> L18 SocketTimeoutException -> L20 SocketException -> L22
        Map r9 = this.f50635j;     // Catch: Throwable -> L12 NanoHTTPD.ResponseException -> L14 IOException -> L16 SSLException -> L18 SocketTimeoutException -> L20 SocketException -> L22
        if (r9 != null) goto L30;
        this.f50635j = new HashMap();     // Catch: Throwable -> L12 NanoHTTPD.ResponseException -> L14 IOException -> L16 SSLException -> L18 SocketTimeoutException -> L20 SocketException -> L22
    L31:
        BufferedReader r10 = new BufferedReader(new InputStreamReader(new ByteArrayInputStream(r5, 0, this.f50631f)));     // Catch: Throwable -> L12 NanoHTTPD.ResponseException -> L14 IOException -> L16 SSLException -> L18 SocketTimeoutException -> L20 SocketException -> L22
        HashMap r11 = new HashMap();     // Catch: Throwable -> L12 NanoHTTPD.ResponseException -> L14 IOException -> L16 SSLException -> L18 SocketTimeoutException -> L20 SocketException -> L22
        c(r10, r11, this.f50634i, this.f50635j);     // Catch: Throwable -> L12 NanoHTTPD.ResponseException -> L14 IOException -> L16 SSLException -> L18 SocketTimeoutException -> L20 SocketException -> L22
        String r12 = this.f50638m;     // Catch: Throwable -> L12 NanoHTTPD.ResponseException -> L14 IOException -> L16 SSLException -> L18 SocketTimeoutException -> L20 SocketException -> L22
        if (r12 == null) goto L34;
        this.f50635j.put("remote-addr", r12);     // Catch: Throwable -> L12 NanoHTTPD.ResponseException -> L14 IOException -> L16 SSLException -> L18 SocketTimeoutException -> L20 SocketException -> L22
        this.f50635j.put("http-client-ip", this.f50638m);     // Catch: Throwable -> L12 NanoHTTPD.ResponseException -> L14 IOException -> L16 SSLException -> L18 SocketTimeoutException -> L20 SocketException -> L22
    L34:
        Method r13 = Method.f((String) r11.get("method"));     // Catch: Throwable -> L12 NanoHTTPD.ResponseException -> L14 IOException -> L16 SSLException -> L18 SocketTimeoutException -> L20 SocketException -> L22
        this.f50633h = r13;     // Catch: Throwable -> L12 NanoHTTPD.ResponseException -> L14 IOException -> L16 SSLException -> L18 SocketTimeoutException -> L20 SocketException -> L22
        if (r13 == null) goto L61;
        this.f50632g = (String) r11.get("uri");     // Catch: Throwable -> L12 NanoHTTPD.ResponseException -> L14 IOException -> L16 SSLException -> L18 SocketTimeoutException -> L20 SocketException -> L22
        this.f50636k = new CookieHandler(this.f50635j);     // Catch: Throwable -> L12 NanoHTTPD.ResponseException -> L14 IOException -> L16 SSLException -> L18 SocketTimeoutException -> L20 SocketException -> L22
        String r14 = (String) this.f50635j.get("connection");     // Catch: Throwable -> L12 NanoHTTPD.ResponseException -> L14 IOException -> L16 SSLException -> L18 SocketTimeoutException -> L20 SocketException -> L22
        if ("HTTP/1.1".equals(this.f50640o) == false) goto L42;
        if (r14 != null) goto L40;
    L41:
        boolean r15 = true;
    L43:
        Response r16 = this.f50626a.h(this);     // Catch: Throwable -> L12 NanoHTTPD.ResponseException -> L14 IOException -> L16 SSLException -> L18 SocketTimeoutException -> L20 SocketException -> L22
        if (r16 == null) goto L59;
        String r17 = (String) this.f50635j.get("accept-encoding");     // Catch: Throwable -> L12 NanoHTTPD.ResponseException -> L14 IOException -> L16 SSLException -> L18 SocketTimeoutException -> L20 SocketException -> L22
        this.f50636k.a(r16);     // Catch: Throwable -> L12 NanoHTTPD.ResponseException -> L14 IOException -> L16 SSLException -> L18 SocketTimeoutException -> L20 SocketException -> L22
        r16.H(this.f50633h);     // Catch: Throwable -> L12 NanoHTTPD.ResponseException -> L14 IOException -> L16 SSLException -> L18 SocketTimeoutException -> L20 SocketException -> L22
        if (r17 != null) goto L48;
    L49:
        r16.I(false);     // Catch: Throwable -> L12 NanoHTTPD.ResponseException -> L14 IOException -> L16 SSLException -> L18 SocketTimeoutException -> L20 SocketException -> L22
    L50:
        r16.D(r15);     // Catch: Throwable -> L12 NanoHTTPD.ResponseException -> L14 IOException -> L16 SSLException -> L18 SocketTimeoutException -> L20 SocketException -> L22
        r16.c("Access-Control-Allow-Origin", ProxyConfig.MATCH_ALL_SCHEMES);     // Catch: Throwable -> L12 NanoHTTPD.ResponseException -> L14 IOException -> L16 SSLException -> L18 SocketTimeoutException -> L20 SocketException -> L22
        r16.c("Access-Control-Allow-Credentials", "true");     // Catch: Throwable -> L12 NanoHTTPD.ResponseException -> L14 IOException -> L16 SSLException -> L18 SocketTimeoutException -> L20 SocketException -> L22
        r16.c("Access-Control-Allow-Methods", "GET, PUT, DELETE, UPDATE, HEAD, OPTIONS");     // Catch: Throwable -> L12 NanoHTTPD.ResponseException -> L14 IOException -> L16 SSLException -> L18 SocketTimeoutException -> L20 SocketException -> L22
        r16.p(this.f50628c);     // Catch: Throwable -> L12 NanoHTTPD.ResponseException -> L14 IOException -> L16 SSLException -> L18 SocketTimeoutException -> L20 SocketException -> L22
        if (r15 == false) goto L57;
        if (r16.k() == true) goto L57;
        NanoHTTPD.l(r16);
        this.f50627b.clear();
        return;
    L57:
        throw new SocketException("NanoHttpd Shutdown");     // Catch: Throwable -> L12 NanoHTTPD.ResponseException -> L14 IOException -> L16 SSLException -> L18 SocketTimeoutException -> L20 SocketException -> L22
    L48:
        if (r17.contains(AsyncHttpClient.ENCODING_GZIP) == true) goto L50;
    L59:
        throw new NanoHTTPD.ResponseException(Status.E, "SERVER INTERNAL ERROR: Serve() returned a null response.");     // Catch: Throwable -> L12 NanoHTTPD.ResponseException -> L14 IOException -> L16 SSLException -> L18 SocketTimeoutException -> L20 SocketException -> L22
    L40:
        if (r14.matches("(?i).*close.*") == false) goto L41;
    L42:
        r15 = false;
        goto L43
    L61:
        throw new NanoHTTPD.ResponseException(Status.f50718o, "BAD REQUEST: Syntax error. HTTP verb " + ((String) r11.get("method")) + " unhandled.");     // Catch: Throwable -> L12 NanoHTTPD.ResponseException -> L14 IOException -> L16 SSLException -> L18 SocketTimeoutException -> L20 SocketException -> L22
    L30:
        r9.clear();     // Catch: Throwable -> L12 NanoHTTPD.ResponseException -> L14 IOException -> L16 SSLException -> L18 SocketTimeoutException -> L20 SocketException -> L22
        goto L31
    L62:
        NanoHTTPD.l(this.f50629d);     // Catch: Throwable -> L12 NanoHTTPD.ResponseException -> L14 IOException -> L16 SSLException -> L18 SocketTimeoutException -> L20 SocketException -> L22
        NanoHTTPD.l(this.f50628c);     // Catch: Throwable -> L12 NanoHTTPD.ResponseException -> L14 IOException -> L16 SSLException -> L18 SocketTimeoutException -> L20 SocketException -> L22
        throw new SocketException("NanoHttpd Shutdown");     // Catch: Throwable -> L12 NanoHTTPD.ResponseException -> L14 IOException -> L16 SSLException -> L18 SocketTimeoutException -> L20 SocketException -> L22
    L64:
        e = move-exception;
        throw e;     // Catch: Throwable -> L12 NanoHTTPD.ResponseException -> L14 IOException -> L16 SSLException -> L18 SocketTimeoutException -> L20 SocketException -> L22
    L66:
        NanoHTTPD.l(this.f50629d);     // Catch: Throwable -> L12 NanoHTTPD.ResponseException -> L14 IOException -> L16 SSLException -> L18 SocketTimeoutException -> L20 SocketException -> L22
        NanoHTTPD.l(this.f50628c);     // Catch: Throwable -> L12 NanoHTTPD.ResponseException -> L14 IOException -> L16 SSLException -> L18 SocketTimeoutException -> L20 SocketException -> L22
        throw new SocketException("NanoHttpd Shutdown");     // Catch: Throwable -> L12 NanoHTTPD.ResponseException -> L14 IOException -> L16 SSLException -> L18 SocketTimeoutException -> L20 SocketException -> L22
    L12:
        th = move-exception;
        NanoHTTPD.l(null);
        this.f50627b.clear();
        throw th;
    L16:
        e = move-exception;
        Response.m(Status.E, "text/plain", "SERVER INTERNAL ERROR: IOException: " + e.getMessage()).p(this.f50628c);     // Catch: Throwable -> L12
        NanoHTTPD.l(this.f50628c);     // Catch: Throwable -> L12
    L70:
        NanoHTTPD.l(null);
        this.f50627b.clear();
        return;
    L20:
        e = move-exception;
        throw e;     // Catch: Throwable -> L12
    L14:
        e = move-exception;
        Response.m(e.d(), "text/plain", e.getMessage()).p(this.f50628c);     // Catch: Throwable -> L12
        NanoHTTPD.l(this.f50628c);     // Catch: Throwable -> L12
    L22:
        e = move-exception;
        throw e;     // Catch: Throwable -> L12
    L18:
        e = move-exception;
        Response.m(Status.E, "text/plain", "SSL PROTOCOL FAILURE: " + e.getMessage()).p(this.f50628c);     // Catch: Throwable -> L12
        NanoHTTPD.l(this.f50628c);     // Catch: Throwable -> L12
        goto L70
    }

    @Override // com.malmstein.fenster.nanohttpd.core.protocols.http.IHTTPSession
    public final Method getMethod() {
        return this.f50633h;
    }

    @Override // com.malmstein.fenster.nanohttpd.core.protocols.http.IHTTPSession
    public final String getUri() {
        return this.f50632g;
    }
}
