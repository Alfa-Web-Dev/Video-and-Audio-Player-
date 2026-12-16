package com.tiktok.util;

import org.json.JSONObject;

/* JADX INFO: loaded from: classes6.dex */
public class NetworkTimeout {
    private static final int DEF_CONFIG_TIME = 2000;
    private static final int DEF_EVENT_TIME = 10000;
    public static volatile int sConfigTime = 2000;
    public static volatile int sEventTime = 10000;

    static {
    }

    public NetworkTimeout() {
    }

    public static void updateConfig(JSONObject r3) {
        if (r3 != null) goto L4;
        return;
    L4:
        sConfigTime = JSON.getInt(r3, "network_timeout_config_interval", 2000);
        sEventTime = JSON.getInt(r3, "network_timeout_event_interval", 10000);
    }
}
