package androidx.core.content;

import android.content.Context;
import android.os.Binder;
import android.os.Process;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.RestrictTo;
import androidx.core.app.AppOpsManagerCompat;
import androidx.core.util.ObjectsCompat;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;

/* JADX INFO: loaded from: classes.dex */
public final class PermissionChecker {
    public static final int PERMISSION_DENIED = -1;
    public static final int PERMISSION_DENIED_APP_OP = -2;
    public static final int PERMISSION_GRANTED = 0;

    @Retention(RetentionPolicy.SOURCE)
    @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP_PREFIX})
    public @interface PermissionResult {
    }

    private PermissionChecker() {
    }

    public static int checkCallingOrSelfPermission(@NonNull Context r3, @NonNull String r4) {
        if (Binder.getCallingPid() != Process.myPid()) goto L5;
        String r5 = r3.getPackageName();
    L7:
        return checkPermission(r3, r4, Binder.getCallingPid(), Binder.getCallingUid(), r5);
    L5:
        r5 = null;
        goto L7
    }

    public static int checkCallingPermission(@NonNull Context r3, @NonNull String r4, @Nullable String r5) {
        if (Binder.getCallingPid() != Process.myPid()) goto L7;
        return -1;
    L7:
        return checkPermission(r3, r4, Binder.getCallingPid(), Binder.getCallingUid(), r5);
    }

    public static int checkPermission(@NonNull Context r3, @NonNull String r4, int r5, int r6, @Nullable String r7) {
        if (r3.checkPermission(r4, r5, r6) != (-1)) goto L5;
        return -1;
    L5:
        String r8 = AppOpsManagerCompat.permissionToOp(r4);
        if (r8 != null) goto L8;
        return 0;
    L8:
        if (r7 != null) goto L16;
        String[] r9 = r3.getPackageManager().getPackagesForUid(r6);
        if (r9 != null) goto L12;
    L15:
        return -1;
    L12:
        if (r9.length <= 0) goto L15;
        r7 = r9[0];
    L16:
        int r10 = Process.myUid();
        String r11 = r3.getPackageName();
        if (r10 == r6) goto L19;
    L21:
        int r12 = AppOpsManagerCompat.noteProxyOpNoThrow(r3, r8, r7);
    L22:
        if (r12 != 0) goto L24;
        return 0;
    L24:
        return -2;
    L19:
        if (ObjectsCompat.equals(r11, r7) == false) goto L21;
        r12 = AppOpsManagerCompat.checkOrNoteProxyOp(r3, r6, r8, r7);
        goto L22
    }

    public static int checkSelfPermission(@NonNull Context r3, @NonNull String r4) {
        return checkPermission(r3, r4, Process.myPid(), Process.myUid(), r3.getPackageName());
    }
}
