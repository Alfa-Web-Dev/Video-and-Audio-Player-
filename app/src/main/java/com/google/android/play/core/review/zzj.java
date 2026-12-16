package com.google.android.play.core.review;

import android.os.Bundle;
import com.facebook.internal.AnalyticsEvents;
import java.util.Arrays;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Map;
import java.util.Set;

/* JADX INFO: loaded from: classes4.dex */
public final class zzj {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final Set f34645a = null;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final Map f34646b = null;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final com.google.android.play.core.review.internal.zzi f34647c = null;

    static {
        f34645a = new HashSet(Arrays.asList(new String[]{AnalyticsEvents.PARAMETER_SHARE_DIALOG_SHOW_NATIVE, "unity"}));
        f34646b = new HashMap();
        f34647c = new com.google.android.play.core.review.internal.zzi("PlayCoreVersion");
    }

    public static Bundle a() {
        Bundle r3 = new Bundle();
        Map r4 = b();
        r3.putInt("playcore_version_code", ((Integer) r4.get("java")).intValue());
        if (r4.containsKey(AnalyticsEvents.PARAMETER_SHARE_DIALOG_SHOW_NATIVE) == false) goto L6;
        r3.putInt("playcore_native_version", ((Integer) r4.get(AnalyticsEvents.PARAMETER_SHARE_DIALOG_SHOW_NATIVE)).intValue());
    L6:
        if (r4.containsKey("unity") == false) goto L8;
        r3.putInt("playcore_unity_version", ((Integer) r4.get("unity")).intValue());
    L8:
        return r3;
    }

    public static synchronized Map b() {
        monitor-enter(zzj.class);
        Map r3 = f34646b;     // Catch: Throwable -> L7
        r3.put("java", 11004);     // Catch: Throwable -> L7
        monitor-exit(zzj.class);
        return r3;
    L7:
        th = move-exception;
        throw th;
    }
}
