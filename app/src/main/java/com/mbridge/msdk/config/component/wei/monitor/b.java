package com.mbridge.msdk.config.component.wei.monitor;

import android.webkit.WebView;
import com.iab.omid.library.mmadbridge.adsession.AdSession;

/* JADX INFO: loaded from: classes5.dex */
public class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    AdSession f52503a;

    public b(AdSession r3) {
        this.f52503a = r3;
    }

    public void a(WebView r3) {
        this.f52503a.registerAdView(r3);
    }
}
