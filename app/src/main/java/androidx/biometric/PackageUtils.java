package androidx.biometric;

import android.content.Context;
import android.content.pm.PackageManager;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.RequiresApi;

/* JADX INFO: loaded from: classes.dex */
class PackageUtils {

    @RequiresApi(23)
    private static class Api23Impl {
        private Api23Impl() {
        }

        static boolean hasSystemFeatureFingerprint(@NonNull PackageManager r3) {
            return r3.hasSystemFeature("android.hardware.fingerprint");
        }
    }

    private PackageUtils() {
    }

    static boolean hasSystemFeatureFingerprint(@Nullable Context r3) {
        if (r3 != null) goto L4;
        return false;
    L4:
        if (r3.getPackageManager() != null) goto L6;
        return false;
    L6:
        if (Api23Impl.hasSystemFeatureFingerprint(r3.getPackageManager()) == false) goto L12;
        return true;
    L12:
        return false;
    }
}
