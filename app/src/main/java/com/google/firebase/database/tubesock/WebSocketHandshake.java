package com.google.firebase.database.tubesock;

import android.util.Base64;
import java.net.URI;
import java.nio.charset.Charset;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;

/* JADX INFO: loaded from: classes4.dex */
class WebSocketHandshake {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private URI f43710a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private String f43711b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private String f43712c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private Map f43713d;

    public WebSocketHandshake(URI r3, String r4, Map r5) {
        this.f43712c = null;
        this.f43710a = r3;
        this.f43711b = r4;
        this.f43713d = r5;
        this.f43712c = a();
    }

    private String a() {
        byte[] r3 = new byte[16];
        int r4 = 0;
    L3:
        if (r4 >= 16) goto L6;
        r3[r4] = (byte) d(0, 255);
        r4 = r4 + 1;
        goto L3
    L6:
        return Base64.encodeToString(r3, 2);
    }

    private String b(LinkedHashMap r5) {
        String r3 = new String();
        Iterator r4 = r5.keySet().iterator();
    L4:
        if (r4.hasNext() == false) goto L6;
        String r6 = (String) r4.next();
        r3 = r3 + r6 + ": " + ((String) r5.get(r6)) + "\r\n";
        goto L4
    L6:
        return r3;
    }

    private int d(int r5, int r6) {
        return (int) ((Math.random() * ((double) r6)) + ((double) r5));
    }

    public byte[] c() {
        String r3 = this.f43710a.getPath();
        String r4 = this.f43710a.getQuery();
        StringBuilder r5 = new StringBuilder();
        r5.append(r3);
        if (r4 != null) goto L5;
        String r6 = "";
    L6:
        r5.append(r6);
        String r7 = r5.toString();
        String r8 = this.f43710a.getHost();
        if (this.f43710a.getPort() == (-1)) goto L9;
        r8 = r8 + ":" + this.f43710a.getPort();
    L9:
        LinkedHashMap r9 = new LinkedHashMap();
        r9.put("Host", r8);
        r9.put("Upgrade", "websocket");
        r9.put("Connection", "Upgrade");
        r9.put("Sec-WebSocket-Version", "13");
        r9.put("Sec-WebSocket-Key", this.f43712c);
        String r10 = this.f43711b;
        if (r10 == null) goto L12;
        r9.put("Sec-WebSocket-Protocol", r10);
    L12:
        Map r11 = this.f43713d;
        if (r11 == null) goto L20;
        Iterator r12 = r11.keySet().iterator();
    L16:
        if (r12.hasNext() == false) goto L20;
        String r13 = (String) r12.next();
        if (r9.containsKey(r13) == true) goto L16;
        r9.put(r13, (String) this.f43713d.get(r13));
    L20:
        byte[] r14 = ((("GET " + r7 + " HTTP/1.1\r\n") + b(r9)) + "\r\n").getBytes(Charset.defaultCharset());
        byte[] r15 = new byte[r14.length];
        System.arraycopy(r14, 0, r15, 0, r14.length);
        return r15;
    L5:
        r6 = "?" + r4;
        goto L6
    }

    public void e(HashMap r4) {
        if ("websocket".equals(r4.get("upgrade")) == false) goto L10;
        if ("upgrade".equals(r4.get("connection")) == false) goto L8;
        return;
    L8:
        throw new WebSocketException("connection failed: missing header field in server handshake: Connection");
    L10:
        throw new WebSocketException("connection failed: missing header field in server handshake: Upgrade");
    }

    public void f(String r4) {
        int r5 = Integer.parseInt(r4.substring(9, 12));
        if (r5 == 407) goto L14;
        if (r5 == 404) goto L12;
        if (r5 != 101) goto L10;
        return;
    L10:
        throw new WebSocketException("connection failed: unknown status code " + r5);
    L12:
        throw new WebSocketException("connection failed: 404 not found");
    L14:
        throw new WebSocketException("connection failed: proxy authentication not supported");
    }
}
