package com.mbridge.msdk.out;

import android.annotation.SuppressLint;
import com.mbridge.msdk.system.MBridgeSDKImpl;

/* JADX INFO: loaded from: classes5.dex */
public class MBridgeSDKFactory {

    @SuppressLint({"StaticFieldLeak"})
    private static volatile MBridgeSDKImpl instance;

    private MBridgeSDKFactory() {
    }

    public static MBridgeSDKImpl getMBridgeSDK() {
        if (instance != null) goto L16;
        monitor-enter(MBridgeSDKFactory.class);
    L9:
        th = move-exception;
        throw th;
    L7:
        if (instance != null) goto L11;
        instance = new MBridgeSDKImpl();     // Catch: Throwable -> L9
    L11:
        monitor-exit(MBridgeSDKFactory.class);     // Catch: Throwable -> L9
    L16:
        return instance;
    }
}
