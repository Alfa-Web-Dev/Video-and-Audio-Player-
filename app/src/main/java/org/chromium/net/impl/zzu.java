package org.chromium.net.impl;

import androidx.annotation.RequiresApi;
import androidx.annotation.RequiresExtension;
import java.util.List;
import java.util.Map;
import org.chromium.net.UrlResponseInfo;

/* JADX INFO: loaded from: classes7.dex */
@RequiresExtension(extension = 31, version = 7)
@RequiresApi(31)
final class zzu extends UrlResponseInfo {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final android.net.http.UrlResponseInfo f98320a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final String f98321b;

    private zzu(android.net.http.UrlResponseInfo r3, String r4) {
        this.f98320a = r3;
        this.f98321b = r4;
    }

    public static zzu a(android.net.http.UrlResponseInfo r3) {
        if (c(r3) == false) goto L6;
        return null;
    L6:
        return new zzu(r3, null);
    }

    public static zzu b(android.net.http.UrlResponseInfo r3) {
        if (c(r3) == false) goto L7;
        return null;
    L7:
        return new zzu(r3, ":0");
    }

    private static boolean c(android.net.http.UrlResponseInfo r3) {
        if (r3 != null) goto L9;
        return true;
    L9:
        androidx.media3.datasource.q.a(r3);     // Catch: NullPointerException -> L8
        return false;
    L8:
        return true;
    }

    @Override // org.chromium.net.UrlResponseInfo
    public final Map getAllHeaders() {
        return androidx.media3.datasource.n.a(androidx.media3.datasource.s.a(this.f98320a));
    }

    @Override // org.chromium.net.UrlResponseInfo
    public final List getAllHeadersAsList() {
        return androidx.media3.datasource.t.a(androidx.media3.datasource.s.a(this.f98320a));
    }

    @Override // org.chromium.net.UrlResponseInfo
    public final int getHttpStatusCode() {
        return androidx.media3.datasource.k.a(this.f98320a);
    }

    @Override // org.chromium.net.UrlResponseInfo
    public final String getHttpStatusText() {
        return androidx.media3.datasource.p.a(this.f98320a);
    }

    @Override // org.chromium.net.UrlResponseInfo
    public final String getNegotiatedProtocol() {
        return d2.a(this.f98320a);
    }

    @Override // org.chromium.net.UrlResponseInfo
    public final String getProxyServer() {
        return this.f98321b;
    }

    @Override // org.chromium.net.UrlResponseInfo
    public final long getReceivedByteCount() {
        return e2.a(this.f98320a);
    }

    @Override // org.chromium.net.UrlResponseInfo
    public final String getUrl() {
        return androidx.media3.datasource.q.a(this.f98320a);
    }

    @Override // org.chromium.net.UrlResponseInfo
    public final List getUrlChain() {
        return g2.a(this.f98320a);
    }

    @Override // org.chromium.net.UrlResponseInfo
    public final boolean wasCached() {
        return f2.a(this.f98320a);
    }
}
