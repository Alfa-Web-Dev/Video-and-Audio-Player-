package com.unity3d.services.core.log;

import android.util.Log;
import androidx.media3.exoplayer.upstream.CmcdData;
import com.google.android.gms.cast.MediaError;
import java.io.File;
import java.lang.reflect.Method;
import java.util.HashMap;
import java.util.concurrent.Callable;

/* JADX INFO: loaded from: classes6.dex */
public class DeviceLog {
    private static boolean FORCE_DEBUG_LOG = false;
    public static final int LOGLEVEL_DEBUG = 8;
    private static final int LOGLEVEL_ERROR = 1;
    public static final int LOGLEVEL_INFO = 4;
    private static final int LOGLEVEL_WARNING = 2;
    private static boolean LOG_DEBUG = true;
    private static boolean LOG_ERROR = true;
    private static boolean LOG_INFO = true;
    private static boolean LOG_WARNING = true;
    private static final int MAX_DEBUG_MSG_LENGTH = 3072;
    private static final HashMap<UnityAdsLogLevel, DeviceLogLevel> _deviceLogLevel = null;

    /* JADX INFO: renamed from: com.unity3d.services.core.log.DeviceLog$1, reason: invalid class name */
    static /* synthetic */ class AnonymousClass1 {
        static final /* synthetic */ int[] $SwitchMap$com$unity3d$services$core$log$DeviceLog$UnityAdsLogLevel = null;

        static {
            int[] r3 = new int[UnityAdsLogLevel.values().length];
            $SwitchMap$com$unity3d$services$core$log$DeviceLog$UnityAdsLogLevel = r3;
            r3[UnityAdsLogLevel.INFO.ordinal()] = 1;     // Catch: NoSuchFieldError -> L8
        L12:
            $SwitchMap$com$unity3d$services$core$log$DeviceLog$UnityAdsLogLevel[UnityAdsLogLevel.DEBUG.ordinal()] = 2;     // Catch: NoSuchFieldError -> L9
        L14:
            $SwitchMap$com$unity3d$services$core$log$DeviceLog$UnityAdsLogLevel[UnityAdsLogLevel.WARNING.ordinal()] = 3;     // Catch: NoSuchFieldError -> L10
        L18:
            $SwitchMap$com$unity3d$services$core$log$DeviceLog$UnityAdsLogLevel[UnityAdsLogLevel.ERROR.ordinal()] = 4;     // Catch: NoSuchFieldError -> L11
            return;
        }
    }

    public static final enum UnityAdsLogLevel extends Enum<UnityAdsLogLevel> {
        private static final /* synthetic */ UnityAdsLogLevel[] $VALUES = null;
        public static final UnityAdsLogLevel DEBUG = null;
        public static final UnityAdsLogLevel ERROR = null;
        public static final UnityAdsLogLevel INFO = null;
        public static final UnityAdsLogLevel WARNING = null;

        private static /* synthetic */ UnityAdsLogLevel[] $values() {
            return new UnityAdsLogLevel[]{INFO, DEBUG, WARNING, ERROR};
        }

        static {
            INFO = new UnityAdsLogLevel("INFO", 0);
            DEBUG = new UnityAdsLogLevel("DEBUG", 1);
            WARNING = new UnityAdsLogLevel("WARNING", 2);
            ERROR = new UnityAdsLogLevel(MediaError.ERROR_TYPE_ERROR, 3);
            $VALUES = $values();
        }

        private UnityAdsLogLevel(String r3, int r4) {
            super(r3, r4);
        }

        public static UnityAdsLogLevel valueOf(String r3) {
            return (UnityAdsLogLevel) Enum.valueOf(UnityAdsLogLevel.class, r3);
        }

        public static UnityAdsLogLevel[] values() {
            return (UnityAdsLogLevel[]) $VALUES.clone();
        }
    }

    static {
        HashMap<UnityAdsLogLevel, DeviceLogLevel> r3 = new HashMap();
        _deviceLogLevel = r3;
        if (r3.size() != 0) goto L6;
        r3.put(UnityAdsLogLevel.INFO, new DeviceLogLevel(CmcdData.OBJECT_TYPE_INIT_SEGMENT));
        r3.put(UnityAdsLogLevel.DEBUG, new DeviceLogLevel("d"));
        r3.put(UnityAdsLogLevel.WARNING, new DeviceLogLevel("w"));
        r3.put(UnityAdsLogLevel.ERROR, new DeviceLogLevel("e"));
    L6:
        if (new File("/data/local/tmp/UnityAdsForceDebugMode").exists() == false) goto L9;
        FORCE_DEBUG_LOG = true;
        return;
    }

    public DeviceLog() {
    }

    private static String checkMessage(String r3) {
        if (r3 != null) goto L4;
        return "DO NOT USE EMPTY MESSAGES, use DeviceLog.entered() instead";
    L4:
        if (r3.length() == 0) goto L9;
        return r3;
    L9:
        return "DO NOT USE EMPTY MESSAGES, use DeviceLog.entered() instead";
    }

    private static DeviceLogEntry createLogEntry(UnityAdsLogLevel r8, String r9) {
        StackTraceElement[] r3 = Thread.currentThread().getStackTrace();
        DeviceLogLevel r10 = getLogLevel(r8);
        if (r10 == null) goto L26;
        int r4 = 0;
        boolean r5 = false;
    L6:
        if (r4 >= r3.length) goto L16;
        StackTraceElement r6 = r3[r4];
        if (r6.getClassName().equals(DeviceLog.class.getName()) == false) goto L11;
        r5 = true;
    L11:
        if (r6.getClassName().equals(DeviceLog.class.getName()) == true) goto L14;
        if (r5 == true) goto L16;
    L14:
        r4 = r4 + 1;
    L16:
        if (r4 >= r3.length) goto L18;
        StackTraceElement r7 = r3[r4];
    L19:
        if (r7 != null) goto L21;
        return null;
    L21:
        return new DeviceLogEntry(r10, r9, r7);
    L18:
        r7 = null;
        goto L19
    L26:
        return null;
    }

    public static void debug(String r3) {
        if (isDebugEnabled() == true) goto L6;
        return;
    L6:
        if (r3.length() <= MAX_DEBUG_MSG_LENGTH) goto L11;
        debug(r3.substring(0, MAX_DEBUG_MSG_LENGTH));
        if (r3.length() >= 30720) goto L13;
        debug(r3.substring(MAX_DEBUG_MSG_LENGTH));
        return;
    L13:
        return;
    L11:
        write(UnityAdsLogLevel.DEBUG, checkMessage(r3));
    }

    public static void entered() {
        debug("ENTERED METHOD");
    }

    public static void error(String r3) {
        write(UnityAdsLogLevel.ERROR, checkMessage(r3));
    }

    public static void exception(String r3, Exception r4) {
        String r5 = "";
        if (r3 == null) goto L6;
        r5 = "" + r3;
    L6:
        if (r4 == null) goto L8;
        r5 = r5 + ": " + r4.getMessage();
    L8:
        if (r4 != null) goto L10;
    L12:
        write(UnityAdsLogLevel.ERROR, r5);
        return;
    L10:
        if (r4.getCause() == null) goto L12;
        r5 = r5 + ": " + r4.getCause().getMessage();
        goto L12
    }

    private static DeviceLogLevel getLogLevel(UnityAdsLogLevel r3) {
        return _deviceLogLevel.get(r3);
    }

    public static void info(String r3) {
        write(UnityAdsLogLevel.INFO, checkMessage(r3));
    }

    private static boolean isDebugEnabled() {
        if (LOG_DEBUG == false) goto L5;
        return true;
    L5:
        if (FORCE_DEBUG_LOG == true) goto L11;
        return false;
    L11:
        return true;
    }

    public static void setLogLevel(int r3) {
        if (r3 < 8) goto L7;
        LOG_ERROR = true;
        LOG_WARNING = true;
        LOG_INFO = true;
        LOG_DEBUG = true;
        return;
    L7:
        if (r3 < 4) goto L11;
        LOG_ERROR = true;
        LOG_WARNING = true;
        LOG_INFO = true;
        LOG_DEBUG = false;
        return;
    L11:
        if (r3 < 2) goto L14;
        LOG_ERROR = true;
        LOG_WARNING = true;
        LOG_INFO = false;
        LOG_DEBUG = false;
        return;
    L14:
        if (r3 < 1) goto L17;
        LOG_ERROR = true;
        LOG_WARNING = false;
        LOG_INFO = false;
        LOG_DEBUG = false;
        return;
    L17:
        LOG_ERROR = false;
        LOG_WARNING = false;
        LOG_INFO = false;
        LOG_DEBUG = false;
    }

    public static void warning(String r3) {
        write(UnityAdsLogLevel.WARNING, checkMessage(r3));
    }

    private static void write(UnityAdsLogLevel r3, String r4) {
        int r5 = AnonymousClass1.$SwitchMap$com$unity3d$services$core$log$DeviceLog$UnityAdsLogLevel[r3.ordinal()];
        boolean r6 = true;
        if (r5 != 1) goto L5;
        boolean r7 = LOG_INFO;
    L16:
        if (FORCE_DEBUG_LOG == true) goto L19;
        r6 = r7;
    L19:
        if (r6 == false) goto L22;
        writeToLog(createLogEntry(r3, r4));
        return;
    L22:
        return;
    L5:
        if (r5 != 2) goto L7;
        r7 = LOG_DEBUG;
        goto L16
    L7:
        if (r5 != 3) goto L9;
        r7 = LOG_WARNING;
        goto L16
    L9:
        if (r5 == 4) goto L11;
        r7 = true;
        goto L16
    L11:
        r7 = LOG_ERROR;
        goto L16
    }

    private static void writeToLog(DeviceLogEntry r6) {
        if (r6 != null) goto L5;
        return;
    L5:
        if (r6.getLogLevel() != null) goto L19;
        return;
    L19:
        Method r3 = Log.class.getMethod(r6.getLogLevel().getReceivingMethodName(), new Class[]{String.class, String.class});     // Catch: Exception -> L9
    L11:
        if (r3 == null) goto L23;
        r3.invoke(null, new Object[]{r6.getLogLevel().getLogTag(), r6.getParsedMessage()});     // Catch: Exception -> L14
        return;
    L14:
        e = move-exception;
        Log.e("UnityAds", "Writing to log failed!", e);
        return;
    L23:
        return;
    L9:
        e = move-exception;
        Log.e("UnityAds", "Writing to log failed!", e);
        r3 = null;
        goto L11
    }

    public static void error(String r3, Object... r4) {
        error(String.format(r3, r4));
    }

    public static void info(String r3, Object... r4) {
        info(String.format(r3, r4));
    }

    public static void warning(String r3, Object... r4) {
        warning(String.format(r3, r4));
    }

    public static void debug(Callable<String> r3) {
        if (isDebugEnabled() == false) goto L10;
        debug(r3.call());     // Catch: Exception -> L7
        return;
    L11:
        return;
    }

    public static void debug(String r3, Object... r4) {
        if (isDebugEnabled() == true) goto L5;
        return;
    L5:
        debug(String.format(r3, r4));
    }
}
