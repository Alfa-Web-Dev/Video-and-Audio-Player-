package androidx.webkit.internal;

import android.annotation.SuppressLint;
import android.webkit.WebView;
import androidx.webkit.WebViewFeature;
import androidx.webkit.WebViewRenderProcess;
import androidx.webkit.WebViewRenderProcessClient;
import java.lang.reflect.InvocationHandler;
import java.util.concurrent.Executor;
import org.chromium.support_lib_boundary.WebViewRendererClientBoundaryInterface;

/* JADX INFO: loaded from: classes2.dex */
public class WebViewRenderProcessClientAdapter implements WebViewRendererClientBoundaryInterface {
    private static final String[] sSupportedFeatures = null;
    private final Executor mExecutor;
    private final WebViewRenderProcessClient mWebViewRenderProcessClient;

    static {
        sSupportedFeatures = new String[]{WebViewFeature.WEB_VIEW_RENDERER_CLIENT_BASIC_USAGE};
    }

    @SuppressLint({"LambdaLast"})
    public WebViewRenderProcessClientAdapter(Executor r3, WebViewRenderProcessClient r4) {
        this.mExecutor = r3;
        this.mWebViewRenderProcessClient = r4;
    }

    public static /* synthetic */ void a(WebViewRenderProcessClient r3, WebView r4, WebViewRenderProcess r5) {
        r3.onRenderProcessUnresponsive(r4, r5);
    }

    public static /* synthetic */ void b(WebViewRenderProcessClient r3, WebView r4, WebViewRenderProcess r5) {
        r3.onRenderProcessResponsive(r4, r5);
    }

    @Override // org.chromium.support_lib_boundary.FeatureFlagHolderBoundaryInterface
    public final String[] getSupportedFeatures() {
        return sSupportedFeatures;
    }

    public WebViewRenderProcessClient getWebViewRenderProcessClient() {
        return this.mWebViewRenderProcessClient;
    }

    @Override // org.chromium.support_lib_boundary.WebViewRendererClientBoundaryInterface
    public final void onRendererResponsive(final WebView r4, InvocationHandler r5) {
        final WebViewRenderProcessImpl r6 = WebViewRenderProcessImpl.forInvocationHandler(r5);
        final WebViewRenderProcessClient r3 = this.mWebViewRenderProcessClient;
        Executor r7 = this.mExecutor;
        if (r7 != null) goto L6;
        r3.onRenderProcessResponsive(r4, r6);
        return;
    L6:
        r7.execute(new v0(r3, r4, r6));
    }

    @Override // org.chromium.support_lib_boundary.WebViewRendererClientBoundaryInterface
    public final void onRendererUnresponsive(final WebView r4, InvocationHandler r5) {
        final WebViewRenderProcessImpl r6 = WebViewRenderProcessImpl.forInvocationHandler(r5);
        final WebViewRenderProcessClient r3 = this.mWebViewRenderProcessClient;
        Executor r7 = this.mExecutor;
        if (r7 != null) goto L6;
        r3.onRenderProcessUnresponsive(r4, r6);
        return;
    L6:
        r7.execute(new w0(r3, r4, r6));
    }
}
