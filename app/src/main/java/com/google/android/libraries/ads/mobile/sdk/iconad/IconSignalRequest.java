package com.google.android.libraries.ads.mobile.sdk.iconad;

import androidx.media3.exoplayer.upstream.CmcdData;
import com.google.android.libraries.ads.mobile.sdk.common.AdChoicesPlacement;
import com.google.android.libraries.ads.mobile.sdk.common.BaseRequestBuilder;
import com.google.android.libraries.ads.mobile.sdk.common.BaseSignalRequestBuilder;
import com.google.android.libraries.ads.mobile.sdk.signal.SignalRequest;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import kotlin.Metadata;

/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u0007\u0018\u00002\u00020\u00012\u00020\u0002:\u0001\u001bR\u001a\u0010\b\u001a\u00020\u00038\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0004\u0010\u0005\u001a\u0004\b\u0006\u0010\u0007R\u001a\u0010\u000e\u001a\u00020\t8\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\n\u0010\u000b\u001a\u0004\b\f\u0010\rR\u001a\u0010\u0014\u001a\u00020\u000f8\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0010\u0010\u0011\u001a\u0004\b\u0012\u0010\u0013R\u001a\u0010\u001a\u001a\u00020\u00158\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0016\u0010\u0017\u001a\u0004\b\u0018\u0010\u0019¨\u0006\u001c"}, d2 = {"Lcom/google/android/libraries/ads/mobile/sdk/iconad/IconSignalRequest;", "Lcom/google/android/libraries/ads/mobile/sdk/signal/SignalRequest;", "Lcom/google/android/libraries/ads/mobile/sdk/iconad/IconRequest;", "Lcom/google/android/libraries/ads/mobile/sdk/iconad/IconAdPlacement;", "o", "Lcom/google/android/libraries/ads/mobile/sdk/iconad/IconAdPlacement;", "c", "()Lcom/google/android/libraries/ads/mobile/sdk/iconad/IconAdPlacement;", "iconAdPlacement", "Lcom/google/android/libraries/ads/mobile/sdk/common/AdChoicesPlacement;", "p", "Lcom/google/android/libraries/ads/mobile/sdk/common/AdChoicesPlacement;", CmcdData.STREAMING_FORMAT_HLS, "()Lcom/google/android/libraries/ads/mobile/sdk/common/AdChoicesPlacement;", "adChoicesPlacement", "", CampaignEx.JSON_KEY_AD_Q, "Ljava/lang/String;", CampaignEx.JSON_KEY_AD_K, "()Ljava/lang/String;", "correlator", "", "r", "Z", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "()Z", "isImageLoadingDisabled", "Builder", "ads-mobile-sdk_release"}, k = 1, mv = {1, 9, 0})
public final class IconSignalRequest extends SignalRequest implements IconRequest {

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private final IconAdPlacement f33823o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private final AdChoicesPlacement f33824p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private final String f33825q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private final boolean f33826r;

    @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u00012\b\u0012\u0004\u0012\u00020\u00000\u0002J\u000f\u0010\u0003\u001a\u00020\u0000H\u0014¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0005"}, d2 = {"Lcom/google/android/libraries/ads/mobile/sdk/iconad/IconSignalRequest$Builder;", "Lcom/google/android/libraries/ads/mobile/sdk/common/BaseSignalRequestBuilder;", "Lcom/google/android/libraries/ads/mobile/sdk/iconad/IconRequest$Builder;", "v", "()Lcom/google/android/libraries/ads/mobile/sdk/iconad/IconSignalRequest$Builder;", "ads-mobile-sdk_release"}, k = 1, mv = {1, 9, 0})
    public static final class Builder extends BaseSignalRequestBuilder<Builder> implements IconRequest.Builder<Builder> {
        @Override // com.google.android.libraries.ads.mobile.sdk.common.BaseRequestBuilder
        public final /* bridge */ /* synthetic */ BaseRequestBuilder p() {
            return v();
        }

        protected Builder v() {
            return this;
        }
    }

    public boolean b() {
        return this.f33826r;
    }

    @Override // com.google.android.libraries.ads.mobile.sdk.iconad.IconRequest
    public IconAdPlacement c() {
        return this.f33823o;
    }

    public AdChoicesPlacement h() {
        return this.f33824p;
    }

    @Override // com.google.android.libraries.ads.mobile.sdk.iconad.IconRequest
    public String k() {
        return this.f33825q;
    }
}
