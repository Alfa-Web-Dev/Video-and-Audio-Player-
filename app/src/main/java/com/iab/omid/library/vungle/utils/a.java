package com.iab.omid.library.vungle.utils;

import android.content.Context;
import com.iab.omid.library.vungle.adsession.DeviceCategory;

/* JADX INFO: loaded from: classes5.dex */
public final class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static Context f46127a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static volatile DeviceCategory f46128b;

    public static DeviceCategory a() {
        if (f46128b != null) goto L8;
        if (f46127a == null) goto L8;
        b();
    L8:
        if (f46128b != null) goto L12;
        return DeviceCategory.OTHER;
    L12:
        return f46128b;
    }

    private static synchronized void b() {
        monitor-enter(a.class);
    L11:
        th = move-exception;
        throw th;
    L5:
        if (f46127a != null) goto L7;
    L15:
        monitor-exit(a.class);
        return;
    L7:
        if (f46128b != null) goto L15;
        f46128b = a(f46127a.getResources().getConfiguration().uiMode & 15);     // Catch: Throwable -> L11 RuntimeException -> L19
    L13:
        monitor-exit(a.class);
    }

    private static DeviceCategory a(int r3) {
        if (r3 == 1) goto L11;
        if (r3 == 4) goto L9;
        return DeviceCategory.OTHER;
    L9:
        return DeviceCategory.CTV;
    L11:
        return DeviceCategory.MOBILE;
    }

    public static void a(Context r3) {
        if (r3 == null) goto L6;
        Context r4 = r3.getApplicationContext();
        f46127a = r4;
        if (r4 != null) goto L6;
        f46127a = r3;
    L6:
        f46128b = null;
    }
}
