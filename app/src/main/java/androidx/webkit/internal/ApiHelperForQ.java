package androidx.webkit.internal;

import android.webkit.WebSettings;
import android.webkit.WebView;
import android.webkit.WebViewRenderProcess;
import android.webkit.WebViewRenderProcessClient;
import androidx.annotation.RequiresApi;
import java.util.concurrent.Executor;

/* JADX INFO: loaded from: classes2.dex */
@RequiresApi(29)
public class ApiHelperForQ {
    private ApiHelperForQ() {
    }

    @Deprecated
    public static int getForceDark(WebSettings r3) {
        return z.a(r3);
    }

    public static WebViewRenderProcess getWebViewRenderProcess(WebView r3) {
        return v.a(r3);
    }

    public static WebViewRenderProcessClient getWebViewRenderProcessClient(WebView r3) {
        return w.a(r3);
    }

    @Deprecated
    public static void setForceDark(WebSettings r3, int r4) {
        a0.a(r3, r4);
    }

    public static void setWebViewRenderProcessClient(WebView r3, Executor r4, androidx.webkit.WebViewRenderProcessClient r5) {
        if (r5 == null) goto L4;
        WebViewRenderProcessClientFrameworkAdapter r6 = new WebViewRenderProcessClientFrameworkAdapter(r5);
    L5:
        b0.a(r3, r4, r6);
        return;
    L4:
        r6 = null;
        goto L5
    }

    public static boolean terminate(WebViewRenderProcess r3) {
        return y.a(r3);
    }

    public static void setWebViewRenderProcessClient(WebView r3, androidx.webkit.WebViewRenderProcessClient r4) {
        if (r4 == null) goto L4;
        WebViewRenderProcessClientFrameworkAdapter r5 = new WebViewRenderProcessClientFrameworkAdapter(r4);
    L5:
        x.a(r3, r5);
        return;
    L4:
        r5 = null;
        goto L5
    }
}
