package com.mbridge.msdk.tracker.network.toolbox;

import com.mbridge.msdk.foundation.same.net.MBridgeHostnameVerifier;
import com.mbridge.msdk.tracker.network.t;
import cz.msebera.android.httpclient.client.methods.HttpPatch;
import java.io.DataOutputStream;
import java.io.FilterInputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.net.HttpURLConnection;
import java.net.URL;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import javax.net.ssl.HttpsURLConnection;
import javax.net.ssl.SSLSocketFactory;

/* JADX INFO: loaded from: classes5.dex */
public class h extends com.mbridge.msdk.tracker.network.toolbox.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final SSLSocketFactory f57118a;

    static class a extends FilterInputStream {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final HttpURLConnection f57119a;

        a(HttpURLConnection r3) {
            super(h.a(r3));
            this.f57119a = r3;
        }

        @Override // java.io.FilterInputStream, java.io.InputStream, java.io.Closeable, java.lang.AutoCloseable
        public void close() throws IOException {
            super.close();
            this.f57119a.disconnect();
        }
    }

    public interface b {
    }

    public h() {
        this(null);
    }

    private static boolean a(int r3, int r4) {
        if (r3 != 4) goto L5;
        return false;
    L5:
        if (100 > r4) goto L9;
        if (r4 >= 200) goto L9;
        return false;
    L9:
        if (r4 != 204) goto L11;
        return false;
    L11:
        if (r4 == 304) goto L18;
        return true;
    L18:
        return false;
    }

    private static InputStream b(HttpURLConnection r3) {
        return r3.getInputStream();
    L5:
        return r3.getErrorStream();
    }

    public h(b r3) {
        this(r3, null);
    }

    static /* synthetic */ InputStream a(HttpURLConnection r3) {
        return b(r3);
    }

    public h(b r3, SSLSocketFactory r4) {
        this.f57118a = r4;
    }

    @Override // com.mbridge.msdk.tracker.network.toolbox.a
    public g a(t<?> r6, Map<String, String> r7) throws IOException {
        if (r6.g() != 0) goto L5;
        String r3 = d.a(r6.t(), r6);
    L6:
        HashMap r4 = new HashMap();
        r4.putAll(r7);
        r4.putAll(r6.f());
        HttpsURLConnection r8 = a(new URL(r3), r6);
        Iterator r5 = r4.keySet().iterator();     // Catch: Throwable -> L11
    L9:
        if (r5.hasNext() == false) goto L13;
        String r9 = (String) r5.next();     // Catch: Throwable -> L11
        r8.setRequestProperty(r9, (String) r4.get(r9));     // Catch: Throwable -> L11
        goto L9
    L13:
        b(r8, r6);     // Catch: Throwable -> L11
        int r10 = r8.getResponseCode();     // Catch: Throwable -> L11
        if (r10 == (-1)) goto L24;
        if (a(r6.g(), r10) == true) goto L22;
        g r11 = new g(r10, a(r8.getHeaderFields()));     // Catch: Throwable -> L11
        r8.disconnect();
        return r11;
    L22:
        return new g(r10, a(r8.getHeaderFields()), r8.getContentLength(), a(r6, r8));
    L24:
        throw new IOException("Could not retrieve response code from HttpUrlConnection.");     // Catch: Throwable -> L11
    L11:
        th = move-exception;
        if (0 != 0) goto L27;
        r8.disconnect();
    L27:
        throw th;
    L5:
        r3 = r6.t();
        goto L6
    }

    void b(HttpURLConnection r3, t<?> r4) throws IOException {
        switch(r4.g()) {
            case 0: goto L20;
            case 1: goto L18;
            case 2: goto L16;
            case 3: goto L14;
            case 4: goto L12;
            case 5: goto L10;
            case 6: goto L8;
            case 7: goto L6;
            default: goto L5;
        };
    L6:
        r3.setRequestMethod(HttpPatch.METHOD_NAME);
        a(r3, r4);
        return;
    L8:
        r3.setRequestMethod("TRACE");
        return;
    L10:
        r3.setRequestMethod("OPTIONS");
        return;
    L12:
        r3.setRequestMethod("HEAD");
        return;
    L14:
        r3.setRequestMethod("DELETE");
        return;
    L16:
        r3.setRequestMethod("PUT");
        a(r3, r4);
        return;
    L18:
        r3.setRequestMethod("POST");
        a(r3, r4);
        return;
    L20:
        r3.setRequestMethod("GET");
        return;
    L5:
        throw new IllegalStateException("Unknown method type.");
    }

    static List<com.mbridge.msdk.tracker.network.g> a(Map<String, List<String>> r6) {
        ArrayList r3 = new ArrayList(r6.size());
        Iterator<Map.Entry<String, List<String>>> r7 = r6.entrySet().iterator();
    L4:
        if (r7.hasNext() == false) goto L11;
        Map.Entry<String, List<String>> r4 = r7.next();
        if (r4.getKey() == null) goto L4;
        Iterator<String> r5 = r4.getValue().iterator();
    L9:
        if (r5.hasNext() == false) goto L4;
        String r8 = r5.next();
        r3.add(new com.mbridge.msdk.tracker.network.g(r4.getKey(), r8));
        goto L9
    L11:
        return r3;
    }

    protected InputStream a(t<?> r3, HttpURLConnection r4) {
        return new a(r4);
    }

    protected HttpsURLConnection a(URL r3) throws IOException {
        HttpsURLConnection r4 = (HttpsURLConnection) r3.openConnection();
        r4.setHostnameVerifier(new MBridgeHostnameVerifier(r3));
        r4.setInstanceFollowRedirects(HttpURLConnection.getFollowRedirects());
        return r4;
    }

    private HttpsURLConnection a(URL r3, t<?> r4) throws IOException {
        HttpsURLConnection r5 = a(r3);
        int r6 = r4.q();
        r5.setConnectTimeout(r6);
        r5.setReadTimeout(r6);
        r5.setUseCaches(false);
        r5.setDoInput(true);
        if ("https".equals(r3.getProtocol()) == false) goto L7;
        SSLSocketFactory r7 = this.f57118a;
        if (r7 == null) goto L7;
        r5.setSSLSocketFactory(r7);
    L7:
        return r5;
    }

    private void a(HttpURLConnection r3, t<?> r4) throws IOException {
        byte[] r5 = r4.b();
        if (r5 == null) goto L6;
        a(r3, r4, r5);
        return;
    }

    private void a(HttpURLConnection r3, t<?> r4, byte[] r5) throws IOException {
        r3.setDoOutput(true);
        if (r3.getRequestProperties().containsKey("Content-Type") == true) goto L5;
        r3.setRequestProperty("Content-Type", r4.c());
    L5:
        DataOutputStream r6 = new DataOutputStream(a(r4, r3, r5.length));
        r6.write(r5);
        r6.close();
    }

    protected OutputStream a(t<?> r3, HttpURLConnection r4, int r5) throws IOException {
        return r4.getOutputStream();
    }
}
