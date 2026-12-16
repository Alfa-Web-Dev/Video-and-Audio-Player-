package com.pgl.ssdk;

import com.pgl.ssdk.ces.out.DungeonFlag;
import com.unity3d.ads.core.data.datasource.AndroidStaticDeviceInfoDataSource;
import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.io.InputStream;
import java.security.cert.Certificate;
import java.security.cert.CertificateException;
import java.security.cert.CertificateFactory;
import java.security.cert.X509Certificate;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.zip.ZipEntry;
import java.util.zip.ZipInputStream;

/* JADX INFO: loaded from: classes5.dex */
public class k {
    @DungeonFlag
    public static List<e> a(File r8) {
        ZipInputStream r3 = null;
        CertificateFactory r4 = CertificateFactory.getInstance(AndroidStaticDeviceInfoDataSource.CERTIFICATE_TYPE_X509);     // Catch: CertificateException -> L5
    L6:
        if (r4 != null) goto L8;
        return null;
    L8:
        ArrayList r5 = new ArrayList();
        FileInputStream r6 = new FileInputStream(r8);     // Catch: Throwable -> L40 IOException -> L47
        ZipInputStream r9 = new ZipInputStream(r6);     // Catch: Throwable -> L38 IOException -> L58
    L78:
        ZipEntry r7 = r9.getNextEntry();     // Catch: Throwable -> L22 IOException -> L37
        if (r7 == null) goto L64;
        String r10 = r7.getName();     // Catch: Throwable -> L22 IOException -> L37
        if (r10.startsWith("META-INF/") == false) goto L78;
        if (r10.endsWith(".RSA") == true) goto L68;
        if (r10.endsWith(".DSA") == true) goto L68;
        if (r10.endsWith(".EC") == true) goto L68;
        r9.closeEntry();     // Catch: Throwable -> L22 IOException -> L37
    L68:
        Iterator<? extends Certificate> r11 = r4.generateCertificates(new ByteArrayInputStream(a(r9))).iterator();     // Catch: CertificateException -> L53 Throwable -> L22 IOException -> L37
    L27:
        if (r11.hasNext() == false) goto L78;
        Certificate r12 = r11.next();     // Catch: CertificateException -> L53 Throwable -> L22 IOException -> L37
        if ((r12 instanceof X509Certificate) == false) goto L27;
        r5.add(new e(String.valueOf(((X509Certificate) r12).getSubjectDN()), r12.getEncoded()));     // Catch: CertificateException -> L53 Throwable -> L22 IOException -> L37
    L64:
        r9.close();     // Catch: IOException -> L54
    L60:
        r6.close();     // Catch: IOException -> L55
    L52:
        return r5;
    L37:
        r3 = r9;
    L22:
        th = move-exception;
        r3 = r9;
        th = th;
    L42:
        if (r3 != null) goto L62;
    L44:
        if (r6 == null) goto L93;
        r6.close();     // Catch: IOException -> L57
        throw th;
    L94:
        throw th;
    L93:
        throw th;
    L62:
        r3.close();     // Catch: IOException -> L56
    L38:
        th = th;
    L48:
        if (r3 != null) goto L70;
    L50:
        if (r6 == null) goto L52;
    L70:
        r3.close();     // Catch: IOException -> L59
        goto L50
    L47:
        r6 = null;
    L40:
        th = th;
        r6 = null;
    L5:
        r4 = null;
        goto L6
    }

    private static byte[] a(InputStream r4) {
        ByteArrayOutputStream r3 = new ByteArrayOutputStream();
        byte[] r5 = new byte[1024];
    L3:
        int r6 = r4.read(r5);
        if (r6 == (-1)) goto L7;
        r3.write(r5, 0, r6);
        goto L3
    L7:
        return r3.toByteArray();
    }
}
