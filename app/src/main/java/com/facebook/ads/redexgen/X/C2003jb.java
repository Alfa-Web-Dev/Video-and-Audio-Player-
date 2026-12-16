package com.facebook.ads.redexgen.X;

import android.content.Context;
import com.facebook.ads.AudienceNetworkAds;
import com.facebook.ads.internal.api.AudienceNetworkAdsApi;
import com.facebook.ads.internal.dynamicloading.DynamicLoader;
import com.facebook.ads.internal.dynamicloading.DynamicLoaderFactory;
import com.facebook.ads.internal.settings.MultithreadedBundleWrapper;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.jb, reason: case insensitive filesystem */
/* JADX INFO: loaded from: assets/audience_network/classes.dex */
public final class C2003jb implements AudienceNetworkAdsApi {
    @Override // com.facebook.ads.internal.api.AudienceNetworkAdsApi
    public final int getAdFormatForPlacement(String r3) {
        AbstractC2313oi.A02(this);
        return 0;
    }

    public C2003jb() {
    }

    @Override // com.facebook.ads.internal.api.AudienceNetworkAdsApi
    public final void initialize(Context context, MultithreadedBundleWrapper initSettings, AudienceNetworkAds.InitListener initListener) {
        if (AbstractC2313oi.A02(this) == false) goto L6;
        return;
    L6:
        if (initListener == null) goto L13;
    L8:
        DynamicLoaderFactory.makeLoader(context).getInitApi().initialize(context, initSettings, initListener, 1);     // Catch: Throwable -> L10
        return;
    L10:
        th = move-exception;
        AbstractC2313oi.A00(th, this);
        return;
    L13:
        initListener = new C2002ja(this);     // Catch: Throwable -> L10
        goto L8
    }

    @Override // com.facebook.ads.internal.api.AudienceNetworkAdsApi
    public final boolean isInitialized() {
        if (AbstractC2313oi.A02(this) == false) goto L14;
        return false;
    L14:
        DynamicLoader r3 = DynamicLoaderFactory.getDynamicLoader();     // Catch: Throwable -> L11
        if (r3 != null) goto L9;
        return false;
    L9:
        return r3.getInitApi().isInitialized();
    L11:
        th = move-exception;
        AbstractC2313oi.A00(th, this);
        return false;
    }

    @Override // com.facebook.ads.internal.api.AudienceNetworkAdsApi
    public final void onContentProviderCreated(Context context) {
        if (AbstractC2313oi.A02(this) == false) goto L11;
        return;
    L11:
        DynamicLoaderFactory.makeLoader(context).getInitApi().onContentProviderCreated(context);     // Catch: Throwable -> L8
        return;
    L8:
        th = move-exception;
        AbstractC2313oi.A00(th, this);
    }
}
