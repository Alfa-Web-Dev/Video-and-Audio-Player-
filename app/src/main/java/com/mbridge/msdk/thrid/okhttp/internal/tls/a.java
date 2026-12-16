package com.mbridge.msdk.thrid.okhttp.internal.tls;

import java.security.GeneralSecurityException;
import java.security.cert.Certificate;
import java.security.cert.X509Certificate;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import javax.net.ssl.SSLPeerUnverifiedException;

/* JADX INFO: loaded from: classes5.dex */
public final class a extends c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final e f56713a;

    public a(e r3) {
        this.f56713a = r3;
    }

    @Override // com.mbridge.msdk.thrid.okhttp.internal.tls.c
    public List<Certificate> a(List<Certificate> r7, String r8) throws SSLPeerUnverifiedException {
        ArrayDeque r9 = new ArrayDeque(r7);
        ArrayList r10 = new ArrayList();
        r10.add(r9.removeFirst());
        int r3 = 0;
        boolean r4 = false;
    L4:
        if (r3 >= 9) goto L28;
        X509Certificate r5 = (X509Certificate) r10.get(r10.size() - 1);
        X509Certificate r6 = this.f56713a.a(r5);
        if (r6 != null) goto L8;
        Iterator r11 = r9.iterator();
    L18:
        if (r11.hasNext() == false) goto L23;
        X509Certificate r12 = (X509Certificate) r11.next();
        if (a(r5, r12) == false) goto L18;
        r11.remove();
        r10.add(r12);
    L22:
        r3 = r3 + 1;
        goto L4
    L23:
        if (r4 == false) goto L26;
    L24:
        return r10;
    L26:
        throw new SSLPeerUnverifiedException("Failed to find a trusted cert that signed " + r5);
    L8:
        if (r10.size() <= 1) goto L10;
    L11:
        r10.add(r6);
    L13:
        if (a(r6, r6) == true) goto L24;
        r4 = true;
        goto L22
    L10:
        if (r5.equals(r6) == true) goto L13;
    L28:
        throw new SSLPeerUnverifiedException("Certificate chain too long: " + r10);
    }

    public boolean equals(Object r3) {
        if (r3 != this) goto L6;
        return true;
    L6:
        if ((r3 instanceof a) == true) goto L8;
        return false;
    L8:
        if (((a) r3).f56713a.equals(this.f56713a) == false) goto L12;
        return true;
    L12:
        return false;
    }

    public int hashCode() {
        return this.f56713a.hashCode();
    }

    private boolean a(X509Certificate r3, X509Certificate r4) {
        if (r3.getIssuerDN().equals(r4.getSubjectDN()) == true) goto L9;
        return false;
    L9:
        r3.verify(r4.getPublicKey());     // Catch: GeneralSecurityException -> L8
        return true;
    L8:
        return false;
    }
}
