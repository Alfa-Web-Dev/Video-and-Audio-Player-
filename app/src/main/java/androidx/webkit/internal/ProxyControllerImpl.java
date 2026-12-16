package androidx.webkit.internal;

import androidx.annotation.VisibleForTesting;
import androidx.webkit.ProxyConfig;
import androidx.webkit.ProxyController;
import java.lang.reflect.Array;
import java.util.List;
import java.util.concurrent.Executor;
import org.chromium.support_lib_boundary.ProxyControllerBoundaryInterface;

/* JADX INFO: loaded from: classes2.dex */
public class ProxyControllerImpl extends ProxyController {
    private ProxyControllerBoundaryInterface mBoundaryInterface;

    public ProxyControllerImpl() {
    }

    private ProxyControllerBoundaryInterface getBoundaryInterface() {
        if (this.mBoundaryInterface != null) goto L6;
        this.mBoundaryInterface = WebViewGlueCommunicator.getFactory().getProxyController();
    L6:
        return this.mBoundaryInterface;
    }

    @VisibleForTesting
    public static String[][] proxyRulesToStringArray(List<ProxyConfig.ProxyRule> r6) {
        String[][] r3 = (String[][]) Array.newInstance(String.class, new int[]{r6.size(), 2});
        int r4 = 0;
    L4:
        if (r4 >= r6.size()) goto L6;
        r3[r4][0] = r6.get(r4).getSchemeFilter();
        r3[r4][1] = r6.get(r4).getUrl();
        r4 = r4 + 1;
        goto L4
    L6:
        return r3;
    }

    @Override // androidx.webkit.ProxyController
    public void clearProxyOverride(Executor r3, Runnable r4) {
        if (WebViewFeatureInternal.PROXY_OVERRIDE.isSupportedByWebView() == false) goto L7;
        getBoundaryInterface().clearProxyOverride(r4, r3);
        return;
    L7:
        throw WebViewFeatureInternal.getUnsupportedOperationException();
    }

    @Override // androidx.webkit.ProxyController
    public void setProxyOverride(ProxyConfig r10, Executor r11, Runnable r12) {
        ApiFeature.NoFramework r3 = WebViewFeatureInternal.PROXY_OVERRIDE;
        ApiFeature.NoFramework r4 = WebViewFeatureInternal.PROXY_OVERRIDE_REVERSE_BYPASS;
        String[][] r5 = proxyRulesToStringArray(r10.getProxyRules());
        String[] r6 = (String[]) r10.getBypassRules().toArray(new String[0]);
        if (r3.isSupportedByWebView() == false) goto L9;
        if (r10.isReverseBypassEnabled() == true) goto L9;
        getBoundaryInterface().setProxyOverride(r5, r6, r12, r11);
        return;
    L9:
        if (r3.isSupportedByWebView() == false) goto L15;
        if (r4.isSupportedByWebView() == false) goto L15;
        getBoundaryInterface().setProxyOverride(r5, r6, r12, r11, r10.isReverseBypassEnabled());
        return;
    L15:
        throw WebViewFeatureInternal.getUnsupportedOperationException();
    }
}
