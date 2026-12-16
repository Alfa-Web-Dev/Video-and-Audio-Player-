package com.bytedance.sdk.openadsdk.common;

import com.bytedance.sdk.openadsdk.api.PAGErrorCode;
import com.bytedance.sdk.openadsdk.api.PAGLoadListener;
import com.bytedance.sdk.openadsdk.api.factory.ISDKTypeFactory;
import com.bytedance.sdk.openadsdk.api.factory.SDKTypeConfig;

/* JADX INFO: loaded from: classes3.dex */
public class wc {
    private static boolean qam = false;

    static {
    }

    public static void qam(boolean r3) {
        qam = r3;
    }

    public static ISDKTypeFactory qam(PAGLoadListener r3) {
        if (qam == false) goto L7;
        if (r3 == null) goto L6;
        r3.onError(-1, PAGErrorCode.LOAD_SDK_DISABLE_MSG);
    L6:
        return null;
    L7:
        ISDKTypeFactory r4 = SDKTypeConfig.getSdkTypeFactory();
        if (r4 != null) goto L12;
        if (r3 == null) goto L11;
        r3.onError(5000, PAGErrorCode.LOAD_FACTORY_NULL_MSG);
    L11:
        return null;
    L12:
        return r4;
    }

    public static boolean qam() {
        return qam;
    }
}
