package com.facebook.ads.internal.dynamicloading;

import android.annotation.SuppressLint;
import android.content.Context;
import android.content.pm.PackageManager;
import android.os.Build;
import com.facebook.ads.internal.api.BuildConfigApi;
import com.facebook.infer.annotation.Nullsafe;
import java.util.concurrent.atomic.AtomicBoolean;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes3.dex */
@Nullsafe(Nullsafe.Mode.LOCAL)
public class DexLoadErrorReporter {
    private static final String LOGGING_URL = "https://www.facebook.com/adnw_logging/";
    public static final double SAMPLING = 0.1d;
    private static final AtomicBoolean sAlreadyReported = null;

    static {
        sAlreadyReported = new AtomicBoolean();
    }

    public DexLoadErrorReporter() {
    }

    static /* synthetic */ void access$000(Context r3, JSONObject r4, String r5) throws JSONException, PackageManager.NameNotFoundException {
        addEnvFields(r3, r4, r5);
    }

    private static void addEnvFields(Context r5, JSONObject r6, String r7) throws JSONException, PackageManager.NameNotFoundException {
        String r3 = r5.getPackageName();
        PackageManager r4 = r5.getPackageManager();
        if (r4 == null) goto L5;
        r6.put("APPBUILD", r4.getPackageInfo(r3, 0).versionCode);
        r6.put("APPNAME", r4.getApplicationLabel(r4.getApplicationInfo(r3, 0)));
        r6.put("APPVERS", r4.getPackageInfo(r3, 0).versionName);
    L5:
        r6.put("OSVERS", Build.VERSION.RELEASE);
        r6.put("SDK", "android");
        r6.put("SESSION_ID", r7);
        r6.put("MODEL", Build.MODEL);
        r6.put("BUNDLE", r3);
        r6.put("SDK_VERSION", BuildConfigApi.getVersionName(r5));
        r6.put("OS", "Android");
    }

    @SuppressLint({"CatchGeneralException"})
    public static void reportDexLoadingIssue(final Context r3, final String r4, double r5) {
        AtomicBoolean r6 = sAlreadyReported;
        if (r6.get() == false) goto L5;
        return;
    L5:
        if (Math.random() >= r5) goto L9;
        r6.set(true);
        new AnonymousClass1(r3, r4).start();
        return;
    }
}
