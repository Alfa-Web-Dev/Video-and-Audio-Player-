package androidx.webkit.internal;

import androidx.annotation.RequiresApi;
import androidx.webkit.TracingConfig;
import androidx.webkit.TracingController;
import java.io.OutputStream;
import java.util.concurrent.Executor;
import org.chromium.support_lib_boundary.TracingControllerBoundaryInterface;

/* JADX INFO: loaded from: classes2.dex */
public class TracingControllerImpl extends TracingController {
    private TracingControllerBoundaryInterface mBoundaryInterface;
    private android.webkit.TracingController mFrameworksImpl;

    public TracingControllerImpl() {
        ApiFeature.P r3 = WebViewFeatureInternal.TRACING_CONTROLLER_BASIC_USAGE;
        if (r3.isSupportedByFramework() == false) goto L7;
        this.mFrameworksImpl = ApiHelperForP.getTracingControllerInstance();
        this.mBoundaryInterface = null;
        return;
    L7:
        if (r3.isSupportedByWebView() == false) goto L11;
        this.mFrameworksImpl = null;
        this.mBoundaryInterface = WebViewGlueCommunicator.getFactory().getTracingController();
        return;
    L11:
        throw WebViewFeatureInternal.getUnsupportedOperationException();
    }

    private TracingControllerBoundaryInterface getBoundaryInterface() {
        if (this.mBoundaryInterface != null) goto L6;
        this.mBoundaryInterface = WebViewGlueCommunicator.getFactory().getTracingController();
    L6:
        return this.mBoundaryInterface;
    }

    @RequiresApi(28)
    private android.webkit.TracingController getFrameworksImpl() {
        if (this.mFrameworksImpl != null) goto L6;
        this.mFrameworksImpl = ApiHelperForP.getTracingControllerInstance();
    L6:
        return this.mFrameworksImpl;
    }

    @Override // androidx.webkit.TracingController
    public boolean isTracing() {
        ApiFeature.P r3 = WebViewFeatureInternal.TRACING_CONTROLLER_BASIC_USAGE;
        if (r3.isSupportedByFramework() == false) goto L7;
        return ApiHelperForP.isTracing(getFrameworksImpl());
    L7:
        if (r3.isSupportedByWebView() == false) goto L11;
        return getBoundaryInterface().isTracing();
    L11:
        throw WebViewFeatureInternal.getUnsupportedOperationException();
    }

    @Override // androidx.webkit.TracingController
    public void start(TracingConfig r4) {
        if (r4 == null) goto L14;
        ApiFeature.P r3 = WebViewFeatureInternal.TRACING_CONTROLLER_BASIC_USAGE;
        if (r3.isSupportedByFramework() == false) goto L8;
        ApiHelperForP.start(getFrameworksImpl(), r4);
        return;
    L8:
        if (r3.isSupportedByWebView() == false) goto L12;
        getBoundaryInterface().start(r4.getPredefinedCategories(), r4.getCustomIncludedCategories(), r4.getTracingMode());
        return;
    L12:
        throw WebViewFeatureInternal.getUnsupportedOperationException();
    L14:
        throw new IllegalArgumentException("Tracing config must be non null");
    }

    @Override // androidx.webkit.TracingController
    public boolean stop(OutputStream r3, Executor r4) {
        ApiFeature.P r5 = WebViewFeatureInternal.TRACING_CONTROLLER_BASIC_USAGE;
        if (r5.isSupportedByFramework() == false) goto L7;
        return ApiHelperForP.stop(getFrameworksImpl(), r3, r4);
    L7:
        if (r5.isSupportedByWebView() == false) goto L11;
        return getBoundaryInterface().stop(r3, r4);
    L11:
        throw WebViewFeatureInternal.getUnsupportedOperationException();
    }
}
