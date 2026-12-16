package com.facebook.ads.internal.api;

import android.content.Context;
import androidx.annotation.Keep;
import androidx.annotation.Nullable;
import com.facebook.ads.BuildConfig;
import com.facebook.infer.annotation.Nullsafe;

/* JADX INFO: loaded from: classes3.dex */
@Keep
@Nullsafe(Nullsafe.Mode.LOCAL)
public class BuildConfigApi {
    static final String UNITY_SHARED_PREFERENCES_SUFIX = ".v2.playerprefs";
    static final String UNITY_TAG = "an_isUnitySDK";
    static final String UNITY_VERSION_SUFIX = "-unity";

    @Nullable
    private static volatile String sVersionOverride;

    static {
    }

    public BuildConfigApi() {
    }

    public static String getVersionName(Context r3) {
        String r4 = sVersionOverride;
        if (r4 == null) goto L12;
        if (r4.isEmpty() == true) goto L12;
        if (isUnity(r3) == true) goto L9;
        return r4;
    L9:
        return r4 + UNITY_VERSION_SUFIX;
    L12:
        if (isUnity(r3) == false) goto L16;
        return BuildConfig.VERSION_NAME + UNITY_VERSION_SUFIX;
    L16:
        return BuildConfig.VERSION_NAME;
    }

    @Nullable
    public static String getVersionOverride() {
        return sVersionOverride;
    }

    public static boolean isDebug() {
        return BuildConfig.DEBUG;
    }

    private static boolean isUnity(Context r3) {
        if (r3.getSharedPreferences(r3.getPackageName() + UNITY_SHARED_PREFERENCES_SUFIX, 0).contains(UNITY_TAG) == false) goto L5;
        return true;
    L5:
        if (r3.getSharedPreferences(r3.getPackageName(), 0).contains(UNITY_TAG) == true) goto L10;
        return false;
    L10:
        return true;
    }

    public static void setVersionOverride(@Nullable String r3) {
        sVersionOverride = r3;
    }
}
