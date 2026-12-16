package androidx.biometric;

import android.content.Context;
import android.os.Build;
import androidx.annotation.NonNull;

/* JADX INFO: loaded from: classes.dex */
class DeviceUtils {
    private DeviceUtils() {
    }

    static boolean canAssumeStrongBiometrics(@NonNull Context r3, String r4) {
        if (Build.VERSION.SDK_INT < 30) goto L7;
        return false;
    L7:
        return isModelInList(r3, r4, R.array.assume_strong_biometrics_models);
    }

    private static boolean isModelInList(@NonNull Context r3, String r4, int r5) {
        if (r4 != null) goto L5;
        return false;
    L5:
        String[] r6 = r3.getResources().getStringArray(r5);
        int r7 = r6.length;
        int r8 = 0;
    L6:
        if (r8 >= r7) goto L12;
        if (r4.equals(r6[r8]) == true) goto L9;
        r8 = r8 + 1;
        goto L6
    L9:
        return true;
    L12:
        return false;
    }

    private static boolean isModelInPrefixList(@NonNull Context r3, String r4, int r5) {
        if (r4 != null) goto L5;
        return false;
    L5:
        String[] r6 = r3.getResources().getStringArray(r5);
        int r7 = r6.length;
        int r8 = 0;
    L6:
        if (r8 >= r7) goto L12;
        if (r4.startsWith(r6[r8]) == true) goto L9;
        r8 = r8 + 1;
        goto L6
    L9:
        return true;
    L12:
        return false;
    }

    private static boolean isVendorInList(@NonNull Context r3, String r4, int r5) {
        if (r4 != null) goto L5;
        return false;
    L5:
        String[] r6 = r3.getResources().getStringArray(r5);
        int r7 = r6.length;
        int r8 = 0;
    L6:
        if (r8 >= r7) goto L12;
        if (r4.equalsIgnoreCase(r6[r8]) == true) goto L9;
        r8 = r8 + 1;
        goto L6
    L9:
        return true;
    L12:
        return false;
    }

    static boolean shouldDelayShowingPrompt(@NonNull Context r3, String r4) {
        if (Build.VERSION.SDK_INT == 29) goto L7;
        return false;
    L7:
        return isModelInList(r3, r4, R.array.delay_showing_prompt_models);
    }

    static boolean shouldHideFingerprintDialog(@NonNull Context r3, String r4) {
        if (Build.VERSION.SDK_INT == 28) goto L7;
        return false;
    L7:
        return isModelInPrefixList(r3, r4, R.array.hide_fingerprint_instantly_prefixes);
    }

    static boolean shouldUseFingerprintForCrypto(@NonNull Context r3, String r4, String r5) {
        if (Build.VERSION.SDK_INT == 28) goto L6;
        return false;
    L6:
        if (isVendorInList(r3, r4, R.array.crypto_fingerprint_fallback_vendors) == false) goto L8;
        return true;
    L8:
        if (isModelInPrefixList(r3, r5, R.array.crypto_fingerprint_fallback_prefixes) == true) goto L13;
        return false;
    L13:
        return true;
    }
}
