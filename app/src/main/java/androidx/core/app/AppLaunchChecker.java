package androidx.core.app;

import android.annotation.SuppressLint;
import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.content.SharedPreferences;
import androidx.annotation.NonNull;
import androidx.core.content.IntentCompat;

/* JADX INFO: loaded from: classes.dex */
@SuppressLint({"PrivateConstructorForUtilityClass"})
public class AppLaunchChecker {
    private static final String KEY_STARTED_FROM_LAUNCHER = "startedFromLauncher";
    private static final String SHARED_PREFS_NAME = "android.support.AppLaunchChecker";

    @Deprecated
    public AppLaunchChecker() {
    }

    public static boolean hasStartedFromLauncher(@NonNull Context r3) {
        return r3.getSharedPreferences(SHARED_PREFS_NAME, 0).getBoolean(KEY_STARTED_FROM_LAUNCHER, false);
    }

    public static void onActivityCreate(@NonNull Activity r4) {
        SharedPreferences r3 = r4.getSharedPreferences(SHARED_PREFS_NAME, 0);
        if (r3.getBoolean(KEY_STARTED_FROM_LAUNCHER, false) == true) goto L18;
        Intent r5 = r4.getIntent();
        if (r5 != null) goto L9;
        return;
    L9:
        if ("android.intent.action.MAIN".equals(r5.getAction()) == true) goto L11;
        return;
    L11:
        if (r5.hasCategory("android.intent.category.LAUNCHER") == false) goto L13;
    L14:
        r3.edit().putBoolean(KEY_STARTED_FROM_LAUNCHER, true).apply();
        return;
    L13:
        if (r5.hasCategory(IntentCompat.CATEGORY_LEANBACK_LAUNCHER) == true) goto L14;
        return;
    }
}
