package androidx.core.content.pm;

import android.content.pm.PackageInfo;
import android.content.pm.PackageManager;
import android.content.pm.Signature;
import android.content.pm.SigningInfo;
import android.os.Build;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.RequiresApi;
import androidx.annotation.Size;
import androidx.media3.common.C;
import java.security.MessageDigest;
import java.util.Arrays;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;

/* JADX INFO: loaded from: classes.dex */
public final class PackageInfoCompat {

    @RequiresApi(28)
    private static class Api28Impl {
        private Api28Impl() {
        }

        @Nullable
        static Signature[] getApkContentsSigners(@NonNull SigningInfo r3) {
            return r3.getApkContentsSigners();
        }

        static long getLongVersionCode(PackageInfo r3) {
            return r3.getLongVersionCode();
        }

        @Nullable
        static Signature[] getSigningCertificateHistory(@NonNull SigningInfo r3) {
            return r3.getSigningCertificateHistory();
        }

        static boolean hasMultipleSigners(@NonNull SigningInfo r3) {
            return r3.hasMultipleSigners();
        }

        static boolean hasSigningCertificate(@NonNull PackageManager r3, @NonNull String r4, @NonNull byte[] r5, int r6) {
            return r3.hasSigningCertificate(r4, r5, r6);
        }
    }

    private PackageInfoCompat() {
    }

    private static boolean byteArrayContains(@NonNull byte[][] r4, @NonNull byte[] r5) {
        int r3 = r4.length;
        int r6 = 0;
    L3:
        if (r6 >= r3) goto L9;
        if (Arrays.equals(r5, r4[r6]) == true) goto L6;
        r6 = r6 + 1;
        goto L3
    L6:
        return true;
    L9:
        return false;
    }

    private static byte[] computeSHA256Digest(byte[] r3) {
        return MessageDigest.getInstance("SHA256").digest(r3);
    L4:
        e = move-exception;
        throw new RuntimeException("Device doesn't support SHA256 cert checking", e);
    }

    public static long getLongVersionCode(@NonNull PackageInfo r3) {
        if (Build.VERSION.SDK_INT < 28) goto L7;
        return Api28Impl.getLongVersionCode(r3);
    L7:
        return r3.versionCode;
    }

    @NonNull
    public static List<Signature> getSignatures(@NonNull PackageManager r3, @NonNull String r4) throws PackageManager.NameNotFoundException {
        if (Build.VERSION.SDK_INT < 28) goto L8;
        SigningInfo r5 = a.a(r3.getPackageInfo(r4, C.BUFFER_FLAG_FIRST_SAMPLE));
        if (Api28Impl.hasMultipleSigners(r5) == false) goto L7;
        Signature[] r6 = Api28Impl.getApkContentsSigners(r5);
    L9:
        if (r6 != null) goto L13;
        return Collections.EMPTY_LIST;
    L13:
        return Arrays.asList(r6);
    L7:
        r6 = Api28Impl.getSigningCertificateHistory(r5);
        goto L9
    L8:
        r6 = r3.getPackageInfo(r4, 64).signatures;
        goto L9
    }

    public static boolean hasSignatures(@NonNull PackageManager r7, @NonNull String r8, @NonNull @Size(min = 1) Map<byte[], Integer> r9, boolean r10) throws PackageManager.NameNotFoundException {
        if (r9.isEmpty() == false) goto L5;
        return false;
    L5:
        Set<byte[]> r3 = r9.keySet();
        Iterator<byte[]> r4 = r3.iterator();
    L7:
        if (r4.hasNext() == false) goto L22;
        byte[] r5 = r4.next();
        if (r5 == null) goto L21;
        Integer r6 = r9.get(r5);
        if (r6 == null) goto L19;
        int r11 = r6.intValue();
        if (r11 == 0) goto L7;
        if (r11 == 1) goto L7;
        throw new IllegalArgumentException("Unsupported certificate type " + r6 + " when verifying " + r8);
    L19:
        throw new IllegalArgumentException("Type must be specified for cert when verifying " + r8);
    L21:
        throw new IllegalArgumentException("Cert byte array cannot be null when verifying " + r8);
    L22:
        List<Signature> r12 = getSignatures(r7, r8);
        if (r10 == true) goto L34;
        if (Build.VERSION.SDK_INT < 28) goto L34;
        Iterator<byte[]> r13 = r3.iterator();
    L28:
        if (r13.hasNext() == false) goto L32;
        byte[] r14 = r13.next();
        if (Api28Impl.hasSigningCertificate(r7, r8, r14, r9.get(r14).intValue()) == true) goto L28;
        return false;
    L32:
        return true;
    L34:
        if (r12.size() != 0) goto L36;
    L62:
        return false;
    L36:
        if (r9.size() > r12.size()) goto L62;
        if (r10 == false) goto L42;
        if (r9.size() != r12.size()) goto L62;
    L42:
        if (r9.containsValue(1) == false) goto L47;
        byte[][] r15 = new byte[r12.size()][];
        int r16 = 0;
    L45:
        if (r16 >= r12.size()) goto L48;
        r15[r16] = computeSHA256Digest(r12.get(r16).toByteArray());
        r16 = r16 + 1;
    L48:
        Iterator<byte[]> r17 = r3.iterator();
        if (r17.hasNext() == false) goto L62;
        byte[] r18 = r17.next();
        Integer r19 = r9.get(r18);
        int r110 = r19.intValue();
        if (r110 == 0) goto L59;
        if (r110 != 1) goto L57;
        if (byteArrayContains(r15, r18) == true) goto L61;
        return false;
    L61:
        return true;
    L57:
        throw new IllegalArgumentException("Unsupported certificate type " + r19);
    L59:
        if (r12.contains(new Signature(r18)) == true) goto L61;
        return false;
    L47:
        r15 = null;
        goto L48
    }
}
