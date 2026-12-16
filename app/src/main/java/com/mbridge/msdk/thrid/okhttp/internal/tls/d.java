package com.mbridge.msdk.thrid.okhttp.internal.tls;

import androidx.webkit.ProxyConfig;
import java.security.cert.CertificateParsingException;
import java.security.cert.X509Certificate;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import javax.net.ssl.HostnameVerifier;
import javax.net.ssl.SSLSession;

/* JADX INFO: loaded from: classes5.dex */
public final class d implements HostnameVerifier {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final d f56715a = null;

    static {
        f56715a = new d();
    }

    private d() {
    }

    private boolean b(String r3, X509Certificate r4) {
        String r5 = r3.toLowerCase(Locale.US);
        Iterator<String> r6 = a(r4, 2).iterator();
    L4:
        if (r6.hasNext() == false) goto L9;
        if (a(r5, r6.next()) == false) goto L4;
        return true;
    L9:
        return false;
    }

    private boolean c(String r5, X509Certificate r6) {
        List<String> r7 = a(r6, 7);
        int r3 = r7.size();
        int r4 = 0;
    L3:
        if (r4 >= r3) goto L9;
        if (r5.equalsIgnoreCase(r7.get(r4)) == true) goto L6;
        r4 = r4 + 1;
        goto L3
    L6:
        return true;
    L9:
        return false;
    }

    public boolean a(String r3, X509Certificate r4) {
        if (com.mbridge.msdk.thrid.okhttp.internal.c.d(r3) == false) goto L7;
        return c(r3, r4);
    L7:
        return b(r3, r4);
    }

    @Override // javax.net.ssl.HostnameVerifier
    public boolean verify(String r3, SSLSession r4) {
        return a(r3, (X509Certificate) r4.getPeerCertificates()[0]);
    L5:
        return false;
    }

    public static List<String> a(X509Certificate r4) {
        List<String> r3 = a(r4, 7);
        List<String> r5 = a(r4, 2);
        ArrayList r6 = new ArrayList(r3.size() + r5.size());
        r6.addAll(r3);
        r6.addAll(r5);
        return r6;
    }

    private static List<String> a(X509Certificate r4, int r5) {
        ArrayList r3 = new ArrayList();
        Collection<List<?>> r6 = r4.getSubjectAlternativeNames();     // Catch: CertificateParsingException -> L25
        if (r6 == null) goto L6;
        Iterator<List<?>> r7 = r6.iterator();     // Catch: CertificateParsingException -> L25
    L9:
        if (r7.hasNext() == false) goto L24;
        List<?> r8 = r7.next();     // Catch: CertificateParsingException -> L25
        if (r8 == null) goto L9;
        if (r8.size() < 2) goto L9;
        Integer r9 = (Integer) r8.get(0);     // Catch: CertificateParsingException -> L25
        if (r9 == null) goto L9;
        if (r9.intValue() != r5) goto L9;
        String r10 = (String) r8.get(1);     // Catch: CertificateParsingException -> L25
        if (r10 == null) goto L9;
        r3.add(r10);     // Catch: CertificateParsingException -> L25
        goto L9
    L24:
        return r3;
    L6:
        return Collections.EMPTY_LIST;
    L26:
        return Collections.EMPTY_LIST;
    }

    public boolean a(String r8, String r9) {
        if (r8 != null) goto L5;
    L49:
        return false;
    L5:
        if (r8.length() == 0) goto L49;
        if (r8.startsWith(".") == true) goto L49;
        if (r8.endsWith("..") == true) goto L49;
        if (r9 == null) goto L49;
        if (r9.length() == 0) goto L49;
        if (r9.startsWith(".") == true) goto L49;
        if (r9.endsWith("..") == true) goto L49;
        if (r8.endsWith(".") == true) goto L23;
        r8 = r8 + '.';
    L23:
        if (r9.endsWith(".") == true) goto L25;
        r9 = r9 + '.';
    L25:
        String r10 = r9.toLowerCase(Locale.US);
        if (r10.contains(ProxyConfig.MATCH_ALL_SCHEMES) == true) goto L30;
        return r8.equals(r10);
    L30:
        if (r10.startsWith("*.") == false) goto L49;
        if (r10.indexOf(42, 1) != (-1)) goto L49;
        if (r8.length() >= r10.length()) goto L38;
        return false;
    L38:
        if ("*.".equals(r10) == false) goto L40;
        return false;
    L40:
        String r11 = r10.substring(1);
        if (r8.endsWith(r11) == true) goto L43;
        return false;
    L43:
        int r3 = r8.length() - r11.length();
        if (r3 > 0) goto L46;
    L48:
        return true;
    L46:
        if (r8.lastIndexOf(46, r3 - 1) == (-1)) goto L48;
        return false;
    }
}
