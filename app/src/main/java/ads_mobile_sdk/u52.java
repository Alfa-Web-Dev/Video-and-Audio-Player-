package ads_mobile_sdk;

import android.content.Context;
import android.os.Handler;
import android.util.Log;
import android.webkit.RenderProcessGoneDetail;
import android.webkit.WebView;
import android.webkit.WebViewClient;
import androidx.webkit.WebViewFeature;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.Map;
import java.util.concurrent.TimeUnit;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes.dex */
public final class u52 extends ea {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public WebView f15842e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public Long f15843f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final Map f15844g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final String f15845h;

    public u52(String r3, String r4, Map r5) {
        super(r3);
        this.f15843f = null;
        this.f15844g = r5;
        this.f15845h = r4;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void a(WebView r3, RenderProcessGoneDetail r4) {
        Log.w("NativeBridge", "WebView renderer gone: " + r4.toString() + " for WebView: " + r3);
        if (((WebView) this.f3564b.get()) != r3) goto L5;
        Log.w("NativeBridge", "Deallocating the Native bridge as it is unusable. No further events will be generated for this session.");
        this.f3564b = new d94(null);
    L5:
        if (r3 == null) goto L8;
        r3.destroy();
        return;
    }

    @Override // ads_mobile_sdk.ea
    public final void b() {
        this.f3564b.clear();
        if (this.f15843f != null) goto L5;
        long r3 = 4000;
    L6:
        new Handler().postDelayed(new t52(this), Math.max(4000 - r3, 2000));
        this.f15842e = null;
        return;
    L5:
        r3 = TimeUnit.MILLISECONDS.convert(System.nanoTime() - this.f15843f.longValue(), TimeUnit.NANOSECONDS);
        goto L6
    }

    @Override // ads_mobile_sdk.ea
    public final void c() {
        pk1 r3 = pk1.f12427b;
        Context r4 = r3.f12428a;
        WebView r5 = new WebView(r4);
        this.f15842e = r5;
        r5.getSettings().setJavaScriptEnabled(true);
        this.f15842e.getSettings().setAllowContentAccess(false);
        this.f15842e.getSettings().setAllowFileAccess(false);
        WebView r6 = this.f15842e;
    L9:
        e = move-exception;
        Log.e("OMIDLIB", "Error during initialization of AttestationMessageListener", e);
        goto L12
    L4:
        if (WebViewFeature.isFeatureSupported(WebViewFeature.WEB_MESSAGE_LISTENER) == false) goto L12;
        if (((ArrayList) yo.a(r3.f12428a).a()).size() <= 0) goto L12;
        new bp(r6);     // Catch: Exception -> L9 NoClassDefFoundError -> L21
    L14:
        WebViewClient r7 = new s52(this);
    L15:
        this.f15842e.setWebViewClient(r7);
        this.f3564b = new d94(this.f15842e);
        zg2.a(this.f15842e, this.f15845h);
        Iterator r8 = this.f15844g.keySet().iterator();
        if (r8.hasNext() == true) goto L19;
        this.f15843f = Long.valueOf(System.nanoTime());
        return;
    L19:
        String r9 = (String) r8.next();
        this.f15844g.get(r9).getClass();
        throw new ClassCastException();
    L12:
        if (((ArrayList) yo.a(r4).a()).size() <= 0) goto L14;
        r7 = new r52(this);
        goto L15
    }

    @Override // ads_mobile_sdk.ea
    public final void a(ca r5, aa r6) {
        JSONObject r3 = new JSONObject();
        Map r4 = Collections.unmodifiableMap(r6.f234d);
        Iterator r7 = r4.keySet().iterator();
        if (r7.hasNext() == true) goto L6;
        a(r5, r6, r3);
        return;
    L6:
        r4.get((String) r7.next()).getClass();
        throw new ClassCastException();
    }
}
