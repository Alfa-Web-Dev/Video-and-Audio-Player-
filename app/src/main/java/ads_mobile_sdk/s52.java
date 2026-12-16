package ads_mobile_sdk;

import android.webkit.RenderProcessGoneDetail;
import android.webkit.WebView;
import android.webkit.WebViewClient;

/* JADX INFO: loaded from: classes.dex */
public final class s52 extends WebViewClient {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ u52 f14208a;

    public s52(u52 r3) {
        this.f14208a = r3;
    }

    @Override // android.webkit.WebViewClient
    public final boolean onRenderProcessGone(WebView r3, RenderProcessGoneDetail r4) {
        this.f14208a.a(r3, r4);
        return true;
    }
}
