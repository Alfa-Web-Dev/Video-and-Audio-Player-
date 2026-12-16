package androidx.webkit.internal;

import android.annotation.SuppressLint;
import android.content.Context;
import androidx.annotation.RestrictTo;
import androidx.annotation.VisibleForTesting;
import androidx.webkit.Profile;
import androidx.webkit.WebViewCompat;
import androidx.webkit.WebViewFeature;
import java.util.Collection;
import java.util.HashSet;
import java.util.Iterator;

/* JADX INFO: loaded from: classes2.dex */
@SuppressLint({"UnsafeOptInUsageError"})
public class WebViewFeatureInternal {
    public static final ApiFeature.NoFramework ADD_QUIC_HINTS_V1 = null;
    public static final ApiFeature.T ALGORITHMIC_DARKENING = null;

    @Deprecated
    public static final ApiFeature.NoFrameworkInternal ASYNC_WEBVIEW_STARTUP = null;
    public static final ApiFeature.NoFrameworkInternal ASYNC_WEBVIEW_STARTUP_ASYNC_STARTUP_LOCATIONS = null;
    public static final ApiFeature.NoFrameworkInternal ASYNC_WEBVIEW_STARTUP_V2 = null;
    public static final ApiFeature.NoFramework ATTRIBUTION_REGISTRATION_BEHAVIOR = null;
    public static final ApiFeature.NoFramework BACK_FORWARD_CACHE = null;
    public static final ApiFeature.NoFramework BACK_FORWARD_CACHE_SETTINGS = null;
    public static final ApiFeature.NoFramework BACK_FORWARD_CACHE_SETTINGS_EXPERIMENTAL_V3 = null;
    public static final ApiFeature.NoFramework BACK_FORWARD_CACHE_SETTINGS_EXPERIMENTAL_V4 = null;
    public static final ApiFeature.NoFramework COOKIE_INTERCEPT = null;
    public static final ApiFeature.M CREATE_WEB_MESSAGE_CHANNEL = null;

    @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP})
    public static final ApiFeature.NoFramework CUSTOM_REQUEST_HEADERS = null;
    public static final ApiFeature.NoFramework DEFAULT_TRAFFICSTATS_TAGGING = null;
    public static final ApiFeature.NoFramework DELETE_BROWSING_DATA = null;
    public static final ApiFeature.N DISABLED_ACTION_MODE_MENU_ITEMS = null;
    public static final ApiFeature.NoFramework DOCUMENT_START_SCRIPT = null;
    public static final ApiFeature.NoFramework DOWNLOAD_FAVICONS_ENABLED = null;
    public static final ApiFeature.NoFramework ENQUEUE_PRECONNECT = null;
    public static final ApiFeature.NoFramework ENTERPRISE_AUTHENTICATION_APP_LINK_POLICY = null;
    public static final ApiFeature.Q FORCE_DARK = null;
    public static final ApiFeature.NoFramework FORCE_DARK_STRATEGY = null;
    public static final ApiFeature.NoFramework GET_COOKIE_INFO = null;
    public static final ApiFeature.NoFramework GET_VARIATIONS_HEADER = null;
    public static final ApiFeature.O GET_WEB_CHROME_CLIENT = null;
    public static final ApiFeature.O GET_WEB_VIEW_CLIENT = null;
    public static final ApiFeature.Q GET_WEB_VIEW_RENDERER = null;
    public static final ApiFeature.NoFramework HTTP_CACHE_MANAGER = null;
    public static final ApiFeature.NoFramework HYPERLINK_CONTEXT_MENU_ITEMS = null;
    public static final ApiFeature.NoFramework JS_INJECTION_IN_FRAME_AND_WORLD = null;
    public static final ApiFeature.NoFramework MULTI_PROCESS = null;
    public static final ApiFeature.NoFramework MULTI_PROFILE = null;

    @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP})
    public static final ApiFeature.NoFramework MUTE_AUDIO = null;
    public static final ApiFeature.NoFramework NAVIGATION_GET_WEB_RESOURCE_ERROR = null;
    public static final ApiFeature.NoFramework NAVIGATION_LISTENER = null;
    public static final ApiFeature.M OFF_SCREEN_PRERASTER = null;
    public static final ApiFeature.NoFramework PAYMENT_REQUEST = null;
    public static final ApiFeature.M POST_WEB_MESSAGE = null;
    public static final ApiFeature.NoFramework PRECONNECT = null;
    public static final ApiFeature.NoFramework PREFETCH_CACHE = null;
    public static final ApiFeature.NoFrameworkInternal PREFETCH_WITH_CALLBACK_RESULT = null;
    public static final ApiFeature.NoFramework PRERENDER_WITH_URL = null;
    public static final ApiFeature.NoFramework PROFILE_URL_PREFETCH = null;
    public static final ApiFeature.NoFramework PROVIDER_WEAKLY_REF_WEBVIEW = null;
    public static final ApiFeature.NoFramework PROXY_OVERRIDE = null;
    public static final ApiFeature.NoFramework PROXY_OVERRIDE_REVERSE_BYPASS = null;
    public static final ApiFeature.M RECEIVE_HTTP_ERROR = null;
    public static final ApiFeature.M RECEIVE_WEB_RESOURCE_ERROR = null;

    @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP})
    @Deprecated(forRemoval = true)
    public static final ApiFeature.NoFramework REQUESTED_WITH_HEADER_ALLOW_LIST = null;

    @Deprecated
    public static final ApiFeature.O_MR1 SAFE_BROWSING_ALLOWLIST_DEPRECATED_TO_DEPRECATED = null;

    @Deprecated
    public static final ApiFeature.O_MR1 SAFE_BROWSING_ALLOWLIST_DEPRECATED_TO_PREFERRED = null;
    public static final ApiFeature.O_MR1 SAFE_BROWSING_ALLOWLIST_PREFERRED_TO_DEPRECATED = null;
    public static final ApiFeature.O_MR1 SAFE_BROWSING_ALLOWLIST_PREFERRED_TO_PREFERRED = null;
    public static final ApiFeature.O SAFE_BROWSING_ENABLE = null;
    public static final ApiFeature.O_MR1 SAFE_BROWSING_HIT = null;
    public static final ApiFeature.O_MR1 SAFE_BROWSING_PRIVACY_POLICY_URL = null;
    public static final ApiFeature.O_MR1 SAFE_BROWSING_RESPONSE_BACK_TO_SAFETY = null;
    public static final ApiFeature.O_MR1 SAFE_BROWSING_RESPONSE_PROCEED = null;
    public static final ApiFeature.O_MR1 SAFE_BROWSING_RESPONSE_SHOW_INTERSTITIAL = null;
    public static final ApiFeature.NoFramework SAVE_STATE = null;
    public static final ApiFeature.N SERVICE_WORKER_BASIC_USAGE = null;
    public static final ApiFeature.N SERVICE_WORKER_BLOCK_NETWORK_LOADS = null;
    public static final ApiFeature.N SERVICE_WORKER_CACHE_MODE = null;
    public static final ApiFeature.N SERVICE_WORKER_CONTENT_ACCESS = null;
    public static final ApiFeature.N SERVICE_WORKER_FILE_ACCESS = null;
    public static final ApiFeature.N SERVICE_WORKER_SHOULD_INTERCEPT_REQUEST = null;
    public static final ApiFeature.NoFramework SET_MAX_PRERENDERS = null;
    public static final ApiFeature.N SHOULD_OVERRIDE_WITH_REDIRECTS = null;
    public static final ApiFeature.NoFramework SPECULATIVE_LOADING = null;
    public static final ApiFeature.NoFramework SPECULATIVE_LOADING_CONFIG = null;
    public static final StartupApiFeature.NoFramework STARTUP_FEATURE_CONFIGURE_PARTITIONED_COOKIES = null;
    public static final StartupApiFeature.P STARTUP_FEATURE_SET_DATA_DIRECTORY_SUFFIX = null;
    public static final StartupApiFeature.NoFramework STARTUP_FEATURE_SET_DIRECTORY_BASE_PATH = null;
    public static final StartupApiFeature.NoFramework STARTUP_FEATURE_SET_PROFILES_TO_LOAD = null;

    @WebViewCompat.ExperimentalAsyncStartUp
    @Deprecated
    public static final StartupApiFeature.NoFramework STARTUP_FEATURE_SET_UI_THREAD_STARTUP_MODE = null;

    @WebViewCompat.ExperimentalAsyncStartUp
    public static final StartupApiFeature.NoFramework STARTUP_FEATURE_SET_UI_THREAD_STARTUP_MODE_V2 = null;
    public static final ApiFeature.O_MR1 START_SAFE_BROWSING = null;
    public static final ApiFeature.P TRACING_CONTROLLER_BASIC_USAGE = null;
    public static final ApiFeature.NoFramework USER_AGENT_METADATA = null;
    public static final ApiFeature.NoFramework USER_AGENT_METADATA_FORM_FACTORS = null;
    public static final ApiFeature.M VISUAL_STATE_CALLBACK = null;

    @Profile.ExperimentalWarmUpRendererProcess
    public static final ApiFeature.NoFramework WARM_UP_RENDERER_PROCESS = null;

    @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP})
    public static final ApiFeature.NoFramework WEBVIEW_BUILDER_V1 = null;

    @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP})
    public static final ApiFeature.NoFramework WEBVIEW_BUILDER_V2 = null;
    public static final ApiFeature.NoFramework WEBVIEW_MEDIA_INTEGRITY_API_STATUS = null;
    public static final ApiFeature.NoFramework WEBVIEW_NAVIGATE_V1 = null;
    public static final ApiFeature.NoFramework WEB_AUTHENTICATION = null;
    public static final ApiFeature.NoFramework WEB_MESSAGE_ARRAY_BUFFER = null;
    public static final ApiFeature.M WEB_MESSAGE_CALLBACK_ON_MESSAGE = null;
    public static final ApiFeature.NoFramework WEB_MESSAGE_LISTENER = null;
    public static final ApiFeature.M WEB_MESSAGE_PORT_CLOSE = null;
    public static final ApiFeature.M WEB_MESSAGE_PORT_POST_MESSAGE = null;
    public static final ApiFeature.M WEB_MESSAGE_PORT_SET_MESSAGE_CALLBACK = null;
    public static final ApiFeature.M WEB_RESOURCE_ERROR_GET_CODE = null;
    public static final ApiFeature.M WEB_RESOURCE_ERROR_GET_DESCRIPTION = null;
    public static final ApiFeature.N WEB_RESOURCE_REQUEST_IS_REDIRECT = null;
    public static final ApiFeature.Q WEB_VIEW_RENDERER_CLIENT_BASIC_USAGE = null;
    public static final ApiFeature.Q WEB_VIEW_RENDERER_TERMINATE = null;

    static {
        VISUAL_STATE_CALLBACK = new ApiFeature.M(WebViewFeature.VISUAL_STATE_CALLBACK, WebViewFeature.VISUAL_STATE_CALLBACK);
        OFF_SCREEN_PRERASTER = new ApiFeature.M(WebViewFeature.OFF_SCREEN_PRERASTER, WebViewFeature.OFF_SCREEN_PRERASTER);
        SAFE_BROWSING_ENABLE = new ApiFeature.O(WebViewFeature.SAFE_BROWSING_ENABLE, WebViewFeature.SAFE_BROWSING_ENABLE);
        DISABLED_ACTION_MODE_MENU_ITEMS = new ApiFeature.N(WebViewFeature.DISABLED_ACTION_MODE_MENU_ITEMS, WebViewFeature.DISABLED_ACTION_MODE_MENU_ITEMS);
        START_SAFE_BROWSING = new ApiFeature.O_MR1(WebViewFeature.START_SAFE_BROWSING, WebViewFeature.START_SAFE_BROWSING);
        SAFE_BROWSING_ALLOWLIST_DEPRECATED_TO_DEPRECATED = new ApiFeature.O_MR1(WebViewFeature.SAFE_BROWSING_WHITELIST, WebViewFeature.SAFE_BROWSING_WHITELIST);
        SAFE_BROWSING_ALLOWLIST_DEPRECATED_TO_PREFERRED = new ApiFeature.O_MR1(WebViewFeature.SAFE_BROWSING_WHITELIST, WebViewFeature.SAFE_BROWSING_ALLOWLIST);
        SAFE_BROWSING_ALLOWLIST_PREFERRED_TO_DEPRECATED = new ApiFeature.O_MR1(WebViewFeature.SAFE_BROWSING_ALLOWLIST, WebViewFeature.SAFE_BROWSING_WHITELIST);
        SAFE_BROWSING_ALLOWLIST_PREFERRED_TO_PREFERRED = new ApiFeature.O_MR1(WebViewFeature.SAFE_BROWSING_ALLOWLIST, WebViewFeature.SAFE_BROWSING_ALLOWLIST);
        SAFE_BROWSING_PRIVACY_POLICY_URL = new ApiFeature.O_MR1(WebViewFeature.SAFE_BROWSING_PRIVACY_POLICY_URL, WebViewFeature.SAFE_BROWSING_PRIVACY_POLICY_URL);
        SERVICE_WORKER_BASIC_USAGE = new ApiFeature.N(WebViewFeature.SERVICE_WORKER_BASIC_USAGE, WebViewFeature.SERVICE_WORKER_BASIC_USAGE);
        SERVICE_WORKER_CACHE_MODE = new ApiFeature.N(WebViewFeature.SERVICE_WORKER_CACHE_MODE, WebViewFeature.SERVICE_WORKER_CACHE_MODE);
        SERVICE_WORKER_CONTENT_ACCESS = new ApiFeature.N(WebViewFeature.SERVICE_WORKER_CONTENT_ACCESS, WebViewFeature.SERVICE_WORKER_CONTENT_ACCESS);
        SERVICE_WORKER_FILE_ACCESS = new ApiFeature.N(WebViewFeature.SERVICE_WORKER_FILE_ACCESS, WebViewFeature.SERVICE_WORKER_FILE_ACCESS);
        SERVICE_WORKER_BLOCK_NETWORK_LOADS = new ApiFeature.N(WebViewFeature.SERVICE_WORKER_BLOCK_NETWORK_LOADS, WebViewFeature.SERVICE_WORKER_BLOCK_NETWORK_LOADS);
        SERVICE_WORKER_SHOULD_INTERCEPT_REQUEST = new ApiFeature.N(WebViewFeature.SERVICE_WORKER_SHOULD_INTERCEPT_REQUEST, WebViewFeature.SERVICE_WORKER_SHOULD_INTERCEPT_REQUEST);
        RECEIVE_WEB_RESOURCE_ERROR = new ApiFeature.M(WebViewFeature.RECEIVE_WEB_RESOURCE_ERROR, WebViewFeature.RECEIVE_WEB_RESOURCE_ERROR);
        RECEIVE_HTTP_ERROR = new ApiFeature.M(WebViewFeature.RECEIVE_HTTP_ERROR, WebViewFeature.RECEIVE_HTTP_ERROR);
        SHOULD_OVERRIDE_WITH_REDIRECTS = new ApiFeature.N(WebViewFeature.SHOULD_OVERRIDE_WITH_REDIRECTS, WebViewFeature.SHOULD_OVERRIDE_WITH_REDIRECTS);
        SAFE_BROWSING_HIT = new ApiFeature.O_MR1(WebViewFeature.SAFE_BROWSING_HIT, WebViewFeature.SAFE_BROWSING_HIT);
        WEB_RESOURCE_REQUEST_IS_REDIRECT = new ApiFeature.N(WebViewFeature.WEB_RESOURCE_REQUEST_IS_REDIRECT, WebViewFeature.WEB_RESOURCE_REQUEST_IS_REDIRECT);
        WEB_RESOURCE_ERROR_GET_DESCRIPTION = new ApiFeature.M(WebViewFeature.WEB_RESOURCE_ERROR_GET_DESCRIPTION, WebViewFeature.WEB_RESOURCE_ERROR_GET_DESCRIPTION);
        WEB_RESOURCE_ERROR_GET_CODE = new ApiFeature.M(WebViewFeature.WEB_RESOURCE_ERROR_GET_CODE, WebViewFeature.WEB_RESOURCE_ERROR_GET_CODE);
        SAFE_BROWSING_RESPONSE_BACK_TO_SAFETY = new ApiFeature.O_MR1(WebViewFeature.SAFE_BROWSING_RESPONSE_BACK_TO_SAFETY, WebViewFeature.SAFE_BROWSING_RESPONSE_BACK_TO_SAFETY);
        SAFE_BROWSING_RESPONSE_PROCEED = new ApiFeature.O_MR1(WebViewFeature.SAFE_BROWSING_RESPONSE_PROCEED, WebViewFeature.SAFE_BROWSING_RESPONSE_PROCEED);
        SAFE_BROWSING_RESPONSE_SHOW_INTERSTITIAL = new ApiFeature.O_MR1(WebViewFeature.SAFE_BROWSING_RESPONSE_SHOW_INTERSTITIAL, WebViewFeature.SAFE_BROWSING_RESPONSE_SHOW_INTERSTITIAL);
        WEB_MESSAGE_PORT_POST_MESSAGE = new ApiFeature.M(WebViewFeature.WEB_MESSAGE_PORT_POST_MESSAGE, WebViewFeature.WEB_MESSAGE_PORT_POST_MESSAGE);
        WEB_MESSAGE_PORT_CLOSE = new ApiFeature.M(WebViewFeature.WEB_MESSAGE_PORT_CLOSE, WebViewFeature.WEB_MESSAGE_PORT_CLOSE);
        WEB_MESSAGE_ARRAY_BUFFER = new ApiFeature.NoFramework(WebViewFeature.WEB_MESSAGE_ARRAY_BUFFER, WebViewFeature.WEB_MESSAGE_ARRAY_BUFFER);
        WEB_MESSAGE_PORT_SET_MESSAGE_CALLBACK = new ApiFeature.M(WebViewFeature.WEB_MESSAGE_PORT_SET_MESSAGE_CALLBACK, WebViewFeature.WEB_MESSAGE_PORT_SET_MESSAGE_CALLBACK);
        CREATE_WEB_MESSAGE_CHANNEL = new ApiFeature.M(WebViewFeature.CREATE_WEB_MESSAGE_CHANNEL, WebViewFeature.CREATE_WEB_MESSAGE_CHANNEL);
        POST_WEB_MESSAGE = new ApiFeature.M(WebViewFeature.POST_WEB_MESSAGE, WebViewFeature.POST_WEB_MESSAGE);
        WEB_MESSAGE_CALLBACK_ON_MESSAGE = new ApiFeature.M(WebViewFeature.WEB_MESSAGE_CALLBACK_ON_MESSAGE, WebViewFeature.WEB_MESSAGE_CALLBACK_ON_MESSAGE);
        GET_WEB_VIEW_CLIENT = new ApiFeature.O(WebViewFeature.GET_WEB_VIEW_CLIENT, WebViewFeature.GET_WEB_VIEW_CLIENT);
        GET_WEB_CHROME_CLIENT = new ApiFeature.O(WebViewFeature.GET_WEB_CHROME_CLIENT, WebViewFeature.GET_WEB_CHROME_CLIENT);
        GET_WEB_VIEW_RENDERER = new ApiFeature.Q(WebViewFeature.GET_WEB_VIEW_RENDERER, WebViewFeature.GET_WEB_VIEW_RENDERER);
        WEB_VIEW_RENDERER_TERMINATE = new ApiFeature.Q(WebViewFeature.WEB_VIEW_RENDERER_TERMINATE, WebViewFeature.WEB_VIEW_RENDERER_TERMINATE);
        TRACING_CONTROLLER_BASIC_USAGE = new ApiFeature.P(WebViewFeature.TRACING_CONTROLLER_BASIC_USAGE, WebViewFeature.TRACING_CONTROLLER_BASIC_USAGE);
        STARTUP_FEATURE_SET_DATA_DIRECTORY_SUFFIX = new StartupApiFeature.P("STARTUP_FEATURE_SET_DATA_DIRECTORY_SUFFIX", "STARTUP_FEATURE_SET_DATA_DIRECTORY_SUFFIX");
        STARTUP_FEATURE_SET_DIRECTORY_BASE_PATH = new StartupApiFeature.NoFramework(WebViewFeature.STARTUP_FEATURE_SET_DIRECTORY_BASE_PATHS, StartupFeatures.STARTUP_FEATURE_SET_DIRECTORY_BASE_PATH);
        STARTUP_FEATURE_CONFIGURE_PARTITIONED_COOKIES = new StartupApiFeature.NoFramework("STARTUP_FEATURE_CONFIGURE_PARTITIONED_COOKIES", "STARTUP_FEATURE_CONFIGURE_PARTITIONED_COOKIES");
        WEB_VIEW_RENDERER_CLIENT_BASIC_USAGE = new ApiFeature.Q(WebViewFeature.WEB_VIEW_RENDERER_CLIENT_BASIC_USAGE, WebViewFeature.WEB_VIEW_RENDERER_CLIENT_BASIC_USAGE);
        final String r3 = WebViewFeature.ALGORITHMIC_DARKENING;
        final String r4 = WebViewFeature.ALGORITHMIC_DARKENING;
        ALGORITHMIC_DARKENING = new AnonymousClass1(r3, r4);
        PROXY_OVERRIDE = new ApiFeature.NoFramework(WebViewFeature.PROXY_OVERRIDE, "PROXY_OVERRIDE:3");
        MULTI_PROCESS = new ApiFeature.NoFramework(WebViewFeature.MULTI_PROCESS, "MULTI_PROCESS_QUERY");
        FORCE_DARK = new ApiFeature.Q(WebViewFeature.FORCE_DARK, WebViewFeature.FORCE_DARK);
        FORCE_DARK_STRATEGY = new ApiFeature.NoFramework(WebViewFeature.FORCE_DARK_STRATEGY, "FORCE_DARK_BEHAVIOR");
        WEB_MESSAGE_LISTENER = new ApiFeature.NoFramework(WebViewFeature.WEB_MESSAGE_LISTENER, WebViewFeature.WEB_MESSAGE_LISTENER);
        DOCUMENT_START_SCRIPT = new ApiFeature.NoFramework(WebViewFeature.DOCUMENT_START_SCRIPT, "DOCUMENT_START_SCRIPT:1");
        PROXY_OVERRIDE_REVERSE_BYPASS = new ApiFeature.NoFramework(WebViewFeature.PROXY_OVERRIDE_REVERSE_BYPASS, WebViewFeature.PROXY_OVERRIDE_REVERSE_BYPASS);
        GET_VARIATIONS_HEADER = new ApiFeature.NoFramework(WebViewFeature.GET_VARIATIONS_HEADER, WebViewFeature.GET_VARIATIONS_HEADER);
        ENTERPRISE_AUTHENTICATION_APP_LINK_POLICY = new ApiFeature.NoFramework(WebViewFeature.ENTERPRISE_AUTHENTICATION_APP_LINK_POLICY, WebViewFeature.ENTERPRISE_AUTHENTICATION_APP_LINK_POLICY);
        GET_COOKIE_INFO = new ApiFeature.NoFramework(WebViewFeature.GET_COOKIE_INFO, WebViewFeature.GET_COOKIE_INFO);
        REQUESTED_WITH_HEADER_ALLOW_LIST = new ApiFeature.NoFramework(WebViewFeature.REQUESTED_WITH_HEADER_ALLOW_LIST, WebViewFeature.REQUESTED_WITH_HEADER_ALLOW_LIST);
        final String r5 = WebViewFeature.USER_AGENT_METADATA;
        USER_AGENT_METADATA = new ApiFeature.NoFramework(WebViewFeature.USER_AGENT_METADATA, WebViewFeature.USER_AGENT_METADATA);
        final String r6 = WebViewFeature.USER_AGENT_METADATA_FORM_FACTORS;
        USER_AGENT_METADATA_FORM_FACTORS = new AnonymousClass2(r6, r5);
        final String r7 = WebViewFeature.MULTI_PROFILE;
        final String r8 = WebViewFeature.MULTI_PROFILE;
        MULTI_PROFILE = new AnonymousClass3(r7, r8);
        ATTRIBUTION_REGISTRATION_BEHAVIOR = new ApiFeature.NoFramework(WebViewFeature.ATTRIBUTION_REGISTRATION_BEHAVIOR, "ATTRIBUTION_BEHAVIOR");
        WEBVIEW_MEDIA_INTEGRITY_API_STATUS = new ApiFeature.NoFramework(WebViewFeature.WEBVIEW_MEDIA_INTEGRITY_API_STATUS, "WEBVIEW_INTEGRITY_API_STATUS");
        MUTE_AUDIO = new ApiFeature.NoFramework(WebViewFeature.MUTE_AUDIO, WebViewFeature.MUTE_AUDIO);
        WEB_AUTHENTICATION = new ApiFeature.NoFramework(WebViewFeature.WEB_AUTHENTICATION, WebViewFeature.WEB_AUTHENTICATION);
        SPECULATIVE_LOADING = new ApiFeature.NoFramework(WebViewFeature.SPECULATIVE_LOADING, "SPECULATIVE_LOADING");
        BACK_FORWARD_CACHE = new ApiFeature.NoFramework(WebViewFeature.BACK_FORWARD_CACHE, WebViewFeature.BACK_FORWARD_CACHE);
        BACK_FORWARD_CACHE_SETTINGS = new ApiFeature.NoFramework(WebViewFeature.BACK_FORWARD_CACHE_SETTINGS, WebViewFeature.BACK_FORWARD_CACHE_SETTINGS);
        BACK_FORWARD_CACHE_SETTINGS_EXPERIMENTAL_V3 = new ApiFeature.NoFramework(WebViewFeature.BACK_FORWARD_CACHE_SETTINGS_EXPERIMENTAL_V3, "BACK_FORWARD_CACHE_SETTINGS_V3");
        BACK_FORWARD_CACHE_SETTINGS_EXPERIMENTAL_V4 = new ApiFeature.NoFramework(WebViewFeature.BACK_FORWARD_CACHE_SETTINGS_EXPERIMENTAL_V4, "BACK_FORWARD_CACHE_SETTINGS_V4");
        DELETE_BROWSING_DATA = new ApiFeature.NoFramework(WebViewFeature.DELETE_BROWSING_DATA, "WEB_STORAGE_DELETE_BROWSING_DATA");
        final String r9 = WebViewFeature.PROFILE_URL_PREFETCH;
        final String r10 = WebViewFeature.PROFILE_URL_PREFETCH;
        PROFILE_URL_PREFETCH = new AnonymousClass4(r9, r10);
        ASYNC_WEBVIEW_STARTUP_V2 = new ApiFeature.NoFrameworkInternal("ASYNC_WEBVIEW_STARTUP_V2");
        ASYNC_WEBVIEW_STARTUP = new ApiFeature.NoFrameworkInternal("ASYNC_WEBVIEW_STARTUP");
        ASYNC_WEBVIEW_STARTUP_ASYNC_STARTUP_LOCATIONS = new ApiFeature.NoFrameworkInternal("ASYNC_WEBVIEW_STARTUP_ASYNC_STARTUP_LOCATIONS");
        DEFAULT_TRAFFICSTATS_TAGGING = new ApiFeature.NoFramework(WebViewFeature.DEFAULT_TRAFFICSTATS_TAGGING, WebViewFeature.DEFAULT_TRAFFICSTATS_TAGGING);
        PRERENDER_WITH_URL = new ApiFeature.NoFramework(WebViewFeature.PRERENDER_WITH_URL, "PRERENDER_URL_V3");
        SPECULATIVE_LOADING_CONFIG = new ApiFeature.NoFramework(WebViewFeature.SPECULATIVE_LOADING_CONFIG, WebViewFeature.SPECULATIVE_LOADING_CONFIG);
        PREFETCH_CACHE = new ApiFeature.NoFramework(WebViewFeature.PREFETCH_CACHE_V1, WebViewFeature.PREFETCH_CACHE_V1);
        PREFETCH_WITH_CALLBACK_RESULT = new ApiFeature.NoFrameworkInternal("PREFETCH_WITH_CALLBACK_RESULT_V1");
        SET_MAX_PRERENDERS = new ApiFeature.NoFramework(WebViewFeature.SET_MAX_PRERENDERS_V1, WebViewFeature.SET_MAX_PRERENDERS_V1);
        SAVE_STATE = new ApiFeature.NoFramework(WebViewFeature.SAVE_STATE, WebViewFeature.SAVE_STATE);
        NAVIGATION_GET_WEB_RESOURCE_ERROR = new ApiFeature.NoFramework(WebViewFeature.NAVIGATION_GET_WEB_RESOURCE_ERROR, WebViewFeature.NAVIGATION_GET_WEB_RESOURCE_ERROR);
        NAVIGATION_LISTENER = new ApiFeature.NoFramework(WebViewFeature.NAVIGATION_LISTENER, WebViewFeature.PAGE_GET_URL);
        PROVIDER_WEAKLY_REF_WEBVIEW = new ApiFeature.NoFramework(WebViewFeature.PROVIDER_WEAKLY_REF_WEBVIEW, WebViewFeature.PROVIDER_WEAKLY_REF_WEBVIEW);
        PAYMENT_REQUEST = new ApiFeature.NoFramework(WebViewFeature.PAYMENT_REQUEST, WebViewFeature.PAYMENT_REQUEST);
        WEBVIEW_BUILDER_V1 = new ApiFeature.NoFramework(WebViewFeature.WEBVIEW_BUILDER_EXPERIMENTAL_V1, "WEBVIEW_BUILDER_V1");
        WEBVIEW_BUILDER_V2 = new ApiFeature.NoFramework(WebViewFeature.WEBVIEW_BUILDER_EXPERIMENTAL_V2, "WEBVIEW_BUILDER_V2");
        COOKIE_INTERCEPT = new ApiFeature.NoFramework(WebViewFeature.COOKIE_INTERCEPT, WebViewFeature.COOKIE_INTERCEPT);
        WARM_UP_RENDERER_PROCESS = new ApiFeature.NoFramework(WebViewFeature.WARM_UP_RENDERER_PROCESS, WebViewFeature.WARM_UP_RENDERER_PROCESS);
        CUSTOM_REQUEST_HEADERS = new ApiFeature.NoFramework(WebViewFeature.CUSTOM_REQUEST_HEADERS, WebViewFeature.CUSTOM_REQUEST_HEADERS);
        STARTUP_FEATURE_SET_PROFILES_TO_LOAD = new StartupApiFeature.NoFramework("STARTUP_FEATURE_SET_PROFILES_TO_LOAD", "STARTUP_FEATURE_SET_PROFILES_TO_LOAD");
        STARTUP_FEATURE_SET_UI_THREAD_STARTUP_MODE = new StartupApiFeature.NoFramework("STARTUP_FEATURE_SET_UI_THREAD_STARTUP_MODE", "STARTUP_FEATURE_SET_UI_THREAD_STARTUP_MODE");
        STARTUP_FEATURE_SET_UI_THREAD_STARTUP_MODE_V2 = new StartupApiFeature.NoFramework("STARTUP_FEATURE_SET_UI_THREAD_STARTUP_MODE_V2", "STARTUP_FEATURE_SET_UI_THREAD_STARTUP_MODE_V2");
        PRECONNECT = new ApiFeature.NoFramework(WebViewFeature.PRECONNECT, WebViewFeature.PRECONNECT);
        ENQUEUE_PRECONNECT = new ApiFeature.NoFramework(WebViewFeature.ENQUEUE_PRECONNECT, WebViewFeature.ENQUEUE_PRECONNECT);
        ADD_QUIC_HINTS_V1 = new ApiFeature.NoFramework(WebViewFeature.ADD_QUIC_HINTS_V1, "ADD_QUIC_HINTS_V1");
        HYPERLINK_CONTEXT_MENU_ITEMS = new ApiFeature.NoFramework(WebViewFeature.HYPERLINK_CONTEXT_MENU_ITEMS, WebViewFeature.HYPERLINK_CONTEXT_MENU_ITEMS);
        JS_INJECTION_IN_FRAME_AND_WORLD = new ApiFeature.NoFramework(WebViewFeature.JS_INJECTION_IN_FRAME_AND_WORLD, WebViewFeature.JS_INJECTION_IN_FRAME_AND_WORLD);
        WEBVIEW_NAVIGATE_V1 = new ApiFeature.NoFramework(WebViewFeature.WEBVIEW_NAVIGATE_EXPERIMENTAL_V1, "WEBVIEW_NAVIGATE_V1");
        DOWNLOAD_FAVICONS_ENABLED = new ApiFeature.NoFramework(WebViewFeature.DOWNLOAD_FAVICONS_ENABLED, WebViewFeature.DOWNLOAD_FAVICONS_ENABLED);
        HTTP_CACHE_MANAGER = new ApiFeature.NoFramework(WebViewFeature.HTTP_CACHE_MANAGER, WebViewFeature.HTTP_CACHE_MANAGER);
    }

    private WebViewFeatureInternal() {
    }

    public static UnsupportedOperationException getUnsupportedOperationException() {
        return new UnsupportedOperationException("This method is not supported by the current version of the framework and the current WebView APK");
    }

    public static boolean isStartupFeatureSupported(String r3, Context r4) {
        return isStartupFeatureSupported(r3, StartupApiFeature.values(), r4);
    }

    public static boolean isSupported(String r3) {
        return isSupported(r3, ApiFeature.values());
    }

    @VisibleForTesting
    public static boolean isStartupFeatureSupported(String r3, Collection<StartupApiFeature> r4, Context r5) {
        HashSet r6 = new HashSet();
        Iterator<StartupApiFeature> r7 = r4.iterator();
    L4:
        if (r7.hasNext() == false) goto L9;
        StartupApiFeature r8 = r7.next();
        if (r8.getPublicFeatureName().equals(r3) == false) goto L4;
        r6.add(r8);
        goto L4
    L9:
        if (r6.isEmpty() == true) goto L20;
        Iterator r9 = r6.iterator();
    L12:
        if (r9.hasNext() == false) goto L17;
        if (((StartupApiFeature) r9.next()).isSupported(r5) == false) goto L12;
        return true;
    L17:
        return false;
    L20:
        throw new RuntimeException("Unknown feature " + r3);
    }

    @VisibleForTesting
    public static <T extends ConditionallySupportedFeature> boolean isSupported(String r3, Collection<T> r4) {
        HashSet r5 = new HashSet();
        Iterator<T> r6 = r4.iterator();
    L4:
        if (r6.hasNext() == false) goto L9;
        T r7 = r6.next();
        if (r7.getPublicFeatureName().equals(r3) == false) goto L4;
        r5.add(r7);
        goto L4
    L9:
        if (r5.isEmpty() == true) goto L20;
        Iterator r8 = r5.iterator();
    L12:
        if (r8.hasNext() == false) goto L17;
        if (((ConditionallySupportedFeature) r8.next()).isSupported() == false) goto L12;
        return true;
    L17:
        return false;
    L20:
        throw new RuntimeException("Unknown feature " + r3);
    }
}
