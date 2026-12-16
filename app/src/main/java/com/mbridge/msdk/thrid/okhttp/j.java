package com.mbridge.msdk.thrid.okhttp;

import java.util.Arrays;
import java.util.List;
import javax.annotation.Nullable;
import javax.net.ssl.SSLSocket;

/* JADX INFO: loaded from: classes5.dex */
public final class j {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static final g[] f56716e = null;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private static final g[] f56717f = null;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final j f56718g = null;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final j f56719h = null;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static final j f56720i = null;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public static final j f56721j = null;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final boolean f56722a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final boolean f56723b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @Nullable
    final String[] f56724c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @Nullable
    final String[] f56725d;

    public static final class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        boolean f56726a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        @Nullable
        String[] f56727b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        @Nullable
        String[] f56728c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        boolean f56729d;

        a(boolean r3) {
            this.f56726a = r3;
        }

        public a a(g... r4) {
            if (this.f56726a == false) goto L11;
            String[] r3 = new String[r4.length];
            int r5 = 0;
        L6:
            if (r5 >= r4.length) goto L9;
            r3[r5] = r4[r5].f56346a;
            r5 = r5 + 1;
            goto L6
        L9:
            return a(r3);
        L11:
            throw new IllegalStateException("no cipher suites for cleartext connections");
        }

        public a b(String... r3) {
            if (this.f56726a == false) goto L11;
            if (r3.length == 0) goto L9;
            this.f56728c = (String[]) r3.clone();
            return this;
        L9:
            throw new IllegalArgumentException("At least one TLS version is required");
        L11:
            throw new IllegalStateException("no TLS versions for cleartext connections");
        }

        public a(j r3) {
            this.f56726a = r3.f56722a;
            this.f56727b = r3.f56724c;
            this.f56728c = r3.f56725d;
            this.f56729d = r3.f56723b;
        }

        public a a(String... r3) {
            if (this.f56726a == false) goto L11;
            if (r3.length == 0) goto L9;
            this.f56727b = (String[]) r3.clone();
            return this;
        L9:
            throw new IllegalArgumentException("At least one cipher suite is required");
        L11:
            throw new IllegalStateException("no cipher suites for cleartext connections");
        }

        public a a(d0... r4) {
            if (this.f56726a == false) goto L11;
            String[] r3 = new String[r4.length];
            int r5 = 0;
        L6:
            if (r5 >= r4.length) goto L9;
            r3[r5] = r4[r5].f56268a;
            r5 = r5 + 1;
            goto L6
        L9:
            return b(r3);
        L11:
            throw new IllegalStateException("no TLS versions for cleartext connections");
        }

        public a a(boolean r3) {
            if (this.f56726a == false) goto L7;
            this.f56729d = r3;
            return this;
        L7:
            throw new IllegalStateException("no TLS extensions for cleartext connections");
        }

        public j a() {
            return new j(this);
        }
    }

    static {
        g r3 = g.f56317n1;
        g r4 = g.f56320o1;
        g r5 = g.f56323p1;
        g r6 = g.f56326q1;
        g r7 = g.f56329r1;
        g r8 = g.Z0;
        g r9 = g.f56287d1;
        g r10 = g.f56278a1;
        g r11 = g.f56290e1;
        g r12 = g.f56308k1;
        g r13 = g.f56305j1;
        g[] r14 = {r3, r4, r5, r6, r7, r8, r9, r10, r11, r12, r13};
        f56716e = r14;
        g[] r15 = {r3, r4, r5, r6, r7, r8, r9, r10, r11, r12, r13, g.K0, g.L0, g.f56301i0, g.f56304j0, g.G, g.K, g.f56306k};
        f56717f = r15;
        a r16 = new a(true).a(r14);
        d0 r17 = d0.f56262b;
        d0 r18 = d0.f56263c;
        f56718g = r16.a(new d0[]{r17, r18}).a(true).a();
        a r19 = new a(true).a(r15);
        d0 r20 = d0.f56264d;
        d0 r21 = d0.f56265e;
        f56719h = r19.a(new d0[]{r17, r18, r20, r21}).a(true).a();
        f56720i = new a(true).a(r15).a(new d0[]{r21}).a(true).a();
        f56721j = new a(false).a();
    }

    j(a r3) {
        this.f56722a = r3.f56726a;
        this.f56724c = r3.f56727b;
        this.f56725d = r3.f56728c;
        this.f56723b = r3.f56729d;
    }

    @Nullable
    public List<g> a() {
        String[] r3 = this.f56724c;
        if (r3 != null) goto L5;
        return null;
    L5:
        return g.a(r3);
    }

    public boolean b() {
        return this.f56722a;
    }

    public boolean c() {
        return this.f56723b;
    }

    @Nullable
    public List<d0> d() {
        String[] r3 = this.f56725d;
        if (r3 != null) goto L5;
        return null;
    L5:
        return d0.a(r3);
    }

    public boolean equals(@Nullable Object r5) {
        if ((r5 instanceof j) == true) goto L6;
        return false;
    L6:
        if (r5 != this) goto L8;
        return true;
    L8:
        j r6 = (j) r5;
        boolean r3 = this.f56722a;
        if (r3 == r6.f56722a) goto L11;
        return false;
    L11:
        if (r3 == true) goto L13;
    L21:
        return true;
    L13:
        if (Arrays.equals(this.f56724c, r6.f56724c) == true) goto L16;
        return false;
    L16:
        if (Arrays.equals(this.f56725d, r6.f56725d) == true) goto L19;
        return false;
    L19:
        if (this.f56723b == r6.f56723b) goto L21;
        return false;
    }

    public int hashCode() {
        if (this.f56722a == true) goto L5;
        return 17;
    L5:
        return ((((Arrays.hashCode(this.f56724c) + 527) * 31) + Arrays.hashCode(this.f56725d)) * 31) + (!this.f56723b ? 1 : 0);
    }

    public String toString() {
        if (this.f56722a == true) goto L6;
        return "ConnectionSpec()";
    L6:
        String r3 = "[all enabled]";
        if (this.f56724c == null) goto L9;
        String r4 = a().toString();
    L11:
        if (this.f56725d == null) goto L14;
        r3 = d().toString();
    L14:
        return "ConnectionSpec(cipherSuites=" + r4 + ", tlsVersions=" + r3 + ", supportsTlsExtensions=" + this.f56723b + ")";
    L9:
        r4 = "[all enabled]";
        goto L11
    }

    private j b(SSLSocket r5, boolean r6) {
        if (this.f56724c == null) goto L5;
        String[] r3 = com.mbridge.msdk.thrid.okhttp.internal.c.a(g.f56279b, r5.getEnabledCipherSuites(), this.f56724c);
    L7:
        if (this.f56725d == null) goto L9;
        String[] r4 = com.mbridge.msdk.thrid.okhttp.internal.c.a(com.mbridge.msdk.thrid.okhttp.internal.c.f56374q, r5.getEnabledProtocols(), this.f56725d);
    L10:
        String[] r7 = r5.getSupportedCipherSuites();
        int r8 = com.mbridge.msdk.thrid.okhttp.internal.c.a(g.f56279b, r7, "TLS_FALLBACK_SCSV");
        if (r6 == false) goto L16;
        if (r8 == (-1)) goto L16;
        r3 = com.mbridge.msdk.thrid.okhttp.internal.c.a(r3, r7[r8]);
    L16:
        return new a(this).a(r3).b(r4).a();
    L9:
        r4 = r5.getEnabledProtocols();
        goto L10
    L5:
        r3 = r5.getEnabledCipherSuites();
        goto L7
    }

    void a(SSLSocket r3, boolean r4) {
        j r5 = b(r3, r4);
        String[] r6 = r5.f56725d;
        if (r6 == null) goto L5;
        r3.setEnabledProtocols(r6);
    L5:
        String[] r7 = r5.f56724c;
        if (r7 == null) goto L9;
        r3.setEnabledCipherSuites(r7);
        return;
    }

    public boolean a(SSLSocket r5) {
        if (this.f56722a == true) goto L5;
        return false;
    L5:
        String[] r3 = this.f56725d;
        if (r3 != null) goto L8;
    L10:
        String[] r4 = this.f56724c;
        if (r4 != null) goto L13;
        return true;
    L13:
        if (com.mbridge.msdk.thrid.okhttp.internal.c.b(g.f56279b, r4, r5.getEnabledCipherSuites()) == true) goto L17;
        return false;
    L17:
        return true;
    L8:
        if (com.mbridge.msdk.thrid.okhttp.internal.c.b(com.mbridge.msdk.thrid.okhttp.internal.c.f56374q, r3, r5.getEnabledProtocols()) == true) goto L10;
        return false;
    }
}
