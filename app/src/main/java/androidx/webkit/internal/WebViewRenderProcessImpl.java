package androidx.webkit.internal;

import androidx.webkit.WebViewRenderProcess;
import java.lang.ref.WeakReference;
import java.lang.reflect.InvocationHandler;
import java.util.WeakHashMap;
import org.chromium.support_lib_boundary.WebViewRendererBoundaryInterface;
import org.chromium.support_lib_boundary.util.BoundaryInterfaceReflectionUtil;

/* JADX INFO: loaded from: classes2.dex */
public class WebViewRenderProcessImpl extends WebViewRenderProcess {
    private static final WeakHashMap<android.webkit.WebViewRenderProcess, WebViewRenderProcessImpl> sFrameworkMap = null;
    private WebViewRendererBoundaryInterface mBoundaryInterface;
    private WeakReference<android.webkit.WebViewRenderProcess> mFrameworkObject;

    static {
        sFrameworkMap = new WeakHashMap();
    }

    public WebViewRenderProcessImpl(WebViewRendererBoundaryInterface r3) {
        this.mBoundaryInterface = r3;
    }

    public static /* synthetic */ Object a(WebViewRendererBoundaryInterface r3) {
        return new WebViewRenderProcessImpl(r3);
    }

    public static WebViewRenderProcessImpl forFrameworkObject(android.webkit.WebViewRenderProcess r3) {
        WeakHashMap<android.webkit.WebViewRenderProcess, WebViewRenderProcessImpl> r4 = sFrameworkMap;
        WebViewRenderProcessImpl r5 = r4.get(r3);
        if (r5 == null) goto L5;
        return r5;
    L5:
        WebViewRenderProcessImpl r6 = new WebViewRenderProcessImpl(r3);
        r4.put(r3, r6);
        return r6;
    }

    public static WebViewRenderProcessImpl forInvocationHandler(InvocationHandler r3) {
        final WebViewRendererBoundaryInterface r4 = (WebViewRendererBoundaryInterface) BoundaryInterfaceReflectionUtil.a(WebViewRendererBoundaryInterface.class, r3);
        return (WebViewRenderProcessImpl) r4.getOrCreatePeer(new y0(r4));
    }

    @Override // androidx.webkit.WebViewRenderProcess
    public boolean terminate() {
        ApiFeature.Q r3 = WebViewFeatureInternal.WEB_VIEW_RENDERER_TERMINATE;
        if (r3.isSupportedByFramework() == false) goto L13;
        android.webkit.WebViewRenderProcess r4 = x0.a(this.mFrameworkObject.get());
        if (r4 != null) goto L7;
        return false;
    L7:
        if (ApiHelperForQ.terminate(r4) == false) goto L18;
        return true;
    L18:
        return false;
    L13:
        if (r3.isSupportedByWebView() == false) goto L17;
        return this.mBoundaryInterface.terminate();
    L17:
        throw WebViewFeatureInternal.getUnsupportedOperationException();
    }

    public WebViewRenderProcessImpl(android.webkit.WebViewRenderProcess r3) {
        this.mFrameworkObject = new WeakReference(r3);
    }
}
