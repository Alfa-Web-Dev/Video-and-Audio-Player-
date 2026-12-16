package com.mbridge.msdk.thrid.okhttp;

import com.rareprob.adsengine.ListAdTypeShortCode;
import java.io.IOException;
import java.security.cert.Certificate;
import java.util.Collections;
import java.util.List;
import javax.annotation.Nullable;
import javax.net.ssl.SSLPeerUnverifiedException;
import javax.net.ssl.SSLSession;

/* JADX INFO: loaded from: classes5.dex */
public final class q {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final d0 f56760a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final g f56761b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final List<Certificate> f56762c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final List<Certificate> f56763d;

    private q(d0 r3, g r4, List<Certificate> r5, List<Certificate> r6) {
        this.f56760a = r3;
        this.f56761b = r4;
        this.f56762c = r5;
        this.f56763d = r6;
    }

    public static q a(SSLSession r4) throws IOException {
        String r3 = r4.getCipherSuite();
        if (r3 == null) goto L30;
        if ("SSL_NULL_WITH_NULL_NULL".equals(r3) == true) goto L28;
        g r5 = g.a(r3);
        String r6 = r4.getProtocol();
        if (r6 == null) goto L26;
        if (ListAdTypeShortCode.NONE.equals(r6) == true) goto L24;
        d0 r7 = d0.a(r6);
        Certificate[] r8 = r4.getPeerCertificates();     // Catch: SSLPeerUnverifiedException -> L13
    L14:
        if (r8 == null) goto L16;
        List r9 = com.mbridge.msdk.thrid.okhttp.internal.c.a(r8);
    L17:
        Certificate[] r10 = r4.getLocalCertificates();
        if (r10 == null) goto L20;
        List r11 = com.mbridge.msdk.thrid.okhttp.internal.c.a(r10);
    L22:
        return new q(r7, r5, r9, r11);
    L20:
        r11 = Collections.EMPTY_LIST;
        goto L22
    L16:
        r9 = Collections.EMPTY_LIST;
    L13:
        r8 = null;
        goto L14
    L24:
        throw new IOException("tlsVersion == NONE");
    L26:
        throw new IllegalStateException("tlsVersion == null");
    L28:
        throw new IOException("cipherSuite == SSL_NULL_WITH_NULL_NULL");
    L30:
        throw new IllegalStateException("cipherSuite == null");
    }

    public List<Certificate> b() {
        return this.f56762c;
    }

    public d0 c() {
        return this.f56760a;
    }

    public boolean equals(@Nullable Object r4) {
        if ((r4 instanceof q) == true) goto L5;
        return false;
    L5:
        q r5 = (q) r4;
        if (this.f56760a.equals(r5.f56760a) == true) goto L8;
    L15:
        return false;
    L8:
        if (this.f56761b.equals(r5.f56761b) == false) goto L15;
        if (this.f56762c.equals(r5.f56762c) == false) goto L15;
        if (this.f56763d.equals(r5.f56763d) == false) goto L15;
        return true;
    }

    public int hashCode() {
        return ((((((this.f56760a.hashCode() + 527) * 31) + this.f56761b.hashCode()) * 31) + this.f56762c.hashCode()) * 31) + this.f56763d.hashCode();
    }

    public g a() {
        return this.f56761b;
    }
}
