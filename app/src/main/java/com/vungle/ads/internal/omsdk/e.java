package com.vungle.ads.internal.omsdk;

import android.webkit.WebView;
import com.iab.omid.library.vungle.Omid;
import com.iab.omid.library.vungle.adsession.AdSession;
import com.iab.omid.library.vungle.adsession.AdSessionConfiguration;
import com.iab.omid.library.vungle.adsession.AdSessionContext;
import com.iab.omid.library.vungle.adsession.CreativeType;
import com.iab.omid.library.vungle.adsession.ImpressionType;
import com.iab.omid.library.vungle.adsession.Owner;
import com.iab.omid.library.vungle.adsession.Partner;
import com.vungle.ads.BuildConfig;
import java.util.concurrent.TimeUnit;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes6.dex */
public final class e implements f {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final long f81083d = 0;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final boolean f81084a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public boolean f81085b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public AdSession f81086c;

    static {
        f81083d = TimeUnit.SECONDS.toMillis(1);
    }

    public e(boolean r3) {
        this.f81084a = r3;
    }

    public final void a() {
        if (this.f81084a == true) goto L5;
        return;
    L5:
        if (Omid.isActive() == false) goto L9;
        this.f81085b = true;
        return;
    }

    public final void a(WebView r5) {
        Intrinsics.h(r5, "webView");
        if (this.f81085b == true) goto L5;
        return;
    L5:
        if (this.f81086c != null) goto L14;
        CreativeType r3 = CreativeType.DEFINED_BY_JAVASCRIPT;
        ImpressionType r4 = ImpressionType.DEFINED_BY_JAVASCRIPT;
        Owner r6 = Owner.JAVASCRIPT;
        AdSession r7 = AdSession.createAdSession(AdSessionConfiguration.createAdSessionConfiguration(r3, r4, r6, r6, false), AdSessionContext.createHtmlAdSessionContext(Partner.createPartner(BuildConfig.OMSDK_PARTNER_NAME, BuildConfig.VERSION_NAME), r5, null, null));
        this.f81086c = r7;
        if (r7 == null) goto L9;
        r7.registerAdView(r5);
    L9:
        AdSession r8 = this.f81086c;
        if (r8 == null) goto L15;
        r8.start();
        return;
    L15:
        return;
    }
}
