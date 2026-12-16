package com.bytedance.sdk.openadsdk.api.factory;

import android.util.Log;

/* JADX INFO: loaded from: classes3.dex */
public class SDKTypeConfig {
    private static ISDKTypeFactory qam;

    static {
    }

    public SDKTypeConfig() {
    }

    public static ISDKTypeFactory getSdkTypeFactory() {
        Log.i("SDKTypeConfig", "getSdkTypeFactory: ");
        return qam;
    }

    public static void setSdkTypeFactory(ISDKTypeFactory r3) {
        Log.i("SDKTypeConfig", "setSdkTypeFactory: ");
        qam = r3;
    }
}
