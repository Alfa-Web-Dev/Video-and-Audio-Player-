package com.mbridge.msdk.thrid.okhttp;

import java.security.cert.Certificate;
import java.security.cert.X509Certificate;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Set;
import javax.annotation.Nullable;
import javax.net.ssl.SSLPeerUnverifiedException;

/* JADX INFO: loaded from: classes5.dex */
public final class f {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final f f56269c = null;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Set<b> f56270a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @Nullable
    private final com.mbridge.msdk.thrid.okhttp.internal.tls.c f56271b;

    public static final class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final List<b> f56272a;

        public a() {
            this.f56272a = new ArrayList();
        }

        public f a() {
            return new f(new LinkedHashSet(this.f56272a), null);
        }
    }

    static final class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final String f56273a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final String f56274b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final String f56275c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final com.mbridge.msdk.thrid.okio.f f56276d;

        boolean a(String r11) {
            if (this.f56273a.startsWith("*.") == false) goto L12;
            int r3 = r11.indexOf(46);
            if (((r11.length() - r3) - 1) != this.f56274b.length()) goto L9;
            String r7 = this.f56274b;
            if (r11.regionMatches(false, r3 + 1, r7, 0, r7.length()) == false) goto L13;
            return true;
        L13:
            return false;
        L9:
            return false;
        L12:
            return r11.equals(this.f56274b);
        }

        public boolean equals(Object r3) {
            if ((r3 instanceof b) == false) goto L12;
            b r4 = (b) r3;
            if (this.f56273a.equals(r4.f56273a) == true) goto L7;
            return false;
        L7:
            if (this.f56275c.equals(r4.f56275c) == true) goto L9;
            return false;
        L9:
            if (this.f56276d.equals(r4.f56276d) == false) goto L16;
            return true;
        L16:
            return false;
        L12:
            return false;
        }

        public int hashCode() {
            return ((((this.f56273a.hashCode() + 527) * 31) + this.f56275c.hashCode()) * 31) + this.f56276d.hashCode();
        }

        public String toString() {
            return this.f56275c + this.f56276d.d();
        }
    }

    static {
        f56269c = new a().a();
    }

    f(Set<b> r3, @Nullable com.mbridge.msdk.thrid.okhttp.internal.tls.c r4) {
        this.f56270a = r3;
        this.f56271b = r4;
    }

    static com.mbridge.msdk.thrid.okio.f b(X509Certificate r3) {
        return com.mbridge.msdk.thrid.okio.f.a(r3.getPublicKey().getEncoded()).i();
    }

    public void a(String r13, List<Certificate> r14) throws SSLPeerUnverifiedException {
        List<b> r3 = a(r13);
        if (r3.isEmpty() == true) goto L25;
        com.mbridge.msdk.thrid.okhttp.internal.tls.c r4 = this.f56271b;
        if (r4 == null) goto L8;
        r14 = r4.a(r14, r13);
    L8:
        int r5 = r14.size();
        int r6 = 0;
        int r7 = 0;
    L9:
        if (r7 >= r5) goto L30;
        X509Certificate r8 = (X509Certificate) r14.get(r7);
        int r9 = r3.size();
        com.mbridge.msdk.thrid.okio.f r10 = null;
        int r11 = 0;
        com.mbridge.msdk.thrid.okio.f r12 = null;
    L11:
        if (r11 >= r9) goto L29;
        b r15 = r3.get(r11);
        if (r15.f56275c.equals("sha256/") == false) goto L20;
        if (r10 != null) goto L17;
        r10 = b(r8);
    L17:
        if (r15.f56276d.equals(r10) == false) goto L26;
        return;
    L26:
        r11 = r11 + 1;
        goto L11
    L20:
        if (r15.f56275c.equals("sha1/") == false) goto L28;
        if (r12 != null) goto L24;
        r12 = a(r8);
    L24:
        if (r15.f56276d.equals(r12) == false) goto L26;
        return;
    L28:
        throw new AssertionError("unsupported hashAlgorithm: " + r15.f56275c);
    L29:
        r7 = r7 + 1;
        goto L9
    L30:
        StringBuilder r16 = new StringBuilder();
        r16.append("Certificate pinning failure!");
        r16.append("\n  Peer certificate chain:");
        int r17 = r14.size();
        int r18 = 0;
    L32:
        if (r18 >= r17) goto L34;
        X509Certificate r19 = (X509Certificate) r14.get(r18);
        r16.append("\n    ");
        r16.append(a(r19));
        r16.append(": ");
        r16.append(r19.getSubjectDN().getName());
        r18 = r18 + 1;
        goto L32
    L34:
        r16.append("\n  Pinned certificates for ");
        r16.append(r13);
        r16.append(":");
        int r110 = r3.size();
    L35:
        if (r6 >= r110) goto L38;
        b r111 = r3.get(r6);
        r16.append("\n    ");
        r16.append(r111);
        r6 = r6 + 1;
        goto L35
    L38:
        throw new SSLPeerUnverifiedException(r16.toString());
    }

    public boolean equals(@Nullable Object r4) {
        if (r4 != this) goto L6;
        return true;
    L6:
        if ((r4 instanceof f) == false) goto L12;
        f r5 = (f) r4;
        if (com.mbridge.msdk.thrid.okhttp.internal.c.a(this.f56271b, r5.f56271b) == true) goto L10;
        return false;
    L10:
        if (this.f56270a.equals(r5.f56270a) == false) goto L15;
        return true;
    L15:
        return false;
    L12:
        return false;
    }

    public int hashCode() {
        com.mbridge.msdk.thrid.okhttp.internal.tls.c r3 = this.f56271b;
        if (r3 == null) goto L5;
        int r4 = r3.hashCode();
    L7:
        return (r4 * 31) + this.f56270a.hashCode();
    L5:
        r4 = 0;
        goto L7
    }

    List<b> a(String r5) {
        List<b> r3 = Collections.EMPTY_LIST;
        Iterator<b> r4 = this.f56270a.iterator();
    L4:
        if (r4.hasNext() == false) goto L11;
        b r6 = r4.next();
        if (r6.a(r5) == false) goto L4;
        if (r3.isEmpty() == false) goto L10;
        r3 = new ArrayList();
    L10:
        r3.add(r6);
        goto L4
    L11:
        return r3;
    }

    f a(@Nullable com.mbridge.msdk.thrid.okhttp.internal.tls.c r3) {
        if (com.mbridge.msdk.thrid.okhttp.internal.c.a(this.f56271b, r3) == false) goto L6;
        return this;
    L6:
        return new f(this.f56270a, r3);
    }

    public static String a(Certificate r3) {
        if ((r3 instanceof X509Certificate) == false) goto L7;
        return "sha256/" + b((X509Certificate) r3).d();
    L7:
        throw new IllegalArgumentException("Certificate pinning requires X509 certificates");
    }

    static com.mbridge.msdk.thrid.okio.f a(X509Certificate r3) {
        return com.mbridge.msdk.thrid.okio.f.a(r3.getPublicKey().getEncoded()).h();
    }
}
