package androidx.browser.trusted;

import android.annotation.SuppressLint;
import android.content.pm.PackageInfo;
import android.content.pm.PackageManager;
import android.content.pm.Signature;
import android.content.pm.SigningInfo;
import android.os.Build;
import android.util.Log;
import androidx.annotation.RequiresApi;
import androidx.media3.common.C;
import java.io.IOException;
import java.security.MessageDigest;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
class PackageIdentityUtils {
    private static final String TAG = "PackageIdentity";

    @RequiresApi(28)
    static class Api28Implementation implements SignaturesCompat {
        Api28Implementation() {
        }

        @Override // androidx.browser.trusted.PackageIdentityUtils.SignaturesCompat
        public List<byte[]> getFingerprintsForPackage(String r4, PackageManager r5) throws PackageManager.NameNotFoundException {
            PackageInfo r6 = r5.getPackageInfo(r4, C.BUFFER_FLAG_FIRST_SAMPLE);
            ArrayList r7 = new ArrayList();
            SigningInfo r8 = r6.signingInfo;
            int r3 = 0;
            if (r8.hasMultipleSigners() == false) goto L8;
            Signature[] r9 = r8.getApkContentsSigners();
            int r10 = r9.length;
        L5:
            if (r3 >= r10) goto L7;
            r7.add(PackageIdentityUtils.getCertificateSHA256Fingerprint(r9[r3]));
            r3 = r3 + 1;
            goto L5
        L7:
            return r7;
        L8:
            r7.add(PackageIdentityUtils.getCertificateSHA256Fingerprint(r8.getSigningCertificateHistory()[0]));
            return r7;
        }

        @Override // androidx.browser.trusted.PackageIdentityUtils.SignaturesCompat
        public boolean packageMatchesToken(String r5, PackageManager r6, TokenContents r7) throws PackageManager.NameNotFoundException, IOException {
            if (r7.getPackageName().equals(r5) == true) goto L5;
            return false;
        L5:
            List<byte[]> r3 = getFingerprintsForPackage(r5, r6);
            if (r3 != null) goto L9;
            return false;
        L9:
            if (r3.size() != 1) goto L13;
            return r6.hasSigningCertificate(r5, r7.getFingerprint(0), 1);
        L13:
            return r7.equals(TokenContents.create(r5, r3));
        }
    }

    static class Pre28Implementation implements SignaturesCompat {
        Pre28Implementation() {
        }

        @Override // androidx.browser.trusted.PackageIdentityUtils.SignaturesCompat
        @SuppressLint({"PackageManagerGetSignatures"})
        public List<byte[]> getFingerprintsForPackage(String r4, PackageManager r5) throws PackageManager.NameNotFoundException {
            PackageInfo r6 = r5.getPackageInfo(r4, 64);
            ArrayList r7 = new ArrayList(r6.signatures.length);
            Signature[] r8 = r6.signatures;
            int r3 = r8.length;
            int r9 = 0;
        L3:
            if (r9 >= r3) goto L9;
            byte[] r10 = PackageIdentityUtils.getCertificateSHA256Fingerprint(r8[r9]);
            if (r10 == null) goto L6;
            r7.add(r10);
            r9 = r9 + 1;
            goto L3
        L6:
            return null;
        L9:
            return r7;
        }

        @Override // androidx.browser.trusted.PackageIdentityUtils.SignaturesCompat
        public boolean packageMatchesToken(String r3, PackageManager r4, TokenContents r5) throws IOException, PackageManager.NameNotFoundException {
            if (r3.equals(r5.getPackageName()) == true) goto L5;
            return false;
        L5:
            List<byte[]> r6 = getFingerprintsForPackage(r3, r4);
            if (r6 != null) goto L9;
            return false;
        L9:
            return r5.equals(TokenContents.create(r3, r6));
        }
    }

    interface SignaturesCompat {
        List<byte[]> getFingerprintsForPackage(String r3, PackageManager r4) throws PackageManager.NameNotFoundException;

        boolean packageMatchesToken(String r3, PackageManager r4, TokenContents r5) throws IOException, PackageManager.NameNotFoundException;
    }

    private PackageIdentityUtils() {
    }

    static byte[] getCertificateSHA256Fingerprint(Signature r3) {
        return MessageDigest.getInstance("SHA256").digest(r3.toByteArray());
    L4:
        return null;
    }

    static List<byte[]> getFingerprintsForPackage(String r3, PackageManager r4) {
        return getImpl().getFingerprintsForPackage(r3, r4);
    L4:
        e = move-exception;
        Log.e(TAG, "Could not get fingerprint for package.", e);
        return null;
    }

    private static SignaturesCompat getImpl() {
        if (Build.VERSION.SDK_INT < 28) goto L7;
        return new Api28Implementation();
    L7:
        return new Pre28Implementation();
    }

    static boolean packageMatchesToken(String r3, PackageManager r4, TokenContents r5) {
        return getImpl().packageMatchesToken(r3, r4, r5);
    L4:
        e = move-exception;
        Log.e(TAG, "Could not check if package matches token.", e);
        return false;
    }
}
