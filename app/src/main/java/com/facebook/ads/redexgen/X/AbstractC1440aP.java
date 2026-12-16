package com.facebook.ads.redexgen.X;

import android.util.Base64;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.security.cert.Certificate;
import java.security.cert.CertificateException;
import java.security.cert.X509Certificate;
import java.util.Arrays;
import java.util.Set;
import javax.annotation.Nullable;
import javax.net.ssl.HttpsURLConnection;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.aP, reason: case insensitive filesystem */
/* JADX INFO: loaded from: assets/audience_network/classes.dex */
public abstract class AbstractC1440aP {
    public static byte[] A00;

    static {
        A02();
    }

    public static String A00(int r3, int r4, int r5) {
        byte[] r6 = Arrays.copyOfRange(A00, r3, r3 + r4);
        int r7 = 0;
    L4:
        if (r7 >= r6.length) goto L7;
        r6[r7] = (byte) ((r6[r7] ^ r5) ^ 1);
        r7 = r7 + 1;
        goto L4
    L7:
        return new String(r6);
    }

    public static void A02() {
        A00 = new byte[]{99, 120, 113, 29, 1, 58, 1, 14, 13, 3, 10, 79, 27, 0, 79, 9, 6, 1, 11, 79, 25, 14, 3, 6, 11, 79, 12, 10, 29, 27, 6, 9, 6, 12, 14, 27, 10, 79, 0, 29, 79, 31, 26, 13, 3, 6, 12, 79, 4, 10, 22, 65};
    }

    /* JADX WARN: Failed to parse debug info
    java.lang.ArrayIndexOutOfBoundsException: Index 10 out of bounds for length 9
    	at jadx.plugins.input.dex.sections.debuginfo.DebugInfoParser.startVar(DebugInfoParser.java:203)
    	at jadx.plugins.input.dex.sections.debuginfo.DebugInfoParser.process(DebugInfoParser.java:135)
    	at jadx.plugins.input.dex.sections.DexCodeReader.getDebugInfo(DexCodeReader.java:122)
    	at jadx.core.dex.nodes.MethodNode.getDebugInfo(MethodNode.java:656)
    	at jadx.core.dex.visitors.debuginfo.DebugInfoAttachVisitor.visit(DebugInfoAttachVisitor.java:38)
     */
    public static void A03(@Nullable HttpsURLConnection r6, @Nullable Set<String> r7, Set<String> r8) throws Exception {
        String r5 = A00(0, 5, 49);
        Certificate[] r4 = r6.getServerCertificates();     // Catch: Exception -> L20
        int r3 = r4.length;     // Catch: Exception -> L20
        int r9 = 0;
    L4:
        if (r9 >= r3) goto L19;
        X509Certificate r10 = (X509Certificate) r4[r9];     // Catch: Exception -> L20
        String r11 = A01(r10.getEncoded(), r5);     // Catch: Exception -> L20
        if (r7 != null) goto L8;
    L10:
        String r12 = A01(r10.getPublicKey().getEncoded(), r5);     // Catch: Exception -> L20
        if (r8 == null) goto L15;
        if (r8.contains(r12) == false) goto L15;
        return;
    L15:
        r9 = r9 + 1;     // Catch: Exception -> L20
        goto L4
    L8:
        if (r7.contains(r11) == false) goto L10;
        return;
    L19:
        throw new CertificateException(A00(5, 47, 110));     // Catch: Exception -> L20
    L20:
        e = move-exception;
        throw e;
    }

    public static String A01(byte[] r3, String r4) throws NoSuchAlgorithmException {
        MessageDigest digest = MessageDigest.getInstance(r4);
        digest.reset();
        return Base64.encodeToString(digest.digest(r3), 0);
    }
}
