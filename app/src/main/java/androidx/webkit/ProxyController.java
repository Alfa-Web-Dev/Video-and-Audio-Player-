package androidx.webkit;

import androidx.annotation.AnyThread;
import androidx.annotation.RestrictTo;
import androidx.webkit.internal.ProxyControllerImpl;
import java.util.concurrent.Executor;

/* JADX INFO: loaded from: classes2.dex */
@AnyThread
public abstract class ProxyController {

    private static class LAZY_HOLDER {
        static final ProxyController INSTANCE = null;

        static {
            INSTANCE = new ProxyControllerImpl();
        }

        private LAZY_HOLDER() {
        }
    }

    @RestrictTo({RestrictTo.Scope.LIBRARY})
    public ProxyController() {
    }

    public static ProxyController getInstance() {
        if (WebViewFeature.isFeatureSupported(WebViewFeature.PROXY_OVERRIDE) == false) goto L7;
        return LAZY_HOLDER.INSTANCE;
    L7:
        throw new UnsupportedOperationException("Proxy override not supported");
    }

    public abstract void clearProxyOverride(Executor r3, Runnable r4);

    public abstract void setProxyOverride(ProxyConfig r3, Executor r4, Runnable r5);
}
