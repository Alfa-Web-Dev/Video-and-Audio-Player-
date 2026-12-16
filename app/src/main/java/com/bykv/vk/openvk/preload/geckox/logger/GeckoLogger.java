package com.bykv.vk.openvk.preload.geckox.logger;

/* JADX INFO: loaded from: classes2.dex */
public class GeckoLogger {
    private static boolean DEBUG = false;
    private static Logger sLogger;

    static {
        sLogger = new DefaultLogger();
    }

    public GeckoLogger() {
    }

    public static void d(String r3, Object... r4) {
        if (DEBUG == false) goto L9;
        Logger r5 = sLogger;
        if (r5 == null) goto L10;
        r5.d(r3, r4);
        return;
    L10:
        return;
    }

    public static void disable() {
        DEBUG = false;
    }

    public static void e(String r3, String r4, Throwable r5) {
        if (DEBUG == false) goto L9;
        Logger r6 = sLogger;
        if (r6 == null) goto L10;
        r6.e(r3, r4, r5);
        return;
    L10:
        return;
    }

    public static void enable() {
        DEBUG = true;
    }

    public static boolean isDebug() {
        return DEBUG;
    }

    public static void redirect(Logger r3) {
        sLogger = r3;
    }

    public static void w(String r3, String r4, Throwable r5) {
        if (DEBUG == false) goto L9;
        Logger r6 = sLogger;
        if (r6 == null) goto L10;
        r6.w(r3, r4, r5);
        return;
    L10:
        return;
    }

    public static void w(String r3, String r4) {
        if (DEBUG == false) goto L9;
        Logger r5 = sLogger;
        if (r5 == null) goto L10;
        r5.w(r3, r4);
        return;
    L10:
        return;
    }
}
