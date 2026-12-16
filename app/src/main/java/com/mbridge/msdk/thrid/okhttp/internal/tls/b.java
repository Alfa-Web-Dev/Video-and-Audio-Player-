package com.mbridge.msdk.thrid.okhttp.internal.tls;

import java.security.cert.X509Certificate;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.Map;
import java.util.Set;
import javax.security.auth.x500.X500Principal;

/* JADX INFO: loaded from: classes5.dex */
public final class b implements e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Map<X500Principal, Set<X509Certificate>> f56714a;

    public b(X509Certificate... r7) {
        this.f56714a = new LinkedHashMap();
        int r3 = r7.length;
        int r4 = 0;
    L3:
        if (r4 >= r3) goto L8;
        X509Certificate r5 = r7[r4];
        X500Principal r6 = r5.getSubjectX500Principal();
        Set<X509Certificate> r8 = this.f56714a.get(r6);
        if (r8 != null) goto L7;
        r8 = new LinkedHashSet(1);
        this.f56714a.put(r6, r8);
    L7:
        r8.add(r5);
        r4 = r4 + 1;
        goto L3
    }

    @Override // com.mbridge.msdk.thrid.okhttp.internal.tls.e
    public X509Certificate a(X509Certificate r5) {
        X500Principal r3 = r5.getIssuerX500Principal();
        Set<X509Certificate> r4 = this.f56714a.get(r3);
        if (r4 != null) goto L5;
        return null;
    L5:
        Iterator<X509Certificate> r6 = r4.iterator();
    L7:
        if (r6.hasNext() == false) goto L11;
        X509Certificate r7 = r6.next();
        r5.verify(r7.getPublicKey());     // Catch: Exception -> L12
        return r7;
    L11:
        return null;
    }

    public boolean equals(Object r3) {
        if (r3 != this) goto L6;
        return true;
    L6:
        if ((r3 instanceof b) == true) goto L8;
        return false;
    L8:
        if (((b) r3).f56714a.equals(this.f56714a) == false) goto L12;
        return true;
    L12:
        return false;
    }

    public int hashCode() {
        return this.f56714a.hashCode();
    }
}
