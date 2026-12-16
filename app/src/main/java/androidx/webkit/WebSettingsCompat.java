package androidx.webkit;

import android.os.Build;
import android.util.Log;
import android.webkit.WebSettings;
import androidx.annotation.RequiresOptIn;
import androidx.annotation.RestrictTo;
import androidx.annotation.UiThread;
import androidx.webkit.internal.ApiFeature;
import androidx.webkit.internal.ApiHelperForN;
import androidx.webkit.internal.ApiHelperForO;
import androidx.webkit.internal.ApiHelperForQ;
import androidx.webkit.internal.WebSettingsAdapter;
import androidx.webkit.internal.WebSettingsNoOpAdapter;
import androidx.webkit.internal.WebViewFeatureInternal;
import androidx.webkit.internal.WebViewGlueCommunicator;
import java.lang.annotation.ElementType;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Target;
import java.util.Collections;
import java.util.Set;

/* JADX INFO: loaded from: classes2.dex */
public class WebSettingsCompat {
    public static final int ATTRIBUTION_BEHAVIOR_APP_SOURCE_AND_APP_TRIGGER = 3;
    public static final int ATTRIBUTION_BEHAVIOR_APP_SOURCE_AND_WEB_TRIGGER = 1;
    public static final int ATTRIBUTION_BEHAVIOR_DISABLED = 0;
    public static final int ATTRIBUTION_BEHAVIOR_WEB_SOURCE_AND_WEB_TRIGGER = 2;

    @Deprecated
    public static final int DARK_STRATEGY_PREFER_WEB_THEME_OVER_USER_AGENT_DARKENING = 2;

    @Deprecated
    public static final int DARK_STRATEGY_USER_AGENT_DARKENING_ONLY = 0;

    @Deprecated
    public static final int DARK_STRATEGY_WEB_THEME_DARKENING_ONLY = 1;

    @Deprecated
    public static final int FORCE_DARK_AUTO = 1;

    @Deprecated
    public static final int FORCE_DARK_OFF = 0;

    @Deprecated
    public static final int FORCE_DARK_ON = 2;

    @ExperimentalSpeculativeLoading
    public static final int SPECULATIVE_LOADING_DISABLED = 0;

    @ExperimentalSpeculativeLoading
    public static final int SPECULATIVE_LOADING_PRERENDER_ENABLED = 1;
    private static final String TAG = "WebSettingsCompat";
    public static final int WEB_AUTHENTICATION_SUPPORT_FOR_APP = 1;
    public static final int WEB_AUTHENTICATION_SUPPORT_FOR_BROWSER = 2;
    public static final int WEB_AUTHENTICATION_SUPPORT_NONE = 0;

    @Target({ElementType.METHOD, ElementType.FIELD, ElementType.TYPE})
    @RequiresOptIn(level = RequiresOptIn.Level.ERROR)
    @Retention(RetentionPolicy.CLASS)
    public @interface ExperimentalBackForwardCacheSettings {
    }

    @Target({ElementType.METHOD, ElementType.FIELD, ElementType.TYPE})
    @RequiresOptIn(level = RequiresOptIn.Level.ERROR)
    @Retention(RetentionPolicy.CLASS)
    public @interface ExperimentalSpeculativeLoading {
    }

    @Target({ElementType.PARAMETER, ElementType.METHOD})
    @Retention(RetentionPolicy.SOURCE)
    @RestrictTo({RestrictTo.Scope.LIBRARY})
    public @interface ForceDark {
    }

    @Target({ElementType.PARAMETER, ElementType.METHOD})
    @Retention(RetentionPolicy.SOURCE)
    @RestrictTo({RestrictTo.Scope.LIBRARY})
    public @interface ForceDarkStrategy {
    }

    @Target({ElementType.METHOD, ElementType.PARAMETER, ElementType.FIELD, ElementType.LOCAL_VARIABLE})
    @Retention(RetentionPolicy.SOURCE)
    @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP})
    public @interface HyperlinkContextMenuItems {
        public static final int COPY_LINK_ADDRESS = 1;
        public static final int COPY_LINK_TEXT = 2;
        public static final int DISABLED = 0;
        public static final int OPEN_LINK = 4;
    }

    @Target({ElementType.PARAMETER, ElementType.METHOD})
    @Retention(RetentionPolicy.SOURCE)
    @RestrictTo({RestrictTo.Scope.LIBRARY})
    public @interface MenuItemFlags {
    }

    private WebSettingsCompat() {
    }

    public static boolean areCookiesIncludedInShouldInterceptRequest(WebSettings r3) {
        if (WebViewFeatureInternal.COOKIE_INTERCEPT.isSupportedByWebView() == false) goto L7;
        return getAdapter(r3).getCookieAccessForShouldInterceptRequestEnabled();
    L7:
        throw WebViewFeatureInternal.getUnsupportedOperationException();
    }

    private static WebSettingsAdapter getAdapter(WebSettings r3) {
        return WebViewGlueCommunicator.getCompatConverter().convertSettings(r3);
    L4:
        e = move-exception;
        if (Build.VERSION.SDK_INT == 30) goto L8;
    L11:
        throw e;
    L8:
        if ("android.webkit.WebSettingsWrapper".equals(r3.getClass().getCanonicalName()) == false) goto L11;
        Log.e(TAG, "Error converting WebSettings to Chrome implementation. All AndroidX method calls on this WebSettings instance will be no-op calls. See https://crbug.com/388824130 for more info.", e);
        return new WebSettingsNoOpAdapter();
    }

    public static int getAttributionRegistrationBehavior(WebSettings r3) {
        if (WebViewFeatureInternal.ATTRIBUTION_REGISTRATION_BEHAVIOR.isSupportedByWebView() == false) goto L7;
        return getAdapter(r3).getAttributionRegistrationBehavior();
    L7:
        throw WebViewFeatureInternal.getUnsupportedOperationException();
    }

    public static boolean getBackForwardCacheEnabled(WebSettings r3) {
        if (WebViewFeatureInternal.BACK_FORWARD_CACHE.isSupportedByWebView() == false) goto L7;
        return getAdapter(r3).getBackForwardCacheEnabled();
    L7:
        throw WebViewFeatureInternal.getUnsupportedOperationException();
    }

    @ExperimentalBackForwardCacheSettings
    public static BackForwardCacheSettings getBackForwardCacheSettings(WebSettings r3) {
        if (WebViewFeatureInternal.BACK_FORWARD_CACHE_SETTINGS_EXPERIMENTAL_V3.isSupportedByWebView() == false) goto L7;
        return new BackForwardCacheSettings(getAdapter(r3));
    L7:
        throw WebViewFeatureInternal.getUnsupportedOperationException();
    }

    public static int getDisabledActionModeMenuItems(WebSettings r3) {
        ApiFeature.N r4 = WebViewFeatureInternal.DISABLED_ACTION_MODE_MENU_ITEMS;
        if (r4.isSupportedByFramework() == false) goto L7;
        return ApiHelperForN.getDisabledActionModeMenuItems(r3);
    L7:
        if (r4.isSupportedByWebView() == false) goto L11;
        return getAdapter(r3).getDisabledActionModeMenuItems();
    L11:
        throw WebViewFeatureInternal.getUnsupportedOperationException();
    }

    public static boolean getDownloadFaviconsEnabled(WebSettings r3) {
        if (WebViewFeatureInternal.DOWNLOAD_FAVICONS_ENABLED.isSupportedByWebView() == false) goto L7;
        return getAdapter(r3).getDownloadFaviconsEnabled();
    L7:
        throw WebViewFeatureInternal.getUnsupportedOperationException();
    }

    public static boolean getEnterpriseAuthenticationAppLinkPolicyEnabled(WebSettings r3) {
        if (WebViewFeatureInternal.ENTERPRISE_AUTHENTICATION_APP_LINK_POLICY.isSupportedByWebView() == false) goto L7;
        return getAdapter(r3).getEnterpriseAuthenticationAppLinkPolicyEnabled();
    L7:
        throw WebViewFeatureInternal.getUnsupportedOperationException();
    }

    @Deprecated
    public static int getForceDark(WebSettings r3) {
        ApiFeature.Q r4 = WebViewFeatureInternal.FORCE_DARK;
        if (r4.isSupportedByFramework() == false) goto L7;
        return ApiHelperForQ.getForceDark(r3);
    L7:
        if (r4.isSupportedByWebView() == false) goto L11;
        return getAdapter(r3).getForceDark();
    L11:
        throw WebViewFeatureInternal.getUnsupportedOperationException();
    }

    @Deprecated
    public static int getForceDarkStrategy(WebSettings r3) {
        if (WebViewFeatureInternal.FORCE_DARK_STRATEGY.isSupportedByWebView() == false) goto L7;
        return getAdapter(r3).getForceDark();
    L7:
        throw WebViewFeatureInternal.getUnsupportedOperationException();
    }

    public static boolean getHasEnrolledInstrumentEnabled(WebSettings r3) {
        if (WebViewFeatureInternal.PAYMENT_REQUEST.isSupportedByWebView() == false) goto L7;
        return getAdapter(r3).getHasEnrolledInstrumentEnabled();
    L7:
        throw WebViewFeatureInternal.getUnsupportedOperationException();
    }

    public static boolean getOffscreenPreRaster(WebSettings r3) {
        return r3.getOffscreenPreRaster();
    }

    public static boolean getPaymentRequestEnabled(WebSettings r3) {
        if (WebViewFeatureInternal.PAYMENT_REQUEST.isSupportedByWebView() == false) goto L7;
        return getAdapter(r3).getPaymentRequestEnabled();
    L7:
        throw WebViewFeatureInternal.getUnsupportedOperationException();
    }

    @Deprecated(forRemoval = true)
    public static Set<String> getRequestedWithHeaderOriginAllowList(WebSettings r3) {
        return Collections.EMPTY_SET;
    }

    public static boolean getSafeBrowsingEnabled(WebSettings r3) {
        ApiFeature.O r4 = WebViewFeatureInternal.SAFE_BROWSING_ENABLE;
        if (r4.isSupportedByFramework() == false) goto L7;
        return ApiHelperForO.getSafeBrowsingEnabled(r3);
    L7:
        if (r4.isSupportedByWebView() == false) goto L11;
        return getAdapter(r3).getSafeBrowsingEnabled();
    L11:
        throw WebViewFeatureInternal.getUnsupportedOperationException();
    }

    @ExperimentalSpeculativeLoading
    public static int getSpeculativeLoadingStatus(WebSettings r3) {
        if (WebViewFeatureInternal.SPECULATIVE_LOADING.isSupportedByWebView() == false) goto L7;
        return getAdapter(r3).getSpeculativeLoadingStatus();
    L7:
        throw WebViewFeatureInternal.getUnsupportedOperationException();
    }

    public static UserAgentMetadata getUserAgentMetadata(WebSettings r3) {
        if (WebViewFeatureInternal.USER_AGENT_METADATA.isSupportedByWebView() == false) goto L7;
        return getAdapter(r3).getUserAgentMetadata();
    L7:
        throw WebViewFeatureInternal.getUnsupportedOperationException();
    }

    @UiThread
    public static int getWebAuthenticationSupport(WebSettings r3) {
        if (WebViewFeatureInternal.WEB_AUTHENTICATION.isSupportedByWebView() == false) goto L7;
        return getAdapter(r3).getWebAuthenticationSupport();
    L7:
        throw WebViewFeatureInternal.getUnsupportedOperationException();
    }

    public static WebViewMediaIntegrityApiStatusConfig getWebViewMediaIntegrityApiStatus(WebSettings r3) {
        if (WebViewFeatureInternal.WEBVIEW_MEDIA_INTEGRITY_API_STATUS.isSupportedByWebView() == false) goto L7;
        return getAdapter(r3).getWebViewMediaIntegrityApiStatus();
    L7:
        throw WebViewFeatureInternal.getUnsupportedOperationException();
    }

    public static boolean isAlgorithmicDarkeningAllowed(WebSettings r3) {
        if (WebViewFeatureInternal.ALGORITHMIC_DARKENING.isSupportedByWebView() == false) goto L7;
        return getAdapter(r3).isAlgorithmicDarkeningAllowed();
    L7:
        throw WebViewFeatureInternal.getUnsupportedOperationException();
    }

    public static void setAlgorithmicDarkeningAllowed(WebSettings r3, boolean r4) {
        if (WebViewFeatureInternal.ALGORITHMIC_DARKENING.isSupportedByWebView() == false) goto L7;
        getAdapter(r3).setAlgorithmicDarkeningAllowed(r4);
        return;
    L7:
        throw WebViewFeatureInternal.getUnsupportedOperationException();
    }

    public static void setAttributionRegistrationBehavior(WebSettings r3, int r4) {
        if (WebViewFeatureInternal.ATTRIBUTION_REGISTRATION_BEHAVIOR.isSupportedByWebView() == false) goto L7;
        getAdapter(r3).setAttributionRegistrationBehavior(r4);
        return;
    L7:
        throw WebViewFeatureInternal.getUnsupportedOperationException();
    }

    public static void setBackForwardCacheEnabled(WebSettings r3, boolean r4) {
        if (WebViewFeatureInternal.BACK_FORWARD_CACHE.isSupportedByWebView() == false) goto L7;
        getAdapter(r3).setBackForwardCacheEnabled(r4);
        return;
    L7:
        throw WebViewFeatureInternal.getUnsupportedOperationException();
    }

    public static void setCookiesIncludedInShouldInterceptRequest(WebSettings r3, boolean r4) {
        if (WebViewFeatureInternal.COOKIE_INTERCEPT.isSupportedByWebView() == false) goto L7;
        getAdapter(r3).setCookieAccessForShouldInterceptRequestEnabled(r4);
        return;
    L7:
        throw WebViewFeatureInternal.getUnsupportedOperationException();
    }

    public static void setDisabledActionModeMenuItems(WebSettings r3, int r4) {
        ApiFeature.N r5 = WebViewFeatureInternal.DISABLED_ACTION_MODE_MENU_ITEMS;
        if (r5.isSupportedByFramework() == false) goto L7;
        ApiHelperForN.setDisabledActionModeMenuItems(r3, r4);
        return;
    L7:
        if (r5.isSupportedByWebView() == false) goto L11;
        getAdapter(r3).setDisabledActionModeMenuItems(r4);
        return;
    L11:
        throw WebViewFeatureInternal.getUnsupportedOperationException();
    }

    public static void setDownloadFaviconsEnabled(WebSettings r3, boolean r4) {
        if (WebViewFeatureInternal.DOWNLOAD_FAVICONS_ENABLED.isSupportedByWebView() == false) goto L7;
        getAdapter(r3).setDownloadFaviconsEnabled(r4);
        return;
    L7:
        throw WebViewFeatureInternal.getUnsupportedOperationException();
    }

    public static void setEnterpriseAuthenticationAppLinkPolicyEnabled(WebSettings r3, boolean r4) {
        if (WebViewFeatureInternal.ENTERPRISE_AUTHENTICATION_APP_LINK_POLICY.isSupportedByWebView() == false) goto L7;
        getAdapter(r3).setEnterpriseAuthenticationAppLinkPolicyEnabled(r4);
        return;
    L7:
        throw WebViewFeatureInternal.getUnsupportedOperationException();
    }

    @Deprecated
    public static void setForceDark(WebSettings r3, int r4) {
        ApiFeature.Q r5 = WebViewFeatureInternal.FORCE_DARK;
        if (r5.isSupportedByFramework() == false) goto L7;
        ApiHelperForQ.setForceDark(r3, r4);
        return;
    L7:
        if (r5.isSupportedByWebView() == false) goto L11;
        getAdapter(r3).setForceDark(r4);
        return;
    L11:
        throw WebViewFeatureInternal.getUnsupportedOperationException();
    }

    @Deprecated
    public static void setForceDarkStrategy(WebSettings r3, int r4) {
        if (WebViewFeatureInternal.FORCE_DARK_STRATEGY.isSupportedByWebView() == false) goto L7;
        getAdapter(r3).setForceDarkStrategy(r4);
        return;
    L7:
        throw WebViewFeatureInternal.getUnsupportedOperationException();
    }

    public static void setHasEnrolledInstrumentEnabled(WebSettings r3, boolean r4) {
        if (WebViewFeatureInternal.PAYMENT_REQUEST.isSupportedByWebView() == false) goto L7;
        getAdapter(r3).setHasEnrolledInstrumentEnabled(r4);
        return;
    L7:
        throw WebViewFeatureInternal.getUnsupportedOperationException();
    }

    public static void setHyperlinkContextMenuItems(WebSettings r3, int r4) {
        if (WebViewFeatureInternal.HYPERLINK_CONTEXT_MENU_ITEMS.isSupportedByWebView() == false) goto L7;
        getAdapter(r3).setHyperlinkContextMenuItems(r4);
        return;
    L7:
        throw WebViewFeatureInternal.getUnsupportedOperationException();
    }

    public static void setOffscreenPreRaster(WebSettings r3, boolean r4) {
        r3.setOffscreenPreRaster(r4);
    }

    public static void setPaymentRequestEnabled(WebSettings r3, boolean r4) {
        if (WebViewFeatureInternal.PAYMENT_REQUEST.isSupportedByWebView() == false) goto L7;
        getAdapter(r3).setPaymentRequestEnabled(r4);
        return;
    L7:
        throw WebViewFeatureInternal.getUnsupportedOperationException();
    }

    @Deprecated(forRemoval = true)
    public static void setRequestedWithHeaderOriginAllowList(WebSettings r3, Set<String> r4) {
    }

    public static void setSafeBrowsingEnabled(WebSettings r3, boolean r4) {
        ApiFeature.O r5 = WebViewFeatureInternal.SAFE_BROWSING_ENABLE;
        if (r5.isSupportedByFramework() == false) goto L7;
        ApiHelperForO.setSafeBrowsingEnabled(r3, r4);
        return;
    L7:
        if (r5.isSupportedByWebView() == false) goto L11;
        getAdapter(r3).setSafeBrowsingEnabled(r4);
        return;
    L11:
        throw WebViewFeatureInternal.getUnsupportedOperationException();
    }

    @ExperimentalSpeculativeLoading
    public static void setSpeculativeLoadingStatus(WebSettings r3, int r4) {
        if (WebViewFeatureInternal.SPECULATIVE_LOADING.isSupportedByWebView() == false) goto L7;
        getAdapter(r3).setSpeculativeLoadingStatus(r4);
        return;
    L7:
        throw WebViewFeatureInternal.getUnsupportedOperationException();
    }

    public static void setUserAgentMetadata(WebSettings r3, UserAgentMetadata r4) {
        if (WebViewFeatureInternal.USER_AGENT_METADATA.isSupportedByWebView() == false) goto L7;
        getAdapter(r3).setUserAgentMetadata(r4);
        return;
    L7:
        throw WebViewFeatureInternal.getUnsupportedOperationException();
    }

    @UiThread
    public static void setWebAuthenticationSupport(WebSettings r3, int r4) {
        if (WebViewFeatureInternal.WEB_AUTHENTICATION.isSupportedByWebView() == false) goto L7;
        getAdapter(r3).setWebAuthenticationSupport(r4);
        return;
    L7:
        throw WebViewFeatureInternal.getUnsupportedOperationException();
    }

    public static void setWebViewMediaIntegrityApiStatus(WebSettings r3, WebViewMediaIntegrityApiStatusConfig r4) {
        if (WebViewFeatureInternal.WEBVIEW_MEDIA_INTEGRITY_API_STATUS.isSupportedByWebView() == false) goto L7;
        getAdapter(r3).setWebViewMediaIntegrityApiStatus(r4);
        return;
    L7:
        throw WebViewFeatureInternal.getUnsupportedOperationException();
    }
}
