package com.unity3d.services.core.di;

import com.unity3d.ads.core.configuration.AndroidManifestStringPropertyReader;
import com.unity3d.ads.core.data.model.GatewayUrl;
import com.unity3d.services.UnityAdsConstants;
import kotlin.Metadata;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u001a\u0015\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0003H\u0002¢\u0006\u0002\u0010\u0004¨\u0006\u0005"}, d2 = {"provideGatewayUrl", "Lcom/unity3d/ads/core/data/model/GatewayUrl;", "reader", "Lcom/unity3d/ads/core/configuration/AndroidManifestStringPropertyReader;", "(Lcom/unity3d/ads/core/configuration/AndroidManifestStringPropertyReader;)Ljava/lang/String;", "unity-ads_defaultRelease"}, k = 2, mv = {2, 1, 0}, xi = 48)
@SourceDebugExtension
public final class ServiceProviderKt {
    public static final /* synthetic */ String access$provideGatewayUrl(AndroidManifestStringPropertyReader r3) {
        return provideGatewayUrl(r3);
    }

    private static final String provideGatewayUrl(AndroidManifestStringPropertyReader r3) {
        String r4 = r3.getPropertyByName("GatewayUrl");
        if (r4 != null) goto L5;
    L10:
        r4 = UnityAdsConstants.DefaultUrls.GATEWAY_URL;
    L12:
        return GatewayUrl.m286constructorimpl(r4);
    L5:
        if (r4.length() > 0) goto L8;
        r4 = null;
    L8:
        if (r4 == null) goto L10;
        goto L10
    }
}
