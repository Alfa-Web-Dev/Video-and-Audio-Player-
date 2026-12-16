package com.pgl.ssdk;

import com.pgl.ssdk.ces.out.DungeonFlag;
import com.unity3d.ads.core.data.datasource.AndroidStaticDeviceInfoDataSource;
import java.io.ByteArrayInputStream;
import java.nio.ByteBuffer;
import java.security.cert.Certificate;
import java.security.cert.CertificateFactory;
import java.security.cert.X509Certificate;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes5.dex */
public class l {
    @DungeonFlag
    private static e a(ByteBuffer r3) {
        ByteBuffer r4 = g.a(r3);
        r4.get(new byte[r4.remaining()]);
        r4.flip();
        r4.position(0);
        g.a(r4);
        byte[] r5 = g.b(g.a(r4));
        ByteArrayInputStream r6 = new ByteArrayInputStream(r5);
        Certificate r7 = CertificateFactory.getInstance(AndroidStaticDeviceInfoDataSource.CERTIFICATE_TYPE_X509).generateCertificate(r6);     // Catch: Exception -> L10
        if ((r7 instanceof X509Certificate) == false) goto L8;
        return new e(String.valueOf(((X509Certificate) r7).getSubjectDN()), r5);
    L8:
        return null;
    L13:
        return null;
    }

    public static List<e> b(ByteBuffer r3) {
        ByteBuffer r4 = g.a(r3);     // Catch: a -> L14
        if (r4.hasRemaining() == true) goto L7;
        return null;
    L7:
        ArrayList r5 = new ArrayList();
    L9:
        if (r4.hasRemaining() == false) goto L13;
        r5.add(a(g.a(r4)));     // Catch: Throwable -> L15 Throwable -> L12
    L12:
        return null;
    L13:
        return r5;
    L14:
        return null;
    }

    public static List<e> a(q r3, c.a r4) {
        return b(g.a(r3, r4, 1896449818).f58736a);
    }
}
