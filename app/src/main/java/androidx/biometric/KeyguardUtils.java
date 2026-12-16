package androidx.biometric;

import android.app.KeyguardManager;
import android.content.Context;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.RequiresApi;

/* JADX INFO: loaded from: classes.dex */
class KeyguardUtils {

    @RequiresApi(16)
    private static class Api16Impl {
        private Api16Impl() {
        }

        static boolean isKeyguardSecure(@NonNull KeyguardManager r3) {
            return r3.isKeyguardSecure();
        }
    }

    @RequiresApi(23)
    private static class Api23Impl {
        private Api23Impl() {
        }

        @Nullable
        static KeyguardManager getKeyguardManager(@NonNull Context r3) {
            return (KeyguardManager) r3.getSystemService(KeyguardManager.class);
        }

        static boolean isDeviceSecure(@NonNull KeyguardManager r3) {
            return r3.isDeviceSecure();
        }
    }

    private KeyguardUtils() {
    }

    @Nullable
    static KeyguardManager getKeyguardManager(@NonNull Context r3) {
        return Api23Impl.getKeyguardManager(r3);
    }

    static boolean isDeviceSecuredWithCredential(@NonNull Context r3) {
        KeyguardManager r4 = getKeyguardManager(r3);
        if (r4 != null) goto L7;
        return false;
    L7:
        return Api23Impl.isDeviceSecure(r4);
    }
}
