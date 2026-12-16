package androidx.webkit.internal;

import android.webkit.ServiceWorkerController;
import androidx.webkit.ServiceWorkerClientCompat;
import androidx.webkit.ServiceWorkerControllerCompat;
import androidx.webkit.ServiceWorkerWebSettingsCompat;
import org.chromium.support_lib_boundary.ServiceWorkerControllerBoundaryInterface;
import org.chromium.support_lib_boundary.util.BoundaryInterfaceReflectionUtil;

/* JADX INFO: loaded from: classes2.dex */
public class ServiceWorkerControllerImpl extends ServiceWorkerControllerCompat {
    private ServiceWorkerControllerBoundaryInterface mBoundaryInterface;
    private ServiceWorkerController mFrameworksImpl;
    private final ServiceWorkerWebSettingsCompat mWebSettings;

    public ServiceWorkerControllerImpl() {
        ApiFeature.N r3 = WebViewFeatureInternal.SERVICE_WORKER_BASIC_USAGE;
        if (r3.isSupportedByFramework() == false) goto L7;
        this.mFrameworksImpl = ApiHelperForN.getServiceWorkerControllerInstance();
        this.mBoundaryInterface = null;
        this.mWebSettings = ApiHelperForN.getServiceWorkerWebSettingsImpl(getFrameworksImpl());
        return;
    L7:
        if (r3.isSupportedByWebView() == false) goto L11;
        this.mFrameworksImpl = null;
        ServiceWorkerControllerBoundaryInterface r4 = WebViewGlueCommunicator.getFactory().getServiceWorkerController();
        this.mBoundaryInterface = r4;
        this.mWebSettings = new ServiceWorkerWebSettingsImpl(r4.getServiceWorkerWebSettings());
        return;
    L11:
        throw WebViewFeatureInternal.getUnsupportedOperationException();
    }

    private ServiceWorkerControllerBoundaryInterface getBoundaryInterface() {
        if (this.mBoundaryInterface != null) goto L6;
        this.mBoundaryInterface = WebViewGlueCommunicator.getFactory().getServiceWorkerController();
    L6:
        return this.mBoundaryInterface;
    }

    private ServiceWorkerController getFrameworksImpl() {
        if (this.mFrameworksImpl != null) goto L6;
        this.mFrameworksImpl = ApiHelperForN.getServiceWorkerControllerInstance();
    L6:
        return this.mFrameworksImpl;
    }

    @Override // androidx.webkit.ServiceWorkerControllerCompat
    public ServiceWorkerWebSettingsCompat getServiceWorkerWebSettings() {
        return this.mWebSettings;
    }

    @Override // androidx.webkit.ServiceWorkerControllerCompat
    public void setServiceWorkerClient(ServiceWorkerClientCompat r4) {
        ApiFeature.N r3 = WebViewFeatureInternal.SERVICE_WORKER_BASIC_USAGE;
        if (r3.isSupportedByFramework() == false) goto L10;
        if (r4 != null) goto L7;
        ApiHelperForN.setServiceWorkerClient(getFrameworksImpl(), null);
        return;
    L7:
        ApiHelperForN.setServiceWorkerClientCompat(getFrameworksImpl(), r4);
        return;
    L10:
        if (r3.isSupportedByWebView() == false) goto L17;
        if (r4 != null) goto L14;
        getBoundaryInterface().setServiceWorkerClient(null);
        return;
    L14:
        getBoundaryInterface().setServiceWorkerClient(BoundaryInterfaceReflectionUtil.c(new ServiceWorkerClientAdapter(r4)));
        return;
    L17:
        throw WebViewFeatureInternal.getUnsupportedOperationException();
    }
}
