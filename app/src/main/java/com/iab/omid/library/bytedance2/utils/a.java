package com.iab.omid.library.bytedance2.utils;

import android.app.UiModeManager;
import android.content.Context;
import com.iab.omid.library.bytedance2.adsession.DeviceCategory;

/* JADX INFO: loaded from: classes5.dex */
public final class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static UiModeManager f45557a;

    static {
    }

    public static DeviceCategory a() {
        UiModeManager r3 = f45557a;
        if (r3 == null) goto L15;
        int r4 = r3.getCurrentModeType();
        if (r4 == 1) goto L13;
        if (r4 == 4) goto L11;
        return DeviceCategory.OTHER;
    L11:
        return DeviceCategory.CTV;
    L13:
        return DeviceCategory.MOBILE;
    L15:
        return DeviceCategory.OTHER;
    }

    public static void a(Context r3) {
        if (r3 == null) goto L5;
        f45557a = (UiModeManager) r3.getSystemService("uimode");
        return;
    }
}
