package androidx.webkit.internal;

import androidx.webkit.UserAgentMetadata;
import androidx.webkit.WebSettingsCompat;
import androidx.webkit.WebViewMediaIntegrityApiStatusConfig;
import java.util.Collections;

/* JADX INFO: loaded from: classes2.dex */
public class WebSettingsNoOpAdapter extends WebSettingsAdapter {
    public WebSettingsNoOpAdapter() {
        super(null);
    }

    @Override // androidx.webkit.internal.WebSettingsAdapter
    public int getAttributionRegistrationBehavior() {
        return 1;
    }

    @Override // androidx.webkit.internal.WebSettingsAdapter
    public boolean getBackForwardCacheEnabled() {
        return false;
    }

    @Override // androidx.webkit.internal.WebSettingsAdapter
    @WebSettingsCompat.ExperimentalBackForwardCacheSettings
    public boolean getBackForwardCacheKeepForwardEntries() {
        return true;
    }

    @Override // androidx.webkit.internal.WebSettingsAdapter
    @WebSettingsCompat.ExperimentalBackForwardCacheSettings
    public int getBackForwardCacheMaxPagesInCache() {
        return 0;
    }

    @Override // androidx.webkit.internal.WebSettingsAdapter
    @WebSettingsCompat.ExperimentalBackForwardCacheSettings
    public long getBackForwardCacheTimeoutSeconds() {
        return 0;
    }

    @Override // androidx.webkit.internal.WebSettingsAdapter
    public boolean getCookieAccessForShouldInterceptRequestEnabled() {
        return false;
    }

    @Override // androidx.webkit.internal.WebSettingsAdapter
    public int getDisabledActionModeMenuItems() {
        return 0;
    }

    @Override // androidx.webkit.internal.WebSettingsAdapter
    public boolean getDownloadFaviconsEnabled() {
        return true;
    }

    @Override // androidx.webkit.internal.WebSettingsAdapter
    public boolean getEnterpriseAuthenticationAppLinkPolicyEnabled() {
        return false;
    }

    @Override // androidx.webkit.internal.WebSettingsAdapter
    public int getForceDark() {
        return 1;
    }

    @Override // androidx.webkit.internal.WebSettingsAdapter
    public int getForceDarkStrategy() {
        return 2;
    }

    @Override // androidx.webkit.internal.WebSettingsAdapter
    public boolean getHasEnrolledInstrumentEnabled() {
        return false;
    }

    @Override // androidx.webkit.internal.WebSettingsAdapter
    public boolean getOffscreenPreRaster() {
        return false;
    }

    @Override // androidx.webkit.internal.WebSettingsAdapter
    public boolean getPaymentRequestEnabled() {
        return false;
    }

    @Override // androidx.webkit.internal.WebSettingsAdapter
    public boolean getSafeBrowsingEnabled() {
        return true;
    }

    @Override // androidx.webkit.internal.WebSettingsAdapter
    @WebSettingsCompat.ExperimentalSpeculativeLoading
    public int getSpeculativeLoadingStatus() {
        return 0;
    }

    @Override // androidx.webkit.internal.WebSettingsAdapter
    public UserAgentMetadata getUserAgentMetadata() {
        return UserAgentMetadataInternal.getUserAgentMetadataFromMap(Collections.EMPTY_MAP);
    }

    @Override // androidx.webkit.internal.WebSettingsAdapter
    public int getWebAuthenticationSupport() {
        return 0;
    }

    @Override // androidx.webkit.internal.WebSettingsAdapter
    public WebViewMediaIntegrityApiStatusConfig getWebViewMediaIntegrityApiStatus() {
        return new WebViewMediaIntegrityApiStatusConfig.Builder(2).build();
    }

    @Override // androidx.webkit.internal.WebSettingsAdapter
    public boolean isAlgorithmicDarkeningAllowed() {
        return false;
    }

    @Override // androidx.webkit.internal.WebSettingsAdapter
    public void setAlgorithmicDarkeningAllowed(boolean r3) {
    }

    @Override // androidx.webkit.internal.WebSettingsAdapter
    public void setAttributionRegistrationBehavior(int r3) {
    }

    @Override // androidx.webkit.internal.WebSettingsAdapter
    public void setBackForwardCacheEnabled(boolean r3) {
    }

    @Override // androidx.webkit.internal.WebSettingsAdapter
    @WebSettingsCompat.ExperimentalBackForwardCacheSettings
    public void setBackForwardCacheKeepForwardEntries(boolean r3) {
    }

    @Override // androidx.webkit.internal.WebSettingsAdapter
    @WebSettingsCompat.ExperimentalBackForwardCacheSettings
    public void setBackForwardCacheMaxPagesInCache(int r3) {
    }

    @Override // androidx.webkit.internal.WebSettingsAdapter
    @WebSettingsCompat.ExperimentalBackForwardCacheSettings
    public void setBackForwardCacheTimeoutSeconds(long r3) {
    }

    @Override // androidx.webkit.internal.WebSettingsAdapter
    public void setCookieAccessForShouldInterceptRequestEnabled(boolean r3) {
    }

    @Override // androidx.webkit.internal.WebSettingsAdapter
    public void setDisabledActionModeMenuItems(int r3) {
    }

    @Override // androidx.webkit.internal.WebSettingsAdapter
    public void setDownloadFaviconsEnabled(boolean r3) {
    }

    @Override // androidx.webkit.internal.WebSettingsAdapter
    public void setEnterpriseAuthenticationAppLinkPolicyEnabled(boolean r3) {
    }

    @Override // androidx.webkit.internal.WebSettingsAdapter
    public void setForceDark(int r3) {
    }

    @Override // androidx.webkit.internal.WebSettingsAdapter
    public void setForceDarkStrategy(int r3) {
    }

    @Override // androidx.webkit.internal.WebSettingsAdapter
    public void setHasEnrolledInstrumentEnabled(boolean r3) {
    }

    @Override // androidx.webkit.internal.WebSettingsAdapter
    public void setHyperlinkContextMenuItems(int r3) {
    }

    @Override // androidx.webkit.internal.WebSettingsAdapter
    public void setOffscreenPreRaster(boolean r3) {
    }

    @Override // androidx.webkit.internal.WebSettingsAdapter
    public void setPaymentRequestEnabled(boolean r3) {
    }

    @Override // androidx.webkit.internal.WebSettingsAdapter
    public void setSafeBrowsingEnabled(boolean r3) {
    }

    @Override // androidx.webkit.internal.WebSettingsAdapter
    public void setSpeculativeLoadingStatus(int r3) {
    }

    @Override // androidx.webkit.internal.WebSettingsAdapter
    public void setUserAgentMetadata(UserAgentMetadata r3) {
    }

    @Override // androidx.webkit.internal.WebSettingsAdapter
    public void setWebAuthenticationSupport(int r3) {
    }

    @Override // androidx.webkit.internal.WebSettingsAdapter
    public void setWebViewMediaIntegrityApiStatus(WebViewMediaIntegrityApiStatusConfig r3) {
    }
}
