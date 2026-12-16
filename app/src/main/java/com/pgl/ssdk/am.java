package com.pgl.ssdk;

import android.content.Context;
import android.text.TextUtils;
import android.util.Pair;
import com.tiktok.util.UrlConst;
import java.io.ByteArrayOutputStream;
import java.io.InputStream;
import java.io.OutputStream;
import java.net.HttpURLConnection;
import java.net.Proxy;
import java.net.URL;
import java.net.URLConnection;
import java.util.Locale;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes5.dex */
public abstract class am {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static String f58638a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private HttpURLConnection f58639b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private Context f58640c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private int f58641d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private int f58642e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private byte[] f58643f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private int f58644g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private byte[] f58645h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private int f58646i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private int f58647j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private int f58648k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private boolean f58649l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private Runnable f58650m;

    class a implements Runnable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ am f58651a;

        a(am r3) {
            this.f58651a = r3;
        }

        @Override // java.lang.Runnable
        public void run() {
            if (am.a(this.f58651a) != 0) goto L6;
            an.c();
        L6:
            if (am.c(this.f58651a) == false) goto L8;
            return;
        L8:
            if (am.a(this.f58651a) >= am.d(this.f58651a)) goto L12;
            am.b(this.f58651a);
            ar.a(this);
            return;
        }
    }

    public am(Context r3) {
        this.f58639b = null;
        this.f58644g = -1;
        this.f58645h = null;
        this.f58646i = 10000;
        this.f58647j = 0;
        this.f58648k = 2;
        this.f58649l = true;
        this.f58650m = new a(this);
        this.f58640c = r3;
    }

    static /* synthetic */ int a(am r3) {
        return r3.f58647j;
    }

    static /* synthetic */ int b(am r3) {
        int r4 = r3.f58647j;
        r3.f58647j = r4 + 1;
        return r4;
    }

    private boolean c() {
        String r3 = an.a(this.f58640c);     // Catch: Throwable -> L40
        if (TextUtils.isEmpty(r3) == false) goto L10;
        an.b(this.f58640c);     // Catch: Throwable -> L40
        HttpURLConnection r4 = this.f58639b;
        if (r4 == null) goto L9;
        r4.disconnect();
        this.f58639b = null;
    L9:
        return false;
    L10:
        String r5 = r3 + a();     // Catch: Throwable -> L40
        if (r5.startsWith(UrlConst.HTTPS) == false) goto L13;
    L15:
        URL r6 = new URL(r5);     // Catch: Throwable -> L40
        if (this.f58649l == false) goto L19;
        URLConnection r7 = r6.openConnection(Proxy.NO_PROXY);     // Catch: Throwable -> L40
    L18:
        HttpURLConnection r8 = (HttpURLConnection) r7;     // Catch: Throwable -> L40
        this.f58639b = r8;     // Catch: Throwable -> L40
        r8.setConnectTimeout(this.f58646i);     // Catch: Throwable -> L40
        this.f58639b.setReadTimeout(this.f58646i);     // Catch: Throwable -> L40
        a(this.f58641d);     // Catch: Throwable -> L40
        b(this.f58642e);     // Catch: Throwable -> L40
        byte[] r9 = this.f58643f;     // Catch: Throwable -> L40
        if (r9 != null) goto L23;
    L25:
        this.f58639b.connect();     // Catch: Throwable -> L40
        this.f58644g = this.f58639b.getResponseCode();     // Catch: Throwable -> L40
        InputStream r10 = this.f58639b.getInputStream();     // Catch: Throwable -> L40
        byte[] r11 = a(r10);     // Catch: Throwable -> L51
        this.f58645h = r11;     // Catch: Throwable -> L51
        int r12 = this.f58644g;     // Catch: Throwable -> L51
        if (r12 != 200) goto L35;
        a(r12, r11);     // Catch: Throwable -> L51
        HttpURLConnection r13 = this.f58639b;
        if (r13 == null) goto L32;
        r13.disconnect();
        this.f58639b = null;
    L32:
        if (r10 != null) goto L52;
    L34:
        return true;
    L52:
        r10.close();     // Catch: Throwable -> L49
        goto L34
    L35:
        HttpURLConnection r14 = this.f58639b;
        if (r14 == null) goto L38;
        r14.disconnect();
        this.f58639b = null;
    L38:
        if (r10 != null) goto L54;
    L47:
        an.b(this.f58640c);
        return false;
    L54:
        r10.close();     // Catch: Throwable -> L50
    L41:
        HttpURLConnection r15 = this.f58639b;
        if (r15 == null) goto L44;
        r15.disconnect();
        this.f58639b = null;
    L44:
        if (r10 != null) goto L54;
    L23:
        if (r9.length <= 0) goto L25;
        this.f58639b.setDoOutput(true);     // Catch: Throwable -> L40
        OutputStream r16 = this.f58639b.getOutputStream();     // Catch: Throwable -> L40
        r16.write(this.f58643f);     // Catch: Throwable -> L40
        r16.flush();     // Catch: Throwable -> L40
        r16.close();     // Catch: Throwable -> L40
        goto L25
    L19:
        r7 = r6.openConnection();     // Catch: Throwable -> L40
        goto L18
    L13:
        if (r5.startsWith("http://") == true) goto L15;
        r5 = UrlConst.HTTPS.concat(r5);     // Catch: Throwable -> L40
    L40:
        r10 = null;
        goto L41
    }

    static /* synthetic */ int d(am r3) {
        return r3.f58648k;
    }

    abstract String a();

    abstract void a(int r3, byte[] r4);

    private void a(int r3) {
        if (r3 != 1) goto L5;
        String r4 = "POST";
    L18:
        this.f58639b.setRequestMethod(r4);
        return;
    L5:
        if (r3 != 3) goto L7;
        r4 = "PUT";
        goto L18
    L7:
        if (r3 != 4) goto L9;
        r4 = "DELETE";
        goto L18
    L9:
        if (r3 != 5) goto L11;
        r4 = "HEAD";
        goto L18
    L11:
        if (r3 == 6) goto L13;
        r4 = "GET";
        goto L18
    L13:
        r4 = "TRACE";
        goto L18
    }

    private void b() {
        if (this.f58639b == null) goto L33;
        JSONObject r3 = new JSONObject();
        if (TextUtils.isEmpty(f58638a) == true) goto L11;
        r3.put("ipv6", f58638a);     // Catch: Exception -> L27
    L11:
        if (TextUtils.isEmpty(com.pgl.ssdk.ces.c.c()) == true) goto L15;
        r3.put("gaid", com.pgl.ssdk.ces.c.c());     // Catch: Exception -> L27
    L15:
        r3.put("region", an.a());     // Catch: Exception -> L27
        Pair<Integer, String> r4 = aq.a(r3.toString());     // Catch: Exception -> L27
        if (r4 == null) goto L30;
        Object r5 = r4.first;     // Catch: Exception -> L27
        if (r5 != null) goto L20;
        return;
    L20:
        if (r4.second == null) goto L32;
        HttpURLConnection r6 = this.f58639b;     // Catch: Exception -> L27
        r6.addRequestProperty("cypher", String.valueOf(r5));     // Catch: Exception -> L27
        HttpURLConnection r7 = this.f58639b;     // Catch: Exception -> L27
        r7.addRequestProperty("transfer-param", (String) r4.second);     // Catch: Exception -> L27
        return;
    L32:
        return;
    L30:
        return;
    L34:
        return;
    }

    static /* synthetic */ boolean c(am r3) {
        return r3.c();
    }

    private void b(int r6) {
        if (r6 != 1) goto L5;
        String r7 = "application/json; charset=utf-8";
    L10:
        if (r7.isEmpty() == true) goto L12;
        this.f58639b.addRequestProperty("Content-Type", r7);
    L12:
        String r8 = an.b();
        if (r8 == null) goto L15;
        this.f58639b.addRequestProperty("x-pangle-target-idc", r8);
    L15:
        b();
        String r9 = Locale.getDefault().getLanguage();     // Catch: Throwable -> L24
        if (r9.equalsIgnoreCase("zh") == false) goto L21;
        HttpURLConnection r3 = this.f58639b;     // Catch: Throwable -> L24
        StringBuilder r4 = new StringBuilder();     // Catch: Throwable -> L24
        r4.append(Locale.getDefault().toString());     // Catch: Throwable -> L24
        r4.append(",");     // Catch: Throwable -> L24
        r4.append(r9);     // Catch: Throwable -> L24
        String r10 = ";q=0.9";
    L20:
        r4.append(r10);     // Catch: Throwable -> L24
        r3.addRequestProperty("Accept-Language", r4.toString());     // Catch: Throwable -> L24
        return;
    L21:
        r3 = this.f58639b;     // Catch: Throwable -> L24
        r4 = new StringBuilder();     // Catch: Throwable -> L24
        r4.append(Locale.getDefault().toString());     // Catch: Throwable -> L24
        r4.append(",");     // Catch: Throwable -> L24
        r4.append(r9);     // Catch: Throwable -> L24
        r10 = ";q=0.9,en-US;q=0.6,en;q=0.4";
    L27:
        return;
    L5:
        if (r6 == 2) goto L7;
        r7 = "";
        goto L10
    L7:
        r7 = "application/octet-stream";
        goto L10
    }

    public void a(int r3, int r4, byte[] r5) {
        b(r3, r4, r5);
        ar.a(this.f58650m);
    }

    public static synchronized void a(String r3) {
        monitor-enter(am.class);
    L10:
        th = move-exception;
        throw th;
    L5:
        if (TextUtils.isEmpty(r3) == false) goto L7;
    L12:
        monitor-exit(am.class);
        return;
    L7:
        if (r3.equals(f58638a) == true) goto L12;
        f58638a = r3;     // Catch: Throwable -> L10
        goto L12
    }

    private void b(int r3, int r4, byte[] r5) {
        this.f58641d = r3;
        this.f58642e = r4;
        this.f58643f = r5;
    }

    private byte[] a(InputStream r6) {
        ByteArrayOutputStream r3 = new ByteArrayOutputStream();
        byte[] r4 = new byte[1024];
    L3:
        int r5 = r6.read(r4, 0, 1024);
        if (r5 <= 0) goto L7;
        r3.write(r4, 0, r5);
        goto L3
    L7:
        return r3.toByteArray();
    }
}
