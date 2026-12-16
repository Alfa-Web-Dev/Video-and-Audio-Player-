package com.unity3d.services.core.properties;

import android.content.Context;
import android.content.pm.PackageManager;
import android.os.Bundle;
import android.util.Base64;
import androidx.annotation.NonNull;
import com.tiktok.util.UrlConst;
import com.unity3d.ads.IUnityAdsInitializationListener;
import com.unity3d.ads.InitializationListener;
import com.unity3d.ads.UnityAds;
import com.unity3d.ads.UnityAdsError;
import com.unity3d.ads.core.data.model.exception.InitializationException;
import com.unity3d.ads.core.log.LogLevelInternal;
import com.unity3d.ads.core.log.Logger;
import com.unity3d.services.core.cache.CacheDirectory;
import com.unity3d.services.core.device.Device;
import com.unity3d.services.core.log.DeviceLog;
import com.unity3d.services.core.misc.Utilities;
import gatewayprotocol.v1.ErrorOuterClass;
import java.io.File;
import java.net.MalformedURLException;
import java.net.URISyntaxException;
import java.net.URL;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.Objects;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: loaded from: classes6.dex */
public class SdkProperties {
    private static final String CACHE_DIR_NAME = "UnityAdsCache";
    private static final String CHINA_CONFIG_HOSTNAME = "dW5pdHlhZHMudW5pdHljaGluYS5jbg==";
    private static final String CHINA_ISO_ALPHA_2_CODE = "CN";
    private static final String CHINA_ISO_ALPHA_3_CODE = "CHN";
    private static final String CONFIG_VERSION_METADATA_KEY = "com.unity3d.ads.configversion";
    private static final String DEFAULT_CONFIG_HOSTNAME = "unityads.unity3d.com";
    private static final String DEFAULT_CONFIG_VERSION = "configv2";
    private static final String LOCAL_CACHE_FILE_PREFIX = "UnityAdsCache-";
    private static final String LOCAL_STORAGE_FILE_PREFIX = "UnityAdsStorage-";
    private static final String WEBVIEW_CACHE_DIR_NAME = "UnityAdsWebViewCache";
    private static long _appInitializationTimeEpochMs;
    private static CacheDirectory _cacheDirectory;
    private static String _configUrl;
    private static final AtomicReference<InitializationState> _currentInitializationState = null;
    private static boolean _debugMode;
    private static final LinkedHashSet<InitializationListener> _initializationListeners = null;
    private static long _initializationTime;
    private static long _initializationTimeEpochMs;
    private static volatile boolean _initialized;
    private static final LinkedHashSet<IUnityAdsInitializationListener> _legacyInitializationListeners = null;
    private static boolean _previousTestMode;
    private static boolean _reinitialized;
    private static boolean _testMode;
    private static CacheDirectory _webviewCacheDirectory;

    public static final enum InitializationState extends Enum<InitializationState> {
        private static final /* synthetic */ InitializationState[] $VALUES = null;
        public static final InitializationState INITIALIZED_FAILED = null;
        public static final InitializationState INITIALIZED_SUCCESSFULLY = null;
        public static final InitializationState INITIALIZING = null;
        public static final InitializationState NOT_INITIALIZED = null;

        private static /* synthetic */ InitializationState[] $values() {
            return new InitializationState[]{NOT_INITIALIZED, INITIALIZING, INITIALIZED_SUCCESSFULLY, INITIALIZED_FAILED};
        }

        static {
            NOT_INITIALIZED = new InitializationState("NOT_INITIALIZED", 0);
            INITIALIZING = new InitializationState("INITIALIZING", 1);
            INITIALIZED_SUCCESSFULLY = new InitializationState("INITIALIZED_SUCCESSFULLY", 2);
            INITIALIZED_FAILED = new InitializationState("INITIALIZED_FAILED", 3);
            $VALUES = $values();
        }

        private InitializationState(String r3, int r4) {
            super(r3, r4);
        }

        public static InitializationState valueOf(String r3) {
            return (InitializationState) Enum.valueOf(InitializationState.class, r3);
        }

        public static InitializationState[] values() {
            return (InitializationState[]) $VALUES.clone();
        }
    }

    static {
        _legacyInitializationListeners = new LinkedHashSet();
        _initializationListeners = new LinkedHashSet();
        _initialized = false;
        _reinitialized = false;
        _testMode = false;
        _previousTestMode = false;
        _debugMode = false;
        _currentInitializationState = new AtomicReference(InitializationState.NOT_INITIALIZED);
    }

    public SdkProperties() {
    }

    public static /* synthetic */ void a(IUnityAdsInitializationListener r3, UnityAds.UnityAdsInitializationError r4, String r5) {
        r3.onInitializationFailed(r4, r5);
    }

    public static void addInitializationListener(IUnityAdsInitializationListener r3) {
        if (r3 != null) goto L4;
        return;
    L4:
        LinkedHashSet<IUnityAdsInitializationListener> r4 = _legacyInitializationListeners;
        monitor-enter(r4);
        r4.add(r3);     // Catch: Throwable -> L9
        monitor-exit(r4);     // Catch: Throwable -> L9
        return;
    L9:
        th = move-exception;
        throw th;
    }

    public static /* synthetic */ void b(IUnityAdsInitializationListener r3, String r4) {
        r3.onInitializationFailed(UnityAds.UnityAdsInitializationError.INTERNAL_ERROR, r4);
    }

    public static /* synthetic */ void c(InitializationListener r3, String r4) {
        r3.onInitializationComplete(new UnityAdsError(ErrorOuterClass.PublicErrorCode.PUBLIC_ERROR_CODE_UNSPECIFIED.getNumber(), r4));
    }

    public static /* synthetic */ void d(InitializationListener r3, int r4, String r5) {
        r3.onInitializationComplete(new UnityAdsError(r4, r5));
    }

    public static /* synthetic */ void e(InitializationListener r3) {
        r3.onInitializationComplete(null);
    }

    public static long getAppInitializationTimeSinceEpoch() {
        return _appInitializationTimeEpochMs;
    }

    public static File getCacheDirectory() {
        return getCacheDirectory(ClientProperties.getApplicationContext());
    }

    public static String getCacheDirectoryName() {
        return "UnityAdsCache";
    }

    public static CacheDirectory getCacheDirectoryObject() {
        return _cacheDirectory;
    }

    public static String getCacheFilePrefix() {
        return LOCAL_CACHE_FILE_PREFIX;
    }

    public static String getConfigUrl() {
        if (_configUrl != null) goto L6;
        _configUrl = getDefaultConfigUrl("release");
    L6:
        return _configUrl;
    }

    public static String getConfigVersion(Context r3) {
        if (r3 != null) goto L10;
    L9:
        return DEFAULT_CONFIG_VERSION;
    L10:
        Bundle r4 = r3.getPackageManager().getApplicationInfo(r3.getPackageName(), 128).metaData;     // Catch: PackageManager.NameNotFoundException -> L8
        if (r4 == null) goto L9;
        return r4.getString(CONFIG_VERSION_METADATA_KEY, DEFAULT_CONFIG_VERSION);
    L8:
        DeviceLog.warning("Failed to retrieve application info for current package");
        goto L9
    }

    public static InitializationState getCurrentInitializationState() {
        return _currentInitializationState.get();
    }

    public static boolean getDebugMode() {
        return _debugMode;
    }

    public static String getDefaultConfigUrl(String r3) {
        if (isChinaLocale(Device.getNetworkCountryISO()) == false) goto L5;
        String r4 = new String(Base64.decode(CHINA_CONFIG_HOSTNAME, 0));
    L7:
        return UrlConst.HTTPS + getConfigVersion(ClientProperties.getApplicationContext()) + '.' + r4 + "/webview/" + getWebViewBranch() + "/" + r3 + "/config.json";
    L5:
        r4 = DEFAULT_CONFIG_HOSTNAME;
        goto L7
    }

    public static long getInitializationTime() {
        return _initializationTime;
    }

    public static long getInitializationTimeEpoch() {
        return _initializationTimeEpochMs;
    }

    public static IUnityAdsInitializationListener[] getLegacyInitializationListeners() {
        LinkedHashSet<IUnityAdsInitializationListener> r3 = _legacyInitializationListeners;
        monitor-enter(r3);
        IUnityAdsInitializationListener[] r4 = new IUnityAdsInitializationListener[r3.size()];     // Catch: Throwable -> L7
        r3.toArray(r4);     // Catch: Throwable -> L7
        monitor-exit(r3);     // Catch: Throwable -> L7
        return r4;
    L7:
        th = move-exception;
        throw th;
    }

    public static String getLocalConfigurationFilepath() {
        if (getWebViewCacheDirectory() != null) goto L7;
        return "";
    L7:
        return getWebViewCacheDirectory().getAbsolutePath() + "/UnityAdsWebViewConfiguration.json";
    }

    public static String getLocalStorageFilePrefix() {
        return LOCAL_STORAGE_FILE_PREFIX;
    }

    public static String getLocalWebViewFile() {
        if (getWebViewCacheDirectory() != null) goto L7;
        return "";
    L7:
        return getWebViewCacheDirectory().getAbsolutePath() + "/UnityAdsWebApp.html";
    }

    public static boolean getPreviousTestMode() {
        return _previousTestMode;
    }

    public static int getVersionCode() {
        return 42001;
    }

    public static String getVersionName() {
        return "4.20.1";
    }

    private static String getWebViewBranch() {
        return getVersionName();
    }

    public static File getWebViewCacheDirectory() {
        return getWebViewCacheDirectory(ClientProperties.getApplicationContext());
    }

    public static boolean isChinaLocale(String r3) {
        if (r3.equalsIgnoreCase(CHINA_ISO_ALPHA_2_CODE) == false) goto L5;
        return true;
    L5:
        if (r3.equalsIgnoreCase(CHINA_ISO_ALPHA_3_CODE) == true) goto L11;
        return false;
    L11:
        return true;
    }

    public static boolean isInitialized() {
        return _initialized;
    }

    public static boolean isReinitialized() {
        return _reinitialized;
    }

    public static boolean isTestMode() {
        return _testMode;
    }

    public static void notifyInitializationComplete() {
        LinkedHashSet<IUnityAdsInitializationListener> r3 = _legacyInitializationListeners;
        monitor-enter(r3);
        LinkedHashSet<InitializationListener> r4 = _initializationListeners;     // Catch: Throwable -> L19
        monitor-enter(r4);     // Catch: Throwable -> L19
        setInitializeState(InitializationState.INITIALIZED_SUCCESSFULLY);     // Catch: Throwable -> L10
        LinkedHashSet r5 = new LinkedHashSet(r3);     // Catch: Throwable -> L10
        r3.clear();     // Catch: Throwable -> L10
        LinkedHashSet r6 = new LinkedHashSet(r4);     // Catch: Throwable -> L10
        r4.clear();     // Catch: Throwable -> L10
        Iterator r7 = r5.iterator();     // Catch: Throwable -> L10
    L8:
        if (r7.hasNext() == false) goto L12;
        final IUnityAdsInitializationListener r8 = (IUnityAdsInitializationListener) r7.next();     // Catch: Throwable -> L10
        Objects.requireNonNull(r8);     // Catch: Throwable -> L10
        Utilities.wrapCustomerListener(new c(r8));     // Catch: Throwable -> L10
        goto L8
    L12:
        Iterator r9 = r6.iterator();     // Catch: Throwable -> L10
    L14:
        if (r9.hasNext() == false) goto L16;
        final InitializationListener r10 = (InitializationListener) r9.next();     // Catch: Throwable -> L10
        Utilities.wrapCustomerListener(new d(r10));     // Catch: Throwable -> L10
        goto L14
    L16:
        monitor-exit(r4);     // Catch: Throwable -> L10
        monitor-exit(r3);     // Catch: Throwable -> L19
        return;
    L10:
        th = move-exception;
        throw th;     // Catch: Throwable -> L19
    L19:
        th = move-exception;
        throw th;
    }

    public static void notifyInitializationFailed(final UnityAds.UnityAdsInitializationError r6, final String r7) {
        LinkedHashSet<IUnityAdsInitializationListener> r3 = _legacyInitializationListeners;
        monitor-enter(r3);
        LinkedHashSet<InitializationListener> r4 = _initializationListeners;     // Catch: Throwable -> L19
        monitor-enter(r4);     // Catch: Throwable -> L19
        setInitializeState(InitializationState.INITIALIZED_FAILED);     // Catch: Throwable -> L10
        LinkedHashSet r5 = new LinkedHashSet(r3);     // Catch: Throwable -> L10
        r3.clear();     // Catch: Throwable -> L10
        LinkedHashSet r8 = new LinkedHashSet(r4);     // Catch: Throwable -> L10
        r4.clear();     // Catch: Throwable -> L10
        Iterator r9 = r5.iterator();     // Catch: Throwable -> L10
    L8:
        if (r9.hasNext() == false) goto L12;
        final IUnityAdsInitializationListener r10 = (IUnityAdsInitializationListener) r9.next();     // Catch: Throwable -> L10
        Utilities.wrapCustomerListener(new a(r10, r6, r7));     // Catch: Throwable -> L10
        goto L8
    L12:
        Iterator r11 = r8.iterator();     // Catch: Throwable -> L10
    L14:
        if (r11.hasNext() == false) goto L16;
        final InitializationListener r12 = (InitializationListener) r11.next();     // Catch: Throwable -> L10
        Utilities.wrapCustomerListener(new b(r12, r7));     // Catch: Throwable -> L10
        goto L14
    L16:
        monitor-exit(r4);     // Catch: Throwable -> L10
        monitor-exit(r3);     // Catch: Throwable -> L19
        return;
    L10:
        th = move-exception;
        throw th;     // Catch: Throwable -> L19
    L19:
        th = move-exception;
        throw th;
    }

    public static void resetInitializationListeners() {
        LinkedHashSet<IUnityAdsInitializationListener> r3 = _legacyInitializationListeners;
        monitor-enter(r3);
        LinkedHashSet<InitializationListener> r4 = _initializationListeners;     // Catch: Throwable -> L10
        monitor-enter(r4);     // Catch: Throwable -> L10
        r4.clear();     // Catch: Throwable -> L12
        r3.clear();     // Catch: Throwable -> L12
        monitor-exit(r4);     // Catch: Throwable -> L12
        monitor-exit(r3);     // Catch: Throwable -> L10
        return;
    L12:
        th = move-exception;
        throw th;     // Catch: Throwable -> L10
    L10:
        th = move-exception;
        throw th;
    }

    public static void setAppInitializationTimeSinceEpoch(long r3) {
        _appInitializationTimeEpochMs = r3;
    }

    public static void setCacheDirectory(CacheDirectory r3) {
        _cacheDirectory = r3;
    }

    public static void setConfigUrl(String r3) throws URISyntaxException, MalformedURLException {
        if (r3 == null) goto L13;
        if (r3.startsWith("http://") == false) goto L6;
    L10:
        new URL(r3).toURI();
        _configUrl = r3;
        return;
    L6:
        if (r3.startsWith(UrlConst.HTTPS) == true) goto L10;
        throw new MalformedURLException();
    L13:
        throw new MalformedURLException();
    }

    public static void setDebugMode(boolean r3) {
        _debugMode = r3;
        Logger r4 = (Logger) Utilities.getService(Logger.class);
        if (r3 == false) goto L6;
        DeviceLog.setLogLevel(8);
        r4.setLogLevel(LogLevelInternal.DEBUG);
        return;
    L6:
        DeviceLog.setLogLevel(4);
        r4.setLogLevel(LogLevelInternal.INFO);
    }

    public static void setInitializationTime(long r3) {
        _initializationTime = r3;
    }

    public static void setInitializationTimeSinceEpoch(long r3) {
        _initializationTimeEpochMs = r3;
    }

    public static void setInitializeState(InitializationState r3) {
        _currentInitializationState.set(r3);
    }

    public static void setInitialized(boolean r3) {
        _initialized = r3;
    }

    public static void setReinitialized(boolean r3) {
        _reinitialized = r3;
    }

    public static void setTestMode(boolean r3) {
        _previousTestMode = _testMode;
        _testMode = r3;
    }

    public static void setWebViewCacheDirectory(CacheDirectory r3) {
        _webviewCacheDirectory = r3;
    }

    public static File getCacheDirectory(Context r3) {
        if (_cacheDirectory != null) goto L6;
        setCacheDirectory(new CacheDirectory("UnityAdsCache"));
    L6:
        return _cacheDirectory.getCacheDirectory(r3);
    }

    public static File getWebViewCacheDirectory(Context r3) {
        if (_webviewCacheDirectory != null) goto L6;
        setWebViewCacheDirectory(new CacheDirectory(WEBVIEW_CACHE_DIR_NAME, false));
    L6:
        return _webviewCacheDirectory.getCacheDirectory(r3);
    }

    public static void addInitializationListener(InitializationListener r3) {
        if (r3 != null) goto L4;
        return;
    L4:
        LinkedHashSet<InitializationListener> r4 = _initializationListeners;
        monitor-enter(r4);
        r4.add(r3);     // Catch: Throwable -> L9
        monitor-exit(r4);     // Catch: Throwable -> L9
        return;
    L9:
        th = move-exception;
        throw th;
    }

    public static void notifyInitializationFailed(@NonNull InitializationException r7) {
        LinkedHashSet<IUnityAdsInitializationListener> r3 = _legacyInitializationListeners;
        monitor-enter(r3);
        LinkedHashSet<InitializationListener> r4 = _initializationListeners;     // Catch: Throwable -> L23
        monitor-enter(r4);     // Catch: Throwable -> L23
        setInitializeState(InitializationState.INITIALIZED_FAILED);     // Catch: Throwable -> L10
        LinkedHashSet r5 = new LinkedHashSet(r3);     // Catch: Throwable -> L10
        r3.clear();     // Catch: Throwable -> L10
        LinkedHashSet r6 = new LinkedHashSet(r4);     // Catch: Throwable -> L10
        r4.clear();     // Catch: Throwable -> L10
        Iterator r8 = r5.iterator();     // Catch: Throwable -> L10
    L8:
        if (r8.hasNext() == false) goto L12;
        final IUnityAdsInitializationListener r9 = (IUnityAdsInitializationListener) r8.next();     // Catch: Throwable -> L10
        final String r10 = r7.getMessage();     // Catch: Throwable -> L10
        Utilities.wrapCustomerListener(new e(r9, r10));     // Catch: Throwable -> L10
        goto L8
    L12:
        Iterator r11 = r6.iterator();     // Catch: Throwable -> L10
    L14:
        if (r11.hasNext() == false) goto L20;
        final InitializationListener r12 = (InitializationListener) r11.next();     // Catch: Throwable -> L10
        final String r13 = r7.getMessage();     // Catch: Throwable -> L10
        if (r7.getErrorCode() == null) goto L18;
        final int r14 = r7.getErrorCode().getNumber();     // Catch: Throwable -> L10
    L19:
        Utilities.wrapCustomerListener(new f(r12, r14, r13));     // Catch: Throwable -> L10
        goto L14
    L18:
        r14 = ErrorOuterClass.PublicErrorCode.PUBLIC_ERROR_CODE_UNSPECIFIED.getNumber();     // Catch: Throwable -> L10
        goto L19
    L20:
        monitor-exit(r4);     // Catch: Throwable -> L10
        monitor-exit(r3);     // Catch: Throwable -> L23
        return;
    L10:
        th = move-exception;
        throw th;     // Catch: Throwable -> L23
    L23:
        th = move-exception;
        throw th;
    }
}
