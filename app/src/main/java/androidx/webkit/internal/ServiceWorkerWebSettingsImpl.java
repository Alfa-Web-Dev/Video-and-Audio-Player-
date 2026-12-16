package androidx.webkit.internal;

import android.webkit.ServiceWorkerWebSettings;
import androidx.webkit.ServiceWorkerWebSettingsCompat;
import java.lang.reflect.InvocationHandler;
import java.lang.reflect.Proxy;
import java.util.Collections;
import java.util.Set;
import org.chromium.support_lib_boundary.ServiceWorkerWebSettingsBoundaryInterface;
import org.chromium.support_lib_boundary.util.BoundaryInterfaceReflectionUtil;

/* JADX INFO: loaded from: classes2.dex */
public class ServiceWorkerWebSettingsImpl extends ServiceWorkerWebSettingsCompat {
    private ServiceWorkerWebSettingsBoundaryInterface mBoundaryInterface;
    private ServiceWorkerWebSettings mFrameworksImpl;

    public ServiceWorkerWebSettingsImpl(ServiceWorkerWebSettings r3) {
        this.mFrameworksImpl = r3;
    }

    private ServiceWorkerWebSettingsBoundaryInterface getBoundaryInterface() {
        if (this.mBoundaryInterface != null) goto L6;
        this.mBoundaryInterface = (ServiceWorkerWebSettingsBoundaryInterface) BoundaryInterfaceReflectionUtil.a(ServiceWorkerWebSettingsBoundaryInterface.class, WebViewGlueCommunicator.getCompatConverter().convertServiceWorkerSettings(this.mFrameworksImpl));
    L6:
        return this.mBoundaryInterface;
    }

    private ServiceWorkerWebSettings getFrameworksImpl() {
        if (this.mFrameworksImpl != null) goto L6;
        this.mFrameworksImpl = WebViewGlueCommunicator.getCompatConverter().convertServiceWorkerSettings(Proxy.getInvocationHandler(this.mBoundaryInterface));
    L6:
        return this.mFrameworksImpl;
    }

    @Override // androidx.webkit.ServiceWorkerWebSettingsCompat
    public boolean getAllowContentAccess() {
        ApiFeature.N r3 = WebViewFeatureInternal.SERVICE_WORKER_CONTENT_ACCESS;
        if (r3.isSupportedByFramework() == false) goto L7;
        return ApiHelperForN.getAllowContentAccess(getFrameworksImpl());
    L7:
        if (r3.isSupportedByWebView() == false) goto L11;
        return getBoundaryInterface().getAllowContentAccess();
    L11:
        throw WebViewFeatureInternal.getUnsupportedOperationException();
    }

    @Override // androidx.webkit.ServiceWorkerWebSettingsCompat
    public boolean getAllowFileAccess() {
        ApiFeature.N r3 = WebViewFeatureInternal.SERVICE_WORKER_FILE_ACCESS;
        if (r3.isSupportedByFramework() == false) goto L7;
        return ApiHelperForN.getAllowFileAccess(getFrameworksImpl());
    L7:
        if (r3.isSupportedByWebView() == false) goto L11;
        return getBoundaryInterface().getAllowFileAccess();
    L11:
        throw WebViewFeatureInternal.getUnsupportedOperationException();
    }

    @Override // androidx.webkit.ServiceWorkerWebSettingsCompat
    public boolean getBlockNetworkLoads() {
        ApiFeature.N r3 = WebViewFeatureInternal.SERVICE_WORKER_BLOCK_NETWORK_LOADS;
        if (r3.isSupportedByFramework() == false) goto L7;
        return ApiHelperForN.getBlockNetworkLoads(getFrameworksImpl());
    L7:
        if (r3.isSupportedByWebView() == false) goto L11;
        return getBoundaryInterface().getBlockNetworkLoads();
    L11:
        throw WebViewFeatureInternal.getUnsupportedOperationException();
    }

    @Override // androidx.webkit.ServiceWorkerWebSettingsCompat
    public int getCacheMode() {
        ApiFeature.N r3 = WebViewFeatureInternal.SERVICE_WORKER_CACHE_MODE;
        if (r3.isSupportedByFramework() == false) goto L7;
        return ApiHelperForN.getCacheMode(getFrameworksImpl());
    L7:
        if (r3.isSupportedByWebView() == false) goto L11;
        return getBoundaryInterface().getCacheMode();
    L11:
        throw WebViewFeatureInternal.getUnsupportedOperationException();
    }

    @Override // androidx.webkit.ServiceWorkerWebSettingsCompat
    @Deprecated(forRemoval = true)
    public Set<String> getRequestedWithHeaderOriginAllowList() {
        return Collections.EMPTY_SET;
    }

    @Override // androidx.webkit.ServiceWorkerWebSettingsCompat
    public boolean isIncludeCookiesOnShouldInterceptRequestEnabled() {
        if (WebViewFeatureInternal.COOKIE_INTERCEPT.isSupportedByWebView() == false) goto L7;
        return getBoundaryInterface().getIncludeCookiesOnIntercept();
    L7:
        throw WebViewFeatureInternal.getUnsupportedOperationException();
    }

    @Override // androidx.webkit.ServiceWorkerWebSettingsCompat
    public void setAllowContentAccess(boolean r3) {
        ApiFeature.N r4 = WebViewFeatureInternal.SERVICE_WORKER_CONTENT_ACCESS;
        if (r4.isSupportedByFramework() == false) goto L7;
        ApiHelperForN.setAllowContentAccess(getFrameworksImpl(), r3);
        return;
    L7:
        if (r4.isSupportedByWebView() == false) goto L11;
        getBoundaryInterface().setAllowContentAccess(r3);
        return;
    L11:
        throw WebViewFeatureInternal.getUnsupportedOperationException();
    }

    @Override // androidx.webkit.ServiceWorkerWebSettingsCompat
    public void setAllowFileAccess(boolean r3) {
        ApiFeature.N r4 = WebViewFeatureInternal.SERVICE_WORKER_FILE_ACCESS;
        if (r4.isSupportedByFramework() == false) goto L7;
        ApiHelperForN.setAllowFileAccess(getFrameworksImpl(), r3);
        return;
    L7:
        if (r4.isSupportedByWebView() == false) goto L11;
        getBoundaryInterface().setAllowFileAccess(r3);
        return;
    L11:
        throw WebViewFeatureInternal.getUnsupportedOperationException();
    }

    @Override // androidx.webkit.ServiceWorkerWebSettingsCompat
    public void setBlockNetworkLoads(boolean r3) {
        ApiFeature.N r4 = WebViewFeatureInternal.SERVICE_WORKER_BLOCK_NETWORK_LOADS;
        if (r4.isSupportedByFramework() == false) goto L7;
        ApiHelperForN.setBlockNetworkLoads(getFrameworksImpl(), r3);
        return;
    L7:
        if (r4.isSupportedByWebView() == false) goto L11;
        getBoundaryInterface().setBlockNetworkLoads(r3);
        return;
    L11:
        throw WebViewFeatureInternal.getUnsupportedOperationException();
    }

    @Override // androidx.webkit.ServiceWorkerWebSettingsCompat
    public void setCacheMode(int r3) {
        ApiFeature.N r4 = WebViewFeatureInternal.SERVICE_WORKER_CACHE_MODE;
        if (r4.isSupportedByFramework() == false) goto L7;
        ApiHelperForN.setCacheMode(getFrameworksImpl(), r3);
        return;
    L7:
        if (r4.isSupportedByWebView() == false) goto L11;
        getBoundaryInterface().setCacheMode(r3);
        return;
    L11:
        throw WebViewFeatureInternal.getUnsupportedOperationException();
    }

    @Override // androidx.webkit.ServiceWorkerWebSettingsCompat
    public void setIncludeCookiesOnShouldInterceptRequestEnabled(boolean r3) {
        if (WebViewFeatureInternal.COOKIE_INTERCEPT.isSupportedByWebView() == false) goto L7;
        getBoundaryInterface().setIncludeCookiesOnIntercept(r3);
        return;
    L7:
        throw WebViewFeatureInternal.getUnsupportedOperationException();
    }

    @Override // androidx.webkit.ServiceWorkerWebSettingsCompat
    @Deprecated(forRemoval = true)
    public void setRequestedWithHeaderOriginAllowList(Set<String> r3) {
    }

    public ServiceWorkerWebSettingsImpl(InvocationHandler r3) {
        this.mBoundaryInterface = (ServiceWorkerWebSettingsBoundaryInterface) BoundaryInterfaceReflectionUtil.a(ServiceWorkerWebSettingsBoundaryInterface.class, r3);
    }
}
