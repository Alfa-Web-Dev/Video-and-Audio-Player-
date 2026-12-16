package androidx.core.app;

import android.app.Activity;
import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.pm.ActivityInfo;
import android.content.pm.PackageManager;
import android.os.Build;
import android.os.Bundle;
import android.util.Log;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.ReplaceWith;

/* JADX INFO: loaded from: classes.dex */
public final class NavUtils {
    public static final String PARENT_ACTIVITY = "android.support.PARENT_ACTIVITY";
    private static final String TAG = "NavUtils";

    private NavUtils() {
    }

    @Nullable
    public static Intent getParentActivityIntent(@NonNull Activity r3) {
        Intent r4 = r3.getParentActivityIntent();
        if (r4 == null) goto L5;
        return r4;
    L5:
        String r5 = getParentActivityName(r3);
        if (r5 != null) goto L8;
        return null;
    L8:
        ComponentName r6 = new ComponentName(r3, r5);
    L15:
        Log.e(TAG, "getParentActivityIntent: bad parentActivityName '" + r5 + "' in manifest");
        return null;
    L10:
        if (getParentActivityName(r3, r6) != null) goto L14;
        return Intent.makeMainActivity(r6);
    L14:
        return new Intent().setComponent(r6);
    }

    @Nullable
    public static String getParentActivityName(@NonNull Activity r3) {
        return getParentActivityName(r3, r3.getComponentName());
    L4:
        e = move-exception;
        throw new IllegalArgumentException(e);
    }

    public static void navigateUpFromSameTask(@NonNull Activity r3) {
        Intent r4 = getParentActivityIntent(r3);
        if (r4 == null) goto L7;
        navigateUpTo(r3, r4);
        return;
    L7:
        throw new IllegalArgumentException("Activity " + r3.getClass().getSimpleName() + " does not have a parent activity name specified. (Did you forget to add the android.support.PARENT_ACTIVITY <meta-data>  element in your manifest?)");
    }

    @ReplaceWith(expression = "sourceActivity.navigateUpTo(upIntent)")
    @Deprecated
    public static void navigateUpTo(@NonNull Activity r3, @NonNull Intent r4) {
        r3.navigateUpTo(r4);
    }

    @ReplaceWith(expression = "sourceActivity.shouldUpRecreateTask(targetIntent)")
    @Deprecated
    public static boolean shouldUpRecreateTask(@NonNull Activity r3, @NonNull Intent r4) {
        return r3.shouldUpRecreateTask(r4);
    }

    @Nullable
    public static String getParentActivityName(@NonNull Context r3, @NonNull ComponentName r4) throws PackageManager.NameNotFoundException {
        PackageManager r5 = r3.getPackageManager();
        if (Build.VERSION.SDK_INT < 29) goto L5;
        int r6 = 269222528;
    L6:
        ActivityInfo r7 = r5.getActivityInfo(r4, r6);
        String r8 = r7.parentActivityName;
        if (r8 == null) goto L9;
        return r8;
    L9:
        Bundle r9 = r7.metaData;
        if (r9 != null) goto L12;
        return null;
    L12:
        String r10 = r9.getString(PARENT_ACTIVITY);
        if (r10 != null) goto L16;
        return null;
    L16:
        if (r10.charAt(0) == '.') goto L18;
        return r10;
    L18:
        return r3.getPackageName() + r10;
    L5:
        r6 = 787072;
        goto L6
    }

    @Nullable
    public static Intent getParentActivityIntent(@NonNull Context r3, @NonNull Class<?> r4) throws PackageManager.NameNotFoundException {
        String r5 = getParentActivityName(r3, new ComponentName(r3, r4));
        if (r5 != null) goto L6;
        return null;
    L6:
        ComponentName r6 = new ComponentName(r3, r5);
        if (getParentActivityName(r3, r6) != null) goto L11;
        return Intent.makeMainActivity(r6);
    L11:
        return new Intent().setComponent(r6);
    }

    @Nullable
    public static Intent getParentActivityIntent(@NonNull Context r3, @NonNull ComponentName r4) throws PackageManager.NameNotFoundException {
        String r5 = getParentActivityName(r3, r4);
        if (r5 != null) goto L6;
        return null;
    L6:
        ComponentName r6 = new ComponentName(r4.getPackageName(), r5);
        if (getParentActivityName(r3, r6) != null) goto L11;
        return Intent.makeMainActivity(r6);
    L11:
        return new Intent().setComponent(r6);
    }
}
