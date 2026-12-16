package androidx.core.app;

import android.app.AppOpsManager;
import android.content.Context;
import android.os.Binder;
import android.os.Build;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.RequiresApi;

/* JADX INFO: loaded from: classes.dex */
public final class AppOpsManagerCompat {
    public static final int MODE_ALLOWED = 0;
    public static final int MODE_DEFAULT = 3;
    public static final int MODE_ERRORED = 2;
    public static final int MODE_IGNORED = 1;

    @RequiresApi(23)
    static class Api23Impl {
        private Api23Impl() {
        }

        static <T> T getSystemService(Context r3, Class<T> r4) {
            return (T) r3.getSystemService(r4);
        }

        static int noteProxyOp(AppOpsManager r3, String r4, String r5) {
            return r3.noteProxyOp(r4, r5);
        }

        static int noteProxyOpNoThrow(AppOpsManager r3, String r4, String r5) {
            return r3.noteProxyOpNoThrow(r4, r5);
        }

        static String permissionToOp(String r3) {
            return AppOpsManager.permissionToOp(r3);
        }
    }

    @RequiresApi(29)
    static class Api29Impl {
        private Api29Impl() {
        }

        static int checkOpNoThrow(@Nullable AppOpsManager r3, @NonNull String r4, int r5, @NonNull String r6) {
            if (r3 != null) goto L6;
            return 1;
        L6:
            return r3.checkOpNoThrow(r4, r5, r6);
        }

        @NonNull
        static String getOpPackageName(@NonNull Context r3) {
            return r3.getOpPackageName();
        }

        @Nullable
        static AppOpsManager getSystemService(@NonNull Context r3) {
            return (AppOpsManager) r3.getSystemService(AppOpsManager.class);
        }
    }

    private AppOpsManagerCompat() {
    }

    public static int checkOrNoteProxyOp(@NonNull Context r3, int r4, @NonNull String r5, @NonNull String r6) {
        if (Build.VERSION.SDK_INT < 29) goto L10;
        AppOpsManager r7 = Api29Impl.getSystemService(r3);
        int r8 = Api29Impl.checkOpNoThrow(r7, r5, Binder.getCallingUid(), r6);
        if (r8 == 0) goto L8;
        return r8;
    L8:
        return Api29Impl.checkOpNoThrow(r7, r5, r4, Api29Impl.getOpPackageName(r3));
    L10:
        return noteProxyOpNoThrow(r3, r5, r6);
    }

    public static int noteOp(@NonNull Context r3, @NonNull String r4, int r5, @NonNull String r6) {
        return ((AppOpsManager) r3.getSystemService("appops")).noteOp(r4, r5, r6);
    }

    public static int noteOpNoThrow(@NonNull Context r3, @NonNull String r4, int r5, @NonNull String r6) {
        return ((AppOpsManager) r3.getSystemService("appops")).noteOpNoThrow(r4, r5, r6);
    }

    public static int noteProxyOp(@NonNull Context r3, @NonNull String r4, @NonNull String r5) {
        return Api23Impl.noteProxyOp((AppOpsManager) Api23Impl.getSystemService(r3, AppOpsManager.class), r4, r5);
    }

    public static int noteProxyOpNoThrow(@NonNull Context r3, @NonNull String r4, @NonNull String r5) {
        return Api23Impl.noteProxyOpNoThrow((AppOpsManager) Api23Impl.getSystemService(r3, AppOpsManager.class), r4, r5);
    }

    @Nullable
    public static String permissionToOp(@NonNull String r3) {
        return Api23Impl.permissionToOp(r3);
    }
}
