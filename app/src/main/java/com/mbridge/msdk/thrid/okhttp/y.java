package com.mbridge.msdk.thrid.okhttp;

import cz.msebera.android.httpclient.client.methods.HttpPatch;
import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.Map;
import javax.annotation.Nullable;

/* JADX INFO: loaded from: classes5.dex */
public final class y {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final s f56861a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final String f56862b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    final r f56863c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @Nullable
    final z f56864d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    final Map<Class<?>, Object> f56865e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    @Nullable
    private volatile c f56866f;

    public static class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        @Nullable
        s f56867a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        String f56868b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        r.a f56869c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        @Nullable
        z f56870d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        Map<Class<?>, Object> f56871e;

        public a() {
            this.f56871e = Collections.EMPTY_MAP;
            this.f56868b = "GET";
            this.f56869c = new r.a();
        }

        public a a(s r3) {
            if (r3 == null) goto L6;
            this.f56867a = r3;
            return this;
        L6:
            throw new NullPointerException("url == null");
        }

        public a b(String r7) {
            if (r7 == null) goto L13;
            if (r7.regionMatches(true, 0, "ws:", 0, 3) == false) goto L7;
            String r8 = "http:" + r7.substring(3);
        L11:
            return a(s.b(r8));
        L7:
            if (r7.regionMatches(true, 0, "wss:", 0, 4) == false) goto L9;
            r8 = "https:" + r7.substring(4);
            goto L11
        L9:
            r8 = r7;
            goto L11
        L13:
            throw new NullPointerException("url == null");
        }

        public a c() {
            return a("GET", null);
        }

        public a d() {
            return a("HEAD", null);
        }

        public a c(z r3) {
            return a("POST", r3);
        }

        public a d(z r3) {
            return a("PUT", r3);
        }

        public a a(String r3, String r4) {
            this.f56869c.a(r3, r4);
            return this;
        }

        public a a(String r3) {
            this.f56869c.b(r3);
            return this;
        }

        a(y r3) {
            Map<Class<?>, Object> r4 = Collections.EMPTY_MAP;
            this.f56871e = r4;
            this.f56867a = r3.f56861a;
            this.f56868b = r3.f56862b;
            this.f56870d = r3.f56864d;
            if (r3.f56865e.isEmpty() == true) goto L6;
            r4 = new LinkedHashMap(r3.f56865e);
        L6:
            this.f56871e = r4;
            this.f56869c = r3.f56863c.a();
        }

        public a a(r r3) {
            this.f56869c = r3.a();
            return this;
        }

        public a a(c r3) {
            String r4 = r3.toString();
            if (r4.isEmpty() == false) goto L7;
            return a("Cache-Control");
        L7:
            return b("Cache-Control", r4);
        }

        public a b(String r3, String r4) {
            this.f56869c.c(r3, r4);
            return this;
        }

        public a b() {
            return a(com.mbridge.msdk.thrid.okhttp.internal.c.f56361d);
        }

        public a a(@Nullable z r3) {
            return a("DELETE", r3);
        }

        public a b(z r3) {
            return a(HttpPatch.METHOD_NAME, r3);
        }

        public a a(String r3, @Nullable z r4) {
            if (r3 == null) goto L23;
            if (r3.length() == 0) goto L21;
            if (r4 != null) goto L8;
        L12:
            if (r4 == null) goto L14;
        L18:
            this.f56868b = r3;
            this.f56870d = r4;
            return this;
        L14:
            if (com.mbridge.msdk.thrid.okhttp.internal.http.f.d(r3) == false) goto L18;
            throw new IllegalArgumentException("method " + r3 + " must have a request body.");
        L8:
            if (com.mbridge.msdk.thrid.okhttp.internal.http.f.a(r3) == true) goto L12;
            throw new IllegalArgumentException("method " + r3 + " must not have a request body.");
        L21:
            throw new IllegalArgumentException("method.length() == 0");
        L23:
            throw new NullPointerException("method == null");
        }

        public y a() {
            if (this.f56867a == null) goto L7;
            return new y(this);
        L7:
            throw new IllegalStateException("url == null");
        }
    }

    y(a r3) {
        this.f56861a = r3.f56867a;
        this.f56862b = r3.f56868b;
        this.f56863c = r3.f56869c.a();
        this.f56864d = r3.f56870d;
        this.f56865e = com.mbridge.msdk.thrid.okhttp.internal.c.a(r3.f56871e);
    }

    @Nullable
    public String a(String r3) {
        return this.f56863c.b(r3);
    }

    public c b() {
        c r3 = this.f56866f;
        if (r3 == null) goto L5;
        return r3;
    L5:
        c r4 = c.a(this.f56863c);
        this.f56866f = r4;
        return r4;
    }

    public r c() {
        return this.f56863c;
    }

    public boolean d() {
        return this.f56861a.h();
    }

    public String e() {
        return this.f56862b;
    }

    public a f() {
        return new a(this);
    }

    public s g() {
        return this.f56861a;
    }

    public String toString() {
        return "Request{method=" + this.f56862b + ", url=" + this.f56861a + ", tags=" + this.f56865e + '}';
    }

    @Nullable
    public z a() {
        return this.f56864d;
    }
}
