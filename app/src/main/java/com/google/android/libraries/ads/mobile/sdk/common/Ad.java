package com.google.android.libraries.ads.mobile.sdk.common;

import com.unity3d.ads.core.domain.HandleInvocationsFromAdViewer;
import kotlin.Metadata;

/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0004\bf\u0018\u00002\u00020\u0001J\u000f\u0010\u0003\u001a\u00020\u0002H&¢\u0006\u0004\b\u0003\u0010\u0004J\u000f\u0010\u0006\u001a\u00020\u0005H&¢\u0006\u0004\b\u0006\u0010\u0007R\u0014\u0010\u000b\u001a\u00020\b8&X¦\u0004¢\u0006\u0006\u001a\u0004\b\t\u0010\nø\u0001\u0000\u0082\u0002\u0006\n\u0004\b!0\u0001¨\u0006\fÀ\u0006\u0001"}, d2 = {"Lcom/google/android/libraries/ads/mobile/sdk/common/Ad;", "", "Lcom/google/android/libraries/ads/mobile/sdk/common/ResponseInfo;", "getResponseInfo", "()Lcom/google/android/libraries/ads/mobile/sdk/common/ResponseInfo;", "", "destroy", "()V", "", "getAdUnitId", "()Ljava/lang/String;", HandleInvocationsFromAdViewer.KEY_AD_UNIT_ID, "ads-mobile-sdk_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
public interface Ad {
    void destroy();

    String getAdUnitId();

    ResponseInfo getResponseInfo();
}
