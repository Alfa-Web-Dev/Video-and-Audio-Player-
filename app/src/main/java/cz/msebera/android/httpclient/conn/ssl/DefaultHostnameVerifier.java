package cz.msebera.android.httpclient.conn.ssl;

import cz.msebera.android.httpclient.annotation.Contract;
import cz.msebera.android.httpclient.annotation.ThreadingBehavior;
import cz.msebera.android.httpclient.conn.util.DomainType;
import cz.msebera.android.httpclient.conn.util.InetAddressUtils;
import cz.msebera.android.httpclient.conn.util.PublicSuffixMatcher;
import cz.msebera.android.httpclient.extras.HttpClientAndroidLog;
import java.net.InetAddress;
import java.security.cert.CertificateParsingException;
import java.security.cert.X509Certificate;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import javax.net.ssl.HostnameVerifier;
import javax.net.ssl.SSLException;
import javax.net.ssl.SSLPeerUnverifiedException;
import javax.net.ssl.SSLSession;

/* JADX INFO: loaded from: classes6.dex */
@Contract(threading = ThreadingBehavior.IMMUTABLE_CONDITIONAL)
public final class DefaultHostnameVerifier implements HostnameVerifier {
    public HttpClientAndroidLog log;
    private final PublicSuffixMatcher publicSuffixMatcher;

    /* JADX INFO: renamed from: cz.msebera.android.httpclient.conn.ssl.DefaultHostnameVerifier$1, reason: invalid class name */
    static /* synthetic */ class AnonymousClass1 {
        static final /* synthetic */ int[] $SwitchMap$cz$msebera$android$httpclient$conn$ssl$DefaultHostnameVerifier$HostNameType = null;

        static {
            int[] r3 = new int[HostNameType.values().length];
            $SwitchMap$cz$msebera$android$httpclient$conn$ssl$DefaultHostnameVerifier$HostNameType = r3;
            r3[HostNameType.IPv4.ordinal()] = 1;     // Catch: NoSuchFieldError -> L6
        L8:
            $SwitchMap$cz$msebera$android$httpclient$conn$ssl$DefaultHostnameVerifier$HostNameType[HostNameType.IPv6.ordinal()] = 2;     // Catch: NoSuchFieldError -> L7
            return;
        }
    }

    static final enum HostNameType extends Enum<HostNameType> {
        private static final /* synthetic */ HostNameType[] $VALUES = null;
        public static final HostNameType DNS = null;
        public static final HostNameType IPv4 = null;
        public static final HostNameType IPv6 = null;
        final int subjectType;

        static {
            HostNameType r3 = new HostNameType("IPv4", 0, 7);
            IPv4 = r3;
            HostNameType r4 = new HostNameType("IPv6", 1, 7);
            IPv6 = r4;
            HostNameType r5 = new HostNameType("DNS", 2, 2);
            DNS = r5;
            $VALUES = new HostNameType[]{r3, r4, r5};
        }

        private HostNameType(String r3, int r4, int r5) {
            super(r3, r4);
            this.subjectType = r5;
        }

        public static HostNameType valueOf(String r3) {
            return (HostNameType) Enum.valueOf(HostNameType.class, r3);
        }

        public static HostNameType[] values() {
            return (HostNameType[]) $VALUES.clone();
        }
    }

    public DefaultHostnameVerifier(PublicSuffixMatcher r3) {
        this.log = new HttpClientAndroidLog(DefaultHostnameVerifier.class);
        this.publicSuffixMatcher = r3;
    }

    static HostNameType determineHostFormat(String r3) {
        if (InetAddressUtils.isIPv4Address(r3) == false) goto L7;
        return HostNameType.IPv4;
    L7:
        if (r3.startsWith("[") == false) goto L12;
        if (r3.endsWith("]") == false) goto L12;
        r3 = r3.substring(1, r3.length() - 1);
    L12:
        if (InetAddressUtils.isIPv6Address(r3) == false) goto L16;
        return HostNameType.IPv6;
    L16:
        return HostNameType.DNS;
    }

    static List<SubjectName> getSubjectAltNames(X509Certificate r5) {
        Collection<List<?>> r6 = r5.getSubjectAlternativeNames();     // Catch: CertificateParsingException -> L23
        if (r6 == null) goto L5;
        ArrayList r3 = new ArrayList();     // Catch: CertificateParsingException -> L23
        Iterator<List<?>> r7 = r6.iterator();     // Catch: CertificateParsingException -> L23
    L8:
        if (r7.hasNext() == false) goto L22;
        List<?> r4 = r7.next();     // Catch: CertificateParsingException -> L23
        if (r4.size() < 2) goto L12;
        Integer r8 = (Integer) r4.get(0);     // Catch: CertificateParsingException -> L23
    L13:
        if (r8 == null) goto L8;
        if (r8.intValue() == 2) goto L18;
        if (r8.intValue() != 7) goto L8;
    L18:
        Object r9 = r4.get(1);     // Catch: CertificateParsingException -> L23
        if ((r9 instanceof String) == false) goto L8;
        r3.add(new SubjectName((String) r9, r8.intValue()));     // Catch: CertificateParsingException -> L23
        goto L8
    L12:
        r8 = null;
        goto L13
    L22:
        return r3;
    L5:
        return Collections.EMPTY_LIST;
    L24:
        return Collections.EMPTY_LIST;
    }

    static void matchCN(String r3, String r4, PublicSuffixMatcher r5) throws SSLException {
        Locale r6 = Locale.ROOT;
        if (matchIdentityStrict(r3.toLowerCase(r6), r4.toLowerCase(r6), r5) == false) goto L6;
        return;
    L6:
        throw new SSLPeerUnverifiedException("Certificate for <" + r3 + "> doesn't match common name of the certificate subject: " + r4);
    }

    static void matchDNSName(String r5, List<SubjectName> r6, PublicSuffixMatcher r7) throws SSLException {
        String r3 = r5.toLowerCase(Locale.ROOT);
        int r4 = 0;
    L4:
        if (r4 >= r6.size()) goto L12;
        SubjectName r8 = r6.get(r4);
        if (r8.getType() != 2) goto L10;
        if (matchIdentityStrict(r3, r8.getValue().toLowerCase(Locale.ROOT), r7) == false) goto L10;
        return;
    L10:
        r4 = r4 + 1;
        goto L4
    L12:
        throw new SSLPeerUnverifiedException("Certificate for <" + r5 + "> doesn't match any of the subject alternative names: " + r6);
    }

    static boolean matchDomainRoot(String r4, String r5) {
        if (r5 != null) goto L6;
        return false;
    L6:
        if (r4.endsWith(r5) == true) goto L8;
    L12:
        return false;
    L8:
        if (r4.length() != r5.length()) goto L10;
    L11:
        return true;
    L10:
        if (r4.charAt((r4.length() - r5.length()) - 1) != '.') goto L12;
        goto L11
    }

    static void matchIPAddress(String r4, List<SubjectName> r5) throws SSLException {
        int r3 = 0;
    L4:
        if (r3 >= r5.size()) goto L12;
        SubjectName r6 = r5.get(r3);
        if (r6.getType() != 7) goto L10;
        if (r4.equals(r6.getValue()) == false) goto L10;
        return;
    L10:
        r3 = r3 + 1;
        goto L4
    L12:
        throw new SSLPeerUnverifiedException("Certificate for <" + r4 + "> doesn't match any of the subject alternative names: " + r5);
    }

    static void matchIPv6Address(String r5, List<SubjectName> r6) throws SSLException {
        String r3 = normaliseAddress(r5);
        int r4 = 0;
    L4:
        if (r4 >= r6.size()) goto L12;
        SubjectName r7 = r6.get(r4);
        if (r7.getType() != 7) goto L10;
        if (r3.equals(normaliseAddress(r7.getValue())) == false) goto L10;
        return;
    L10:
        r4 = r4 + 1;
        goto L4
    L12:
        throw new SSLPeerUnverifiedException("Certificate for <" + r5 + "> doesn't match any of the subject alternative names: " + r6);
    }

    private static boolean matchIdentity(String r4, String r5, PublicSuffixMatcher r6, boolean r7) {
        if (r6 != null) goto L5;
    L9:
        int r8 = r5.indexOf(42);
        if (r8 == (-1)) goto L27;
        String r3 = r5.substring(0, r8);
        String r9 = r5.substring(r8 + 1);
        if (r3.isEmpty() == true) goto L17;
        if (r4.startsWith(r3) == true) goto L17;
        return false;
    L17:
        if (r9.isEmpty() == false) goto L19;
    L21:
        if (r7 == true) goto L23;
    L25:
        return true;
    L23:
        if (r4.substring(r3.length(), r4.length() - r9.length()).contains(".") == false) goto L25;
        return false;
    L19:
        if (r4.endsWith(r9) == true) goto L21;
        return false;
    L27:
        return r4.equalsIgnoreCase(r5);
    L5:
        if (r4.contains(".") == false) goto L9;
        if (matchDomainRoot(r4, r6.getDomainRoot(r5, DomainType.ICANN)) == true) goto L9;
        return false;
    }

    static boolean matchIdentityStrict(String r3, String r4, PublicSuffixMatcher r5) {
        return matchIdentity(r3, r4, r5, true);
    }

    static String normaliseAddress(String r3) {
        if (r3 != null) goto L7;
        return r3;
    L7:
        return InetAddress.getByName(r3).getHostAddress();
    L9:
        return r3;
    }

    @Override // javax.net.ssl.HostnameVerifier
    public boolean verify(String r3, SSLSession r4) {
        verify(r3, (X509Certificate) r4.getPeerCertificates()[0]);     // Catch: SSLException -> L6
        return true;
    L6:
        e = move-exception;
        if (this.log.isDebugEnabled() == false) goto L10;
        this.log.debug(e.getMessage(), e);
    L10:
        return false;
    }

    static boolean matchIdentityStrict(String r3, String r4) {
        return matchIdentity(r3, r4, null, true);
    }

    public DefaultHostnameVerifier() {
        this(null);
    }

    public void verify(String r4, X509Certificate r5) throws SSLException {
        HostNameType r3 = determineHostFormat(r4);
        List<SubjectName> r6 = getSubjectAltNames(r5);
        if (r6 != null) goto L5;
    L16:
        String r7 = new DistinguishedNameParser(r5.getSubjectX500Principal()).findMostSpecific("cn");
        if (r7 == null) goto L21;
        matchCN(r4, r7, this.publicSuffixMatcher);
        return;
    L21:
        throw new SSLException("Certificate subject for <" + r4 + "> doesn't contain a common name and does not have alternative names");
    L5:
        if (r6.isEmpty() == true) goto L16;
        int r8 = AnonymousClass1.$SwitchMap$cz$msebera$android$httpclient$conn$ssl$DefaultHostnameVerifier$HostNameType[r3.ordinal()];
        if (r8 != 1) goto L9;
        matchIPAddress(r4, r6);
        return;
    L9:
        if (r8 == 2) goto L12;
        matchDNSName(r4, r6, this.publicSuffixMatcher);
        return;
    L12:
        matchIPv6Address(r4, r6);
    }

    static boolean matchIdentity(String r3, String r4, PublicSuffixMatcher r5) {
        return matchIdentity(r3, r4, r5, false);
    }

    static boolean matchIdentity(String r3, String r4) {
        return matchIdentity(r3, r4, null, false);
    }
}
