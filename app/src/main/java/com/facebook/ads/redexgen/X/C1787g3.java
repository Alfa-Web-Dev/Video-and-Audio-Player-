package com.facebook.ads.redexgen.X;

import com.facebook.ads.AdSettings;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.g3, reason: case insensitive filesystem */
/* JADX INFO: loaded from: assets/audience_network/classes.dex */
public /* synthetic */ class C1787g3 {
    public static final /* synthetic */ int[] A00 = null;

    static {
        A00 = new int[AdSettings.IntegrationErrorMode.values().length];
        A00[AdSettings.IntegrationErrorMode.INTEGRATION_ERROR_CRASH_DEBUG_MODE.ordinal()] = 1;     // Catch: NoSuchFieldError -> L6
    L8:
        A00[AdSettings.IntegrationErrorMode.INTEGRATION_ERROR_CALLBACK_MODE.ordinal()] = 2;     // Catch: NoSuchFieldError -> L7
        return;
    }
}
