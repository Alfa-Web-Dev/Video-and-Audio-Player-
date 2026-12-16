package androidx.webkit.internal;

import androidx.webkit.JavaScriptExecutionException;
import androidx.webkit.JavaScriptReplyProxy;
import androidx.webkit.WebViewOutcomeReceiver;
import java.lang.reflect.InvocationHandler;
import java.util.Objects;
import org.chromium.support_lib_boundary.JsReplyProxyBoundaryInterface;
import org.chromium.support_lib_boundary.util.BoundaryInterfaceReflectionUtil;

/* JADX INFO: loaded from: classes2.dex */
public class JavaScriptReplyProxyImpl extends JavaScriptReplyProxy {
    private final JsReplyProxyBoundaryInterface mBoundaryInterface;

    public JavaScriptReplyProxyImpl(JsReplyProxyBoundaryInterface r3) {
        this.mBoundaryInterface = r3;
    }

    public static /* synthetic */ Object a(JsReplyProxyBoundaryInterface r3) {
        return new JavaScriptReplyProxyImpl(r3);
    }

    static /* bridge */ /* synthetic */ int b(JavaScriptReplyProxyImpl r3, int r4) {
        return r3.toErrorType(r4);
    }

    public static JavaScriptReplyProxyImpl forInvocationHandler(InvocationHandler r3) {
        final JsReplyProxyBoundaryInterface r4 = (JsReplyProxyBoundaryInterface) BoundaryInterfaceReflectionUtil.a(JsReplyProxyBoundaryInterface.class, r3);
        return (JavaScriptReplyProxyImpl) r4.getOrCreatePeer(new e0(r4));
    }

    private int toErrorType(int r3) {
        if (r3 == 1) goto L6;
        return 0;
    L6:
        return 1;
    }

    @Override // androidx.webkit.JavaScriptReplyProxy
    public void executeJavaScript(String r3, final WebViewOutcomeReceiver<String, JavaScriptExecutionException> r4) {
        if (WebViewFeatureInternal.JS_INJECTION_IN_FRAME_AND_WORLD.isSupportedByWebView() == false) goto L11;
        JsReplyProxyBoundaryInterface r5 = this.mBoundaryInterface;
        if (r4 != null) goto L7;
        InvocationHandler r6 = null;
    L8:
        r5.executeJavaScript(r3, r6);
        return;
    L7:
        r6 = BoundaryInterfaceReflectionUtil.c(new AnonymousClass1(this, r4));
        goto L8
    L11:
        throw WebViewFeatureInternal.getUnsupportedOperationException();
    }

    @Override // androidx.webkit.JavaScriptReplyProxy
    public void postMessage(String r3) {
        if (WebViewFeatureInternal.WEB_MESSAGE_LISTENER.isSupportedByWebView() == false) goto L7;
        this.mBoundaryInterface.postMessage(r3);
        return;
    L7:
        throw WebViewFeatureInternal.getUnsupportedOperationException();
    }

    @Override // androidx.webkit.JavaScriptReplyProxy
    public void postMessage(byte[] r3) {
        Objects.requireNonNull(r3, "ArrayBuffer must be non-null");
        if (WebViewFeatureInternal.WEB_MESSAGE_ARRAY_BUFFER.isSupportedByWebView() == false) goto L7;
        this.mBoundaryInterface.postMessageWithPayload(BoundaryInterfaceReflectionUtil.c(new WebMessagePayloadAdapter(r3)));
        return;
    L7:
        throw WebViewFeatureInternal.getUnsupportedOperationException();
    }
}
