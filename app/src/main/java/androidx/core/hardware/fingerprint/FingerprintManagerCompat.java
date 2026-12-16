package androidx.core.hardware.fingerprint;

import android.content.Context;
import android.hardware.fingerprint.FingerprintManager;
import android.os.CancellationSignal;
import android.os.Handler;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.RequiresApi;
import androidx.annotation.RequiresPermission;
import androidx.annotation.RestrictTo;
import java.security.Signature;
import javax.crypto.Cipher;
import javax.crypto.Mac;

/* JADX INFO: loaded from: classes.dex */
@RestrictTo({RestrictTo.Scope.LIBRARY_GROUP_PREFIX})
@Deprecated
public class FingerprintManagerCompat {
    private final Context mContext;

    @RequiresApi(23)
    static class Api23Impl {
        private Api23Impl() {
        }

        @RequiresPermission("android.permission.USE_FINGERPRINT")
        static void authenticate(Object r3, Object r4, CancellationSignal r5, int r6, Object r7, Handler r8) {
            ((FingerprintManager) r3).authenticate((FingerprintManager.CryptoObject) r4, r5, r6, (FingerprintManager.AuthenticationCallback) r7, r8);
        }

        static FingerprintManager.CryptoObject getCryptoObject(Object r3) {
            return ((FingerprintManager.AuthenticationResult) r3).getCryptoObject();
        }

        public static FingerprintManager getFingerprintManagerOrNull(Context r3) {
            if (r3.getPackageManager().hasSystemFeature("android.hardware.fingerprint") == true) goto L5;
            return null;
        L5:
            return (FingerprintManager) r3.getSystemService(FingerprintManager.class);
        }

        @RequiresPermission("android.permission.USE_FINGERPRINT")
        static boolean hasEnrolledFingerprints(Object r3) {
            return ((FingerprintManager) r3).hasEnrolledFingerprints();
        }

        @RequiresPermission("android.permission.USE_FINGERPRINT")
        static boolean isHardwareDetected(Object r3) {
            return ((FingerprintManager) r3).isHardwareDetected();
        }

        public static CryptoObject unwrapCryptoObject(Object r3) {
            FingerprintManager.CryptoObject r4 = (FingerprintManager.CryptoObject) r3;
            if (r4 != null) goto L6;
            return null;
        L6:
            if (r4.getCipher() == null) goto L10;
            return new CryptoObject(r4.getCipher());
        L10:
            if (r4.getSignature() == null) goto L14;
            return new CryptoObject(r4.getSignature());
        L14:
            if (r4.getMac() != null) goto L16;
            return null;
        L16:
            return new CryptoObject(r4.getMac());
        }

        public static FingerprintManager.CryptoObject wrapCryptoObject(CryptoObject r3) {
            if (r3 != null) goto L6;
            return null;
        L6:
            if (r3.getCipher() == null) goto L10;
            return new FingerprintManager.CryptoObject(r3.getCipher());
        L10:
            if (r3.getSignature() == null) goto L14;
            return new FingerprintManager.CryptoObject(r3.getSignature());
        L14:
            if (r3.getMac() != null) goto L16;
            return null;
        L16:
            return new FingerprintManager.CryptoObject(r3.getMac());
        }
    }

    public static abstract class AuthenticationCallback {
        public AuthenticationCallback() {
        }

        public void onAuthenticationError(int r3, @NonNull CharSequence r4) {
        }

        public void onAuthenticationFailed() {
        }

        public void onAuthenticationHelp(int r3, @NonNull CharSequence r4) {
        }

        public void onAuthenticationSucceeded(@NonNull AuthenticationResult r3) {
        }
    }

    public static final class AuthenticationResult {
        private final CryptoObject mCryptoObject;

        public AuthenticationResult(@NonNull CryptoObject r3) {
            this.mCryptoObject = r3;
        }

        @NonNull
        public CryptoObject getCryptoObject() {
            return this.mCryptoObject;
        }
    }

    public static class CryptoObject {
        private final Cipher mCipher;
        private final Mac mMac;
        private final Signature mSignature;

        public CryptoObject(@NonNull Signature r3) {
            this.mSignature = r3;
            this.mCipher = null;
            this.mMac = null;
        }

        @Nullable
        public Cipher getCipher() {
            return this.mCipher;
        }

        @Nullable
        public Mac getMac() {
            return this.mMac;
        }

        @Nullable
        public Signature getSignature() {
            return this.mSignature;
        }

        public CryptoObject(@NonNull Cipher r3) {
            this.mCipher = r3;
            this.mSignature = null;
            this.mMac = null;
        }

        public CryptoObject(@NonNull Mac r3) {
            this.mMac = r3;
            this.mCipher = null;
            this.mSignature = null;
        }
    }

    private FingerprintManagerCompat(Context r3) {
        this.mContext = r3;
    }

    @NonNull
    public static FingerprintManagerCompat from(@NonNull Context r3) {
        return new FingerprintManagerCompat(r3);
    }

    @Nullable
    @RequiresApi(23)
    private static FingerprintManager getFingerprintManagerOrNull(@NonNull Context r3) {
        return Api23Impl.getFingerprintManagerOrNull(r3);
    }

    @RequiresApi(23)
    static CryptoObject unwrapCryptoObject(FingerprintManager.CryptoObject r3) {
        return Api23Impl.unwrapCryptoObject(r3);
    }

    @RequiresApi(23)
    private static FingerprintManager.AuthenticationCallback wrapCallback(final AuthenticationCallback r3) {
        return new AnonymousClass1(r3);
    }

    @RequiresApi(23)
    private static FingerprintManager.CryptoObject wrapCryptoObject(CryptoObject r3) {
        return Api23Impl.wrapCryptoObject(r3);
    }

    @RequiresPermission("android.permission.USE_FINGERPRINT")
    @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP_PREFIX})
    @Deprecated
    public void authenticate(@Nullable CryptoObject r7, int r8, @Nullable androidx.core.os.CancellationSignal r9, @NonNull AuthenticationCallback r10, @Nullable Handler r11) {
        if (r9 == null) goto L5;
        CancellationSignal r12 = (CancellationSignal) r9.getCancellationSignalObject();
    L6:
        authenticate(r7, r8, r12, r10, r11);
        return;
    L5:
        r12 = null;
        goto L6
    }

    @RequiresPermission("android.permission.USE_FINGERPRINT")
    public boolean hasEnrolledFingerprints() {
        FingerprintManager r3 = getFingerprintManagerOrNull(this.mContext);
        if (r3 != null) goto L5;
        return false;
    L5:
        if (Api23Impl.hasEnrolledFingerprints(r3) == false) goto L10;
        return true;
    L10:
        return false;
    }

    @RequiresPermission("android.permission.USE_FINGERPRINT")
    public boolean isHardwareDetected() {
        FingerprintManager r3 = getFingerprintManagerOrNull(this.mContext);
        if (r3 != null) goto L5;
        return false;
    L5:
        if (Api23Impl.isHardwareDetected(r3) == false) goto L10;
        return true;
    L10:
        return false;
    }

    @RequiresPermission("android.permission.USE_FINGERPRINT")
    public void authenticate(@Nullable CryptoObject r8, int r9, @Nullable CancellationSignal r10, @NonNull AuthenticationCallback r11, @Nullable Handler r12) {
        FingerprintManager r3 = getFingerprintManagerOrNull(this.mContext);
        if (r3 == null) goto L6;
        Api23Impl.authenticate(r3, wrapCryptoObject(r8), r10, r9, wrapCallback(r11), r12);
        return;
    }
}
