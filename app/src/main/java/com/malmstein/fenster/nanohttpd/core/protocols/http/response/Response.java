package com.malmstein.fenster.nanohttpd.core.protocols.http.response;

import com.loopj.android.http.AsyncHttpClient;
import com.malmstein.fenster.nanohttpd.core.protocols.http.NanoHTTPD;
import com.malmstein.fenster.nanohttpd.core.protocols.http.content.ContentType;
import com.malmstein.fenster.nanohttpd.core.protocols.http.request.Method;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import java.io.BufferedWriter;
import java.io.ByteArrayInputStream;
import java.io.Closeable;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.io.OutputStreamWriter;
import java.io.PrintWriter;
import java.io.UnsupportedEncodingException;
import java.nio.charset.Charset;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Date;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.TimeZone;
import java.util.logging.Level;
import java.util.zip.GZIPOutputStream;

/* JADX INFO: loaded from: classes5.dex */
public class Response implements Closeable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private IStatus f50690a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private String f50691b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private InputStream f50692c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private long f50693d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final Map f50694e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final Map f50695f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private Method f50696g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private boolean f50697h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private boolean f50698i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private List f50699j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private GzipUsage f50700k;

    private static final enum GzipUsage extends Enum<GzipUsage> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final GzipUsage f50702a = null;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public static final GzipUsage f50703b = null;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public static final GzipUsage f50704c = null;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private static final /* synthetic */ GzipUsage[] f50705d = null;

        static {
            f50702a = new GzipUsage("DEFAULT", 0);
            f50703b = new GzipUsage("ALWAYS", 1);
            f50704c = new GzipUsage("NEVER", 2);
            f50705d = d();
        }

        private GzipUsage(String r3, int r4) {
            super(r3, r4);
        }

        private static /* synthetic */ GzipUsage[] d() {
            return new GzipUsage[]{f50702a, f50703b, f50704c};
        }

        public static GzipUsage valueOf(String r3) {
            return (GzipUsage) Enum.valueOf(GzipUsage.class, r3);
        }

        public static GzipUsage[] values() {
            return (GzipUsage[]) f50705d.clone();
        }
    }

    protected Response(IStatus r3, String r4, InputStream r5, long r6) {
        this.f50694e = new AnonymousClass1(this);
        this.f50695f = new HashMap();
        this.f50700k = GzipUsage.f50702a;
        this.f50690a = r3;
        this.f50691b = r4;
        boolean r7 = false;
        if (r5 != null) goto L5;
        this.f50692c = new ByteArrayInputStream(new byte[0]);
        this.f50693d = 0;
    L7:
        if (this.f50693d >= 0) goto L9;
        r7 = true;
    L9:
        this.f50697h = r7;
        this.f50698i = true;
        this.f50699j = new ArrayList(10);
        return;
    L5:
        this.f50692c = r5;
        this.f50693d = r6;
        goto L7
    }

    static /* bridge */ /* synthetic */ Map a(Response r3) {
        return r3.f50695f;
    }

    public static Response l(IStatus r6, String r7, InputStream r8, long r9) {
        return new Response(r6, r7, r8, r9);
    }

    public static Response m(IStatus r4, String r5, String r6) {
        ContentType r3 = new ContentType(r5);
        if (r6 == null) goto L5;
    L9:
        e = move-exception;
        NanoHTTPD.f50644m.d(Level.SEVERE, "encoding problem, responding nothing", e);
        byte[] r7 = new byte[0];
    L15:
        return l(r4, r3.a(), new ByteArrayInputStream(r7), r7.length);
    L7:
        if (Charset.forName(r3.c()).newEncoder().canEncode(r6) == true) goto L11;
        r3 = r3.d();     // Catch: UnsupportedEncodingException -> L9
    L11:
        r7 = r6.getBytes(r3.c());     // Catch: UnsupportedEncodingException -> L9
        goto L15
    L5:
        return l(r4, r5, new ByteArrayInputStream(new byte[0]), 0);
    }

    private void q(OutputStream r9, long r10) {
        byte[] r3 = new byte[(int) 16384];
        if (r10 != (-1)) goto L5;
        boolean r4 = true;
    L7:
        if (r10 > 0) goto L9;
        if (r4 == true) goto L9;
        return;
    L9:
        if (r4 == false) goto L11;
        long r5 = 16384;
    L12:
        int r6 = this.f50692c.read(r3, 0, (int) r5);
        if (r6 <= 0) goto L31;
        r9.write(r3, 0, r6);     // Catch: Exception -> L17
    L20:
        if (r4 == true) goto L7;
        r10 = r10 - ((long) r6);
    L18:
        if (this.f50692c == null) goto L20;
        this.f50692c.close();
        goto L20
    L31:
        return;
    L11:
        r5 = Math.min(r10, 16384);
        goto L12
    L5:
        r4 = false;
        goto L7
    }

    private void r(OutputStream r3, long r4) {
        if (J() == false) goto L6;
        GZIPOutputStream r5 = new GZIPOutputStream(r3);
        q(r5, -1);
        r5.finish();
        return;
    L6:
        q(r3, r4);
    }

    private void t(OutputStream r3, long r4) {
        if (this.f50696g != Method.f50677e) goto L5;
    L8:
        r(r3, r4);
        return;
    L5:
        if (this.f50697h == false) goto L8;
        ChunkedOutputStream r5 = new ChunkedOutputStream(r3);
        r(r5, -1);
        r5.d();
    }

    public void B(boolean r3) {
        this.f50697h = r3;
    }

    public void D(boolean r3) {
        this.f50698i = r3;
    }

    public void H(Method r3) {
        this.f50696g = r3;
    }

    public Response I(boolean r3) {
        if (r3 == false) goto L4;
        GzipUsage r4 = GzipUsage.f50703b;
    L5:
        this.f50700k = r4;
        return this;
    L4:
        r4 = GzipUsage.f50704c;
        goto L5
    }

    public boolean J() {
        GzipUsage r3 = this.f50700k;
        if (r3 != GzipUsage.f50702a) goto L13;
        if (h() != null) goto L7;
    L11:
        return false;
    L7:
        if (h().toLowerCase().contains("text/") == false) goto L9;
    L10:
        return true;
    L9:
        if (h().toLowerCase().contains("/json") == false) goto L11;
    L13:
        if (r3 != GzipUsage.f50703b) goto L15;
        return true;
    L15:
        return false;
    }

    public void b(String r3) {
        this.f50699j.add(r3);
    }

    public void c(String r3, String r4) {
        this.f50694e.put(r3, r4);
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public void close() {
        InputStream r3 = this.f50692c;
        if (r3 == null) goto L6;
        r3.close();
        return;
    }

    public String d(String r3) {
        return (String) this.f50695f.get(r3.toLowerCase());
    }

    public String h() {
        return this.f50691b;
    }

    public boolean k() {
        return CampaignEx.JSON_NATIVE_VIDEO_CLOSE.equals(d("connection"));
    }

    protected void n(PrintWriter r3, String r4, String r5) {
        r3.append(r4).append(": ").append(r5).append("\r\n");
    }

    public void p(OutputStream r7) {
        SimpleDateFormat r3 = new SimpleDateFormat("E, d MMM yyyy HH:mm:ss 'GMT'", Locale.US);
        r3.setTimeZone(TimeZone.getTimeZone("GMT"));
    L8:
        e = move-exception;
        NanoHTTPD.f50644m.d(Level.SEVERE, "Could not send response to the client", e);
        return;
    L4:
        if (this.f50690a == null) goto L49;
        PrintWriter r4 = new PrintWriter(new BufferedWriter(new OutputStreamWriter(r7, new ContentType(this.f50691b).c())), false);     // Catch: IOException -> L8
        r4.append("HTTP/1.1 ").append(this.f50690a.getDescription()).append(" \r\n");     // Catch: IOException -> L8
        String r5 = this.f50691b;     // Catch: IOException -> L8
        if (r5 == null) goto L11;
        n(r4, "Content-Type", r5);     // Catch: IOException -> L8
    L11:
        if (d("date") != null) goto L13;
        n(r4, "Date", r3.format(new Date()));     // Catch: IOException -> L8
    L13:
        Iterator r6 = this.f50694e.entrySet().iterator();     // Catch: IOException -> L8
    L15:
        if (r6.hasNext() == false) goto L17;
        Map.Entry r8 = (Map.Entry) r6.next();     // Catch: IOException -> L8
        n(r4, (String) r8.getKey(), (String) r8.getValue());     // Catch: IOException -> L8
        goto L15
    L17:
        Iterator r9 = this.f50699j.iterator();     // Catch: IOException -> L8
    L19:
        if (r9.hasNext() == false) goto L22;
        n(r4, "Set-Cookie", (String) r9.next());     // Catch: IOException -> L8
        goto L19
    L22:
        if (d("connection") != null) goto L29;
        if (this.f50698i == false) goto L26;
        String r10 = "keep-alive";
    L27:
        n(r4, "Connection", r10);     // Catch: IOException -> L8
        goto L29
    L26:
        r10 = CampaignEx.JSON_NATIVE_VIDEO_CLOSE;
    L29:
        if (d("content-length") == null) goto L32;
        I(false);     // Catch: IOException -> L8
    L32:
        if (J() == false) goto L35;
        n(r4, "Content-Encoding", AsyncHttpClient.ENCODING_GZIP);     // Catch: IOException -> L8
        B(true);     // Catch: IOException -> L8
    L35:
        if (this.f50692c == null) goto L37;
        long r11 = this.f50693d;     // Catch: IOException -> L8
    L39:
        if (this.f50696g == Method.f50677e) goto L44;
        if (this.f50697h == false) goto L44;
        n(r4, "Transfer-Encoding", "chunked");     // Catch: IOException -> L8
    L46:
        r4.append("\r\n");     // Catch: IOException -> L8
        r4.flush();     // Catch: IOException -> L8
        t(r7, r11);     // Catch: IOException -> L8
        r7.flush();     // Catch: IOException -> L8
        NanoHTTPD.l(this.f50692c);     // Catch: IOException -> L8
        return;
    L44:
        if (J() == true) goto L46;
        r11 = y(r4, r11);     // Catch: IOException -> L8
        goto L46
    L37:
        r11 = 0;
        goto L39
    L49:
        throw new Error("sendResponse(): Status can't be null.");     // Catch: IOException -> L8
    }

    protected long y(PrintWriter r5, long r6) {
        String r3 = d("content-length");
        if (r3 != null) goto L9;
        r5.print("Content-Length: " + r6 + "\r\n");
    L8:
        return r6;
    L9:
        return Long.parseLong(r3);
    L6:
        NanoHTTPD.f50644m.c(Level.SEVERE, "content-length was no number " + r3);
        goto L8
    }
}
