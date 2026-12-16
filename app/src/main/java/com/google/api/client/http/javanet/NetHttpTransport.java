package com.google.api.client.http.javanet;

import com.google.api.client.http.HttpTransport;
import com.google.api.client.http.LowLevelHttpRequest;
import com.google.api.client.util.Preconditions;
import java.net.HttpURLConnection;
import java.net.URL;
import java.util.Arrays;
import javax.net.ssl.HostnameVerifier;
import javax.net.ssl.HttpsURLConnection;
import javax.net.ssl.SSLSocketFactory;

/* JADX INFO: loaded from: classes4.dex */
public final class NetHttpTransport extends HttpTransport {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private static final String[] f35301f = null;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final ConnectionFactory f35302c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final SSLSocketFactory f35303d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final HostnameVerifier f35304e;

    public static final class Builder {
    }

    static {
        String[] r3 = {"DELETE", "GET", "HEAD", "OPTIONS", "POST", "PUT", "TRACE"};
        f35301f = r3;
        Arrays.sort(r3);
    }

    public NetHttpTransport() {
        this(null, null, null);
    }

    @Override // com.google.api.client.http.HttpTransport
    protected /* bridge */ /* synthetic */ LowLevelHttpRequest b(String r3, String r4) {
        return f(r3, r4);
    }

    @Override // com.google.api.client.http.HttpTransport
    public boolean e(String r3) {
        if (Arrays.binarySearch(f35301f, r3) < 0) goto L6;
        return true;
    L6:
        return false;
    }

    protected NetHttpRequest f(String r4, String r5) {
        Preconditions.c(e(r4), "HTTP method %s not supported", new Object[]{r4});
        URL r3 = new URL(r5);
        HttpURLConnection r6 = this.f35302c.a(r3);
        r6.setRequestMethod(r4);
        if ((r6 instanceof HttpsURLConnection) == false) goto L11;
        HttpsURLConnection r7 = (HttpsURLConnection) r6;
        HostnameVerifier r8 = this.f35304e;
        if (r8 == null) goto L7;
        r7.setHostnameVerifier(r8);
    L7:
        SSLSocketFactory r9 = this.f35303d;
        if (r9 == null) goto L11;
        r7.setSSLSocketFactory(r9);
    L11:
        return new NetHttpRequest(r6);
    }

    NetHttpTransport(ConnectionFactory r3, SSLSocketFactory r4, HostnameVerifier r5) {
        if (r3 != null) goto L5;
        r3 = new DefaultConnectionFactory();
    L5:
        this.f35302c = r3;
        this.f35303d = r4;
        this.f35304e = r5;
    }
}
