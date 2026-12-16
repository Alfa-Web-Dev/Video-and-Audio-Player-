package com.google.api.client.http.javanet;

import com.google.api.client.http.LowLevelHttpResponse;
import java.io.FilterInputStream;
import java.io.IOException;
import java.io.InputStream;
import java.net.HttpURLConnection;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: classes4.dex */
final class NetHttpResponse extends LowLevelHttpResponse {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final HttpURLConnection f35294a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final int f35295b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final String f35296c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final ArrayList f35297d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final ArrayList f35298e;

    private final class SizeValidatingInputStream extends FilterInputStream {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private long f35299a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ NetHttpResponse f35300b;

        public SizeValidatingInputStream(NetHttpResponse r3, InputStream r4) {
            this.f35300b = r3;
            super(r4);
            this.f35299a = 0;
        }

        private void d() {
            long r3 = this.f35300b.k();
            if (r3 == (-1)) goto L13;
            long r4 = this.f35299a;
            if (r4 != 0) goto L8;
            return;
        L8:
            if (r4 >= r3) goto L14;
            long r5 = this.f35299a;
            StringBuilder r6 = new StringBuilder(102);
            r6.append("Connection closed prematurely: bytesRead = ");
            r6.append(r5);
            r6.append(", Content-Length = ");
            r6.append(r3);
            throw new IOException(r6.toString());
        L14:
            return;
        }

        @Override // java.io.FilterInputStream, java.io.InputStream
        public int read(byte[] r3, int r4, int r5) {
            int r6 = ((FilterInputStream) this).in.read(r3, r4, r5);
            if (r6 != (-1)) goto L6;
            d();
            return r6;
        L6:
            this.f35299a += (long) r6;
            return r6;
        }

        @Override // java.io.FilterInputStream, java.io.InputStream
        public int read() {
            int r3 = ((FilterInputStream) this).in.read();
            if (r3 != (-1)) goto L6;
            d();
            return r3;
        L6:
            this.f35299a++;
            return r3;
        }
    }

    NetHttpResponse(HttpURLConnection r6) {
        ArrayList r3 = new ArrayList();
        this.f35297d = r3;
        ArrayList r4 = new ArrayList();
        this.f35298e = r4;
        this.f35294a = r6;
        int r5 = r6.getResponseCode();
        if (r5 != (-1)) goto L5;
        r5 = 0;
    L5:
        this.f35295b = r5;
        this.f35296c = r6.getResponseMessage();
        Iterator<Map.Entry<String, List<String>>> r7 = r6.getHeaderFields().entrySet().iterator();
    L7:
        if (r7.hasNext() == false) goto L16;
        Map.Entry<String, List<String>> r8 = r7.next();
        String r9 = r8.getKey();
        if (r9 == null) goto L7;
        Iterator<String> r10 = r8.getValue().iterator();
    L12:
        if (r10.hasNext() == false) goto L7;
        String r11 = r10.next();
        if (r11 == null) goto L12;
        r3.add(r9);
        r4.add(r11);
        goto L12
    }

    @Override // com.google.api.client.http.LowLevelHttpResponse
    public void a() {
        this.f35294a.disconnect();
    }

    @Override // com.google.api.client.http.LowLevelHttpResponse
    public InputStream b() {
        InputStream r3 = this.f35294a.getInputStream();     // Catch: IOException -> L4
    L5:
        if (r3 != null) goto L8;
        return null;
    L8:
        return new SizeValidatingInputStream(this, r3);
    L4:
        r3 = this.f35294a.getErrorStream();
        goto L5
    }

    @Override // com.google.api.client.http.LowLevelHttpResponse
    public String c() {
        return this.f35294a.getContentEncoding();
    }

    @Override // com.google.api.client.http.LowLevelHttpResponse
    public String d() {
        return this.f35294a.getHeaderField("Content-Type");
    }

    @Override // com.google.api.client.http.LowLevelHttpResponse
    public int e() {
        return this.f35297d.size();
    }

    @Override // com.google.api.client.http.LowLevelHttpResponse
    public String f(int r3) {
        return (String) this.f35297d.get(r3);
    }

    @Override // com.google.api.client.http.LowLevelHttpResponse
    public String g(int r3) {
        return (String) this.f35298e.get(r3);
    }

    @Override // com.google.api.client.http.LowLevelHttpResponse
    public String h() {
        return this.f35296c;
    }

    @Override // com.google.api.client.http.LowLevelHttpResponse
    public int i() {
        return this.f35295b;
    }

    @Override // com.google.api.client.http.LowLevelHttpResponse
    public String j() {
        String r3 = this.f35294a.getHeaderField(0);
        if (r3 != null) goto L5;
        return null;
    L5:
        if (r3.startsWith("HTTP/1.") == false) goto L9;
        return r3;
    L9:
        return null;
    }

    public long k() {
        String r3 = this.f35294a.getHeaderField("Content-Length");
        if (r3 != null) goto L7;
        return -1;
    L7:
        return Long.parseLong(r3);
    }
}
