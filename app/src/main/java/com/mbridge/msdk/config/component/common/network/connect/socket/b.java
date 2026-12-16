package com.mbridge.msdk.config.component.common.network.connect.socket;

import android.text.TextUtils;
import com.inmobi.media.core.config.models.AdConfig;
import com.mbridge.msdk.config.component.common.network.listener.EventListenerTCP;
import com.mbridge.msdk.foundation.tools.q0;
import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.DataInputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.net.ConnectException;
import java.net.InetAddress;
import java.net.InetSocketAddress;
import java.net.Socket;
import java.net.SocketTimeoutException;
import java.net.UnknownHostException;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.util.Arrays;
import java.util.Iterator;
import java.util.Map;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.zip.GZIPInputStream;
import java.util.zip.GZIPOutputStream;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes5.dex */
public class b implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private String f51956a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final AtomicInteger f51957b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private boolean f51958c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private Socket f51959d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private OutputStream f51960e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private InputStream f51961f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private com.mbridge.msdk.config.component.nori.model.a f51962g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private com.mbridge.msdk.config.component.common.network.result.a f51963h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private com.mbridge.msdk.config.component.common.network.a f51964i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private com.mbridge.msdk.config.component.common.network.retry.a f51965j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private EventListenerTCP f51966k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private boolean f51967l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private String f51968m;

    public b(com.mbridge.msdk.config.component.nori.model.a r3, com.mbridge.msdk.config.component.common.network.result.a r4, com.mbridge.msdk.config.component.common.network.a r5) {
        this.f51957b = new AtomicInteger(1);
        this.f51958c = false;
        this.f51962g = r3;
        this.f51964i = r5;
        this.f51963h = r4;
        this.f51966k = new EventListenerTCP(r4.b());
    }

    private void b(String r5) throws IOException {
        EventListenerTCP r3 = this.f51966k;     // Catch: IOException -> L5
        if (r3 == null) goto L7;
        r3.requestHeadersStart();     // Catch: IOException -> L5
    L7:
        int r4 = 0;
        this.f51967l = false;     // Catch: IOException -> L5
        ByteBuffer r6 = ByteBuffer.wrap(new byte[8]);     // Catch: IOException -> L5
        r6.order(ByteOrder.BIG_ENDIAN);     // Catch: IOException -> L5
        byte r7 = 2;
        r6.put((byte) 2);     // Catch: IOException -> L5
        if (TextUtils.isEmpty(r5) == false) goto L11;
        r6.put((byte) 1);     // Catch: IOException -> L5
    L14:
        r6.putShort((short) this.f51957b.getAndIncrement());     // Catch: IOException -> L5
        if (TextUtils.isEmpty(r5) == false) goto L18;
        r6.putInt(0);     // Catch: IOException -> L5
        byte[] r8 = null;
    L24:
        this.f51960e.write(r6.array());     // Catch: IOException -> L5
        EventListenerTCP r9 = this.f51966k;     // Catch: IOException -> L5
        if (r9 == null) goto L27;
        r9.requestHeadersEnd();     // Catch: IOException -> L5
    L27:
        if (r8 == null) goto L34;
        EventListenerTCP r10 = this.f51966k;     // Catch: IOException -> L5
        if (r10 == null) goto L31;
        r10.requestBodyStart();     // Catch: IOException -> L5
    L31:
        this.f51960e.write(r8);     // Catch: IOException -> L5
        EventListenerTCP r11 = this.f51966k;     // Catch: IOException -> L5
        if (r11 == null) goto L34;
        r11.requestBodyEnd(r8.length);     // Catch: IOException -> L5
    L34:
        this.f51960e.flush();     // Catch: IOException -> L5
        return;
    L18:
        if (this.f51967l == false) goto L20;
        r8 = a(r5);     // Catch: IOException -> L5
    L21:
        if (r8 == null) goto L23;
        r4 = r8.length;     // Catch: IOException -> L5
    L23:
        r6.putInt(r4);     // Catch: IOException -> L5
        goto L24
    L20:
        r8 = r5.getBytes();     // Catch: IOException -> L5
        goto L21
    L11:
        if (this.f51967l == false) goto L13;
        r7 = 3;
    L13:
        r6.put(r7);     // Catch: IOException -> L5
    L5:
        e = move-exception;
        q0.b("JavaSocketConnection", "Failed to send request: " + e.getMessage());
        throw new IOException("Failed to send request: " + e.getMessage(), e);
    }

    private com.mbridge.msdk.config.component.common.network.result.a d() {
        JSONObject r3 = g();     // Catch: Exception -> L5 IOException -> L7 UnknownHostException -> L9 ConnectException -> L11 SocketTimeoutException -> L13
        f();     // Catch: Exception -> L5 IOException -> L7 UnknownHostException -> L9 ConnectException -> L11 SocketTimeoutException -> L13
        b(r3.toString());     // Catch: Exception -> L5 IOException -> L7 UnknownHostException -> L9 ConnectException -> L11 SocketTimeoutException -> L13
    L4:
        return i();
    L11:
        e = move-exception;
        return a(1002, 1002, "Connection refused: " + e.getMessage());
    L13:
        e = move-exception;
        return a(1001, 1001, "Connection timeout: " + e.getMessage());
    L9:
        e = move-exception;
        return a(2001, 2001, "Host unreachable: " + e.getMessage());
    L7:
        e = move-exception;
        return a(2003, 2003, "Network error: " + e.getMessage());
    L5:
        e = move-exception;
        return a(1999, 1999, "Unknown error: " + e.getMessage());
    }

    private void f() throws IOException {
        EventListenerTCP r3 = this.f51966k;     // Catch: Throwable -> L5 IOException -> L7 UnknownHostException -> L9 ConnectException -> L11 SocketTimeoutException -> L13
        if (r3 == null) goto L15;
        r3.dnsStart();     // Catch: Throwable -> L5 IOException -> L7 UnknownHostException -> L9 ConnectException -> L11 SocketTimeoutException -> L13
    L15:
        this.f51959d = new Socket();     // Catch: Throwable -> L5 IOException -> L7 UnknownHostException -> L9 ConnectException -> L11 SocketTimeoutException -> L13
        InetSocketAddress r4 = new InetSocketAddress(this.f51956a, this.f51962g.j());     // Catch: Throwable -> L5 IOException -> L7 UnknownHostException -> L9 ConnectException -> L11 SocketTimeoutException -> L13
        if (r4.isUnresolved() == true) goto L36;
        EventListenerTCP r5 = this.f51966k;     // Catch: Throwable -> L5 IOException -> L7 UnknownHostException -> L9 ConnectException -> L11 SocketTimeoutException -> L13
        if (r5 == null) goto L20;
        r5.dnsEnd(this.f51956a, Arrays.asList(new InetAddress[]{r4.getAddress()}));     // Catch: Throwable -> L5 IOException -> L7 UnknownHostException -> L9 ConnectException -> L11 SocketTimeoutException -> L13
    L20:
        this.f51959d.setSoTimeout(30000);     // Catch: Throwable -> L5 IOException -> L7 UnknownHostException -> L9 ConnectException -> L11 SocketTimeoutException -> L13
        EventListenerTCP r6 = this.f51966k;     // Catch: Throwable -> L5 IOException -> L7 UnknownHostException -> L9 ConnectException -> L11 SocketTimeoutException -> L13
        if (r6 == null) goto L23;
        r6.connectStart(r4);     // Catch: Throwable -> L5 IOException -> L7 UnknownHostException -> L9 ConnectException -> L11 SocketTimeoutException -> L13
    L23:
        this.f51959d.connect(r4, 30000);     // Catch: Throwable -> L5 IOException -> L7 UnknownHostException -> L9 ConnectException -> L11 SocketTimeoutException -> L13
        EventListenerTCP r7 = this.f51966k;     // Catch: Throwable -> L5 IOException -> L7 UnknownHostException -> L9 ConnectException -> L11 SocketTimeoutException -> L13
        if (r7 == null) goto L26;
        r7.connectEnd(r4);     // Catch: Throwable -> L5 IOException -> L7 UnknownHostException -> L9 ConnectException -> L11 SocketTimeoutException -> L13
    L26:
        this.f51960e = this.f51959d.getOutputStream();     // Catch: Throwable -> L5 IOException -> L7 UnknownHostException -> L9 ConnectException -> L11 SocketTimeoutException -> L13
        this.f51961f = this.f51959d.getInputStream();     // Catch: Throwable -> L5 IOException -> L7 UnknownHostException -> L9 ConnectException -> L11 SocketTimeoutException -> L13
        q0.a("JavaSocketConnection", "Socket connected to " + this.f51956a + ":");     // Catch: Throwable -> L5 IOException -> L7 UnknownHostException -> L9 ConnectException -> L11 SocketTimeoutException -> L13
        Socket r8 = this.f51959d;
        if (r8 != null) goto L30;
    L33:
        b();
        return;
    L30:
        if (r8.isConnected() == false) goto L33;
        return;
    L36:
        throw new IOException("Cannot resolve host: " + this.f51956a);     // Catch: Throwable -> L5 IOException -> L7 UnknownHostException -> L9 ConnectException -> L11 SocketTimeoutException -> L13
    L5:
        th = move-exception;
        Socket r9 = this.f51959d;
        if (r9 != null) goto L60;
    L61:
        b();
    L62:
        throw th;
    L60:
        if (r9.isConnected() == true) goto L62;
    L11:
        e = move-exception;
        EventListenerTCP r10 = this.f51966k;     // Catch: Throwable -> L5
        if (r10 == null) goto L51;
        r10.connectFailed(new InetSocketAddress(this.f51956a, this.f51962g.j()), e);     // Catch: Throwable -> L5
    L51:
        throw new IOException("Connection refused", e);     // Catch: Throwable -> L5
    L7:
        e = move-exception;
        EventListenerTCP r11 = this.f51966k;     // Catch: Throwable -> L5
        if (r11 == null) goto L41;
        r11.connectFailed(new InetSocketAddress(this.f51956a, this.f51962g.j()), e);     // Catch: Throwable -> L5
    L41:
        throw new IOException("Connection failed", e);     // Catch: Throwable -> L5
    L13:
        e = move-exception;
        EventListenerTCP r12 = this.f51966k;     // Catch: Throwable -> L5
        if (r12 == null) goto L56;
        r12.connectFailed(new InetSocketAddress(this.f51956a, this.f51962g.j()), e);     // Catch: Throwable -> L5
    L56:
        throw new IOException("Connection timeout", e);     // Catch: Throwable -> L5
    L9:
        e = move-exception;
        EventListenerTCP r13 = this.f51966k;     // Catch: Throwable -> L5
        if (r13 == null) goto L46;
        r13.connectFailed(new InetSocketAddress(this.f51956a, this.f51962g.j()), e);     // Catch: Throwable -> L5
    L46:
        throw new IOException("Host unreachable", e);     // Catch: Throwable -> L5
    }

    private JSONObject g() {
        JSONObject r3 = new JSONObject();
        this.f51956a = com.mbridge.msdk.foundation.same.net.utils.d.h().f53908m;     // Catch: Exception -> L9
        int r4 = this.f51962g.j();     // Catch: Exception -> L9
        Map<String, Object> r5 = this.f51962g.b();     // Catch: Exception -> L9
        JSONObject r6 = new JSONObject();     // Catch: Exception -> L9
        if (r5 == null) goto L11;
        Iterator<Map.Entry<String, Object>> r7 = r5.entrySet().iterator();     // Catch: Exception -> L9
    L7:
        if (r7.hasNext() == false) goto L11;
        Map.Entry<String, Object> r8 = r7.next();     // Catch: Exception -> L9
        r6.put(r8.getKey(), r8.getValue());     // Catch: Exception -> L9
    L11:
        r3.put("headers", r6);     // Catch: Exception -> L9
        JSONObject r9 = new JSONObject();     // Catch: Exception -> L9
        r9.put("host", this.f51956a);     // Catch: Exception -> L9
        r9.put("port", r4);     // Catch: Exception -> L9
        Map<String, Object> r10 = this.f51962g.a();     // Catch: Exception -> L9
        if (r10 == null) goto L18;
        JSONObject r11 = new JSONObject();     // Catch: Exception -> L9
        Iterator<Map.Entry<String, Object>> r12 = r10.entrySet().iterator();     // Catch: Exception -> L9
    L15:
        if (r12.hasNext() == false) goto L17;
        Map.Entry<String, Object> r13 = r12.next();     // Catch: Exception -> L9
        r11.put(r13.getKey(), r13.getValue());     // Catch: Exception -> L9
        goto L15
    L17:
        r9.put("data", r11);     // Catch: Exception -> L9
    L18:
        r3.put("body", r9);     // Catch: Exception -> L9
        return r3;
    L9:
        e = move-exception;
        q0.b("JavaSocketConnection", "Failed to prepare request content: " + e.getMessage());
        return r3;
    }

    private void h() {
        if (this.f51964i == null) goto L29;
        EventListenerTCP r3 = this.f51966k;
        if (r3 == null) goto L9;
        r3.callEnd();
    L9:
        if (com.mbridge.msdk.config.component.common.util.c.a(this.f51963h.g()) == false) goto L13;
        this.f51964i.b(this.f51963h);
        return;
    L13:
        if (this.f51963h.g() != 200) goto L18;
        this.f51964i.c(this.f51963h);
        com.mbridge.msdk.config.component.common.network.retry.a r4 = this.f51965j;
        if (r4 == null) goto L28;
        r4.a();
        return;
    L28:
        return;
    L18:
        com.mbridge.msdk.config.component.common.network.retry.a r5 = this.f51965j;
        if (r5 == null) goto L23;
        r5.b();
        return;
    L23:
        if (this.f51962g.g() <= 0) goto L26;
        new com.mbridge.msdk.config.component.common.network.retry.c(this.f51968m, this.f51962g, this.f51964i, this.f51963h).c();
        return;
    L26:
        this.f51964i.d(this.f51963h);
        return;
    }

    private com.mbridge.msdk.config.component.common.network.result.a i() {
        EventListenerTCP r3 = this.f51966k;     // Catch: Exception -> L5 IOException -> L7 SocketTimeoutException -> L9
        if (r3 == null) goto L11;
        r3.responseHeadersStart();     // Catch: Exception -> L5 IOException -> L7 SocketTimeoutException -> L9
    L11:
        byte[] r4 = new byte[8];     // Catch: Exception -> L5 IOException -> L7 SocketTimeoutException -> L9
        if (this.f51961f.read(r4) != 8) goto L14;
        ByteBuffer r5 = ByteBuffer.wrap(r4);     // Catch: Exception -> L5 IOException -> L7 SocketTimeoutException -> L9
        r5.order(ByteOrder.BIG_ENDIAN);     // Catch: Exception -> L5 IOException -> L7 SocketTimeoutException -> L9
        if (r5.get() != 2) goto L18;
        byte r6 = r5.get();     // Catch: Exception -> L5 IOException -> L7 SocketTimeoutException -> L9
        r5.getShort();     // Catch: Exception -> L5 IOException -> L7 SocketTimeoutException -> L9
        int r7 = r5.getInt();     // Catch: Exception -> L5 IOException -> L7 SocketTimeoutException -> L9
        EventListenerTCP r8 = this.f51966k;     // Catch: Exception -> L5 IOException -> L7 SocketTimeoutException -> L9
        if (r8 == null) goto L23;
        r8.responseHeadersEnd();     // Catch: Exception -> L5 IOException -> L7 SocketTimeoutException -> L9
    L23:
        if (r7 <= 0) goto L49;
        EventListenerTCP r9 = this.f51966k;     // Catch: Exception -> L5 IOException -> L7 SocketTimeoutException -> L9
        if (r9 == null) goto L27;
        r9.responseBodyStart();     // Catch: Exception -> L5 IOException -> L7 SocketTimeoutException -> L9
    L27:
        boolean r10 = false;
        if (r6 != 3) goto L30;
        boolean r11 = true;
    L31:
        byte[] r12 = new byte[r7];     // Catch: Exception -> L5 IOException -> L7 SocketTimeoutException -> L9
        new DataInputStream(this.f51961f).readFully(r12);     // Catch: Exception -> L5 IOException -> L7 SocketTimeoutException -> L9
        if (r7 > 2) goto L35;
    L58:
        if (r11 == false) goto L42;
        if (r10 == false) goto L42;
        String r13 = a(r12);     // Catch: Exception -> L40
    L43:
        this.f51963h.b(r13);     // Catch: Exception -> L40
        this.f51963h.c(200);     // Catch: Exception -> L40
        this.f51963h.b(1);     // Catch: Exception -> L40
        EventListenerTCP r14 = this.f51966k;     // Catch: Exception -> L40
        if (r14 == null) goto L51;
        r14.responseBodyEnd(r7);     // Catch: Exception -> L40
    L51:
        return this.f51963h;
    L42:
        r13 = new String(r12);     // Catch: Exception -> L40
    L40:
        e = move-exception;
        return a(1010, 1010, "Failed to process response data: " + e.getMessage());
    L35:
        if (((r12[0] << 8) | (r12[1] & AdConfig.NETWORK_LOAD_LIMIT_DISABLED)) != 8075) goto L58;
        r10 = true;
        goto L58
    L30:
        r11 = false;
        goto L31
    L49:
        this.f51963h.c(200);     // Catch: Exception -> L5 IOException -> L7 SocketTimeoutException -> L9
        this.f51963h.b(1);     // Catch: Exception -> L5 IOException -> L7 SocketTimeoutException -> L9
        goto L51
    L18:
        return a(1008, 1008, "Invalid protocol version");
    L14:
        return a(1008, 1008, "Failed to read response header");
    L9:
        e = move-exception;
        return a(1004, 1004, "Read timeout: " + e.getMessage());
    L7:
        e = move-exception;
        return a(1006, 1006, "Failed to read response: " + e.getMessage());
    L5:
        e = move-exception;
        return a(1999, 1999, "Unknown error while processing response: " + e.getMessage());
    }

    public void a(com.mbridge.msdk.config.component.common.network.retry.a r3) {
        this.f51965j = r3;
    }

    public void c(String r3) {
        this.f51968m = r3;
    }

    public EventListenerTCP e() {
        return this.f51966k;
    }

    @Override // java.lang.Runnable
    public void run() {
        c();
    }

    private void c() {
        this.f51963h = d();
        if (this.f51958c == false) goto L5;
        a(1999, 1999, "Request cancelled");
    L5:
        h();
    }

    public void a() {
        this.f51958c = true;
        b();
    }

    private byte[] a(String r3) throws IOException {
        ByteArrayOutputStream r4 = new ByteArrayOutputStream();
        GZIPOutputStream r5 = new GZIPOutputStream(r4);
        r5.write(r3.getBytes());
        r5.close();
        return r4.toByteArray();
    }

    private String a(byte[] r6) throws IOException {
        if (r6 != null) goto L4;
        return "";
    L4:
        if (r6.length == 0) goto L21;
        ByteArrayInputStream r3 = new ByteArrayInputStream(r6);     // Catch: IOException -> L10
        GZIPInputStream r7 = new GZIPInputStream(r3);     // Catch: IOException -> L10
        ByteArrayOutputStream r4 = new ByteArrayOutputStream();     // Catch: IOException -> L10
        byte[] r5 = new byte[1024];     // Catch: IOException -> L10
    L7:
        int r8 = r7.read(r5);     // Catch: IOException -> L10
        if (r8 <= 0) goto L12;
        r4.write(r5, 0, r8);     // Catch: IOException -> L10
        goto L7
    L12:
        r7.close();     // Catch: IOException -> L10
        r3.close();     // Catch: IOException -> L10
        r4.close();     // Catch: IOException -> L10
        return r4.toString();
    L10:
        e = move-exception;
        q0.b("JavaSocketConnection", "Failed to decompress GZIP data: " + e.getMessage());
        throw e;
    L21:
        return "";
    }

    private com.mbridge.msdk.config.component.common.network.result.a a(int r3, int r4, String r5) {
        this.f51963h.a(r5);
        this.f51963h.c(r3);
        this.f51963h.a(r4);
        this.f51963h.b(2);
        EventListenerTCP r6 = this.f51966k;
        if (r6 == null) goto L6;
        r6.callFailed(new IOException(r5));
    L6:
        return this.f51963h;
    }

    private void b() {
        OutputStream r3 = this.f51960e;
        if (r3 != null) goto L45;
    L13:
        InputStream r4 = this.f51961f;
        if (r4 != null) goto L39;
    L24:
        Socket r5 = this.f51959d;
        if (r5 != null) goto L41;
    L35:
        q0.a("JavaSocketConnection", "All resources closed");
        return;
    L41:
        r5.close();     // Catch: Throwable -> L28 IOException -> L30
    L32:
        this.f51959d = null;
        goto L35
    L30:
        e = move-exception;
        q0.b("JavaSocketConnection", "Error closing socket: " + e.getMessage());     // Catch: Throwable -> L28
    L28:
        th = move-exception;
        this.f51959d = null;
        throw th;
    L39:
        r4.close();     // Catch: Throwable -> L17 IOException -> L19
    L21:
        this.f51961f = null;
        goto L24
    L19:
        e = move-exception;
        q0.b("JavaSocketConnection", "Error closing input stream: " + e.getMessage());     // Catch: Throwable -> L17
    L17:
        th = move-exception;
        this.f51961f = null;
        throw th;
    L45:
        r3.close();     // Catch: Throwable -> L6 IOException -> L8
    L10:
        this.f51960e = null;
        goto L13
    L8:
        e = move-exception;
        q0.b("JavaSocketConnection", "Error closing output stream: " + e.getMessage());     // Catch: Throwable -> L6
    L6:
        th = move-exception;
        this.f51960e = null;
        throw th;
    }
}
