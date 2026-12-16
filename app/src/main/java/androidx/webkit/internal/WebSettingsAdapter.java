package androidx.webkit.internal;

import androidx.webkit.UserAgentMetadata;
import androidx.webkit.WebSettingsCompat;
import androidx.webkit.WebViewMediaIntegrityApiStatusConfig;
import org.chromium.support_lib_boundary.WebSettingsBoundaryInterface;

/* JADX INFO: loaded from: classes2.dex */
public class WebSettingsAdapter {
    private final WebSettingsBoundaryInterface mBoundaryInterface;

    public WebSettingsAdapter(WebSettingsBoundaryInterface r3) {
        this.mBoundaryInterface = r3;
    }

    public int getAttributionRegistrationBehavior() {
        return this.mBoundaryInterface.getAttributionBehavior();
    }

    public boolean getBackForwardCacheEnabled() {
        return this.mBoundaryInterface.getBackForwardCacheEnabled();
    }

    @WebSettingsCompat.ExperimentalBackForwardCacheSettings
    public boolean getBackForwardCacheKeepForwardEntries() {
        return this.mBoundaryInterface.getBackForwardCacheSettingsKeepForwardEntries();
    }

    @WebSettingsCompat.ExperimentalBackForwardCacheSettings
    public int getBackForwardCacheMaxPagesInCache() {
        return this.mBoundaryInterface.getBackForwardCacheSettingsMaxPagesInCache();
    }

    @WebSettingsCompat.ExperimentalBackForwardCacheSettings
    public long getBackForwardCacheTimeoutSeconds() {
        return this.mBoundaryInterface.getBackForwardCacheSettingsTimeout();
    }

    public boolean getCookieAccessForShouldInterceptRequestEnabled() {
        return this.mBoundaryInterface.getIncludeCookiesOnIntercept();
    }

    public int getDisabledActionModeMenuItems() {
        return this.mBoundaryInterface.getDisabledActionModeMenuItems();
    }

    public boolean getDownloadFaviconsEnabled() {
        return this.mBoundaryInterface.getDownloadFaviconsEnabled();
    }

    public boolean getEnterpriseAuthenticationAppLinkPolicyEnabled() {
        return this.mBoundaryInterface.getEnterpriseAuthenticationAppLinkPolicyEnabled();
    }

    public int getForceDark() {
        return this.mBoundaryInterface.getForceDark();
    }

    public int getForceDarkStrategy() {
        return this.mBoundaryInterface.getForceDarkBehavior();
    }

    public boolean getHasEnrolledInstrumentEnabled() {
        return this.mBoundaryInterface.getHasEnrolledInstrumentEnabled();
    }

    public boolean getOffscreenPreRaster() {
        return this.mBoundaryInterface.getOffscreenPreRaster();
    }

    public boolean getPaymentRequestEnabled() {
        return this.mBoundaryInterface.getPaymentRequestEnabled();
    }

    public boolean getSafeBrowsingEnabled() {
        return this.mBoundaryInterface.getSafeBrowsingEnabled();
    }

    public int getSpeculativeLoadingStatus() {
        return this.mBoundaryInterface.getSpeculativeLoadingStatus();
    }

    public UserAgentMetadata getUserAgentMetadata() {
        return UserAgentMetadataInternal.getUserAgentMetadataFromMap(this.mBoundaryInterface.getUserAgentMetadataMap());
    }

    public int getWebAuthenticationSupport() {
        return this.mBoundaryInterface.getWebauthnSupport();
    }

    public WebViewMediaIntegrityApiStatusConfig getWebViewMediaIntegrityApiStatus() {
        return new WebViewMediaIntegrityApiStatusConfig.Builder(this.mBoundaryInterface.getWebViewMediaIntegrityApiDefaultStatus()).setOverrideRules(this.mBoundaryInterface.getWebViewMediaIntegrityApiOverrideRules()).build();
    }

    public boolean isAlgorithmicDarkeningAllowed() {
        return this.mBoundaryInterface.isAlgorithmicDarkeningAllowed();
    }

    public void setAlgorithmicDarkeningAllowed(boolean r3) {
        this.mBoundaryInterface.setAlgorithmicDarkeningAllowed(r3);
    }

    public void setAttributionRegistrationBehavior(int r3) {
        this.mBoundaryInterface.setAttributionBehavior(r3);
    }

    public void setBackForwardCacheEnabled(boolean r3) {
        this.mBoundaryInterface.setBackForwardCacheEnabled(r3);
    }

    @WebSettingsCompat.ExperimentalBackForwardCacheSettings
    public void setBackForwardCacheKeepForwardEntries(boolean r3) {
        this.mBoundaryInterface.setBackForwardCacheSettingsKeepForwardEntries(r3);
    }

    @WebSettingsCompat.ExperimentalBackForwardCacheSettings
    public void setBackForwardCacheMaxPagesInCache(int r3) {
        this.mBoundaryInterface.setBackForwardCacheSettingsMaxPagesInCache(r3);
    }

    @WebSettingsCompat.ExperimentalBackForwardCacheSettings
    public void setBackForwardCacheTimeoutSeconds(long r3) {
        this.mBoundaryInterface.setBackForwardCacheSettingsTimeout(r3);
    }

    public void setCookieAccessForShouldInterceptRequestEnabled(boolean r3) {
        this.mBoundaryInterface.setIncludeCookiesOnIntercept(r3);
    }

    public void setDisabledActionModeMenuItems(int r3) {
        this.mBoundaryInterface.setDisabledActionModeMenuItems(r3);
    }

    public void setDownloadFaviconsEnabled(boolean r3) {
        this.mBoundaryInterface.setDownloadFaviconsEnabled(r3);
    }

    public void setEnterpriseAuthenticationAppLinkPolicyEnabled(boolean r3) {
        this.mBoundaryInterface.setEnterpriseAuthenticationAppLinkPolicyEnabled(r3);
    }

    public void setForceDark(int r3) {
        this.mBoundaryInterface.setForceDark(r3);
    }

    public void setForceDarkStrategy(int r3) {
        this.mBoundaryInterface.setForceDarkBehavior(r3);
    }

    public void setHasEnrolledInstrumentEnabled(boolean r3) {
        this.mBoundaryInterface.setHasEnrolledInstrumentEnabled(r3);
    }

    public void setHyperlinkContextMenuItems(int r3) {
        this.mBoundaryInterface.setHyperlinkContextMenuItems(r3);
    }

    public void setOffscreenPreRaster(boolean r3) {
        this.mBoundaryInterface.setOffscreenPreRaster(r3);
    }

    public void setPaymentRequestEnabled(boolean r3) {
        this.mBoundaryInterface.setPaymentRequestEnabled(r3);
    }

    public void setSafeBrowsingEnabled(boolean r3) {
        this.mBoundaryInterface.setSafeBrowsingEnabled(r3);
    }

    public void setSpeculativeLoadingStatus(int r3) {
        this.mBoundaryInterface.setSpeculativeLoadingStatus(r3);
    }

    public void setUserAgentMetadata(UserAgentMetadata r3) {
        this.mBoundaryInterface.setUserAgentMetadataFromMap(UserAgentMetadataInternal.convertUserAgentMetadataToMap(r3));
    }

    public void setWebAuthenticationSupport(int r3) {
        this.mBoundaryInterface.setWebauthnSupport(r3);
    }

    public void setWebViewMediaIntegrityApiStatus(WebViewMediaIntegrityApiStatusConfig r3) {
        this.mBoundaryInterface.setWebViewMediaIntegrityApiStatus(r3.getDefaultStatus(), r3.getOverrideRules());
    }
}
