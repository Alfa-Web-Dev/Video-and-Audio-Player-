package com.google.android.play.core.appupdate.internal;

import com.facebook.internal.AnalyticsEvents;
import java.util.Arrays;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Map;
import java.util.Set;

/* JADX INFO: loaded from: classes4.dex */
public final class zzi {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final Set f34204a = null;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final Set f34205b = null;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final Map f34206c = null;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static final zzm f34207d = null;

    static {
        f34204a = new HashSet(Arrays.asList(new String[]{"app_update", "review"}));
        f34205b = new HashSet(Arrays.asList(new String[]{AnalyticsEvents.PARAMETER_SHARE_DIALOG_SHOW_NATIVE, "unity"}));
        f34206c = new HashMap();
        f34207d = new zzm("PlayCoreVersion");
    }

    public static synchronized Map a(String r5) {
        monitor-enter(zzi.class);
        Map r3 = f34206c;     // Catch: Throwable -> L7
        if (r3.containsKey("app_update") == true) goto L9;
        HashMap r4 = new HashMap();     // Catch: Throwable -> L7
        r4.put("java", 11004);     // Catch: Throwable -> L7
        r3.put("app_update", r4);     // Catch: Throwable -> L7
    L9:
        Map r6 = (Map) r3.get("app_update");     // Catch: Throwable -> L7
        monitor-exit(zzi.class);
        return r6;
    L7:
        th = move-exception;
        throw th;
    }
}
