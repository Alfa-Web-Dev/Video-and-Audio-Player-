package org.apache.http.conn.ssl;

import androidx.webkit.ProxyConfig;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import java.io.IOException;
import java.security.cert.CertificateParsingException;
import java.security.cert.X509Certificate;
import java.util.Arrays;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import java.util.Locale;
import java.util.StringTokenizer;
import java.util.logging.Level;
import java.util.logging.Logger;
import javax.net.ssl.SSLException;
import javax.net.ssl.SSLSession;
import javax.net.ssl.SSLSocket;
import org.apache.http.annotation.Immutable;
import org.apache.http.conn.util.InetAddressUtils;

/* JADX INFO: loaded from: classes7.dex */
@Immutable
public abstract class AbstractVerifier implements X509HostnameVerifier {
    private static final String[] BAD_COUNTRY_2LDS = null;

    static {
        String[] r3 = {CampaignEx.KEY_ACTIVITY_PATH_AND_NAME, "co", "com", "ed", "edu", "go", "gouv", "gov", "info", "lg", "ne", "net", "or", "org"};
        BAD_COUNTRY_2LDS = r3;
        Arrays.sort(r3);
    }

    public AbstractVerifier() {
    }

    public static boolean acceptableCountryWildcard(String r3) {
        String[] r4 = r3.split("\\.");
        if (r4.length == 3) goto L5;
    L12:
        return true;
    L5:
        if (r4[2].length() != 2) goto L12;
        if (Arrays.binarySearch(BAD_COUNTRY_2LDS, r4[1]) >= 0) goto L10;
        return true;
    L10:
        return false;
    }

    public static int countDots(String r4) {
        int r3 = 0;
        int r5 = 0;
    L4:
        if (r3 >= r4.length()) goto L9;
        if (r4.charAt(r3) != '.') goto L8;
        r5 = r5 + 1;
    L8:
        r3 = r3 + 1;
        goto L4
    L9:
        return r5;
    }

    public static String[] getCNs(X509Certificate r3) {
        LinkedList r4 = new LinkedList();
        StringTokenizer r5 = new StringTokenizer(r3.getSubjectX500Principal().toString(), ",");
    L4:
        if (r5.hasMoreTokens() == false) goto L9;
        String r6 = r5.nextToken();
        int r7 = r6.indexOf("CN=");
        if (r7 < 0) goto L4;
        r4.add(r6.substring(r7 + 3));
        goto L4
    L9:
        if (r4.isEmpty() == true) goto L12;
        String[] r8 = new String[r4.size()];
        r4.toArray(r8);
        return r8;
    L12:
        return null;
    }

    public static String[] getDNSSubjectAlts(X509Certificate r3) {
        return getSubjectAlts(r3, null);
    }

    private static String[] getSubjectAlts(X509Certificate r5, String r6) {
        if (isIPAddress(r6) == false) goto L5;
        int r7 = 7;
    L6:
        LinkedList r3 = new LinkedList();
        Collection<List<?>> r8 = r5.getSubjectAlternativeNames();     // Catch: CertificateParsingException -> L9
    L11:
        if (r8 == null) goto L19;
        Iterator<List<?>> r9 = r8.iterator();
    L14:
        if (r9.hasNext() == false) goto L19;
        List<?> r4 = r9.next();
        if (((Integer) r4.get(0)).intValue() != r7) goto L14;
        r3.add((String) r4.get(1));
    L19:
        if (r3.isEmpty() == true) goto L22;
        String[] r10 = new String[r3.size()];
        r3.toArray(r10);
        return r10;
    L22:
        return null;
    L9:
        e = move-exception;
        Logger.getLogger(AbstractVerifier.class.getName()).log(Level.FINE, "Error parsing certificate.", e);
        r8 = null;
        goto L11
    L5:
        r7 = 2;
        goto L6
    }

    private static boolean isIPAddress(String r3) {
        if (r3 != null) goto L4;
        return false;
    L4:
        if (InetAddressUtils.isIPv4Address(r3) == false) goto L6;
        return true;
    L6:
        if (InetAddressUtils.isIPv6Address(r3) == false) goto L12;
        return true;
    L12:
        return false;
    }

    @Override // org.apache.http.conn.ssl.X509HostnameVerifier
    public final void verify(String r3, SSLSocket r4) throws IOException {
        if (r3 == null) goto L11;
        SSLSession r5 = r4.getSession();
        if (r5 != null) goto L8;
        r4.getInputStream().available();
        r5 = r4.getSession();
        if (r5 != null) goto L8;
        r4.startHandshake();
        r5 = r4.getSession();
    L8:
        verify(r3, (X509Certificate) r5.getPeerCertificates()[0]);
        return;
    L11:
        throw new NullPointerException("host to verify is null");
    }

    @Override // javax.net.ssl.HostnameVerifier
    public final boolean verify(String r3, SSLSession r4) {
        verify(r3, (X509Certificate) r4.getPeerCertificates()[0]);     // Catch: SSLException -> L6
        return true;
    L6:
        return false;
    }

    @Override // org.apache.http.conn.ssl.X509HostnameVerifier
    public final void verify(String r3, X509Certificate r4) throws SSLException {
        verify(r3, getCNs(r4), getSubjectAlts(r4, r3));
    }

    public final void verify(String r8, String[] r9, String[] r10, boolean r11) throws SSLException {
        LinkedList r3 = new LinkedList();
        if (r9 != null) goto L5;
    L9:
        if (r10 == null) goto L17;
        int r12 = r10.length;
        int r4 = 0;
    L11:
        if (r4 >= r12) goto L17;
        String r5 = r10[r4];
        if (r5 == null) goto L15;
        r3.add(r5);
    L15:
        r4 = r4 + 1;
    L17:
        if (r3.isEmpty() == true) goto L56;
        StringBuilder r13 = new StringBuilder();
        String r14 = r8.trim().toLowerCase(Locale.ENGLISH);
        Iterator r6 = r3.iterator();
        boolean r7 = false;
    L20:
        if (r6.hasNext() == false) goto L51;
        String r15 = ((String) r6.next()).toLowerCase(Locale.ENGLISH);
        r13.append(" <");
        r13.append(r15);
        r13.append('>');
        if (r6.hasNext() == false) goto L24;
        r13.append(" OR");
    L24:
        String[] r16 = r15.split("\\.");
        if (r16.length >= 3) goto L27;
    L49:
        r7 = r14.equals(r15);
    L50:
        if (r7 == false) goto L20;
    L27:
        if (r16[0].endsWith(ProxyConfig.MATCH_ALL_SCHEMES) == false) goto L49;
        if (acceptableCountryWildcard(r15) == false) goto L49;
        if (isIPAddress(r8) == true) goto L49;
        boolean r17 = true;
        if (r16[0].length() <= 1) goto L40;
        String r18 = r16[0].substring(0, r16.length - 2);
        String r19 = r15.substring(r16[0].length());
        String r20 = r14.substring(r18.length());
        if (r14.startsWith(r18) == true) goto L37;
    L39:
        boolean r21 = false;
    L41:
        if (r21 == false) goto L48;
        if (r11 == false) goto L48;
        if (countDots(r14) == countDots(r15)) goto L47;
        r17 = false;
    L47:
        r7 = r17;
    L48:
        r7 = r21;
        goto L50
    L37:
        if (r20.endsWith(r19) == false) goto L39;
        r21 = true;
        goto L41
    L40:
        r21 = r14.endsWith(r15.substring(1));
    L51:
        if (r7 == false) goto L54;
        return;
    L54:
        throw new SSLException("hostname in certificate didn't match: <" + r8 + "> !=" + r13);
    L56:
        throw new SSLException("Certificate for <" + r8 + "> doesn't contain CN or DNS subjectAlt");
    L5:
        if (r9.length <= 0) goto L9;
        String r22 = r9[0];
        if (r22 == null) goto L9;
        r3.add(r22);
        goto L9
    }
}
