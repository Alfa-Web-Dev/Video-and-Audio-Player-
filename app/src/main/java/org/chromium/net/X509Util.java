package org.chromium.net;

import android.net.http.X509TrustManagerExtensions;
import android.os.Build;
import android.util.Log;
import com.mbridge.msdk.foundation.tools.SameMD5;
import java.io.ByteArrayInputStream;
import java.io.IOException;
import java.security.KeyStore;
import java.security.KeyStoreException;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.security.cert.Certificate;
import java.security.cert.CertificateEncodingException;
import java.security.cert.CertificateException;
import java.security.cert.X509Certificate;
import java.util.ArrayList;
import java.util.Enumeration;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import javax.net.ssl.TrustManager;
import javax.net.ssl.TrustManagerFactory;
import javax.net.ssl.X509TrustManager;
import javax.security.auth.x500.X500Principal;

/* JADX INFO: loaded from: classes7.dex */
public class X509Util {
    private static final char[] HEX_DIGITS = null;
    private static final String OID_ANY_EKU = "2.5.29.37.0";
    private static final String OID_SERVER_GATED_MICROSOFT = "1.3.6.1.4.1.311.10.3.3";
    private static final String OID_SERVER_GATED_NETSCAPE = "2.16.840.1.113730.4.1";
    private static final String OID_TLS_SERVER_AUTH = "1.3.6.1.5.5.7.3.1";
    private static final String TAG = "X509Util";
    private static final zzac sCertVerifier = null;
    private static final Object sLock = null;
    private static final zzac sTestCertVerifier = null;
    private static KeyStore sTestKeyStore;
    private static X509Certificate sTestRoot;

    /* JADX INFO: renamed from: -$$Nest$sfgetsCertVerifier, reason: not valid java name */
    static /* bridge */ /* synthetic */ zzac m478$$Nest$sfgetsCertVerifier() {
        return sCertVerifier;
    }

    /* JADX INFO: renamed from: -$$Nest$sfgetsLock, reason: not valid java name */
    static /* bridge */ /* synthetic */ Object m479$$Nest$sfgetsLock() {
        return sLock;
    }

    /* JADX INFO: renamed from: -$$Nest$smcheckServerTrustedIgnoringRuntimeException, reason: not valid java name */
    static /* bridge */ /* synthetic */ List m480$$Nest$smcheckServerTrustedIgnoringRuntimeException(X509TrustManagerExtensions r3, X509Certificate[] r4, String r5, String r6, byte[] r7, byte[] r8) {
        return checkServerTrustedIgnoringRuntimeException(r3, r4, r5, r6, r7, r8);
    }

    /* JADX INFO: renamed from: -$$Nest$smcreateTrustManager, reason: not valid java name */
    static /* bridge */ /* synthetic */ X509TrustManagerExtensions m481$$Nest$smcreateTrustManager(KeyStore r3) {
        return createTrustManager(r3);
    }

    /* JADX INFO: renamed from: -$$Nest$smhashPrincipal, reason: not valid java name */
    static /* bridge */ /* synthetic */ String m482$$Nest$smhashPrincipal(X500Principal r3) {
        return hashPrincipal(r3);
    }

    static {
        sLock = new Object();
        sCertVerifier = new zzac(new X509Util$$ExternalSyntheticLambda0());
        sTestCertVerifier = new zzac(new X509Util$$ExternalSyntheticLambda1());
        HEX_DIGITS = new char[]{'0', '1', '2', '3', '4', '5', '6', '7', '8', '9', 'a', 'b', 'c', 'd', 'e', 'f'};
    }

    public X509Util() {
    }

    public static void addTestRootCertificate(byte[] r5) throws CertificateException, KeyStoreException, NoSuchAlgorithmException {
        X509Certificate r6 = createCertificateFromBytes(r5);
        Object r3 = sLock;
        monitor-enter(r3);
        KeyStore r4 = getTestKeyStore();     // Catch: Throwable -> L7
        r4.setCertificateEntry("root_cert_" + Integer.toString(r4.size()), r6);     // Catch: Throwable -> L7
        sTestCertVerifier.b();     // Catch: Throwable -> L7
        monitor-exit(r3);     // Catch: Throwable -> L7
        return;
    L7:
        th = move-exception;
        throw th;
    }

    private static List<X509Certificate> checkServerTrustedIgnoringRuntimeException(X509TrustManagerExtensions r3, X509Certificate[] r4, String r5, String r6, byte[] r7, byte[] r8) throws CertificateException {
    L12:
        e = move-exception;
        Log.e("cn_X509Util", "checkServerTrusted() unexpectedly threw: %s", e);
        throw new CertificateException(e);
    L3:
        if (Build.VERSION.SDK_INT < 36) goto L11;
        if (r7 != null) goto L9;
        if (r8 == null) goto L11;
    L9:
        return h.a(r3, r4, r7, r8, r5, r6);
    L11:
        return r3.checkServerTrusted(r4, r5, r6);
    }

    public static void clearTestRootCertificates() throws NoSuchAlgorithmException, CertificateException, KeyStoreException {
        Object r3 = sLock;
        monitor-enter(r3);
        getTestKeyStore().load(null);     // Catch: Throwable -> L6 IOException -> L12
        sTestCertVerifier.b();     // Catch: Throwable -> L6 IOException -> L12
    L6:
        th = move-exception;
        throw th;
    L8:
        monitor-exit(r3);     // Catch: Throwable -> L6
    }

    public static X509Certificate createCertificateFromBytes(byte[] r3) throws CertificateException, KeyStoreException, NoSuchAlgorithmException {
        return (X509Certificate) zzaf.d().c().generateCertificate(new ByteArrayInputStream(r3));
    }

    private static X509TrustManagerExtensions createTrustManager(KeyStore r7) throws KeyStoreException, NoSuchAlgorithmException {
        TrustManagerFactory r3 = TrustManagerFactory.getInstance(TrustManagerFactory.getDefaultAlgorithm());
        r3.init(r7);
        TrustManager[] r4 = r3.getTrustManagers();     // Catch: RuntimeException -> L15
        int r5 = r4.length;
        int r6 = 0;
    L5:
        if (r6 >= r5) goto L13;
        TrustManager r8 = r4[r6];
        if ((r8 instanceof X509TrustManager) == false) goto L12;
        return new X509TrustManagerExtensions((X509TrustManager) r8);
    L10:
        e = move-exception;
        Log.e("cn_X509Util", "Error creating trust manager (" + r8.getClass().getName() + "): " + e.toString());
    L12:
        r6 = r6 + 1;
        goto L5
    L13:
        Log.e("cn_X509Util", "Could not find suitable trust manager");
        return null;
    L15:
        e = move-exception;
        Log.e("cn_X509Util", "TrustManagerFactory.getTrustManagers() unexpectedly threw: %s", e);
        throw new KeyStoreException(e);
    }

    public static KeyStore getTestKeyStore() throws CertificateException, NoSuchAlgorithmException, KeyStoreException {
        Object r3 = sLock;
        monitor-enter(r3);
    L10:
        th = move-exception;
        throw th;
    L5:
        if (sTestKeyStore != null) goto L12;
        KeyStore r4 = KeyStore.getInstance(KeyStore.getDefaultType());     // Catch: Throwable -> L10
        sTestKeyStore = r4;     // Catch: Throwable -> L10
        r4.load(null);     // Catch: Throwable -> L10 IOException -> L17
    L12:
        KeyStore r5 = sTestKeyStore;     // Catch: Throwable -> L10
        monitor-exit(r3);     // Catch: Throwable -> L10
        return r5;
    }

    public static byte[][] getUserAddedRoots() {
        ArrayList r3 = new ArrayList();
        Object r4 = sLock;
        monitor-enter(r4);
        KeyStore r5 = zzaf.d().b();     // Catch: Throwable -> L10 Throwable -> L44
        if (r5 != null) goto L49;
        byte[][] r6 = new byte[0][];     // Catch: Throwable -> L10
        monitor-exit(r4);     // Catch: Throwable -> L10
        return r6;
    L49:
        Enumeration<String> r7 = r5.aliases();     // Catch: Throwable -> L10 KeyStoreException -> L27
    L13:
        if (r7.hasMoreElements() == false) goto L31;
        String r8 = r7.nextElement();     // Catch: Throwable -> L10 KeyStoreException -> L27
        if (r8.startsWith("user:") == false) goto L13;
        Certificate r9 = r5.getCertificate(r8);     // Catch: Throwable -> L10 CertificateEncodingException -> L20 KeyStoreException -> L22
    L18:
        if ((r9 instanceof X509Certificate) == false) goto L19;
        r3.add(((X509Certificate) r9).getEncoded());     // Catch: Throwable -> L10 CertificateEncodingException -> L20 KeyStoreException -> L22
        goto L13
    L19:
        Log.w("cn_X509Util", "alias: " + r8 + " is not a X509 Cert, skipping");     // Catch: Throwable -> L10 CertificateEncodingException -> L20 KeyStoreException -> L22
    L22:
        e = move-exception;
        Log.e("cn_X509Util", String.format(Locale.US, "Error reading cert with alias %s, error: %s", new Object[]{r8}), e);     // Catch: Throwable -> L10 KeyStoreException -> L27
    L20:
        e = move-exception;
        Log.e("cn_X509Util", String.format(Locale.US, "Error encoding cert with alias %s, error: %s", new Object[]{r8}), e);     // Catch: Throwable -> L10 KeyStoreException -> L27
        goto L13
    L31:
        X509Certificate r10 = sTestRoot;     // Catch: Throwable -> L10
        if (r10 != null) goto L53;
    L38:
        monitor-exit(r4);     // Catch: Throwable -> L10
        return (byte[][]) r3.toArray(new byte[0][]);
    L53:
        r3.add(r10.getEncoded());     // Catch: Throwable -> L10 CertificateEncodingException -> L35
    L35:
        e = move-exception;
        throw new IllegalStateException("Failed to encode test root certificate", e);     // Catch: Throwable -> L10
    L27:
        e = move-exception;
        Log.e("cn_X509Util", "Error reading cert aliases: %s", e);     // Catch: Throwable -> L10
        return new byte[0][];
    L10:
        th = move-exception;
        throw th;
    L46:
        return new byte[0][];
    }

    private static String hashPrincipal(X500Principal r6) throws NoSuchAlgorithmException {
        byte[] r7 = MessageDigest.getInstance(SameMD5.TAG).digest(r6.getEncoded());
        char[] r3 = new char[8];
        int r4 = 0;
    L4:
        if (r4 >= 4) goto L7;
        char[] r5 = HEX_DIGITS;
        byte r8 = r7[3 - r4];
        int r9 = r4 + r4;
        r3[r9] = r5[(r8 >> 4) & 15];
        r3[r9 + 1] = r5[r8 & 15];
        r4 = r4 + 1;
        goto L4
    L7:
        return new String(r3);
    }

    static /* synthetic */ zzab lambda$static$0() {
        return new zzab(null);
    L5:
        e = move-exception;
        Log.e("cn_X509Util", "Failed to initialize testCertificateVerifier", e);
        return null;
    }

    static /* synthetic */ zzab lambda$static$1() {
        return new zzab(getTestKeyStore());
    L4:
        e = move-exception;
        throw new IllegalStateException("Failed to initialize the test certification verifier!", e);
    }

    public static void setTestRootCertificateForBuiltin(byte[] r3) throws NoSuchAlgorithmException, CertificateException, KeyStoreException {
        X509Certificate r4 = createCertificateFromBytes(r3);
        Object r5 = sLock;
        monitor-enter(r5);
        sTestRoot = r4;     // Catch: Throwable -> L7
        monitor-exit(r5);     // Catch: Throwable -> L7
        return;
    L7:
        th = move-exception;
        throw th;
    }

    static boolean verifyKeyUsage(X509Certificate r4) throws CertificateException {
        List<String> r5 = r4.getExtendedKeyUsage();     // Catch: NullPointerException -> L20
        if (r5 != null) goto L7;
        return true;
    L7:
        Iterator<String> r6 = r5.iterator();
    L9:
        if (r6.hasNext() == false) goto L19;
        String r3 = r6.next();
        if (r3.equals(OID_TLS_SERVER_AUTH) == true) goto L18;
        if (r3.equals(OID_ANY_EKU) == true) goto L18;
        if (r3.equals(OID_SERVER_GATED_NETSCAPE) == true) goto L18;
        if (r3.equals(OID_SERVER_GATED_MICROSOFT) == false) goto L9;
    L18:
        return true;
    L19:
        return false;
    }

    public static AndroidCertVerifyResult verifyServerCertificates(byte[][] r8, String r9, String r10, byte[] r11, byte[] r12) throws KeyStoreException, NoSuchAlgorithmException, CertificateException {
        AndroidCertVerifyResult r3 = new AndroidCertVerifyResult(-1);
        zzab r4 = sCertVerifier.a();
        if (r4 == null) goto L5;
        r3 = r4.a(r8, r9, r10, r11, r12);
        byte[][] r5 = r8;
        String r6 = r9;
        String r7 = r10;
        byte[] r13 = r11;
        byte[] r14 = r12;
    L6:
        zzac r15 = sTestCertVerifier;
        if (r15.c() == true) goto L9;
    L12:
        return r3;
    L9:
        if (r3.getStatus() == 0) goto L12;
        return r15.a().a(r5, r6, r7, r13, r14);
    L5:
        r5 = r8;
        r6 = r9;
        r7 = r10;
        r13 = r11;
        r14 = r12;
        goto L6
    }
}
