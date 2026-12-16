package com.tiktok.util;

import android.text.TextUtils;
import com.tiktok.TikTokBusinessSdk;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes6.dex */
public class LastSessionUtil {
    private static final String KEY_LAST_SESSION_ID = "last_session_id";
    private static final String KEY_LAST_SESSION_TIME = "last_session_time";
    private static volatile String sLastSessionId;
    private static volatile String sLastSessionTime;
    private static final TTLogger sLogger = null;
    private static volatile TTKeyValueStore sStore;

    static {
        sLogger = new TTLogger("LastSessionUtil", TikTokBusinessSdk.getLogLevel());
        initSPWhenNull();
    }

    public LastSessionUtil() {
    }

    public static String getLastSessionID() {
        initSPWhenNull();
        return sLastSessionId;
    }

    public static String getLastSessionTime() {
        initSPWhenNull();
        return sLastSessionTime;
    }

    private static void initSPWhenNull() {
        if (sStore == null) goto L5;
        return;
    L5:
        monitor-enter(LastSessionUtil.class);     // Catch: Throwable -> L23
    L15:
        th = move-exception;
        throw th;     // Catch: Throwable -> L23
    L7:
        if (sStore != null) goto L18;
        sStore = new TTKeyValueStore(TikTokBusinessSdk.getApplicationContext());     // Catch: Throwable -> L15
        if (sStore == null) goto L18;
        String r3 = sStore.get(KEY_LAST_SESSION_ID);     // Catch: Throwable -> L15
        String r4 = sStore.get(KEY_LAST_SESSION_TIME);     // Catch: Throwable -> L15
        if (TextUtils.isEmpty(r3) == false) goto L13;
    L17:
        sLogger.info("Last session id: %s, time: %s", new Object[]{sLastSessionId, sLastSessionTime});     // Catch: Throwable -> L15
        goto L18
    L13:
        if (TextUtils.isEmpty(r4) == true) goto L17;
        sLastSessionId = r3;     // Catch: Throwable -> L15
        sLastSessionTime = r4;     // Catch: Throwable -> L15
    L18:
        monitor-exit(LastSessionUtil.class);     // Catch: Throwable -> L15
        return;
    }

    public static void inject2RequestParam(JSONObject r3) {
        initSPWhenNull();
        if (r3 == null) goto L13;
        String r4 = getLastSessionID();     // Catch: Throwable -> L10
        String r5 = getLastSessionTime();     // Catch: Throwable -> L10
        if (TextUtils.isEmpty(r4) == false) goto L7;
        return;
    L7:
        if (TextUtils.isEmpty(r5) == true) goto L15;
        JSON.putObject(r3, "last_app_session_id", r4);     // Catch: Throwable -> L10
        JSON.putObject(r3, "last_app_session_start_time", r5);     // Catch: Throwable -> L10
        return;
    L15:
        return;
    L16:
        return;
    }

    public static void setLast(String r3) {
        initSPWhenNull();
        if (TextUtils.isEmpty(r3) == true) goto L13;
        TTKeyValueStore r4 = sStore;     // Catch: Throwable -> L10
        if (r4 == null) goto L8;
        r4.set(KEY_LAST_SESSION_ID, r3);     // Catch: Throwable -> L10
        r4.set(KEY_LAST_SESSION_TIME, TimeUtil.getISO8601Timestamp());     // Catch: Throwable -> L10
    L8:
        sLogger.info("set last session id: %s", new Object[]{r3});     // Catch: Throwable -> L10
        return;
    L13:
        return;
    }
}
