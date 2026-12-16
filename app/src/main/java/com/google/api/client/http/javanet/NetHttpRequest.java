package com.google.api.client.http.javanet;

import com.google.api.client.http.LowLevelHttpRequest;
import com.google.api.client.http.LowLevelHttpResponse;
import com.google.api.client.util.Preconditions;
import java.io.IOException;
import java.io.OutputStream;
import java.net.HttpURLConnection;

/* JADX INFO: loaded from: classes4.dex */
final class NetHttpRequest extends LowLevelHttpRequest {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final HttpURLConnection f35293e;

    NetHttpRequest(HttpURLConnection r3) {
        this.f35293e = r3;
        r3.setInstanceFollowRedirects(false);
    }

    @Override // com.google.api.client.http.LowLevelHttpRequest
    public void a(String r3, String r4) {
        this.f35293e.addRequestProperty(r3, r4);
    }

    @Override // com.google.api.client.http.LowLevelHttpRequest
    public LowLevelHttpResponse b() {
        HttpURLConnection r3 = this.f35293e;
        if (f() == null) goto L39;
        String r4 = e();
        if (r4 == null) goto L7;
        a("Content-Type", r4);
    L7:
        String r5 = c();
        if (r5 == null) goto L10;
        a("Content-Encoding", r5);
    L10:
        long r6 = d();
        if (r6 < 0) goto L13;
        a("Content-Length", Long.toString(r6));
    L13:
        String r7 = r3.getRequestMethod();
        boolean r8 = false;
        if ("POST".equals(r7) == false) goto L16;
    L21:
        r3.setDoOutput(true);
        if (r6 >= 0) goto L24;
    L26:
        r3.setChunkedStreamingMode(0);
    L27:
        OutputStream r9 = r3.getOutputStream();
        f().writeTo(r9);     // Catch: Throwable -> L30
        r9.close();
    L30:
        th = move-exception;
        r9.close();     // Catch: IOException -> L38
    L32:
        throw th;
    L24:
        if (r6 > 2147483647L) goto L26;
        r3.setFixedLengthStreamingMode((int) r6);
        goto L27
    L16:
        if ("PUT".equals(r7) == true) goto L21;
        if (r6 != 0) goto L20;
        r8 = true;
    L20:
        Preconditions.c(r8, "%s with non-zero content length is not supported", new Object[]{r7});
    L39:
        r3.connect();     // Catch: Throwable -> L35
        return new NetHttpResponse(r3);
    L35:
        th = move-exception;
        r3.disconnect();
        throw th;
    }

    @Override // com.google.api.client.http.LowLevelHttpRequest
    public void k(int r3, int r4) {
        this.f35293e.setReadTimeout(r4);
        this.f35293e.setConnectTimeout(r3);
    }
}
