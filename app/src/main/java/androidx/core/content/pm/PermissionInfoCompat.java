package androidx.core.content.pm;

import android.annotation.SuppressLint;
import android.content.pm.PermissionInfo;
import android.os.Build;
import androidx.annotation.NonNull;
import androidx.annotation.RequiresApi;
import androidx.annotation.RestrictTo;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;

/* JADX INFO: loaded from: classes.dex */
public final class PermissionInfoCompat {

    @RequiresApi(28)
    static class Api28Impl {
        private Api28Impl() {
        }

        static int getProtection(PermissionInfo r3) {
            return r3.getProtection();
        }

        static int getProtectionFlags(PermissionInfo r3) {
            return r3.getProtectionFlags();
        }
    }

    @Retention(RetentionPolicy.SOURCE)
    @RestrictTo({RestrictTo.Scope.LIBRARY})
    public @interface Protection {
    }

    @SuppressLint({"UniqueConstants"})
    @Retention(RetentionPolicy.SOURCE)
    @RestrictTo({RestrictTo.Scope.LIBRARY})
    public @interface ProtectionFlags {
    }

    private PermissionInfoCompat() {
    }

    @SuppressLint({"WrongConstant"})
    public static int getProtection(@NonNull PermissionInfo r3) {
        if (Build.VERSION.SDK_INT < 28) goto L7;
        return Api28Impl.getProtection(r3);
    L7:
        return r3.protectionLevel & 15;
    }

    @SuppressLint({"WrongConstant"})
    public static int getProtectionFlags(@NonNull PermissionInfo r3) {
        if (Build.VERSION.SDK_INT < 28) goto L7;
        return Api28Impl.getProtectionFlags(r3);
    L7:
        return r3.protectionLevel & (-16);
    }
}
