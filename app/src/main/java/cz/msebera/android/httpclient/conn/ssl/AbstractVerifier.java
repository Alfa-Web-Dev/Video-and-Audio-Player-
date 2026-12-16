package cz.msebera.android.httpclient.conn.ssl;

import androidx.webkit.ProxyConfig;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import cz.msebera.android.httpclient.conn.util.InetAddressUtils;
import cz.msebera.android.httpclient.extras.HttpClientAndroidLog;
import cz.msebera.android.httpclient.util.Args;
import java.io.IOException;
import java.security.cert.X509Certificate;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import javax.net.ssl.SSLException;
import javax.net.ssl.SSLSession;
import javax.net.ssl.SSLSocket;

/* JADX INFO: loaded from: classes6.dex */
@Deprecated
public abstract class AbstractVerifier implements X509HostnameVerifier {
    static final String[] BAD_COUNTRY_2LDS = null;
    public HttpClientAndroidLog log;

    static {
        String[] r3 = {CampaignEx.KEY_ACTIVITY_PATH_AND_NAME, "co", "com", "ed", "edu", "go", "gouv", "gov", "info", "lg", "ne", "net", "or", "org"};
        BAD_COUNTRY_2LDS = r3;
        Arrays.sort(r3);
    }

    public AbstractVerifier() {
        this.log = new HttpClientAndroidLog(getClass());
    }

    public static boolean acceptableCountryWildcard(String r3) {
        return validCountryWildcard(r3.split("\\."));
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
        String r4 = new DistinguishedNameParser(r3.getSubjectX500Principal()).findMostSpecific("cn");
        if (r4 != null) goto L5;
        return null;
    L5:
        return new String[]{r4};
    }

    public static String[] getDNSSubjectAlts(X509Certificate r5) {
        List<SubjectName> r6 = DefaultHostnameVerifier.getSubjectAltNames(r5);
        if (r6 != null) goto L5;
        return null;
    L5:
        ArrayList r3 = new ArrayList();
        Iterator<SubjectName> r7 = r6.iterator();
    L7:
        if (r7.hasNext() == false) goto L12;
        SubjectName r4 = r7.next();
        if (r4.getType() != 2) goto L7;
        r3.add(r4.getValue());
        goto L7
    L12:
        if (r3.isEmpty() == true) goto L14;
        return null;
    L14:
        return (String[]) r3.toArray(new String[r3.size()]);
    }

    private static boolean matchIdentity(String r5, String r6, boolean r7) {
        if (r5 != null) goto L5;
        return false;
    L5:
        Locale r3 = Locale.ROOT;
        String r8 = r5.toLowerCase(r3);
        String r9 = r6.toLowerCase(r3);
        String[] r4 = r9.split("\\.");
        if (r4.length < 3) goto L28;
        if (r4[0].endsWith(ProxyConfig.MATCH_ALL_SCHEMES) == false) goto L28;
        if (r7 == true) goto L11;
    L12:
        String r10 = r4[0];
        if (r10.length() <= 1) goto L20;
        String r11 = r10.substring(0, r10.length() - 1);
        String r12 = r9.substring(r10.length());
        String r13 = r8.substring(r11.length());
        if (r8.startsWith(r11) == true) goto L17;
    L19:
        boolean r14 = false;
    L21:
        if (r14 == false) goto L26;
        if (r7 == true) goto L24;
    L25:
        return true;
    L24:
        if (countDots(r8) == countDots(r9)) goto L25;
    L26:
        return false;
    L17:
        if (r13.endsWith(r12) == false) goto L19;
        r14 = true;
        goto L21
    L20:
        r14 = r8.endsWith(r9.substring(1));
        goto L21
    L11:
        if (validCountryWildcard(r4) == true) goto L12;
    L28:
        return r8.equals(r9);
    }

    private static boolean validCountryWildcard(String[] r3) {
        if (r3.length == 3) goto L5;
    L12:
        return true;
    L5:
        if (r3[2].length() != 2) goto L12;
        if (Arrays.binarySearch(BAD_COUNTRY_2LDS, r3[1]) >= 0) goto L10;
        return true;
    L10:
        return false;
    }

    @Override // cz.msebera.android.httpclient.conn.ssl.X509HostnameVerifier
    public final void verify(String r3, SSLSocket r4) throws IOException {
        Args.notNull(r3, "Host");
        SSLSession r5 = r4.getSession();
        if (r5 != null) goto L7;
        r4.getInputStream().available();
        r5 = r4.getSession();
        if (r5 != null) goto L7;
        r4.startHandshake();
        r5 = r4.getSession();
    L7:
        verify(r3, (X509Certificate) r5.getPeerCertificates()[0]);
    }

    @Override // javax.net.ssl.HostnameVerifier
    public final boolean verify(String r3, SSLSession r4) {
        verify(r3, (X509Certificate) r4.getPeerCertificates()[0]);     // Catch: SSLException -> L6
        return true;
    L6:
        e = move-exception;
        if (this.log.isDebugEnabled() == false) goto L10;
        this.log.debug(e.getMessage(), e);
    L10:
        return false;
    }

    @Override // cz.msebera.android.httpclient.conn.ssl.X509HostnameVerifier
    public final void verify(String r6, X509Certificate r7) throws SSLException {
        List<SubjectName> r3 = DefaultHostnameVerifier.getSubjectAltNames(r7);
        ArrayList r4 = new ArrayList();
        if (InetAddressUtils.isIPv4Address(r6) == false) goto L5;
    L13:
        Iterator<SubjectName> r5 = r3.iterator();
    L15:
        if (r5.hasNext() == false) goto L19;
        SubjectName r8 = r5.next();
        if (r8.getType() != 7) goto L15;
        r4.add(r8.getValue());
    L19:
        String r9 = new DistinguishedNameParser(r7.getSubjectX500Principal()).findMostSpecific("cn");
        String[] r10 = null;
        if (r9 == null) goto L22;
        String[] r11 = {r9};
    L24:
        if (r4.isEmpty() == true) goto L26;
        r10 = (String[]) r4.toArray(new String[r4.size()]);
    L26:
        verify(r6, r11, r10);
        return;
    L22:
        r11 = null;
        goto L24
    L5:
        if (InetAddressUtils.isIPv6Address(r6) == true) goto L13;
        Iterator<SubjectName> r12 = r3.iterator();
    L9:
        if (r12.hasNext() == false) goto L19;
        SubjectName r13 = r12.next();
        if (r13.getType() != 2) goto L9;
        r4.add(r13.getValue());
        goto L9
    }

    public final void verify(String r5, String[] r6, String[] r7, boolean r8) throws SSLException {
        List r3 = null;
        if (r6 != null) goto L5;
    L7:
        String r9 = null;
    L8:
        if (r7 == null) goto L13;
        if (r7.length <= 0) goto L13;
        r3 = Arrays.asList(r7);
    L13:
        if (InetAddressUtils.isIPv6Address(r5) == false) goto L15;
        String r10 = DefaultHostnameVerifier.normaliseAddress(r5.toLowerCase(Locale.ROOT));
    L17:
        if (r3 == null) goto L29;
        Iterator r11 = r3.iterator();
    L20:
        if (r11.hasNext() == false) goto L28;
        String r4 = (String) r11.next();
        if (InetAddressUtils.isIPv6Address(r4) == false) goto L25;
        r4 = DefaultHostnameVerifier.normaliseAddress(r4);
    L25:
        if (matchIdentity(r10, r4, r8) == false) goto L20;
        return;
    L28:
        throw new SSLException("Certificate for <" + r5 + "> doesn't match any of the subject alternative names: " + r3);
    L29:
        if (r9 == null) goto L40;
        if (InetAddressUtils.isIPv6Address(r9) == false) goto L33;
        String r12 = DefaultHostnameVerifier.normaliseAddress(r9);
    L35:
        if (matchIdentity(r10, r12, r8) == false) goto L38;
        return;
    L38:
        throw new SSLException("Certificate for <" + r5 + "> doesn't match common name of the certificate subject: " + r9);
    L33:
        r12 = r9;
        goto L35
    L40:
        throw new SSLException("Certificate subject for <" + r5 + "> doesn't contain a common name and does not have alternative names");
    L15:
        r10 = r5;
        goto L17
    L5:
        if (r6.length <= 0) goto L7;
        r9 = r6[0];
        goto L8
    }
}
