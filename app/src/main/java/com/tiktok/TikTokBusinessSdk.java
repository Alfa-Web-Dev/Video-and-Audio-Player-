package com.tiktok;

import android.app.Application;
import android.content.Context;
import android.text.TextUtils;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.rareprob.adsengine.ListAdTypeShortCode;
import com.tiktok.appevents.ErrorData;
import com.tiktok.appevents.TTAppEventLogger;
import com.tiktok.appevents.TTCrashHandler;
import com.tiktok.appevents.TTPurchaseInfo;
import com.tiktok.appevents.TTUserInfo;
import com.tiktok.appevents.base.EventName;
import com.tiktok.appevents.base.TTBaseEvent;
import com.tiktok.appevents.edp.TTActivityLifecycleCallbacks;
import com.tiktok.iap.TTInAppPurchaseWrapper;
import com.tiktok.util.JSON;
import com.tiktok.util.RegexUtil;
import com.tiktok.util.TTConst;
import com.tiktok.util.TTLogger;
import com.tiktok.util.TTUtil;
import java.math.BigInteger;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;
import java.util.UUID;
import java.util.concurrent.atomic.AtomicBoolean;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes6.dex */
public class TikTokBusinessSdk {
    public static final int INVALID_ID = -2;
    static final String TAG = "com.tiktok.TikTokBusinessSdk";
    private static String apiAvailableVersion = null;
    private static String apiTrackDomain = null;
    static TTAppEventLogger appEventLogger = null;
    private static TTConfig config = null;
    public static DiskStatusListener diskListener = null;
    private static final AtomicBoolean enableDebugMode = null;
    private static final AtomicBoolean globalConfigFetched = null;
    public static volatile boolean isActivatedLogicRun = false;
    private static LogLevel logLevel;
    private static TTLogger logger;
    public static MemoryListener memoryListener;
    public static NetworkListener networkListener;
    private static AtomicBoolean networkSwitch;
    public static NextTimeFlushListener nextTimeFlushListener;
    private static CrashListener onCrashListener;
    private static AtomicBoolean sdkDebugModeSwitch;
    private static Boolean sdkGlobalSwitch;
    private static AtomicBoolean sdkInitialized;
    private static AtomicBoolean sdkLDUModeSwitch;
    private static final String sessionID = null;
    private static String testEventCode;
    private static TTActivityLifecycleCallbacks ttActivityLifecycleCallbacks;
    static volatile TikTokBusinessSdk ttSdk;

    public interface CrashListener {
        void onCrash(Thread r3, Throwable r4);
    }

    public interface DiskStatusListener {
        void onDiskChange(int r3, boolean r4);

        void onDumped(int r3);
    }

    public interface FetchDeferredDeeplinkCompletion {
        void completion(String r3, ErrorData r4);
    }

    public static final enum LogLevel extends Enum<LogLevel> {
        private static final /* synthetic */ LogLevel[] $VALUES = null;
        public static final LogLevel DEBUG = null;
        public static final LogLevel INFO = null;
        public static final LogLevel NONE = null;
        public static final LogLevel WARN = null;

        static {
            LogLevel r3 = new LogLevel(ListAdTypeShortCode.NONE, 0);
            NONE = r3;
            LogLevel r4 = new LogLevel("INFO", 1);
            INFO = r4;
            LogLevel r5 = new LogLevel("WARN", 2);
            WARN = r5;
            LogLevel r6 = new LogLevel("DEBUG", 3);
            DEBUG = r6;
            $VALUES = new LogLevel[]{r3, r4, r5, r6};
        }

        private LogLevel(String r3, int r4) {
            super(r3, r4);
        }

        public static LogLevel valueOf(String r3) {
            return (LogLevel) Enum.valueOf(LogLevel.class, r3);
        }

        public static LogLevel[] values() {
            return (LogLevel[]) $VALUES.clone();
        }

        public boolean log() {
            if (this == NONE) goto L6;
            return true;
        L6:
            return false;
        }
    }

    public interface MemoryListener {
        void onMemoryChange(int r3);
    }

    public interface NetworkListener {
        void onNetworkChange(int r3, int r4, int r5, int r6, int r7);
    }

    public interface NextTimeFlushListener {
        void thresholdLeft(int r3, int r4);

        void timeLeft(int r3);
    }

    public static class TTConfig {
        private String accessToken;
        private boolean advertiserIDCollectionEnable;
        private String appId;
        private final Application application;
        private boolean autoEDPEvent;
        private boolean autoEvent;
        private int autoIapTrack;
        private boolean autoStart;
        private boolean debugModeSwitch;
        private boolean disableMetrics;
        private final List<TTConst.AutoEvents> disabledEvents;
        private int flushTime;
        private boolean lduModeSwitch;
        private LogLevel logLevel;
        private String ttAppId;
        private String[] ttAppIds;
        private BigInteger ttFirstAppId;

        @Deprecated
        public TTConfig(Context r3) {
            this.appId = "";
            this.ttAppId = "";
            this.ttAppIds = new String[]{""};
            this.ttFirstAppId = new BigInteger("0");
            this.flushTime = 15;
            this.logLevel = LogLevel.NONE;
            this.autoEvent = true;
            this.advertiserIDCollectionEnable = true;
            this.autoStart = true;
            this.disableMetrics = false;
            this.debugModeSwitch = false;
            this.lduModeSwitch = false;
            this.autoIapTrack = 0;
            this.autoEDPEvent = true;
            if (r3 == null) goto L7;
            this.application = (Application) r3.getApplicationContext();
            this.disabledEvents = new ArrayList();
            return;
        L7:
            throw new IllegalArgumentException("Context must not be null");
        }

        static /* synthetic */ LogLevel access$000(TTConfig r3) {
            return r3.logLevel;
        }

        static /* synthetic */ String access$100(TTConfig r3) {
            return r3.appId;
        }

        static /* synthetic */ boolean access$1000(TTConfig r3) {
            return r3.lduModeSwitch;
        }

        static /* synthetic */ String access$102(TTConfig r3, String r4) {
            r3.appId = r4;
            return r4;
        }

        static /* synthetic */ boolean access$1100(TTConfig r3) {
            return r3.autoEDPEvent;
        }

        static /* synthetic */ boolean access$1200(TTConfig r3) {
            return r3.autoEvent;
        }

        static /* synthetic */ List access$1300(TTConfig r3) {
            return r3.disabledEvents;
        }

        static /* synthetic */ int access$1400(TTConfig r3) {
            return r3.flushTime;
        }

        static /* synthetic */ boolean access$1500(TTConfig r3) {
            return r3.disableMetrics;
        }

        static /* synthetic */ boolean access$1600(TTConfig r3) {
            return r3.advertiserIDCollectionEnable;
        }

        static /* synthetic */ String access$200(TTConfig r3) {
            return r3.ttAppId;
        }

        static /* synthetic */ String access$202(TTConfig r3, String r4) {
            r3.ttAppId = r4;
            return r4;
        }

        static /* synthetic */ String[] access$300(TTConfig r3) {
            return r3.ttAppIds;
        }

        static /* synthetic */ String[] access$302(TTConfig r3, String[] r4) {
            r3.ttAppIds = r4;
            return r4;
        }

        static /* synthetic */ BigInteger access$400(TTConfig r3) {
            return r3.ttFirstAppId;
        }

        static /* synthetic */ BigInteger access$402(TTConfig r3, BigInteger r4) {
            r3.ttFirstAppId = r4;
            return r4;
        }

        static /* synthetic */ String access$500(TTConfig r3) {
            return r3.accessToken;
        }

        static /* synthetic */ String access$502(TTConfig r3, String r4) {
            r3.accessToken = r4;
            return r4;
        }

        static /* synthetic */ int access$600(TTConfig r3) {
            return r3.autoIapTrack;
        }

        static /* synthetic */ Application access$700(TTConfig r3) {
            return r3.application;
        }

        static /* synthetic */ boolean access$800(TTConfig r3) {
            return r3.autoStart;
        }

        static /* synthetic */ boolean access$900(TTConfig r3) {
            return r3.debugModeSwitch;
        }

        public TTConfig disableAdvertiserIDCollection() {
            this.advertiserIDCollectionEnable = false;
            return this;
        }

        public TTConfig disableAutoEnhancedDataPostbackEvent() {
            this.autoEDPEvent = false;
            return this;
        }

        public TTConfig disableAutoEvents() {
            this.autoEvent = false;
            return this;
        }

        public TTConfig disableAutoIapTrack() {
            this.autoIapTrack = 2;
            return this;
        }

        public TTConfig disableAutoStart() {
            this.autoStart = false;
            return this;
        }

        public TTConfig disableInstallLogging() {
            this.disabledEvents.add(TTConst.AutoEvents.InstallApp);
            return this;
        }

        public TTConfig disableLaunchLogging() {
            this.disabledEvents.add(TTConst.AutoEvents.LaunchAPP);
            return this;
        }

        public TTConfig disableMonitor() {
            this.disableMetrics = true;
            return this;
        }

        public TTConfig disableRetentionLogging() {
            this.disabledEvents.add(TTConst.AutoEvents.SecondDayRetention);
            return this;
        }

        public TTConfig enableAutoIapTrack() {
            this.autoIapTrack = 1;
            return this;
        }

        public TTConfig enableLimitedDataUse() {
            this.lduModeSwitch = true;
            return this;
        }

        public boolean isAutoIapTrack() {
            int r3 = this.autoIapTrack;
            if (r3 == 0) goto L8;
            if (r3 == 1) goto L8;
            return false;
        L8:
            return true;
        }

        public TTConfig openDebugMode() {
            this.debugModeSwitch = true;
            return this;
        }

        public TTConfig setAppId(String r3) {
            if (TextUtils.isEmpty(r3) == true) goto L5;
            this.appId = r3;
        L5:
            return this;
        }

        public TTConfig setFlushTimeInterval(int r3) {
            if (r3 < 0) goto L6;
            this.flushTime = r3;
            return this;
        L6:
            throw new RuntimeException("Invalid Flush interval");
        }

        public TTConfig setIsLowPerformanceDevice(boolean r3) {
            if (this.autoEDPEvent == false) goto L6;
            if (r3 == true) goto L6;
            boolean r4 = true;
        L7:
            this.autoEDPEvent = r4;
            return this;
        L6:
            r4 = false;
            goto L7
        }

        public TTConfig setLogLevel(LogLevel r3) {
            this.logLevel = r3;
            return this;
        }

        public TTConfig setTTAppId(String r3) {
            this.ttAppId = r3;
            this.ttAppIds = r3.replace(" ", "").split(",");     // Catch: Throwable -> L5
            this.ttFirstAppId = new BigInteger(this.ttAppIds[0]);     // Catch: Throwable -> L5
        L4:
            return this;
        }

        public TTConfig(Context r3, String r4) {
            this(r3);
            this.accessToken = r4;
        }
    }

    public interface TTInitCallback {
        void fail(int r3, String r4);

        void success();
    }

    static {
        globalConfigFetched = new AtomicBoolean(false);
        enableDebugMode = new AtomicBoolean(false);
        sdkGlobalSwitch = Boolean.TRUE;
        apiAvailableVersion = "v1.2";
        apiTrackDomain = "analytics.us.tiktok.com";
        logLevel = LogLevel.INFO;
        sdkDebugModeSwitch = new AtomicBoolean(false);
        sdkLDUModeSwitch = new AtomicBoolean(false);
        sdkInitialized = new AtomicBoolean(false);
        testEventCode = "";
        sessionID = UUID.randomUUID().toString();
    }

    private TikTokBusinessSdk(@NonNull TTConfig r6) {
        LogLevel r3 = TTConfig.access$000(r6);
        logLevel = r3;
        logger = new TTLogger(TAG, r3);
        if (TextUtils.isEmpty(TTConfig.access$100(r6)) == false) goto L5;
    L6:
        TTConfig.access$102(r6, "");
        logger.warn("Invalid App Id!", new Object[0]);
    L8:
        if (TTConfig.access$200(r6) != null) goto L10;
    L11:
        TTConfig.access$202(r6, "");
        TTConfig.access$302(r6, new String[]{""});
        TTConfig.access$402(r6, new BigInteger("0"));
        logger.warn("Invalid TikTok App Id!", new Object[0]);
    L13:
        if (TTConfig.access$500(r6) == null) goto L15;
        TTConfig.access$502(r6, TTConfig.access$500(r6).trim());
    L15:
        logger.info("appId: %s, TTAppId: %s, autoIapTrack: %s", new Object[]{TTConfig.access$100(r6), TTConfig.access$200(r6), Integer.valueOf(TTConfig.access$600(r6))});
        config = r6;
        TTActivityLifecycleCallbacks r4 = ttActivityLifecycleCallbacks;
        if (r4 == null) goto L18;
        r4.registerFirstActivity();
    L18:
        registerEDPLifecycleCallback(TTConfig.access$700(config));
        networkSwitch = new AtomicBoolean(TTConfig.access$800(r6));
        sdkDebugModeSwitch.set(TTConfig.access$900(r6));
        if (sdkDebugModeSwitch.get() == false) goto L21;
        testEventCode = createTestEventCode(r6);
    L21:
        sdkLDUModeSwitch.set(TTConfig.access$1000(r6));
        TTInAppPurchaseWrapper.devAutoTrack = TTConfig.access$600(config);
        return;
    L10:
        if (RegexUtil.validateTTAppId(TTConfig.access$200(r6)) == true) goto L13;
    L5:
        if (RegexUtil.validateAppId(TTConfig.access$100(r6)) == true) goto L8;
        goto L6
    }

    public static boolean bothIdsProvided() {
        return !onlyAppIdProvided();
    }

    public static void clearAll() {
        TTAppEventLogger r3 = appEventLogger;
        if (r3 != null) goto L5;
        return;
    L5:
        r3.clearAll();
    }

    public static void crashSDK() {
        throw new RuntimeException("force crash from sdk");
    }

    private String createTestEventCode(@NonNull TTConfig r3) {
        if (r3 != null) goto L4;
        return "";
    L4:
        if (TTConfig.access$200(r3) != null) goto L7;
        return "";
    L7:
        return TTConfig.access$200(r3).toString();
    }

    public static void destroy() {
        ttSdk = null;
        memoryListener = null;
        diskListener = null;
        networkListener = null;
        nextTimeFlushListener = null;
        TTAppEventLogger r3 = appEventLogger;
        if (r3 == null) goto L6;
        r3.destroy();
        return;
    }

    public static void disableDebugMode() {
        enableDebugMode.set(false);
    }

    public static boolean enableAutoIapTrack() {
        TTConfig r3 = config;
        if (r3 != null) goto L5;
        return true;
    L5:
        if (r3.isAutoIapTrack() == true) goto L11;
        return false;
    L11:
        return true;
    }

    public static void enableDebugMode() {
        enableDebugMode.set(true);
    }

    public static void fetchDeferredDeeplinkWithCompletion(FetchDeferredDeeplinkCompletion r3) {
        if (r3 == null) goto L15;
        if (appEventLogger != null) goto L7;
    L11:
        r3.completion(null, new ErrorData(-1, ErrorData.TT_DDL_MSG_NOT_INIT));     // Catch: Throwable -> L13
        return;
    L7:
        if (isSystemActivated() == false) goto L11;
        appEventLogger.fetchDeferredDeeplinkWithCompletion(r3);     // Catch: Throwable -> L13
        return;
    L16:
        return;
    }

    public static void flush() {
        TTAppEventLogger r3 = appEventLogger;
        if (r3 != null) goto L5;
        return;
    L5:
        r3.forceFlush();
    }

    public static String getAccessToken() {
        return TTConfig.access$500(config);
    }

    public static String getApiAvailableVersion() {
        return apiAvailableVersion;
    }

    public static String getApiTrackDomain() {
        return apiTrackDomain;
    }

    public static TTAppEventLogger getAppEventLogger() {
        StackTraceElement[] r3 = Thread.currentThread().getStackTrace();
        if (TTCrashHandler.isTTSDKRelatedException((StackTraceElement[]) Arrays.copyOfRange(r3, 3, r3.length)) == true) goto L5;
        return null;
    L5:
        return appEventLogger;
    }

    public static String getAppId() {
        TTConfig r3 = config;
        if (r3 != null) goto L7;
        return "";
    L7:
        return TTConfig.access$100(r3);
    }

    public static Application getApplicationContext() {
        if (ttSdk != null) goto L7;
        return null;
    L7:
        return TTConfig.access$700(config);
    }

    public static CrashListener getCrashListener() {
        return onCrashListener;
    }

    public static BigInteger getFirstTTAppIds() {
        TTConfig r3 = config;
        if (r3 != null) goto L7;
        return new BigInteger("0");
    L7:
        return TTConfig.access$400(r3);
    }

    public static LogLevel getLogLevel() {
        return logLevel;
    }

    public static boolean getNetworkSwitch() {
        return networkSwitch.get();
    }

    public static Boolean getSdkGlobalSwitch() {
        return sdkGlobalSwitch;
    }

    public static String getSessionID() {
        return sessionID;
    }

    public static String getTTAppId() {
        TTConfig r3 = config;
        if (r3 != null) goto L7;
        return "";
    L7:
        return TTConfig.access$200(r3);
    }

    public static String[] getTTAppIds() {
        TTConfig r3 = config;
        if (r3 != null) goto L7;
        return new String[0];
    L7:
        return TTConfig.access$300(r3);
    }

    public static String getTestEventCode() {
        return testEventCode;
    }

    public static void identify(String r6, @Nullable String r7, @Nullable String r8, @Nullable String r9) {
        long r3 = System.currentTimeMillis();     // Catch: Throwable -> L22
        if (appEventLogger.identify(r6, r7, r8, r9) == false) goto L25;
        long r4 = System.currentTimeMillis();     // Catch: Throwable -> L22
        JSONObject r5 = TTUtil.getMetaWithTS(Long.valueOf(r3));     // Catch: Throwable -> L22
        JSON.putLong(r5, "latency", r4 - r3);     // Catch: Throwable -> L22
        boolean r10 = false;
        if (r6 == null) goto L8;
        boolean r11 = true;
    L9:
        JSON.putBoolean(r5, "extid", r11);     // Catch: Throwable -> L22
        if (r7 == null) goto L12;
        boolean r12 = true;
    L13:
        JSON.putBoolean(r5, "username", r12);     // Catch: Throwable -> L22
        if (r8 == null) goto L16;
        boolean r13 = true;
    L17:
        JSON.putBoolean(r5, "phone", r13);     // Catch: Throwable -> L22
        if (r9 == null) goto L20;
        r10 = true;
    L20:
        JSON.putBoolean(r5, "email", r10);     // Catch: Throwable -> L22
        appEventLogger.monitorMetric("identify", r5, null);     // Catch: Throwable -> L22
        return;
    L16:
        r13 = false;
        goto L17
    L12:
        r12 = false;
        goto L13
    L8:
        r11 = false;
        goto L9
    L25:
        return;
    }

    public static void initializeSdk(TTConfig r3) {
        initializeSdk(r3, null);
    }

    public static boolean isEdpEnable() {
        TTConfig r3 = config;
        if (r3 != null) goto L5;
        return false;
    L5:
        if (TTConfig.access$1100(r3) == false) goto L10;
        return true;
    L10:
        return false;
    }

    public static Boolean isEnableDebugMode() {
        return Boolean.valueOf(enableDebugMode.get());
    }

    public static boolean isGaidCollectionEnabled() {
        TTConfig r3 = config;
        if (r3 != null) goto L7;
        return false;
    L7:
        return TTConfig.access$1600(r3);
    }

    public static Boolean isGlobalConfigFetched() {
        return Boolean.valueOf(globalConfigFetched.get());
    }

    public static Boolean isInSdkDebugMode() {
        return Boolean.valueOf(sdkDebugModeSwitch.get());
    }

    public static Boolean isInSdkLDUMode() {
        return Boolean.valueOf(sdkLDUModeSwitch.get());
    }

    public static boolean isInitialized() {
        if (ttSdk != null) goto L5;
        return false;
    L5:
        if (sdkInitialized.get() == false) goto L10;
        return true;
    L10:
        return false;
    }

    public static boolean isSystemActivated() {
        if (logger != null) goto L5;
        return false;
    L5:
        Boolean r3 = getSdkGlobalSwitch();
        if (r3.booleanValue() == true) goto L9;
        logger.info("Global switch is off, ignore all operations", new Object[0]);
    L9:
        return r3.booleanValue();
    }

    public static void logout() {
        long r3 = System.currentTimeMillis();     // Catch: Throwable -> L4
        appEventLogger.logout();     // Catch: Throwable -> L4
        long r4 = System.currentTimeMillis();     // Catch: Throwable -> L4
        JSONObject r5 = TTUtil.getMetaWithTS(Long.valueOf(r3));     // Catch: Throwable -> L4
        JSON.putLong(r5, "latency", r4 - r3);     // Catch: Throwable -> L4
        appEventLogger.monitorMetric("logout", r5, null);     // Catch: Throwable -> L4
        return;
    }

    public static boolean onlyAppIdProvided() {
        TTConfig r3 = config;
        if (r3 != null) goto L5;
        return true;
    L5:
        if (TTConfig.access$200(r3) == null) goto L11;
        return false;
    L11:
        return true;
    }

    public static void registerEDPLifecycleCallback(Application r3) {
        if (r3 != null) goto L4;
        return;
    L4:
        if (ttActivityLifecycleCallbacks != null) goto L8;
        TTActivityLifecycleCallbacks r4 = new TTActivityLifecycleCallbacks();
        ttActivityLifecycleCallbacks = r4;
        r3.registerActivityLifecycleCallbacks(r4);
        return;
    }

    public static void setApiAvailableVersion(String r3) {
        apiAvailableVersion = r3;
    }

    public static void setApiTrackDomain(String r3) {
        apiTrackDomain = r3;
    }

    public static void setGlobalConfigFetched() {
        globalConfigFetched.set(true);
    }

    public static void setOnCrashListener(CrashListener r3) {
        onCrashListener = r3;
    }

    public static void setSdkGlobalSwitch(Boolean r3) {
        sdkGlobalSwitch = r3;
    }

    public static void setUpSdkListeners(MemoryListener r3, DiskStatusListener r4, NetworkListener r5, NextTimeFlushListener r6) {
        if (r3 == null) goto L4;
        memoryListener = r3;
    L4:
        if (r4 == null) goto L6;
        diskListener = r4;
    L6:
        if (r5 == null) goto L8;
        networkListener = r5;
    L8:
        if (r6 == null) goto L10;
        nextTimeFlushListener = r6;
    L10:
        flush();
    }

    public static void startTrack() {
        if (appEventLogger != null) goto L6;
        return;
    L6:
        if (networkSwitch.get() == true) goto L9;
        networkSwitch.set(true);
        appEventLogger.forceFlush();
        return;
    }

    @Deprecated
    public static void trackEvent(String r3) {
        TTAppEventLogger r4 = appEventLogger;
        if (r4 != null) goto L5;
        return;
    L5:
        r4.track(r3, null);
    }

    public static void trackGooglePlayPurchase(List<TTPurchaseInfo> r3) {
        TTAppEventLogger r4 = appEventLogger;
        if (r4 != null) goto L5;
        return;
    L5:
        r4.trackPurchase(r3);
    }

    public static void trackTTEvent(TTBaseEvent r3) {
        TTAppEventLogger r4 = appEventLogger;
        if (r4 != null) goto L5;
        return;
    L5:
        r4.track(r3.eventName, r3.properties, r3.eventId);
    }

    public static void updateAccessToken(String r3) {
        if (isInitialized() == true) goto L6;
        return;
    L6:
        if (TextUtils.isEmpty(r3) == false) goto L8;
        return;
    L8:
        TTConfig.access$502(config, r3.trim());
    }

    public static void initializeSdk(TTConfig r6, TTInitCallback r7) {
        if (ttSdk != null) goto L25;
        if (r6 != null) goto L7;
        return;
    L7:
        if (TextUtils.isEmpty(TTConfig.access$200(r6)) == false) goto L9;
    L16:
        if (r7 == null) goto L26;
        r7.fail(-2, TTConst.ERROR_MESSAGE_INVALID_ID);
        return;
    L26:
        return;
    L9:
        if (TextUtils.isEmpty(TTConfig.access$100(r6)) == true) goto L16;
        long r3 = System.currentTimeMillis();
        final Thread.UncaughtExceptionHandler r4 = Thread.getDefaultUncaughtExceptionHandler();     // Catch: Throwable -> L19
        Thread.setDefaultUncaughtExceptionHandler(new AnonymousClass1(r4));     // Catch: Throwable -> L19
    L13:
        ttSdk = new TikTokBusinessSdk(r6);
        TTUserInfo.reset(getApplicationContext(), false);
        TTAppEventLogger r5 = new TTAppEventLogger(TTConfig.access$1200(r6), TTConfig.access$1300(r6), TTConfig.access$1400(r6), TTConfig.access$1500(r6));
        appEventLogger = r5;
        r5.initConfig(r3, r7, sdkInitialized);
        long r8 = System.currentTimeMillis();     // Catch: Throwable -> L20
        JSONObject r9 = TTUtil.getMetaWithTS(null);     // Catch: Throwable -> L20
        JSON.putLong(r9, "latency", r8 - r3);     // Catch: Throwable -> L20
        appEventLogger.monitorMetric("init_end", r9, null);     // Catch: Throwable -> L20
        return;
    L29:
        return;
    }

    @Deprecated
    public static void trackEvent(String r3, String r4) {
        TTAppEventLogger r5 = appEventLogger;
        if (r5 != null) goto L5;
        return;
    L5:
        r5.track(r3, null, r4);
    }

    public static void trackGooglePlayPurchase(TTPurchaseInfo r3) {
        trackGooglePlayPurchase(Collections.singletonList(r3));
    }

    public static void trackTTEvent(EventName r3) {
        TTAppEventLogger r4 = appEventLogger;
        if (r4 != null) goto L5;
        return;
    L5:
        r4.track(r3.toString(), null);
    }

    @Deprecated
    public static void trackEvent(String r3, @Nullable JSONObject r4) {
        TTAppEventLogger r5 = appEventLogger;
        if (r5 != null) goto L5;
        return;
    L5:
        r5.track(r3, r4, "");
    }

    public static void trackTTEvent(EventName r3, String r4) {
        TTAppEventLogger r5 = appEventLogger;
        if (r5 != null) goto L5;
        return;
    L5:
        r5.track(r3.toString(), null, r4);
    }

    @Deprecated
    public static void trackEvent(String r3, @Nullable JSONObject r4, String r5) {
        TTAppEventLogger r6 = appEventLogger;
        if (r6 != null) goto L5;
        return;
    L5:
        r6.track(r3, r4, r5);
    }
}
