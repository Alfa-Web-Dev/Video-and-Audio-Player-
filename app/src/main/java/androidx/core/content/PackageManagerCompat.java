package androidx.core.content;

import android.annotation.SuppressLint;
import android.content.Context;
import android.content.Intent;
import android.content.pm.PackageManager;
import android.content.pm.ResolveInfo;
import android.net.Uri;
import android.os.Build;
import android.util.Log;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.RequiresApi;
import androidx.annotation.RestrictTo;
import androidx.concurrent.futures.ResolvableFuture;
import androidx.core.os.UserManagerCompat;
import com.google.common.util.concurrent.ListenableFuture;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.util.Iterator;
import java.util.concurrent.Executors;

/* JADX INFO: loaded from: classes.dex */
public final class PackageManagerCompat {

    @SuppressLint({"ActionValue"})
    public static final String ACTION_PERMISSION_REVOCATION_SETTINGS = "android.intent.action.AUTO_REVOKE_PERMISSIONS";

    @RestrictTo({RestrictTo.Scope.LIBRARY})
    public static final String LOG_TAG = "PackageManagerCompat";

    @RequiresApi(30)
    private static class Api30Impl {
        private Api30Impl() {
        }

        static boolean areUnusedAppRestrictionsEnabled(@NonNull Context r3) {
            return !r3.getPackageManager().isAutoRevokeWhitelisted();
        }
    }

    @Retention(RetentionPolicy.SOURCE)
    @RestrictTo({RestrictTo.Scope.LIBRARY})
    public @interface UnusedAppRestrictionsStatus {
    }

    private PackageManagerCompat() {
    }

    @RestrictTo({RestrictTo.Scope.LIBRARY})
    public static boolean areUnusedAppRestrictionsAvailable(@NonNull PackageManager r5) {
        int r3 = Build.VERSION.SDK_INT;
        if (r3 < 30) goto L5;
        boolean r4 = true;
    L6:
        if (r3 >= 30) goto L8;
        boolean r6 = true;
    L10:
        if (getPermissionRevocationVerifierApp(r5) == null) goto L12;
        boolean r7 = true;
    L13:
        if (r4 == true) goto L18;
        if (r6 == false) goto L17;
        if (r7 == true) goto L18;
    L17:
        return false;
    L18:
        return true;
    L12:
        r7 = false;
        goto L13
    L8:
        r6 = false;
        goto L10
    L5:
        r4 = false;
        goto L6
    }

    @Nullable
    @RestrictTo({RestrictTo.Scope.LIBRARY})
    public static String getPermissionRevocationVerifierApp(@NonNull PackageManager r4) {
        String r3 = null;
        Iterator<ResolveInfo> r5 = r4.queryIntentActivities(new Intent(ACTION_PERMISSION_REVOCATION_SETTINGS).setData(Uri.fromParts("package", "com.example", null)), 0).iterator();
    L4:
        if (r5.hasNext() == false) goto L11;
        String r6 = r5.next().activityInfo.packageName;
        if (r4.checkPermission("android.permission.PACKAGE_VERIFICATION_AGENT", r6) != 0) goto L4;
        if (r3 != null) goto L9;
        r3 = r6;
        goto L4
    L9:
        return r3;
    L11:
        return r3;
    }

    @NonNull
    public static ListenableFuture<Integer> getUnusedAppRestrictionsStatus(@NonNull Context r7) {
        ResolvableFuture<Integer> r3 = ResolvableFuture.create();
        if (UserManagerCompat.isUserUnlocked(r7) == true) goto L7;
        r3.set(0);
        Log.e(LOG_TAG, "User is in locked direct boot mode");
        return r3;
    L7:
        if (areUnusedAppRestrictionsAvailable(r7.getPackageManager()) == true) goto L10;
        r3.set(1);
        return r3;
    L10:
        int r4 = r7.getApplicationInfo().targetSdkVersion;
        if (r4 >= 30) goto L14;
        r3.set(0);
        Log.e(LOG_TAG, "Target SDK version below API 30");
        return r3;
    L14:
        int r5 = Build.VERSION.SDK_INT;
        int r6 = 2;
        int r8 = 4;
        if (r5 >= 31) goto L17;
        if (r5 == 30) goto L26;
        final UnusedAppRestrictionsBackportServiceConnection r9 = new UnusedAppRestrictionsBackportServiceConnection(r7);
        r3.addListener(new v(r9), Executors.newSingleThreadExecutor());
        r9.connectAndFetchResult(r3);
        return r3;
    L26:
        if (Api30Impl.areUnusedAppRestrictionsEnabled(r7) == false) goto L28;
        r6 = 4;
    L28:
        r3.set(Integer.valueOf(r6));
        return r3;
    L17:
        if (Api30Impl.areUnusedAppRestrictionsEnabled(r7) == false) goto L22;
        if (r4 < 31) goto L20;
        r8 = 5;
    L20:
        r3.set(Integer.valueOf(r8));
        return r3;
    L22:
        r3.set(2);
        return r3;
    }
}
