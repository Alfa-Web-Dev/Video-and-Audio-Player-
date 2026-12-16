package ads_mobile_sdk;

import android.os.Build;
import java.io.File;
import java.security.GeneralSecurityException;
import java.security.MessageDigest;
import java.security.cert.X509Certificate;
import java.util.Arrays;

/* JADX INFO: loaded from: classes.dex */
public final class p84 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final byte[] f12202a = null;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final byte[] f12203b = null;

    static {
        f12202a = new byte[]{61, 122, 18, 35, 1, -102, -93, -99, -98, -96, -29, 67, 106, -73, -64, -119, 107, -5, 79, -74, 121, -12, -34, 95, -25, -62, 63, 50, 108, -113, -103, 74};
        f12203b = new byte[]{-110, -13, -34, 70, -83, 43, 97, 21, -44, 16, -54, -125, -28, -57, -125, -127, -7, 17, 102, -69, 116, -121, -79, 43, -13, 120, 58, 55, -29, -108, 95, 83};
    }

    public p84() {
    }

    public static boolean a(File r4) {
        X509Certificate[][] r5 = wk.i(r4.getAbsolutePath());     // Catch: Throwable -> L17 tk -> L20
    L5:
        if (r5.length != 1) goto L16;
        X509Certificate r6 = r5[0][0];
        byte[] r7 = MessageDigest.getInstance("SHA-256").digest(r6.getEncoded());
        if (Arrays.equals(f12202a, r7) == false) goto L9;
    L14:
        return true;
    L9:
        if ("user".equals(Build.TYPE) == false) goto L11;
    L13:
        return false;
    L11:
        if (Arrays.equals(f12203b, r7) == false) goto L13;
    L16:
        throw new GeneralSecurityException("APK has more than one signature.");
    L20:
        e = move-exception;
        throw new GeneralSecurityException("Package is not signed", e);
    L17:
        e = move-exception;
        throw new GeneralSecurityException("Failed to verify signatures", e);
    }
}
