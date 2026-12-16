package androidx.biometric;

import android.os.Build;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;

/* JADX INFO: loaded from: classes.dex */
class AuthenticatorUtils {
    private static final int BIOMETRIC_CLASS_MASK = 32767;

    private AuthenticatorUtils() {
    }

    static String convertToString(int r3) {
        if (r3 != 15) goto L5;
        return "BIOMETRIC_STRONG";
    L5:
        if (r3 != 255) goto L7;
        return "BIOMETRIC_WEAK";
    L7:
        if (r3 != 32768) goto L9;
        return "DEVICE_CREDENTIAL";
    L9:
        if (r3 != 32783) goto L11;
        return "BIOMETRIC_STRONG | DEVICE_CREDENTIAL";
    L11:
        if (r3 != 33023) goto L13;
        return "BIOMETRIC_WEAK | DEVICE_CREDENTIAL";
    L13:
        return String.valueOf(r3);
    }

    static int getConsolidatedAuthenticators(@NonNull BiometricPrompt.PromptInfo r3, @Nullable BiometricPrompt.CryptoObject r4) {
        if (r3.getAllowedAuthenticators() != 0) goto L5;
        if (r4 == null) goto L8;
        int r5 = 15;
    L10:
        if (r3.isDeviceCredentialAllowed() == true) goto L12;
        return r5;
    L12:
        return 32768 | r5;
    L8:
        r5 = 255;
        goto L10
    L5:
        return r3.getAllowedAuthenticators();
    }

    static boolean isDeviceCredentialAllowed(int r3) {
        if ((r3 & 32768) == 0) goto L6;
        return true;
    L6:
        return false;
    }

    static boolean isSomeBiometricAllowed(int r3) {
        if ((r3 & BIOMETRIC_CLASS_MASK) == 0) goto L6;
        return true;
    L6:
        return false;
    }

    static boolean isSupportedCombination(int r3) {
        if (r3 != 15) goto L5;
    L26:
        return true;
    L5:
        if (r3 == 255) goto L26;
        if (r3 == 32768) goto L23;
        if (r3 != 32783) goto L11;
        int r4 = Build.VERSION.SDK_INT;
        if (r4 >= 28) goto L18;
    L21:
        return true;
    L18:
        if (r4 > 29) goto L21;
        return false;
    L11:
        if (r3 == 33023) goto L26;
        if (r3 != 0) goto L14;
        return true;
    L14:
        return false;
    L23:
        if (Build.VERSION.SDK_INT < 30) goto L25;
        return true;
    L25:
        return false;
    }

    static boolean isWeakBiometricAllowed(int r3) {
        if ((r3 & 255) != 255) goto L6;
        return true;
    L6:
        return false;
    }
}
