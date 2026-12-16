package com.google.api.client.auth.oauth;

import com.google.api.client.http.GenericUrl;
import com.google.api.client.http.HttpExecuteInterceptor;
import com.google.api.client.http.HttpRequest;
import com.google.api.client.http.HttpRequestInitializer;
import com.google.api.client.util.Beta;
import com.google.api.client.util.escape.PercentEscaper;
import cz.msebera.android.httpclient.message.TokenParser;
import java.io.IOException;
import java.security.GeneralSecurityException;
import java.security.SecureRandom;
import java.util.Collection;
import java.util.Iterator;
import java.util.Map;
import java.util.TreeMap;

/* JADX INFO: loaded from: classes4.dex */
@Beta
public final class OAuthParameters implements HttpExecuteInterceptor, HttpRequestInitializer {

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private static final SecureRandom f34965l = null;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private static final PercentEscaper f34966m = null;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public OAuthSigner f34967a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public String f34968b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public String f34969c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public String f34970d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public String f34971e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public String f34972f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public String f34973g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public String f34974h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public String f34975i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public String f34976j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public String f34977k;

    static {
        f34965l = new SecureRandom();
        f34966m = new PercentEscaper("-_.~", false);
    }

    private void c(StringBuilder r3, String r4, String r5) {
        if (r5 == null) goto L5;
        r3.append(TokenParser.SP);
        r3.append(g(r4));
        r3.append("=\"");
        r3.append(g(r5));
        r3.append("\",");
        return;
    }

    public static String g(String r3) {
        return f34966m.a(r3);
    }

    private void i(TreeMap r3, String r4, Object r5) {
        String r6 = g(r4);
        if (r5 != null) goto L5;
        String r7 = null;
    L6:
        r3.put(r6, r7);
        return;
    L5:
        r7 = g(r5.toString());
        goto L6
    }

    private void j(TreeMap r3, String r4, String r5) {
        if (r5 == null) goto L5;
        i(r3, r4, r5);
        return;
    }

    @Override // com.google.api.client.http.HttpExecuteInterceptor
    public void a(HttpRequest r3) {
        d();
        f();
        e(r3.i(), r3.o());     // Catch: GeneralSecurityException -> L6
        r3.e().z(h());
        return;
    L6:
        e = move-exception;
        IOException r4 = new IOException();
        r4.initCause(e);
        throw r4;
    }

    @Override // com.google.api.client.http.HttpRequestInitializer
    public void b(HttpRequest r3) {
        r3.u(this);
    }

    public void d() {
        this.f34970d = Long.toHexString(Math.abs(f34965l.nextLong()));
    }

    public void e(String r7, GenericUrl r8) {
        OAuthSigner r3 = this.f34967a;
        String r4 = r3.a();
        this.f34973g = r4;
        TreeMap r5 = new TreeMap();
        j(r5, "oauth_callback", this.f34968b);
        j(r5, "oauth_consumer_key", this.f34969c);
        j(r5, "oauth_nonce", this.f34970d);
        j(r5, "oauth_signature_method", r4);
        j(r5, "oauth_timestamp", this.f34974h);
        j(r5, "oauth_token", this.f34975i);
        j(r5, "oauth_verifier", this.f34976j);
        j(r5, "oauth_version", this.f34977k);
        Iterator<Map.Entry<String, Object>> r6 = r8.entrySet().iterator();
    L4:
        if (r6.hasNext() == false) goto L14;
        Map.Entry<String, Object> r9 = r6.next();
        Object r10 = r9.getValue();
        if (r10 == null) goto L4;
        String r11 = r9.getKey();
        if ((r10 instanceof Collection) == true) goto L9;
        i(r5, r11, r10);
        goto L4
    L9:
        Iterator r12 = ((Collection) r10).iterator();
    L11:
        if (r12.hasNext() == false) goto L4;
        i(r5, r11, r12.next());
        goto L11
    L14:
        StringBuilder r13 = new StringBuilder();
        Iterator r14 = r5.entrySet().iterator();
        boolean r15 = true;
    L16:
        if (r14.hasNext() == false) goto L24;
        Map.Entry r16 = (Map.Entry) r14.next();
        if (r15 == false) goto L20;
        r15 = false;
    L21:
        r13.append((String) r16.getKey());
        String r17 = (String) r16.getValue();
        if (r17 == null) goto L16;
        r13.append('=');
        r13.append(r17);
        goto L16
    L20:
        r13.append('&');
        goto L21
    L24:
        String r18 = r13.toString();
        GenericUrl r19 = new GenericUrl();
        String r20 = r8.q();
        r19.x(r20);
        r19.t(r8.m());
        r19.u(r8.n());
        int r21 = r8.o();
        if ("http".equals(r20) == false) goto L29;
        if (r21 != 80) goto L29;
    L32:
        r21 = -1;
    L33:
        r19.v(r21);
        this.f34972f = r3.b(g(r7) + '&' + g(r19.f()) + '&' + g(r18));
        return;
    L29:
        if ("https".equals(r20) == false) goto L33;
        if (r21 != 443) goto L33;
        goto L32
    }

    public void f() {
        this.f34974h = Long.toString(System.currentTimeMillis() / 1000);
    }

    public String h() {
        StringBuilder r3 = new StringBuilder("OAuth");
        c(r3, "realm", this.f34971e);
        c(r3, "oauth_callback", this.f34968b);
        c(r3, "oauth_consumer_key", this.f34969c);
        c(r3, "oauth_nonce", this.f34970d);
        c(r3, "oauth_signature", this.f34972f);
        c(r3, "oauth_signature_method", this.f34973g);
        c(r3, "oauth_timestamp", this.f34974h);
        c(r3, "oauth_token", this.f34975i);
        c(r3, "oauth_verifier", this.f34976j);
        c(r3, "oauth_version", this.f34977k);
        return r3.substring(0, r3.length() - 1);
    }
}
