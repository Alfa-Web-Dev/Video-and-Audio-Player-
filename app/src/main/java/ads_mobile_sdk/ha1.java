package ads_mobile_sdk;

import android.webkit.WebView;

/* JADX INFO: loaded from: classes.dex */
public final class ha1 extends ea {
    public ha1(WebView r3, String r4) {
        super(r4);
        if (r3 == null) goto L5;
        k94.a(r3);
    L5:
        if (r3 != null) goto L7;
    L9:
        a(r3);
        return;
    L7:
        if (r3.getSettings().getJavaScriptEnabled() == true) goto L9;
        r3.getSettings().setJavaScriptEnabled(true);
        goto L9
    }
}
