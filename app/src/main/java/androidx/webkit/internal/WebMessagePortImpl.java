package androidx.webkit.internal;

import android.os.Handler;
import android.webkit.WebMessage;
import android.webkit.WebMessagePort;
import androidx.webkit.WebMessageCompat;
import androidx.webkit.WebMessagePortCompat;
import java.lang.reflect.InvocationHandler;
import java.lang.reflect.Proxy;
import org.chromium.support_lib_boundary.WebMessagePortBoundaryInterface;
import org.chromium.support_lib_boundary.util.BoundaryInterfaceReflectionUtil;

/* JADX INFO: loaded from: classes2.dex */
public class WebMessagePortImpl extends WebMessagePortCompat {
    private WebMessagePortBoundaryInterface mBoundaryInterface;
    private WebMessagePort mFrameworksImpl;

    public WebMessagePortImpl(WebMessagePort r3) {
        this.mFrameworksImpl = r3;
    }

    public static WebMessage compatToFrameworkMessage(WebMessageCompat r3) {
        return new WebMessage(r3.getData(), compatToPorts(r3.getPorts()));
    }

    public static WebMessagePort[] compatToPorts(WebMessagePortCompat[] r4) {
        if (r4 != null) goto L5;
        return null;
    L5:
        int r3 = r4.length;
        WebMessagePort[] r5 = new WebMessagePort[r3];
        int r6 = 0;
    L6:
        if (r6 >= r3) goto L8;
        r5[r6] = r4[r6].getFrameworkPort();
        r6 = r6 + 1;
        goto L6
    L8:
        return r5;
    }

    public static WebMessageCompat frameworkMessageToCompat(WebMessage r3) {
        return new WebMessageCompat(r3.getData(), portsToCompat(r3.getPorts()));
    }

    private WebMessagePortBoundaryInterface getBoundaryInterface() {
        if (this.mBoundaryInterface != null) goto L6;
        this.mBoundaryInterface = (WebMessagePortBoundaryInterface) BoundaryInterfaceReflectionUtil.a(WebMessagePortBoundaryInterface.class, WebViewGlueCommunicator.getCompatConverter().convertWebMessagePort(this.mFrameworksImpl));
    L6:
        return this.mBoundaryInterface;
    }

    private WebMessagePort getFrameworksImpl() {
        if (this.mFrameworksImpl != null) goto L6;
        this.mFrameworksImpl = WebViewGlueCommunicator.getCompatConverter().convertWebMessagePort(Proxy.getInvocationHandler(this.mBoundaryInterface));
    L6:
        return this.mFrameworksImpl;
    }

    public static WebMessagePortCompat[] portsToCompat(WebMessagePort[] r4) {
        if (r4 != null) goto L5;
        return null;
    L5:
        WebMessagePortCompat[] r3 = new WebMessagePortCompat[r4.length];
        int r5 = 0;
    L7:
        if (r5 >= r4.length) goto L9;
        r3[r5] = new WebMessagePortImpl(r4[r5]);
        r5 = r5 + 1;
        goto L7
    L9:
        return r3;
    }

    @Override // androidx.webkit.WebMessagePortCompat
    public void close() {
        getFrameworksImpl().close();
    }

    @Override // androidx.webkit.WebMessagePortCompat
    public WebMessagePort getFrameworkPort() {
        return getFrameworksImpl();
    }

    @Override // androidx.webkit.WebMessagePortCompat
    public InvocationHandler getInvocationHandler() {
        return Proxy.getInvocationHandler(getBoundaryInterface());
    }

    @Override // androidx.webkit.WebMessagePortCompat
    public void postMessage(WebMessageCompat r3) {
        ApiFeature.M r4 = WebViewFeatureInternal.WEB_MESSAGE_PORT_POST_MESSAGE;
        if (r3.getType() != 0) goto L7;
        getFrameworksImpl().postMessage(compatToFrameworkMessage(r3));
        return;
    L7:
        if (r4.isSupportedByWebView() == false) goto L13;
        if (WebMessageAdapter.isMessagePayloadTypeSupportedByWebView(r3.getType()) == false) goto L13;
        getBoundaryInterface().postMessage(BoundaryInterfaceReflectionUtil.c(new WebMessageAdapter(r3)));
        return;
    L13:
        throw WebViewFeatureInternal.getUnsupportedOperationException();
    }

    @Override // androidx.webkit.WebMessagePortCompat
    public void setWebMessageCallback(final WebMessagePortCompat.WebMessageCallbackCompat r3) {
        if (WebViewFeatureInternal.WEB_MESSAGE_PORT_SET_MESSAGE_CALLBACK.isSupportedByWebView() == false) goto L6;
        getBoundaryInterface().setWebMessageCallback(BoundaryInterfaceReflectionUtil.c(new WebMessageCallbackAdapter(r3)));
        return;
    L6:
        getFrameworksImpl().setWebMessageCallback(new AnonymousClass1(this, r3));
    }

    public WebMessagePortImpl(InvocationHandler r3) {
        this.mBoundaryInterface = (WebMessagePortBoundaryInterface) BoundaryInterfaceReflectionUtil.a(WebMessagePortBoundaryInterface.class, r3);
    }

    @Override // androidx.webkit.WebMessagePortCompat
    public void setWebMessageCallback(Handler r3, final WebMessagePortCompat.WebMessageCallbackCompat r4) {
        if (WebViewFeatureInternal.CREATE_WEB_MESSAGE_CHANNEL.isSupportedByWebView() == false) goto L6;
        getBoundaryInterface().setWebMessageCallback(BoundaryInterfaceReflectionUtil.c(new WebMessageCallbackAdapter(r4)), r3);
        return;
    L6:
        getFrameworksImpl().setWebMessageCallback(new AnonymousClass2(this, r4), r3);
    }
}
