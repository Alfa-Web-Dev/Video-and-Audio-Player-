package org.chromium.net;

import android.net.http.X509TrustManagerExtensions;
import android.util.Log;
import android.util.Pair;
import java.io.File;
import java.security.KeyStore;
import java.security.cert.Certificate;
import java.security.cert.CertificateException;
import java.security.cert.CertificateExpiredException;
import java.security.cert.CertificateNotYetValidException;
import java.security.cert.X509Certificate;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

/* JADX INFO: loaded from: classes7.dex */
final class zzab {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Set f98646a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final X509TrustManagerExtensions f98647b;

    public zzab(KeyStore r3) {
        this.f98646a = new HashSet();
        this.f98647b = X509Util.m481$$Nest$smcreateTrustManager(r3);
    }

    public final AndroidCertVerifyResult a(byte[][] r14, String r15, String r16, byte[] r17, byte[] r18) {
        if (r14 == null) goto L65;
        if (r14.length == 0) goto L65;
        if (r14[0] == null) goto L65;
        ArrayList r3 = new ArrayList();
        r3.add(X509Util.createCertificateFromBytes(r14[0]));     // Catch: CertificateException -> L62
        boolean r4 = true;
        int r5 = 1;
    L11:
        if (r5 >= r14.length) goto L16;
        r3.add(X509Util.createCertificateFromBytes(r14[r5]));     // Catch: CertificateException -> L14
    L15:
        r5 = r5 + 1;
    L14:
        Log.w("cn_X509Util", "intermediate " + r5 + " failed parsing");
        goto L15
    L16:
        X509Certificate[] r7 = (X509Certificate[]) r3.toArray(new X509Certificate[r3.size()]);
        r7[0].checkValidity();     // Catch: CertificateException -> L56 CertificateNotYetValidException -> L58 CertificateExpiredException -> L60
        if (X509Util.verifyKeyUsage(r7[0]) == true) goto L21;
        return new AndroidCertVerifyResult(-6);
    L21:
        X509TrustManagerExtensions r6 = this.f98647b;
        if (r6 == null) goto L55;
        List r8 = X509Util.m480$$Nest$smcheckServerTrustedIgnoringRuntimeException(r6, r7, r15, r16, r17, r18);     // Catch: CertificateException -> L51
        if (r8.size() <= 0) goto L29;
        X509Certificate r19 = (X509Certificate) r8.get(r8.size() - 1);
        KeyStore r9 = zzaf.d().b();
        if (r9 == null) goto L29;
        Pair r10 = new Pair(r19.getSubjectX500Principal(), r19.getPublicKey());
        Set r11 = this.f98646a;
        if (r11.contains(r10) == true) goto L50;
        String r12 = X509Util.m482$$Nest$smhashPrincipal(r19.getSubjectX500Principal());
        int r13 = 0;
    L34:
        String r20 = r12 + '.' + r13;
        if (new File(zzaf.d().a(), r20).exists() == false) goto L29;
        Certificate r110 = r9.getCertificate("system:".concat(r20));
        if (r110 == null) goto L48;
        if ((r110 instanceof X509Certificate) == true) goto L43;
        Log.e("cn_X509Util", "Anchor " + r20 + " not an X509Certificate: " + r110.getClass().getName());
        goto L48
    L43:
        X509Certificate r111 = (X509Certificate) r110;
        if (r19.getSubjectX500Principal().equals(r111.getSubjectX500Principal()) == false) goto L48;
        if (r19.getPublicKey().equals(r111.getPublicKey()) == false) goto L48;
        r11.add(r10);
    L48:
        r13 = r13 + 1;
    L50:
        return new AndroidCertVerifyResult(0, r4, r8);
    L29:
        r4 = false;
    L51:
        e = move-exception;
        Log.i("cn_X509Util", "Failed to validate the certificate chain, error: ".concat(String.valueOf(e.getMessage())));
        return new AndroidCertVerifyResult(-2);
    L55:
        return new AndroidCertVerifyResult(-1);
    L61:
        return new AndroidCertVerifyResult(-3);
    L59:
        return new AndroidCertVerifyResult(-4);
    L57:
        return new AndroidCertVerifyResult(-1);
    L63:
        return new AndroidCertVerifyResult(-5);
    L65:
        throw new IllegalArgumentException("Expected non-null and non-empty certificate chain passed as |certChain|. |certChain|=".concat(String.valueOf(Arrays.deepToString(r14))));
    }
}
