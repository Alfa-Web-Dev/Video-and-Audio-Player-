package com.facebook.ads.internal.util.common;

import android.content.pm.PackageInfo;
import android.content.pm.Signature;
import android.util.Base64;
import androidx.annotation.Nullable;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;

/* JADX INFO: loaded from: classes3.dex */
public class FbValidationUtils {
    public static final String DEBUG_FB_PACKAGE = "com.facebook.wakizashi";
    public static final String FB4A_SHA256_HASH = "4/nh4M+Z0OVqBVumXiQbM5n3zqUkMmsM3W7BMn7Q/cE=";
    public static final String FB_PACKAGE = "com.facebook.katana";

    public FbValidationUtils() {
    }

    private static String calculateSHA256Fingerprint(byte[] r3) throws NoSuchAlgorithmException {
        return Base64.encodeToString(MessageDigest.getInstance("SHA256").digest(r3), 2);
    }

    public static String getSigningCertificate(@Nullable PackageInfo r3) {
        if (r3 != null) goto L11;
        return "";
    L11:
        Signature[] r4 = r3.signatures;     // Catch: NoSuchAlgorithmException -> L10
        if (r4.length != 0) goto L8;
        return "";
    L8:
        return calculateSHA256Fingerprint(r4[0].toByteArray());
    L10:
        return "";
    }

    public static boolean isFbSigningCertificateValid(String r3) {
        return isFbSigningCertificateValid(r3, FB4A_SHA256_HASH);
    }

    public static boolean isFbSigningCertificateValid(String r3, String r4) {
        return r4.equals(r3);
    }
}
