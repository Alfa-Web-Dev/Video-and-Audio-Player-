package com.tiktok.unity;

import com.unity3d.services.core.properties.MadeWithUnityDetector;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes6.dex */
public class TTUnityBridge {
    public TTUnityBridge() {
    }

    public static void setConfigCallback(JSONObject r4) {
        if (r4 == null) goto L10;
        Class<?> r3 = Class.forName(MadeWithUnityDetector.UNITY_PLAYER_CLASS_NAME);     // Catch: Throwable -> L7
        r3.getMethod("UnitySendMessage", new Class[]{String.class, String.class, String.class}).invoke(r3, new Object[]{"TikTokInnerManager", "UpdateConfigFromNative", r4.toString()});     // Catch: Throwable -> L7
        return;
    L11:
        return;
    }
}
