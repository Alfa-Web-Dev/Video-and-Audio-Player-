package androidx.webkit.internal;

import android.webkit.CookieManager;
import android.webkit.SafeBrowsingResponse;
import android.webkit.ServiceWorkerWebSettings;
import android.webkit.WebMessagePort;
import android.webkit.WebResourceError;
import android.webkit.WebResourceRequest;
import android.webkit.WebSettings;
import android.webkit.WebStorage;
import androidx.annotation.RequiresApi;
import java.lang.reflect.InvocationHandler;
import org.chromium.support_lib_boundary.WebResourceRequestBoundaryInterface;
import org.chromium.support_lib_boundary.WebSettingsBoundaryInterface;
import org.chromium.support_lib_boundary.WebStorageBoundaryInterface;
import org.chromium.support_lib_boundary.WebViewCookieManagerBoundaryInterface;
import org.chromium.support_lib_boundary.WebkitToCompatConverterBoundaryInterface;
import org.chromium.support_lib_boundary.util.BoundaryInterfaceReflectionUtil;

/* JADX INFO: loaded from: classes2.dex */
public class WebkitToCompatConverter {
    private final WebkitToCompatConverterBoundaryInterface mImpl;

    public WebkitToCompatConverter(WebkitToCompatConverterBoundaryInterface r3) {
        this.mImpl = r3;
    }

    public CookieManagerAdapter convertCookieManager(CookieManager r3) {
        return new CookieManagerAdapter((WebViewCookieManagerBoundaryInterface) BoundaryInterfaceReflectionUtil.a(WebViewCookieManagerBoundaryInterface.class, this.mImpl.convertCookieManager(r3)));
    }

    public InvocationHandler convertSafeBrowsingResponse(SafeBrowsingResponse r3) {
        return this.mImpl.convertSafeBrowsingResponse(r3);
    }

    public InvocationHandler convertServiceWorkerSettings(ServiceWorkerWebSettings r3) {
        return this.mImpl.convertServiceWorkerSettings(r3);
    }

    public WebSettingsAdapter convertSettings(WebSettings r3) {
        return new WebSettingsAdapter((WebSettingsBoundaryInterface) BoundaryInterfaceReflectionUtil.a(WebSettingsBoundaryInterface.class, this.mImpl.convertSettings(r3)));
    }

    public InvocationHandler convertWebMessagePort(WebMessagePort r3) {
        return this.mImpl.convertWebMessagePort(r3);
    }

    public InvocationHandler convertWebResourceError(WebResourceError r3) {
        return this.mImpl.convertWebResourceError(r3);
    }

    public WebResourceRequestAdapter convertWebResourceRequest(WebResourceRequest r3) {
        return new WebResourceRequestAdapter((WebResourceRequestBoundaryInterface) BoundaryInterfaceReflectionUtil.a(WebResourceRequestBoundaryInterface.class, this.mImpl.convertWebResourceRequest(r3)));
    }

    public WebStorageAdapter convertWebStorage(WebStorage r3) {
        return new WebStorageAdapter((WebStorageBoundaryInterface) BoundaryInterfaceReflectionUtil.a(WebStorageBoundaryInterface.class, this.mImpl.convertWebStorage(r3)));
    }

    @RequiresApi(27)
    public SafeBrowsingResponse convertSafeBrowsingResponse(InvocationHandler r3) {
        return z0.a(this.mImpl.convertSafeBrowsingResponse(r3));
    }

    public ServiceWorkerWebSettings convertServiceWorkerSettings(InvocationHandler r3) {
        return (ServiceWorkerWebSettings) this.mImpl.convertServiceWorkerSettings(r3);
    }

    public WebMessagePort convertWebMessagePort(InvocationHandler r3) {
        return (WebMessagePort) this.mImpl.convertWebMessagePort(r3);
    }

    public WebResourceError convertWebResourceError(InvocationHandler r3) {
        return (WebResourceError) this.mImpl.convertWebResourceError(r3);
    }
}
