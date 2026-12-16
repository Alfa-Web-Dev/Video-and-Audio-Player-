package com.mbridge.msdk.thrid.okhttp;

import java.io.Closeable;
import javax.annotation.Nullable;

/* JADX INFO: loaded from: classes5.dex */
public final class a0 implements Closeable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final y f56207a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final w f56208b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    final int f56209c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    final String f56210d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @Nullable
    final q f56211e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    final r f56212f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    @Nullable
    final b0 f56213g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    @Nullable
    final a0 f56214h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    @Nullable
    final a0 f56215i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    @Nullable
    final a0 f56216j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    final long f56217k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    final long f56218l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    @Nullable
    private volatile c f56219m;

    public static class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        @Nullable
        y f56220a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        @Nullable
        w f56221b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        int f56222c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        String f56223d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        @Nullable
        q f56224e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        r.a f56225f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        @Nullable
        b0 f56226g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        @Nullable
        a0 f56227h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        @Nullable
        a0 f56228i;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        @Nullable
        a0 f56229j;

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        long f56230k;

        /* JADX INFO: renamed from: l, reason: collision with root package name */
        long f56231l;

        public a() {
            this.f56222c = -1;
            this.f56225f = new r.a();
        }

        public a a(y r3) {
            this.f56220a = r3;
            return this;
        }

        public a b(String r3, String r4) {
            this.f56225f.c(r3, r4);
            return this;
        }

        public a c(@Nullable a0 r3) {
            if (r3 == null) goto L4;
            a("networkResponse", r3);
        L4:
            this.f56227h = r3;
            return this;
        }

        public a d(@Nullable a0 r3) {
            if (r3 == null) goto L4;
            b(r3);
        L4:
            this.f56229j = r3;
            return this;
        }

        private void b(a0 r3) {
            if (r3.f56213g != null) goto L6;
            return;
        L6:
            throw new IllegalArgumentException("priorResponse.body != null");
        }

        public a a(w r3) {
            this.f56221b = r3;
            return this;
        }

        public a a(int r3) {
            this.f56222c = r3;
            return this;
        }

        a(a0 r3) {
            this.f56222c = -1;
            this.f56220a = r3.f56207a;
            this.f56221b = r3.f56208b;
            this.f56222c = r3.f56209c;
            this.f56223d = r3.f56210d;
            this.f56224e = r3.f56211e;
            this.f56225f = r3.f56212f.a();
            this.f56226g = r3.f56213g;
            this.f56227h = r3.f56214h;
            this.f56228i = r3.f56215i;
            this.f56229j = r3.f56216j;
            this.f56230k = r3.f56217k;
            this.f56231l = r3.f56218l;
        }

        public a a(String r3) {
            this.f56223d = r3;
            return this;
        }

        public a b(long r3) {
            this.f56230k = r3;
            return this;
        }

        public a a(@Nullable q r3) {
            this.f56224e = r3;
            return this;
        }

        public a a(String r3, String r4) {
            this.f56225f.a(r3, r4);
            return this;
        }

        public a a(r r3) {
            this.f56225f = r3.a();
            return this;
        }

        public a a(@Nullable b0 r3) {
            this.f56226g = r3;
            return this;
        }

        public a a(@Nullable a0 r3) {
            if (r3 == null) goto L4;
            a("cacheResponse", r3);
        L4:
            this.f56228i = r3;
            return this;
        }

        private void a(String r3, a0 r4) {
            if (r4.f56213g != null) goto L18;
            if (r4.f56214h != null) goto L16;
            if (r4.f56215i != null) goto L14;
            if (r4.f56216j != null) goto L12;
            return;
        L12:
            throw new IllegalArgumentException(r3 + ".priorResponse != null");
        L14:
            throw new IllegalArgumentException(r3 + ".cacheResponse != null");
        L16:
            throw new IllegalArgumentException(r3 + ".networkResponse != null");
        L18:
            throw new IllegalArgumentException(r3 + ".body != null");
        }

        public a a(long r3) {
            this.f56231l = r3;
            return this;
        }

        public a0 a() {
            if (this.f56220a == null) goto L19;
            if (this.f56221b == null) goto L17;
            if (this.f56222c < 0) goto L15;
            if (this.f56223d == null) goto L13;
            return new a0(this);
        L13:
            throw new IllegalStateException("message == null");
        L15:
            throw new IllegalStateException("code < 0: " + this.f56222c);
        L17:
            throw new IllegalStateException("protocol == null");
        L19:
            throw new IllegalStateException("request == null");
        }
    }

    a0(a r3) {
        this.f56207a = r3.f56220a;
        this.f56208b = r3.f56221b;
        this.f56209c = r3.f56222c;
        this.f56210d = r3.f56223d;
        this.f56211e = r3.f56224e;
        this.f56212f = r3.f56225f.a();
        this.f56213g = r3.f56226g;
        this.f56214h = r3.f56227h;
        this.f56215i = r3.f56228i;
        this.f56216j = r3.f56229j;
        this.f56217k = r3.f56230k;
        this.f56218l = r3.f56231l;
    }

    @Nullable
    public String a(String r3, @Nullable String r4) {
        String r5 = this.f56212f.b(r3);
        if (r5 == null) goto L5;
        return r5;
    L5:
        return r4;
    }

    @Nullable
    public String b(String r3) {
        return a(r3, null);
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public void close() {
        b0 r3 = this.f56213g;
        if (r3 == null) goto L7;
        r3.close();
        return;
    L7:
        throw new IllegalStateException("response is not eligible for a body and must not be closed");
    }

    @Nullable
    public b0 d() {
        return this.f56213g;
    }

    public c h() {
        c r3 = this.f56219m;
        if (r3 == null) goto L5;
        return r3;
    L5:
        c r4 = c.a(this.f56212f);
        this.f56219m = r4;
        return r4;
    }

    public int k() {
        return this.f56209c;
    }

    @Nullable
    public q l() {
        return this.f56211e;
    }

    public r m() {
        return this.f56212f;
    }

    public boolean n() {
        int r3 = this.f56209c;
        if (r3 >= 200) goto L5;
        return false;
    L5:
        if (r3 >= 300) goto L10;
        return true;
    L10:
        return false;
    }

    public String o() {
        return this.f56210d;
    }

    public a p() {
        return new a(this);
    }

    @Nullable
    public a0 q() {
        return this.f56216j;
    }

    public long r() {
        return this.f56218l;
    }

    public y s() {
        return this.f56207a;
    }

    public long t() {
        return this.f56217k;
    }

    public String toString() {
        return "Response{protocol=" + this.f56208b + ", code=" + this.f56209c + ", message=" + this.f56210d + ", url=" + this.f56207a.g() + '}';
    }
}
