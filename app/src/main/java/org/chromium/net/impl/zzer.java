package org.chromium.net.impl;

import java.util.Collections;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.concurrent.atomic.AtomicLong;
import org.chromium.net.UrlResponseInfo;

/* JADX INFO: loaded from: classes7.dex */
public final class zzer extends UrlResponseInfo {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final List f98270a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final int f98271b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final String f98272c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final boolean f98273d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final String f98274e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final String f98275f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final AtomicLong f98276g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final zzeq f98277h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private final boolean f98278i;

    public zzer(List r3, int r4, String r5, List r6, boolean r7, String r8, String r9, long r10, boolean r11) {
        this.f98270a = Collections.unmodifiableList(r3);
        this.f98271b = r4;
        this.f98272c = r5;
        this.f98277h = new zzeq(Collections.unmodifiableList(r6));
        this.f98273d = r7;
        this.f98274e = r8;
        this.f98275f = r9;
        this.f98276g = new AtomicLong(r10);
        this.f98278i = r11;
    }

    final boolean a() {
        return this.f98278i;
    }

    @Override // org.chromium.net.UrlResponseInfo
    public final Map getAllHeaders() {
        return this.f98277h.getAsMap();
    }

    @Override // org.chromium.net.UrlResponseInfo
    public final List getAllHeadersAsList() {
        return this.f98277h.getAsList();
    }

    @Override // org.chromium.net.UrlResponseInfo
    public final int getHttpStatusCode() {
        return this.f98271b;
    }

    @Override // org.chromium.net.UrlResponseInfo
    public final String getHttpStatusText() {
        return this.f98272c;
    }

    @Override // org.chromium.net.UrlResponseInfo
    public final String getNegotiatedProtocol() {
        return this.f98274e;
    }

    @Override // org.chromium.net.UrlResponseInfo
    public final String getProxyServer() {
        return this.f98275f;
    }

    @Override // org.chromium.net.UrlResponseInfo
    public final long getReceivedByteCount() {
        return this.f98276g.get();
    }

    @Override // org.chromium.net.UrlResponseInfo
    public final String getUrl() {
        List r3 = this.f98270a;
        return (String) r3.get(r3.size() - 1);
    }

    @Override // org.chromium.net.UrlResponseInfo
    public final List getUrlChain() {
        return this.f98270a;
    }

    public final String toString() {
        Locale r3 = Locale.ROOT;
        String r4 = Integer.toHexString(System.identityHashCode(this));
        List r5 = this.f98270a;
        return String.format(r3, "UrlResponseInfo@[%s][%s]: urlChain = %s, httpStatus = %d %s, headers = %s, wasCached = %b, negotiatedProtocol = %s, proxyServer= %s, receivedByteCount = %d", new Object[]{r4, (String) r5.get(r5.size() - 1), r5.toString(), Integer.valueOf(this.f98271b), this.f98272c, this.f98277h.getAsList().toString(), Boolean.valueOf(this.f98273d), this.f98274e, this.f98275f, Long.valueOf(this.f98276g.get())});
    }

    @Override // org.chromium.net.UrlResponseInfo
    public final boolean wasCached() {
        return this.f98273d;
    }
}
